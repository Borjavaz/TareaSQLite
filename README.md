#  Tarea SQLite - Operaciones CRUD en Android

Este proyecto de Android demuestra la implementación básica de operaciones CRUD (Crear, Leer, Actualizar, Eliminar) utilizando la base de datos interna **SQLite** a través de la clase `SQLiteOpenHelper`.

La aplicación realiza una secuencia de operaciones de persistencia de datos inmediatamente al iniciar, y los resultados se registran en el logcat del sistema.

## Características del Proyecto

* **Persistencia de Datos:** Utiliza una base de datos SQLite para almacenar información de "Usuarios".
* **Modelo de Datos:** Implementado a través del objeto `DatabaseContract` para mantener constantes y evitar errores tipográficos.
* **Operaciones CRUD:** Demostración secuencial de:
    1.  **INSERT:** Añadiendo nuevos registros.
    2.  **SELECT:** Consultando todos los registros.
    3.  **UPDATE:** Modificando la edad de un usuario específico.
    4.  **DELETE:** Eliminando registros que cumplen una condición de edad.
* **Registro (Logcat):** Todas las operaciones y los resultados (IDs insertados, registros consultados y conteos de filas afectadas) se imprimen en el log con la etiqueta `SQLite`.

## ⚙️ Estructura de Clases

El proyecto está compuesto por tres clases principales para la lógica de la base de datos:

| Clase | Responsabilidad |
| :--- | :--- |
| `MainActivity.kt` | Contiene la lógica principal. Inicializa la base de datos y ejecuta la secuencia de operaciones CRUD (`realizarOperacionesSQLite()`). |
| `DatabaseHelper.kt` | Extiende `SQLiteOpenHelper`. Es responsable de crear la base de datos (`onCreate`) y manejar las actualizaciones de versión (`onUpgrade`). |
| `DatabaseContract.kt` | Define la estructura de la base de datos (nombre de la tabla, nombres de las columnas) como constantes, promoviendo un código limpio y seguro. |
