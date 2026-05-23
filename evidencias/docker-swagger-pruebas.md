# Evidencias: `docker-swagger-pruebas`

## Evidencias que debe entregar el estudiante

1. Captura de docker compose up mostrando los servicios en ejecución.

    ![**Docker Compose Up**](img/docker_compose_up.png)

2. Captura de Swagger en cada servicio.

    * Captura de Swagger: `auth-service`

        ![**Swagger auth-service**](img/swagger_auth_service.png)

    * Captura de Swagger: `estudiantes-service`

        ![**Swagger estudiantes-service**](img/swagger_estudiantes_service.png)

    * Captura de Swagger: `curso-service`

        ![**Swagger curso-service**](img/swagger_curso_service.png)

    * Captura de Swagger: `matriculas-service`

        ![**Swagger matriculas-service**](img/swagger_matriculas_service.png)

3. Capturas de pruebas exitosas y fallidas.

    * **Pruebas mínimas en Swagger**

        * Login exitoso con admin.

            ![**Docker Login Admin**](img/docker_login_admin.png)

        * Login fallido con contraseña incorrecta.

            ![**Docker Login fallido contraseña incorrecta**](img/docker_login_error_password_incorrecto.png)

        * Acceso rechazado sin token.

            > **Nota:** Entiendo que quiere que intente consultar un enpoint de los service sin pasar el token es decir colocarlo en Authorize.
            > Entonces probare en `estudiantes-service` consultar estudiantes sin token.

            ![**Acceso rechazado sin token**](img/docker_obtener_estudiantes_sin_token.png)

        * Acceso exitoso con token válido.

            > **Nota:** Estamos usando un token con Rol `ADMIN`, segundo no mostramos pantallazos de Authorize porque en el curl se puede ver el envio de este

            ![**Acceso exitoso con token valido**](img/docker_obtener_estudiantes_con_token.png)

        * Creación de estudiante y curso con rol ADMIN.

            > **Nota:** Para las operaciones de crear Estudiante y crear Curso se necesita que el usuario logeado tenga el Rol `ADMIN`

            *  Creacion de estudiante 

                ![**Creacion de estudiante**](img/docker_crear_estudiante.png)

            * Creacion de curso

                ![**Creacion de curso**](img/docker_crear_curso.png)

        * Intento fallido de escritura con rol no autorizado.

            > **Nota:** para poder realizar operaciones de post y put se necesita Rol `ADMIN` entonces para realizar un intento fallido por Rol no Autorizado podemos usar usuarios que tengan el Rol `DOCENTE` o `ESTUDIANTE`.
            > Realizaremos la actualizacion del curso que creamos en la anterior prueba con un usuario con Rol `DOCENTE`

            ![**Intento fallido de escritura con rol no autorizado**](img/docker_actualizar_curso_sin_rol_autorizado.png)

        * Registro de matrícula válido.

            ![**Registro de Matricula valido**](img/docker_crear_matricula_exitosa.png)

        * Intentos inválidos de matrícula por inexistencia o duplicidad.

            * Intento invalido por inexistencia de estudiante

                ![**Intento invalido por inexistencia de estudiante**](img/docker_intento_invalido_crear_matricula_usuario_no_existe.png)

            * Intento Invalido por inexistencia de curso

                ![**Intento invalido por inexistencia de curso**](img/docker_intento_invalido_crear_matricula_con_curso_no_existente.png)


            * Intento Inválido de matricula por duplicidad

                ![**Intento Invalido por duplicidad**](img/docker_intento_invalido_crear_matricula_por_duplicidad.png)


