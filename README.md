# KATA6

#### - OBJETIVOS
La sexta kata introduce persistencia. Se debe comprobar que un buen diseño permite
sustituir un origen textual, remoto o en memoria por SQLite sin reescribir toda la aplicación.
El foco no está en hacer SQL complejo, sino en encapsular la infraestructura.
Esta kata introduce con más claridad el vocabulario de puertos y adaptadores: una interfaz
de repositorio o carga actúa como puerto de salida y SQLite como adaptador de persistencia.

#### - CÓMO COMPILAR Y EJECUTAR

**Con SQLite:**
Basta con ejecutar directamente la clase `Main`, usando como destino un `SqlitePersonStore` en lugar del `MySqlPersonStore`:
```java
PersonStore target = SqlitePersonStore.createWith(new File("db/sqlite/people.db"));
```
Para consultar las tablas generadas se puede abrir el fichero `people.db` con **DB Browser for SQLite**.

**Con MySQL:**
En este caso es necesario tener levantado el contenedor de Docker antes de ejecutar el programa. Para ello, desde la raíz del proyecto:
```bash
docker compose up -d
```
Una vez el contenedor esté en marcha, se ejecuta la clase `Main`. Para ver la tabla, hay que abrir en el navegador la siguiente URL:
```
http://localhost:8080
```
Esto abre **Adminer**, donde se accede con los siguientes datos:
- **Sistema:** MySQL
- **Servidor:** `mysql-db`
- **Usuario:** `user`
- **Contraseña:** `1234`
- **Base de datos:** `people`
  
#### - DEPENDENCIAS Y VERSION DE JDK
- **Build System:** Maven
- **JDK:** openjdk-27
- **Dependencies:** Gson (librería), sqlite-jdbc (driver) y mysql-connector-j (driver)

#### - ESTRUCTURA DE LA ENTREGA Y CLASES PRINCIPALES
- **Estructura:**
```
Kata6/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── software/
│   │   │       └── ulpgc/
│   │   │           └── katas/
│   │   │               ├── application/
│   │   │               │   ├── Person.java
│   │   │               │   └── PersonStore.java
│   │   │               ├── infraestructure/
│   │   │               │   ├── MySqlPersonStore.java
│   │   │               │   ├── RandomPersonStore.java
│   │   │               │   └── SqlitePersonStore.java
│   │   │               └── Main.java
│   │   └── resources/
│   └── test/
├── docker-compose.yaml
├── pom.xml
├── .gitignore
└── README.md
```

### - Clases Principales:

**`application`**
- **`Person`**: record que representa a una persona con sus atributos `id` y `name`.
- **`PersonStore`**: interfaz que define las operaciones de un almacén de personas (`loadAll` para cargarlas todas y `add` para añadir una). Extiende `Closeable` para poder usarse en un `try-with-resources`.

**`infraestructure`**
- **`RandomPersonStore`**: implementación de `PersonStore` que obtiene personas aleatorias desde la API de `randomuser.me` y las convierte a `Person` usando Gson. Es solo de lectura, así que `add` lanza una excepción.
- **`SqlitePersonStore`**: implementación de `PersonStore` sobre una base de datos SQLite. Crea la tabla `people` si no existe, inserta o actualiza personas (`ON CONFLICT ... DO UPDATE`) y las recupera todas.
- **`MySqlPersonStore`**: implementación de `PersonStore` sobre una base de datos MySQL. Crea la tabla `people` si no existe, inserta o actualiza personas (`ON DUPLICATE KEY UPDATE`) y las recupera todas.

**`katas`**
- **`Main`**: punto de entrada de la aplicación. Carga 3 personas de `RandomPersonStore`, las guarda en `MySqlPersonStore` y después muestra por consola todas las personas almacenadas en MySQL.

**Ficheros de configuración**
- **`docker-compose.yaml`**: levanta un contenedor de MySQL 8.4 con la base de datos `people` (puerto 3306) y otro de Adminer (puerto 8080) para gestionarla desde el navegador.
- **`pom.xml`**: define el proyecto Maven y sus dependencias (`sqlite-jdbc`, `mysql-connector-j` y `gson`).

#### - FLUJO DE GIT USADO
En esta práctica no se realizó ningún flujo de git. Todos los commits fueron realizados desde la propia rama de master.

Para clonar el repositorio se puede usar en la terminal del IntelliJ el comando `git clone`, pero también se puede hacer desde la propia interfaz antes de crear un proyecto.

## ENLACE AL VIDEO EXPLICATIVO
[https://youtu.be/c9T_YpxFpkM](https://youtu.be/c9T_YpxFpkM)

En el video explicativo se muestra como se hizo la kata usando los conceptos aprendidos en clase.
