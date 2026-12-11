#!/bin/bash
set -euo pipefail

# --- Install Docker (skip if it's already present on the image) ---
if ! command -v docker >/dev/null 2>&1; then
  apt-get update -y
  apt-get install -y ca-certificates curl gnupg
  install -m 0755 -d /etc/apt/keyrings
  curl -fsSL https://download.docker.com/linux/ubuntu/gpg -o /etc/apt/keyrings/docker.asc
  chmod a+r /etc/apt/keyrings/docker.asc
  echo \
    "deb [arch=$(dpkg --print-architecture) signed-by=/etc/apt/keyrings/docker.asc] https://download.docker.com/linux/ubuntu $(. /etc/os-release && echo "$VERSION_CODENAME") stable" \
    > /etc/apt/sources.list.d/docker.list
  apt-get update -y
  apt-get install -y docker-ce docker-ce-cli containerd.io docker-compose-plugin
fi

systemctl enable --now docker

# --- Docker Hub login (only if credentials were provided, e.g. private image) ---
%{ if docker_hub_username != "" ~}
echo "${docker_hub_password}" | docker login -u "${docker_hub_username}" --password-stdin
%{ endif ~}


mkdir -p /opt/franchise

cat > /opt/franchise/docker-compose.yml <<EOF
services:
  postgres:
    image: postgres:16-alpine
    container_name: franchise-postgres
    restart: always
    environment:
      POSTGRES_DB: ${db_name}
      POSTGRES_USER: ${db_username}
      POSTGRES_PASSWORD: ${db_password}
    volumes:
      - franchise_pg_data:/var/lib/postgresql/data
    healthcheck:
      test: ["CMD-SHELL", "pg_isready -U ${db_username}"]
      interval: 5s
      timeout: 5s
      retries: 10

  app:
    image: ${docker_image}
    container_name: franchise-app
    restart: always
    depends_on:
      postgres:
        condition: service_healthy
    environment:
      SERVER_PORT: "${app_port}"
      SPRING_PROFILES_ACTIVE: ${spring_profile}
      SPRING_R2DBC_URL: r2dbc:postgresql://postgres:5432/${db_name}
      SPRING_R2DBC_USERNAME: ${db_username}
      SPRING_R2DBC_PASSWORD: ${db_password}
    ports:
      - "${app_port}:${app_port}"

volumes:
  franchise_pg_data:
EOF

docker compose -f /opt/franchise/docker-compose.yml pull

# --- Run app + postgres as a systemd-managed docker compose stack ---
cat > /etc/systemd/system/franchise-app.service <<'EOF'
[Unit]
Description=Franchise app + postgres (docker compose)
After=docker.service
Requires=docker.service

[Service]
Type=oneshot
RemainAfterExit=yes
WorkingDirectory=/opt/franchise
ExecStart=/usr/bin/docker compose -f /opt/franchise/docker-compose.yml up -d
ExecStop=/usr/bin/docker compose -f /opt/franchise/docker-compose.yml down
TimeoutStartSec=0

[Install]
WantedBy=multi-user.target
EOF

systemctl daemon-reload
systemctl enable --now franchise-app.service
