variable "hcloud_token" {
  description = "Hetzner Cloud API token"
  type        = string
  sensitive   = true
}

variable "ssh_public_key" {
  description = "Clave SSH publica para acceder al servidor Hetzener"
  type        = string
}

variable "server_name" {
  description = "Nombre del servidor en Hetzener"
  type        = string
  default     = "franchise-app"
}

variable "server_type" {
  description = "Tipo de servidor"
  type        = string
  default     = "cpx12"
}

variable "location" {
  description = "Localidad del servidor"
  type        = string
  default     = "nbg1"
}

variable "allowed_ssh_cidr" {
  description = "Permiso para el puerto 22"
  type        = string
  default     = "0.0.0.0/0"
}

variable "app_port" {
  description = "Purto de la aplicacion"
  type        = number
  default     = 8080
}


variable "docker_image" {
  description = "Imagen cargada a Docker Hub"
  type        = string
}

variable "docker_hub_username" {
  description = "Nombre de usuario con el que se accede a Docker Hub"
  type        = string
  default     = ""
}

variable "docker_hub_password" {
  description = "Contraseña de acceso a Docker Hub"
  type        = string
  default     = ""
  sensitive   = true
}

variable "spring_profile" {
  description = "Activar perfil de la aplicacion (DEV o PDN)"
  type        = string
  default     = "dev"
}

variable "db_name" {
  description = "Nombre de la DB"
  type        = string
  default     = "franchise_db"
}

variable "db_username" {
  description = "Nombre de usuario de la DB"
  type        = string
  default     = "postgres"
}

variable "db_password" {
  description = "Contraseña de la DB"
  type        = string
  sensitive   = true
}
