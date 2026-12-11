output "server_ipv4" {
  description = "Direccion IPv4 publica del servidor"
  value       = hcloud_server.app.ipv4_address
}

output "app_url" {
  description = "URL donde la aplicación"
  value       = "http://${hcloud_server.app.ipv4_address}:${var.app_port}"
}
