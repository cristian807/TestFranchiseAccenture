# Franchise API

Esta es una API desarrollada con SpringBoot haciendo uso de WebFlux para la reactividad.
Su funcionalidad es administrar franquicias, sus sucursales y los productos de cada sucursal.

## Esta aplicacion fue desplegada en un VPS (Hetzener)

## Tecnologias utilizadas

- Java 21 / Spring Boot
- Spring WebFlux
- Spring Data R2DBC + PostgreSQL
- Docker
- AzureDevops
- Terraform


## Cómo ejecutar localmente con Docker Compose

Para levantar la app en local seguimos los siguientes paso:

1. Clonar el repositorio
2. Tener docker instalado y corriendo en nuestra maquina
3. En la consola ya ubicados dentro del directorio del repositorio corremos el comando:

```bash
docker compose up --build
```
este levantara todos los servicios (App y DB) 
y puedes ver los endpoint en (http://localhost:8080/swagger-ui/index.html)



## Aplicacion en la Nube

La aplicación fue desplegada en la nube sobre un VPS de **Hetzner**, utilizando **Terraform** para el aprovisionamiento de la infraestructura.

Se implementó un proceso de **CI/CD mediante Azure DevOps**, utilizando un repositorio y pipelines para automatizar la integración, construcción y despliegue de la aplicación. Las imágenes Docker generadas se publicaron en **GitHub Container Registry (GHCR)** y posteriormente se utilizaron para actualizar el servicio en el servidor.

Puedes consultar la documentación de la API directamente desde Swagger UI:

[Swagger UI – Documentación de la API](http://128.140.105.118:8080/swagger-ui/index.html)
