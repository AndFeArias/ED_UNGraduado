# UNGraduado

Proyecto orientado a la gestión de planes de estudio, materias y prerrequisitos académicos. UNGraduado permite consultar la información de distintas carreras, explorar sus materias y prerrequisitos, y calcular una posible distribución de materias por semestre.

## Integrantes
- **Clelia Edithzoe Alzate León**: zoe-kb
- **Andres Felipe Arias Alfonso:** Andres-Felipe-Arias
- **Jorge Eduardo Piratoba Tocarruncho:** jpiratobat
- **Reyne Joel Guzmán Hernandez:** reguzmanh-maker
- **Hollman Leonardo Jimenez Suaréz:** LeoJ-S

## Video

[Video de la segunda entrega](https://youtu.be/ED8TqQvXHfs)

## Funcionalidades

- Seleccionar un plan de estudios y consultar su resumen: descripción de la carrera, créditos, cantidad de materias y código.
- Consultar la malla completa y las materias asignadas a cada plan.
- Administrar materias de un plan: asignarlas, desasignarlas y registrar materias.
- Consultar, agregar y eliminar prerrequisitos. Las relaciones se guardan por plan para que carreras con materias compartidas puedan tener prerrequisitos distintos.
- Simular semestres indicando la cantidad máxima de materias por semestre. El backend usa el algoritmo de Kahn y detecta ciclos en las dependencias.
- Cambiar el tema visual de la interfaz.

## Estructuras de datos

- `HashTable<K, V>`: tabla hash propia con encadenamiento separado para resolver colisiones y redimensionamiento automático. El cálculo de semestres la usa para relacionar el ID de cada materia con su índice.
- `Graph`: grafo dirigido con listas de adyacencia para representar los prerrequisitos.
- `MyQueue`: cola FIFO utilizada por el algoritmo de Kahn.
- `LinkedList`: lista enlazada propia utilizada por el grafo y para agrupar materias por semestre.

## Estructura del repositorio

```text
ED_UNGraduado/
├── .vscode/                 # Configuración del editor
├── backend/
│   ├── src/main/java/       # Aplicación Spring: controladores, servicios y modelos
│   ├── src/main/resources/  # Configuración del backend
│   ├── src/test/java/       # Pruebas
│   ├── mvnw                 # Wrapper de Maven para macOS y Linux
│   └── mvnw.cmd             # Wrapper de Maven para Windows
├── frontend/
│   ├── src/
│   │   ├── components/      # Componentes reutilizables
│   │   ├── pages/           # Vistas de la aplicación
│   │   ├── routes/          # Rutas de React
│   │   └── services/        # Integración con la API
│   ├── package.json
│   └── vite.config.js
├── Sql/
│   ├── ModeloRelacional.png # Diagrama relacional
│   ├── Sql_code             # Creación del esquema y las tablas
│   └── Sql_dataInsertion    # Datos iniciales de ejemplo
└── README.md
```

## Tecnologías

- **Frontend:** React 19, Vite 8 y React Router.
- **Backend:** Java 17, Spring Boot, Spring Web MVC y Spring Data JPA.
- **Base de datos:** MySQL.


## Requisitos

- Git.
- Java 17 o superior.
- Node.js 22.12 o superior, con npm.
- MySQL 8 o compatible.
- No hace falta instalar Maven globalmente: el wrapper de Maven está incluido en `backend/`.

## Instalación y ejecución

### 1. Descargar el proyecto

```bash
git clone https://github.com/jpiratobat/ED_UNGraduado.git
cd ED_UNGraduado
```

### 2. Crear y cargar la base de datos

Desde un cliente MySQL, ejecuta primero `Sql/Sql_code` y luego `Sql/Sql_dataInsertion`.

### 3. Configurar la conexión del backend

Revisa `backend/src/main/resources/application.properties` y configura la URL de MySQL, el usuario y la contraseña de tu entorno. La aplicación espera el esquema `graduacion` y usa el puerto `8088` por defecto. 

### 4. Iniciar el backend

Abre una terminal en la raíz del proyecto.

**Windows PowerShell:**

```powershell
Set-Location backend
.\mvnw.cmd test
.\mvnw.cmd spring-boot:run
```

**macOS o Linux:**

```bash
cd backend
./mvnw test
./mvnw spring-boot:run
```

Mantén esta terminal abierta mientras uses la aplicación. Las pruebas y el backend necesitan poder conectarse a MySQL.

### 5. Iniciar el frontend

En una segunda terminal, desde la raíz del proyecto:

```bash
cd frontend
npm ci
npm run dev
```

Abre en el navegador la dirección local que Vite muestra en la terminal.

## Comandos útiles

Desde `frontend/`:

```bash
npm run build
npm run lint
npm run preview
```

Desde `backend/`:

```powershell
.\mvnw.cmd test
.\mvnw.cmd package
```

En macOS o Linux, reemplaza `.\mvnw.cmd` por `./mvnw`.

## API principal

El backend expone los endpoints bajo `/api`. Algunos de los que usa la interfaz son:

| Método | Endpoint | Uso |
|---|---|---|
| `GET` | `/api/planes` | Listar planes de estudio. |
| `GET` | `/api/planes/{id}` | Consultar un plan y su descripción. |
| `GET` | `/api/planes/{id}/materias` | Listar las materias del plan. |
| `GET` | `/api/prerrequisitos/plan/{planId}` | Listar los prerrequisitos de un plan. |
| `POST` | `/api/prerrequisitos` | Agregar una relación, indicando `idPlan`, `idMateria` e `idPrerrequisito`. |
| `DELETE` | `/api/prerrequisitos/{planId}/{idMateria}/{idPrerrequisito}` | Eliminar una relación del plan. |
| `GET` | `/api/planes/{id}/semestres?max=5` | Calcular una distribución de semestres. |

