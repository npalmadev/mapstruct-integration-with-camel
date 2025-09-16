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

## Implementación de pruebas

### Pruebas Unitarias Puras en los Procesadores

En este proyecto, se implementaron pruebas unitarias puras para las clases MapEmployeeProcessor y GenerateErrorResponseProcessor,
con el objetivo de validar de manera aislada la lógica de negocio contenida en cada procesador. Estas pruebas se diseñaron para 
garantizar que cada procesador funcione correctamente bajo diferentes escenarios, sin depender de otros componentes o del contexto
de la aplicación. En el caso de MapEmployeeProcessor, se aprovechó su integración con el mapper EmployeeMapper para cubrir todos
los posibles caminos y ramas del mapeo, logrando un 100% de cobertura de código en esta lógica. El enfoque en pruebas unitarias
puras permite verificar la lógica interna de los procesadores de forma precisa y controlada.

### Pruebas de Integración de Componentes en las Rutas

Posteriormente, en las pruebas de integración de componentes realizadas a las rutas, se valida el funcionamiento completo y el 
comportamiento de los procesadores en conjunto con otros elementos del sistema, asegurando así la calidad y confiabilidad de las
rutas Camel. 

Las pruebas en las rutas se implementan utilizando ProducerTemplate y AdviceWith de Apache Camel. Estas herramientas permiten 
simular el comportamiento de las rutas y endpoints reales, asegurando que la lógica de negocio funcione correctamente sin depender
de sistemas externos.  

* ProducerTemplate
El ProducerTemplate es una herramienta proporcionada por Apache Camel que permite enviar mensajes a rutas Camel desde el código de
prueba. Esto es útil para simular solicitudes a las rutas y verificar las respuestas generadas.  

* AdviceWith
AdviceWith es una utilidad de Apache Camel que permite modificar dinámicamente las rutas durante las pruebas. Esto incluye reemplazar
el endpoint de entrada (from) por uno simulado, como direct:start, para evitar dependencias externas y controlar el flujo de la prueba.  

AdviceWith se utiliza para reemplazar el endpoint de entrada de las rutas (direct:addEmployeeOne y direct:addEmployeeTwo) con un
endpoint simulado (direct:start). Luego, se utiliza ProducerTemplate para enviar mensajes a este endpoint simulado y verificar
el comportamiento de las rutas. En la prueba testAddEmployeeOneRoute, se realiza lo siguiente:

1. Reemplazo del Endpoint: Se utiliza AdviceWith para reemplazar el endpoint original de la ruta add-employee-route-one con direct:start.
2. Envío de Mensaje: Se utiliza ProducerTemplate para enviar un mensaje JSON simulado al endpoint direct:start.
3. Validación de Respuesta: Se verifica que la respuesta generada por la ruta sea válida y contenga los datos esperados.

Importancia de Estas Herramientas
* Aislamiento de Dependencias: Permite probar la lógica de las rutas sin depender de sistemas externos o configuraciones reales.
* Flexibilidad: Facilita la simulación de diferentes escenarios, como entradas válidas, entradas nulas o errores.
* Eficiencia: Reduce el tiempo de configuración y ejecución de las pruebas al evitar la necesidad de entornos completos.
Estas herramientas son esenciales para garantizar la calidad y confiabilidad de las rutas Camel en proyectos de integración.

## Ejecución de Pruebas y Generación del Informe de Cobertura

Para ejecutar las pruebas y generar el informe de cobertura de JaCoCo, sigue estos pasos:

1. Abre una terminal en la raíz del proyecto.
2. Ejecuta el siguiente comando de Maven:

```bash
mvn clean verify
```

3. Visualización del Informe<br/>
   Una vez completada la ejecución, los tres informes HTML de cobertura estarán disponibles en las siguientes rutas dentro del proyecto:<br/>
   - Pruebas de integración de componentes: target/site/jacoco/index.html<br/>
   - Pruebas de integración de componentes: target/jacoco-report/index.html<br/>
   - Unión de los dos reportes anteriores con el total de test coverage del proyecto: target/site/jacoco-merged-report/index.html<br/>

Explora el informe para ver el porcentaje de cobertura de las clases, métodos y líneas de código.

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