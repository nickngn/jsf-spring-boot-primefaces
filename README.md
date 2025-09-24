# JSF Spring Boot Application

A Spring Boot application integrated with JavaServer Faces (JSF) for web development.

## Technologies Used

- Spring Boot
- JavaServer Faces (JSF)
- Maven
- Bootstrap (for styling)

## Project Structure

```
src/
├── main/
│   ├── java/
│   │   └── com/nick/jsfspringboot/
│   │       ├── JsfSpringBootApplication.java    # Main application class
│   │       ├── ServletInitializer.java          # WAR deployment initializer
│   │       ├── beans/
│   │       │   └── TestBean.java                # JSF managed bean
│   │       ├── config/
│   │       │   └── JsfConfiguration.java        # JSF configuration
│   │       ├── controller/
│   │       │   └── TestController.java          # REST controller
│   │       └── filter/
│   │           └── RequestLoggingFilter.java    # Request logging filter
│   └── resources/
│       ├── META-INF/
│       │   ├── faces-config.xml                 # JSF configuration
│       │   └── resources/                       # Web resources
│       │       ├── css/                         # Stylesheets
│       │       ├── js/                          # JavaScript files
│       │       ├── images/                      # Images
│       │       └── xhtml/                       # JSF pages
│       └── application.properties               # Application configuration
└── test/
    └── java/
        └── com/nick/jsfspringboot/
            └── JsfSpringBootApplicationTests.java
```

## Getting Started

### Prerequisites

- Java 8 or higher
- Maven 3.6+

### Running the Application

1. Clone the repository
2. Navigate to the project directory
3. Run the application using Maven:

```bash
./mvnw spring-boot:run
```

Or on Windows:

```cmd
mvnw.cmd spring-boot:run
```

The application will start on `http://localhost:8080`

### Building the Application

To build the application:

```bash
./mvnw clean package
```

This will create a WAR file in the `target/` directory.

## Features

- JSF integration with Spring Boot
- Bootstrap styling
- Request logging filter
- Template-based JSF pages
- REST endpoints alongside JSF pages

## Configuration

The application can be configured through `src/main/resources/application.properties`.