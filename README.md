# Proyecto final de SW3

* **Indice**

- [Presentación](#presentación)
- [Ejecución sin Docker](#ejecución-sin-docker)
- [Ejecución con Docker Compose](#ejecución-con-docker-compose)
- [Rutas Swagger](#rutas-swagger)
- [Evidencias Ejecución sin Docker](#evidencias-ejecución-sin-docker)
- [Evidencias Ejecución con Docker Compose](#evidencias-ejecución-con-docker-compose)

## Presentación

* **Integrantes:**

    * 2180029 Luigi Orlando Garcia Duarte
    * 2221882 Juan Camilo Jaimes Avila

* **Presentado a:**

    * Darío Alejandro Riaño Velandia


* Este proyecto uso como base el repositorio: 

    ```bash
    https://github.com/alejandroria94/proyecto-s3
    ```

    > **Nota:** Primero leimos de forma detallada el paso a paso de realizar el proyecto y luego abrimos el repo. Despues de realizar esto nos dimos cuenta que las implementaciones ya estaban hechas por lo cual solo hicimos pequeñas modificaciones en el codigo.

    * **Modificaciones que hicimos**

        * Se cambiaron **DTO** de clases a record
        * Se agrego el constructor sin argumentos a las clases en model (Aunque Java automaticamente genera este constructor es buena practica definirlo de forma explicita o usar una anotacion como `@NoArgsConstructor`)
        * Se agrego la anotacion `@Repository` a todos las interfaces repository.
        * Se agrego un clase util en `estudiante-service` para quitar (espacios en blanco en extremos y poner en minuscula, esto se hace para estadarizar el guardado de estudiantes en la db (la implementacion es muy basica)).
        * Para las pruebas utilizando docker compose se modifico los seeder y se agrego mas data.

## Ejecución sin Docker

1. Generar los `.jar` de cada service

    ```bash

    cd auth-service
    mvn clean package -DskipTests
    cd ..

    cd estudiantes-service
    mvn clean package -DskipTests
    cd ..

    cd cursos-service
    mvn clean package -DskipTests
    cd ..

    cd matriculas-service
    mvn clean package -DskipTests
    cd ..
    ```

2. Ejecutar el `.jar`

    ```bash
    java -jar Documentos/proyecto-s3/auth-service/target/auth-service-0.0.1-SNAPSHOT.jar
    java -jar Documentos/proyecto-s3/estudiantes-service/target/estudiantes-service-0.0.1-SNAPSHOT.jar
    java -jar Documentos/proyecto-s3/cursos-service/target/cursos-service-0.0.1-SNAPSHOT.jar
    java -jar Documentos/proyecto-s3/matriculas-service/target/matriculas-service-0.0.1-SNAPSHOT.jar
    ```

    > **Nota:** o mas sencillo puedes ejecutarlo atraves del `IntelliJ` 

## Ejecución con Docker Compose 

* Para poder ejecutar docker recuerde realizar las siguientes acciones

    1. Generar los `.jar` de cada service

        ```bash

        cd auth-service
        mvn clean package -DskipTests
        cd ..

        cd estudiantes-service
        mvn clean package -DskipTests
        cd ..

        cd cursos-service
        mvn clean package -DskipTests
        cd ..

        cd matriculas-service
        mvn clean package -DskipTests
        cd ..
        ```
    2. Construir la imagenes con docker compose

        > **Nota:** Ejecutar este comando desde la raiz del proyecto ya que es donde se encuentra el archivo: `docker-compose.yml`
        
        ```bash
        docker compose build
        ```

    3. Ejecutar docker compose

        > **Nota:** Ejecutar este comando desde la raiz del proyecto ya que es donde se encuentra el archivo: `docker-compose.yml`
        
        ```bash
        docker compose up
        ```
    4. Para ver que los contenedores este corriendo

        ```bash
        docker ps
        ```
    5. Para eliminar los contendedors

        ```bash
        docker compose down
        ```

## Rutas Swagger

* **auth-service:** `http://localhost:8081/swagger-ui.html`
* **estudiantes-service:** `http://localhost:8082/swagger-ui.html`
* **cursos-service:** `http://localhost:8083/swagger-ui.html`
* **matriculas-service:** `http://localhost:8084/swagger-ui.html`

## Evidencias Ejecución sin Docker

* [**`auth-service`**](evidencias/auth-service.md)
* [**`estudiantes-service`**](evidencias/estudiantes-service.md)
* [**`curso-service`**](evidencias/cursos-service.md)
* [**`matriculas-service`**](evidencias/matriculas-service.md)

## Evidencias Ejecución con Docker Compose

* [**`docker-swagger-pruebas`**](evidencias/docker-swagger-pruebas.md)
