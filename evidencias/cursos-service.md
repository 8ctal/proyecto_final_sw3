# Evidencias de: `cursos-service`

## Evidencias esperadas 

1. Listar los cursos 

    > **Nota:** Se puede con cualquiera de los tres roles definidos.

    ![**Listar los cursos**](img/swagger_listar_cursos.png)

2. Creación exitosa de un curso.

    > **Nota:** Se necesita rol `ADMIN` para esta operación

    ![**Crear un Curso**](img/swagger_crear_curso.png)

3. Intento fallido de escritura con rol no autorizado.

    > **Nota:** Se usara un usuario con rol `DOCENTE` para esta prueba

    ![**Crear Curso con Rol Invalido**](img/swagger_crear_curso_con_rol_invalido.png)

4. Consulta o actualización de un curso específico.

    * Consulta de un curso especifico: Se consulto el curso con id 2.

        ![**Consulta curso por Id**](img/swagger_consultar_curso_por_id.png)

    * Actualizacion de un curso especifico

        > **Nota:** Se modificara los creditos del curso con id 2, para ello necesitamos esta logeados con un usuario con rol `ADMIN`.

        ![**Actualizacion curso**](img/swagger_actualizar_curso.png)