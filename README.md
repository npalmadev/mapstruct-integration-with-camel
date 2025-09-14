# mapstruct-integration-with-camel

Este proyecto utiliza **Quarkus**, el framework de Java Supersónico y Subatómico, junto con **Apache Camel** para implementar rutas REST que procesan datos de empleados y generan objetos `EmployeeDto` a partir de datos laborales y de usuario. Además, se utiliza **MapStruct** para realizar el mapeo entre objetos de entrada y salida, demostrando dos variantes de uso en una misma lógica de ruta.

## Tecnologías Utilizadas

- **Quarkus**: Framework para aplicaciones Java.
- **Apache Camel**: Integración y procesamiento de mensajes.
- **MapStruct**: Herramienta para mapeo de objetos.
- **Jakarta EE**: Anotaciones y contexto de aplicación.
- **Lombok**: Reducción de código repetitivo en clases DTO.
- **Maven**: Herramienta de construcción y gestión de dependencias.

## Descripción del Proyecto

El proyecto implementa dos rutas principales (`addEmployeeOne` y `addEmployeeTwo`) que exponen un servicio REST para procesar datos de empleados. Ambas rutas comparten la misma lógica de negocio, pero utilizan **MapStruct** de dos maneras diferentes:

1. **Ruta `addEmployeeOne`**:
   - El mapeo de objetos se realiza directamente desde la ruta utilizando el componente `bean` para invocar el método `map` del `EmployeeMapper`.

2. **Ruta `addEmployeeTwo`**:
   - El mapeo de objetos se realiza dentro de un `Processor` personalizado (`MapEmployeeProcessor`), que encapsula la lógica de transformación.

### Rutas REST

- **POST /employee/add/one**: Procesa datos laborales y de usuario para generar un empleado utilizando el mapeo directo desde la ruta.
- **POST /employee/add/two**: Procesa datos laborales y de usuario para generar un empleado utilizando un `Processor`.

### Procesadores Personalizados

- **`MapEmployeeProcessor`**: Realiza el mapeo de objetos `JobUserDto` a `EmployeeDto` utilizando `EmployeeMapper`.
- **`GenerateErrorResponseProcessor`**: Genera un objeto `ErrorResponseDTO` en caso de errores, proporcionando detalles como el estado HTTP, la causa y el mensaje de la excepción.

## Enterprise Integration Patterns (EIP) y Componentes Camel Utilizados

La distinción entre un EIP (Enterprise Integration Pattern) y un Componente es uno de los conceptos más importantes en Apache Camel. Un EIP es un patrón de diseño que resuelve un problema recurrente en la integración de sistemas. 
En Camel, los EIPs son los verbos de la ruta, le dicen qué hacer con el mensaje. Un componente es un adaptador que conecta Camel a un sistema o protocolo externo. Son los sustantivos de la ruta, la funcionalidad real que el EIP utiliza.
En las rutas de este proyecto, se usan EIP como `to` para decirle a Camel que envíe el mensaje, y luego se especifica el componente (direct, log) para decirle a dónde enviarlo y qué tipo de acción debe realizarse.

### EIP Utilizados

Puede consultar el sitio oficial de Camel para ver los EIP disponibles y su descripción
https://camel.apache.org/components/4.14.x/eips/enterprise-integration-patterns.html

En este proyecto algunos de los EIP usados son: bean, choice, from, logger, process, to, marshal, unmarshal.

### Componentes Camel Utilizados

Puede consultar el sitio oficial de Camel para ver los componentes disponibles y su descripción
https://camel.apache.org/components/4.14.x/index.html

En este proyecto se usan componentes como: direct y log.

## Ejecución del Proyecto

1. **Compilación y Ejecución**:
   - Abre una terminal en la raíz del proyecto.
   - Ejecuta el siguiente comando:
     ```bash
     mvn clean quarkus:dev
     ```

2. **Pruebas de las Rutas**:
   - Envía solicitudes POST a los endpoints `/employee/add/one` y `/employee/add/two` con un cuerpo JSON válido.
   - En el directorio base del proyecto hay una colección Postman


## Enlaces Relacionados

- [Apache Camel - Rest DSL](https://camel.apache.org/manual/latest/rest-dsl.html)
- [MapStruct - Reference Guide](https://mapstruct.org/documentation/reference-guide/)
- [Quarkus - Writing Camel Applications](https://quarkus.io/guides/camel)