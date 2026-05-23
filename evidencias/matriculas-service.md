# Evidencias: `matriculas-service`

## Evidencias esperadas

1. Registro exitoso de una matrícula.

    > **Nota:** Para crear un registro de matricula se debe tener ya registrado al estudiante a matricular y el curso, ademas el usuario que realiza la accion debe tener el Rol `ADMIN`.

    ![**Registro Matricula**](img/swagger_crear_matricula.png)

2. Intento fallido porque el estudiante no existe.

    > **Nota:** El usuario debe tener Rol `ADMIN`.

    ![**Registro fallido estudiante no existe**](img/swagger_crear_matricula_con_estudiante_no_existente.png)

3. Intento fallido porque el curso no existe.

    > **Nota:** El usuario debe tener Rol `ADMIN`.

    ![**Registro fallido curso no existe**](img/swagger_crear_matricula_cruso_no_existe.png)

4. Intento fallido por duplicidad.

    > **Nota:** Se usara al estudiante con id 1 y al curso con id 1 ya que creamos una matricula con dicha información.

    ![**Error Duplicidad**](img/swagger_matricula_duplicada.png)


    