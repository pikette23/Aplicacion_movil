# App de Usuarios

Este proyecto es una pequeña aplicacion en la cual registraremos usuarios, haremos login, y luego podremos verlo
modificarlo o borrarlo.Utilizaremos: Activities, Room, ListView, menús y algún control obligatorio como CheckBox.
# Funcionalidades principales

### Login
- Introducir usuario y contraseña.
- Si existen en la base de datos, entras a la pantalla principal.
- Si no mensaje de error.

### (SignUp)
- Introduces usuario y contraseña.
- Tienes que marcar el CheckBox de “Aceptar términos y condiciones”.
- Si todo está bien se guarda en Room y vuelves al login.

### (MainActivity)
- Muestra todos los usuarios en un ListView.
- Puedes:
    - Editar contraseña tocando un usuario.
    - Eliminar usuario dejando pulsado.
- Todo se actualiza en la base de datos.

### Menú (ActionBar)
Incluye dos opciones:
- Acerca de, muestra un diálogo con info del proyecto.
- Cerrar sesión, vuelve al Login.

### Persistencia con Room
- Se guarda todo en una base de datos local.
- Incluye:
    - Entidad `User`
    - DAO con CRUD
    - Base de datos `AppDatabase`

# Cómo usarlo

1. Abres la app y te aparece el Login.
2. Si no tienes cuenta, pulsa “Not yet registered? Signup”.
3. En el registro:
    - Escribes usuario y contraseña.
    - Marcas el CheckBox.
    - Pulsas SIGN UP.
4. Vuelves al login, metes tus datos y entras.
5. En la pantalla principal:
    - Ves la lista de usuarios.
    - Tocando uno → cambias su contraseña.
    - Manteniendo pulsado → lo borras.
6. En el menú:
    - “Acerca de” → info del proyecto.
    - “Cerrar sesión” → vuelves al login.

### Activities
- LoginActivity
- SignupActivity
- MainActivity

### Base de datos (Room)
- User (entidad)
- UserDAO (consultas)
- AppDatabase (configuración)

### Adaptador
- UserAdapter lo usaremos para mostrar usuarios en el ListView.

### Layouts
- activity_login.xml
- activity_signup.xml
- activity_main.xml
- user_item.xml

### Menú
- main_menu.xml

# Tecnologías usadas

- Java
- Android Studio
- Room Database
- ListView + BaseAdapter
- ConstraintLayout
- AlertDialog
- ActionBar / Menú

# Posibles mejoras

- Añadir un ImageView en el item del usuario.
- Validar mejor las contraseñas.
- Cambiar ListView por RecyclerView.
- Guardar sesión con SharedPreferences.

  