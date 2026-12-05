# ParaBank - Serenity BDD + Screenplay

Proyecto base para automatizar pruebas de interfaz sobre la banca en línea **ParaBank**:
<https://parabank.parasoft.com/parabank>

Las pruebas se escriben en **Cucumber (Gherkin)**, se implementan con el patrón **Screenplay** de **Serenity BDD** y se ejecutan en **Chrome** con Selenium WebDriver.

Proyecto desarrollado para la **Segunda Evaluación T2** del curso Pruebas de Software. Implementa las preguntas 1, 2 y 3 sobre el proyecto base, con todos los escenarios en verde.

## Tecnologías

| Herramienta              | Versión | Uso                                              |
|--------------------------|---------|--------------------------------------------------|
| Java                     | 21      | Lenguaje del proyecto                            |
| Maven                    | 3.9+    | Dependencias, compilación y ejecución            |
| Serenity BDD             | 5.4.2   | Screenplay, esperas y reportes                   |
| Cucumber                 | 8.0.4   | Escenarios en Gherkin                            |
| JUnit Platform (JUnit 6) | 6.1.3   | Motor que lanza la suite de Cucumber             |
| Maven Failsafe           | 3.5.4   | Ejecuta las pruebas en la fase `integration-test` |

## Requisitos previos

- JDK 21 configurado en el proyecto (en IntelliJ: File > Project Structure > SDK).
- Maven 3.9 o superior, o el Maven que trae IntelliJ.
- Google Chrome. No hace falta descargar `chromedriver`, Selenium lo gestiona solo.

## Cómo ejecutar

Desde la raíz del proyecto:

```bash
mvn clean verify
```

Solo un grupo de escenarios (en PowerShell las comillas son obligatorias):

```bash
mvn clean verify "-Dcucumber.filter.tags=@registro"
```

Sin abrir la ventana del navegador:

```bash
mvn clean verify "-Dheadless.mode=true"
```

El reporte queda en `target/site/serenity/index.html`.

También se puede ejecutar cada pregunta por separado:

```bash
mvn clean verify "-Dcucumber.filter.tags=@registro"
mvn clean verify "-Dcucumber.filter.tags=@cuentas"
mvn clean verify "-Dcucumber.filter.tags=@pagos"
```

## Estructura del proyecto

```
T2_PSW_Ticona
├── pom.xml
└── src/test
    ├── java/pe/edu/cibertec/parabank
    │   ├── runners/          CucumberTestSuite (punto de entrada)
    │   ├── stepdefinitions/  Hooks, ParameterDefinitions y los steps de cada feature
    │   ├── tasks/            Acciones de negocio del actor
    │   ├── interactions/     Acciones pequeñas y reutilizables (EscribirSiHayValor)
    │   ├── questions/        Lo que el actor lee de la pantalla
    │   ├── userinterfaces/   Localizadores (Target) de cada página
    │   ├── models/           Datos de prueba (Cliente)
    │   └── utils/            ClavesMemoria y DatosDePrueba
    └── resources
        ├── features/         inicio, registro, cuentas y pagos
        ├── serenity.conf     Navegador, esperas y URLs por entorno
        ├── junit-platform.properties
        ├── cucumber.properties
        ├── logging.properties
        └── simplelogger.properties
```

## Solución implementada

### 1. Registro de clientes (`registro.feature`) — Pregunta 1

- Escenario de registro exitoso con usuario generado por `DatosDePrueba.usuarioAleatorio()`; el usuario se imprime en consola y se verifica el título `Welcome <usuario>` y el mensaje de bienvenida.
- `Scenario Outline` con tres validaciones: nombre vacío, SSN vacío y confirmación de contraseña distinta.
- Tabla vertical convertida a `Cliente` mediante `@DataTableType` implementado en `ParameterDefinitions` leyendo `DataTable.cells()`.
- Task `RegistrarCliente`, `PaginaRegistro`, Questions `ElTituloDeBienvenida`, `LosMensajesDeError`, `ElMensajeVisibleEnElPanel` y `LosTitulosVisibles`.

### 2. Apertura de cuentas y transferencias (`cuentas.feature`) — Pregunta 2

- El Background registra un cliente nuevo reutilizando `RegistrarCliente`.
- Se recuerdan en la memoria del actor la cuenta principal, la nueva cuenta y el saldo inicial.
- Task `AbrirNuevaCuenta` y `TransferirFondos`; Questions `ElMensajeDeTransferencia` y `ElSaldoDeLaCuenta`.
- Se valida el mensaje `$50.00 has been transferred from account #<origen> to account #<destino>.` y el incremento del saldo consultado en `Accounts Overview`.

### 3. Pago de servicios (`pagos.feature`) — Pregunta 3

- `Scenario Outline` con dos pagos (Luz del Sur y Sedapal) y un escenario de cuentas que no coinciden.
- Beneficiario convertido a modelo `Beneficiario` con `@DataTableType`.
- Task `PagarServicio`; Questions `ElMensajeDelPago` y `ElMensajeVisibleEnElPanel`.
- Se valida el título `Bill Payment Complete` y el mensaje con el monto formateado a dos decimales.

### 4. Participación en clase — Pregunta 4

Pendiente de completar según los ejercicios publicados durante la clase.

## Nota técnica

Serenity decide entre XPath y CSS intentando compilar el selector como XPath. Un selector CSS como `input[name='customer.firstName']` es sintácticamente válido como XPath, por lo que se interpretaba como XPath y no encontraba los campos del formulario. Para evitarlo, los selectores CSS afectados (`input[...]`, `select[...]`, `input[value=...]`) se prefijan explícitamente con `css:`.

## Tags

| Tag             | Uso                                                          |
|-----------------|--------------------------------------------------------------|
| `@inicio`       | Escenario de ejemplo                                         |
| `@registro`     | Registro de clientes                                         |
| `@cuentas`      | Apertura de cuentas y transferencias                         |
| `@pagos`        | Pago de servicios                                            |
| `@smoke`        | Flujos principales                                           |
| `@regresion`    | Todos los casos funcionales                                  |
| `@validaciones` | Mensajes de error de formularios                             |
| `@pendiente`    | Escenarios sin implementar. Se excluyen al ejecutar sin filtro |

## Consideraciones sobre ParaBank

- Es un sitio de demostración compartido. Los usuarios registrados pueden desaparecer cuando el sitio se reinicia, por eso cada ejecución registra su propio cliente.
- Los saldos dependen de la configuración del sitio, que puede cambiar. No escribas montos de saldo fijos en el código; compara contra lo que el actor recordó.
- Las listas de cuentas de los formularios se cargan después de que se abre la página. Usa `WaitUntil` en lugar de `Thread.sleep`.
- En Bill Pay algunos campos generan su `id` de forma aleatoria. Elige un localizador estable.

## Problemas comunes

| Síntoma | Solución |
|---------|----------|
| `Undefined step` | El texto del step no coincide con la anotación (tildes, espacios). |
| `NullPointerException` en `theActorInTheSpotlight` | Falta el paso `Given` que crea al actor. |
| Los cambios no se reflejan | Ejecuta con `mvn clean verify`, no con el botón Rerun. |
| Caracteres raros en la consola | En IntelliJ: Settings > Editor > General > Console, codificación UTF-8. |
