# Evidencias de: `estudiantes-service`

## Evidencias esperadas 

1. Listado de estudiantes con token válido.

    ![**List Estudiantes**](img/swagger_listar_estudiantes.png)

2. Creación de estudiante con rol ADMIN.

    > **Nota:** Entiendo que me quiere decir que utilize un usuario que tenga rol **ADMIN** para poder realizar esta tarea ya que asi lo define el `hasAuthority`, pero tambien se podria interpretar como cree un estudiante con rol **ADMIN** lo cual no es posible.

    ![**Crear Estudiante Rol ADMIN**](img/swagger_crear_estudiante.png)

3. Intento fallido de creación sin autorización.

    > **Nota:** Para poder hacer esto toca ingresar con un usuario que no tenga el rol `ADMIN` *(podemos usar uno con rol `DOCENTE` o `ADMIN`.)*

    ![**Intento Fallido Crear Estudiante**](img/swagger_crear_estudiante_sin_permiso_rol.png)

4. Consulta o actualización de un estudiante específico.

    * Consulta del estudiante Pepito que creamos esto lo puede hacer usuario con rol `DOCENTE` o `ADMIN` 

        ![**Consulta de Pepito**](img/swagger_buscar_estudiante_por_id.png)

    * Actualizacion de estudiante Pepito necesario usuario con rol `ADMIN`

        ![**Actualizacion de Pepito**](img/swagger_actualizar_estudiante.png)

        * Se cambio la edad de Pepito al igual que se cambio pepito -> Pepito (Normalmente se guarda la data en minusculas LowerCase para tener un estadar)
    