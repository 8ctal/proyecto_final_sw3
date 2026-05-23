# Evidencias de: `auth-service`

* En documento instructivo no se especifica ni en **Estructura Sugerida** ni en **Pasos guiados**

    * `package` service
    * Interfaz `AuthService`
    * Clase de implementacion `AuthServiceImpl`

* Tampoco se especifica la creacion de **dto** `TokenValidationResponse` (que se encuentra en el repo.)

## Evidencias esperadas 

> **Nota:** Como no se especifica usar Swagger para las evidencias usare Bruno ya que este me deja tomar captura de forma horizontal pudiendo abarcar `metodo`, `url`, `body`, `codigo de respuesta` y `body de respuesta`, en Swagger no se veria toda la data almenos que las imagenes sean muy largas o varias divididas.

1. Login exitoso con usuario válido.

    ![**Login Exitoso**](img/login_exitoso.png)

2. Login fallido con credenciales incorrectas.

    ![**Login Fallido**](img/login_fallido.png)

3. Validación correcta de un token.

    ![**Validacion token**](img/validar_token.png)

    > **Nota:** No se porque en `Swagger` no permite validar el token siempre vota error 500 ya intente enviado el token con `Bearer ` y tampoco 

    ![**Swagger Error**](img/swagger_validar_token_error.png)

    * Mismo token usando bruno `200 OK` pero Swagger `500 INTERNAL_SERVER_ERROR` igual intente con uno que no estaba logeado por si al estas ya validado por bruno eso generaba el error pero no igual sigue respondiendo `500 INTERNAL_SERVER_ERROR`.

4. Código o evidencia de los usuarios de prueba cargados.

    ```java
    @Configuration
    public class DataSeeder {
        @Bean
        CommandLineRunner seedUsers(UsuarioRepository repository, PasswordEncoder encoder) {
            return args -> {
                if (repository.count() == 0) {
                    repository.save(
                        build(
                        "admin",
                        "admin123",
                        "ADMIN",
                        encoder
                        ));
                    repository.save(
                        build(
                        "docente",
                        "docente123",
                        "DOCENTE",
                        encoder
                        ));
                    repository.save(
                        build(
                            "estudiante",
                            "estudiante123",
                            "ESTUDIANTE",
                            encoder
                        ));
                }
            };
        }

        private Usuario build(String username, String rawPassword,
                              String role, PasswordEncoder encoder) {
            Usuario u = new Usuario();
            u.setUsername(username);
            u.setPassword(encoder.encode(rawPassword));
            u.setRole(role);
            return u;
        }
    }
    ```
