# Java: Herencia, clases abstractas, polimorfismo y arquitectura en capas


# 1. Introducción

En el desarrollo de software, es frecuente encontrar elementos que comparten características, pero que tienen comportamientos particulares.

Por ejemplo, en una plataforma como YouTube podemos encontrar videos convencionales y Shorts. Ambos son contenidos audiovisuales, tienen un título, una descripción, un canal y una duración. Sin embargo, su experiencia de reproducción puede ser diferente.

Cuando desarrollamos aplicaciones, podemos aprovechar estas similitudes para evitar duplicar código y organizar mejor nuestras clases.

Java permite trabajar con conceptos como:

- Herencia.
- Clases abstractas.
- Métodos abstractos.
- Sobreescritura.
- Polimorfismo.

Posteriormente, podemos organizar las clases de una aplicación en componentes o capas que tengan responsabilidades diferenciadas.

---

# 2. Herencia en Java

## 2.1. ¿Qué es la herencia?

La herencia es un mecanismo de programación orientada a objetos que permite que una clase herede atributos y métodos de otra clase.

La clase que proporciona los atributos y comportamientos compartidos se conoce como clase padre, superclase o clase base.

La clase que hereda de ella se conoce como clase hija, subclase o clase derivada.

En Java, utilizamos la palabra reservada `extends` para establecer una relación de herencia entre clases.

### Ejemplo conceptual

En DevTube podemos identificar:

- `Contenido`: representa características comunes.
- `Video`: representa un tipo de contenido.
- `Short`: representa otro tipo de contenido.

En lugar de definir los mismos atributos en las clases `Video` y `Short`, podemos centralizarlos en la clase `Contenido`.

<text weight="medium" color="success">La relación que buscamos expresar es:</text>

- Un Video es un Contenido.
- Un Short es un Contenido.

Esta relación permite que ambas clases hereden las características definidas en la clase padre.

## 2.2. ¿Qué ventajas ofrece la herencia?

- Reutilizar atributos y métodos.
- Evitar duplicación de código.
- Organizar clases que comparten características.
- Facilitar la extensión de una aplicación.
- Permitir el uso de polimorfismo.

## 2.3. Ejemplo conceptual

Si la clase `Contenido` define atributos como:

- `titulo`
- `descripcion`
- `canal`
- `duracionSegundos`

Las clases `Video` y `Short` podrán heredar estas características.

No será necesario volver a declarar estos atributos en las clases hijas.

---

# 3. Clases abstractas

## 3.1. ¿Qué es una clase abstracta?

Una clase abstracta es una clase que se utiliza como base para otras clases y que no puede ser instanciada directamente.

En Java, una clase abstracta se declara utilizando la palabra reservada `abstract`.

Por ejemplo, en DevTube, `Contenido` será una clase abstracta.

Esto significa que no pretendemos crear un objeto genérico de tipo `Contenido` directamente, sino representar tipos concretos de contenido mediante sus clases hijas.

## 3.2. ¿Por qué utilizar una clase abstracta?

Una clase abstracta permite:

- Compartir atributos entre varias clases.
- Compartir métodos implementados.
- Declarar comportamientos que las clases hijas deben implementar.
- Establecer una estructura común para las clases derivadas.

## 3.3. Declaración conceptual

Una clase abstracta puede tener:

- Atributos.
- Constructores.
- Métodos concretos.
- Métodos abstractos.

No todos sus métodos tienen que ser abstractos.

Esto permite combinar comportamientos compartidos con comportamientos que deberán implementarse de manera particular en las clases hijas.

---

# 4. Métodos abstractos

## 4.1. ¿Qué es un método abstracto?

Un método abstracto es un método que se declara sin implementar su cuerpo.

La clase que lo declara establece que un determinado comportamiento debe existir, pero no define cómo se ejecutará.

La implementación será responsabilidad de las clases concretas que hereden de la clase abstracta.

## 4.2. Aplicación en DevTube

En nuestro proyecto, `Contenido` debe establecer que todos los contenidos pueden reproducirse.

Sin embargo, la experiencia de reproducción de un video convencional puede diferir de la de un Short.

Por esta razón, la clase abstracta `Contenido` declarará un método abstracto llamado `reproducir()`.

Las clases `Video` y `Short` deberán implementar este método.

## 4.3. Características de los métodos abstractos

- Se declaran utilizando la palabra reservada `abstract`.
- No contienen un cuerpo de implementación.
- Deben ser implementados por las clases concretas que hereden de la clase abstracta, salvo que estas también sean abstractas.
- Permiten establecer comportamientos comunes en una jerarquía de clases.

---

# 5. Sobreescritura de métodos

## 5.1. ¿Qué es la sobreescritura?

La sobreescritura, también conocida como *method overriding*, ocurre cuando una clase hija proporciona su propia implementación de un método heredado.

Esto permite que una clase hija adapte un comportamiento definido en la clase padre.

## 5.2. Aplicación en DevTube

La clase `Contenido` declara el método abstracto `reproducir()`.

Las clases `Video` y `Short` implementarán el método de acuerdo con las características de cada tipo de contenido.

Aunque ambas clases implementen un método con el mismo nombre, cada una podrá ejecutar una lógica diferente.

## 5.3. Uso de `@Override`

Java permite utilizar la anotación `@Override` para indicar que un método está sobrescribiendo un método heredado.

Esta anotación ayuda a detectar errores relacionados con la implementación de métodos heredados.

Si el método no corresponde correctamente a uno que puede sobrescribirse, el compilador puede señalar el problema.

## 5.4. Ventajas de la sobreescritura

- Permite adaptar comportamientos heredados.
- Facilita la creación de clases especializadas.
- Favorece la reutilización de código.
- Permite que diferentes objetos respondan de manera distinta ante una misma invocación de método.

---

# 6. Polimorfismo

## 6.1. ¿Qué es el polimorfismo?

El polimorfismo es un concepto de programación orientada a objetos que permite trabajar con objetos de diferentes clases mediante una referencia de un tipo común, de manera que cada objeto pueda ejecutar su comportamiento particular.

En Java, el polimorfismo permite utilizar una referencia de la clase padre para trabajar con objetos de sus clases hijas.

## 6.2. Aplicación en DevTube

En nuestro proyecto, tanto `Video` como `Short` heredan de `Contenido`.

Por lo tanto, ambos pueden ser tratados como objetos de tipo `Contenido`.

Esto permite que un servicio de reproducción reciba un objeto de tipo `Contenido` sin necesidad de conocer previamente si se trata de un Video o un Short.

Cuando el servicio invoca `reproducir()`, Java ejecuta la implementación correspondiente al objeto concreto que recibe.

## 6.3. ¿Por qué es útil?

Imagina que una plataforma debe reproducir cientos de tipos de contenido.

Si cada vez que se reproduce un contenido necesitamos escribir condiciones para identificar su tipo, el código puede volverse difícil de mantener.

El polimorfismo permite que el servicio invoque un comportamiento común sin tener que implementar las particularidades de cada tipo de contenido.

## 6.4. Relación entre herencia, sobreescritura y polimorfismo

| Concepto | Aplicación en DevTube |
|---|---|
| Herencia | `Video` y `Short` heredan de `Contenido`. |
| Clase abstracta | `Contenido` establece una estructura común. |
| Método abstracto | `reproducir()` establece un comportamiento que las clases concretas deben implementar. |
| Sobreescritura | `Video` y `Short` implementan `reproducir()` de manera particular. |
| Polimorfismo | Un servicio recibe un `Contenido` y ejecuta el comportamiento correspondiente al objeto concreto. |

---

# 7. Arquitectura inicial en capas

## 7.1. ¿Por qué organizar un proyecto en capas?

A medida que una aplicación crece, es importante distribuir las responsabilidades de manera organizada.

Cuando todo el código se concentra en una única clase, puede resultar difícil:

- Identificar responsabilidades.
- Reutilizar código.
- Modificar funcionalidades.
- Extender el proyecto.
- Mantener la aplicación.

Una organización inicial en capas permite separar los elementos que representan el dominio de aquellos que coordinan las funcionalidades de la aplicación.

En esta primera aproximación trabajaremos con:

- `model`
- `service`
- `Main`

## 7.2. Capa Model

La capa `model` contiene las clases que representan los elementos del dominio de la aplicación.

En DevTube, estas clases serán:

- `Contenido`
- `Video`
- `Short`

Estas clases describen los elementos que existen en el sistema y sus características.

## 7.3. Capa Service

La capa `service` contiene clases que coordinan funcionalidades de la aplicación.

En DevTube, tendremos una clase llamada `ServicioReproduccion`.

Esta clase será responsable de recibir un contenido y solicitar su reproducción.

El servicio no necesita conocer los detalles particulares de cómo se reproduce un Video o un Short.

## 7.4. Clase Main

La clase `Main` será el punto de entrada del programa.

En este primer ejercicio, se utilizará para:

- Crear objetos.
- Preparar datos de prueba.
- Instanciar servicios.
- Invocar métodos de los servicios.
- Comprobar el funcionamiento del programa.

La clase `Main` no debería convertirse en el lugar donde se implementa toda la lógica de la aplicación.

## 7.5. Estructura del proyecto

La organización inicial del proyecto será:

```text
DevTube
└── src
    └── devtube
        ├── model
        │   ├── Contenido.java
        │   ├── Video.java
        │   └── Short.java
        │
        ├── service
        │   └── ServicioReproduccion.java
        │
        └── Main.java
```

## 7.6. Flujo de ejecución

El flujo inicial de nuestra aplicación será:

1. `Main` crea un objeto `Video` o `Short`.
2. `Main` invoca un método de `ServicioReproduccion`.
3. `ServicioReproduccion` recibe el objeto de tipo `Contenido`.
4. El servicio invoca `reproducir()`.
5. Java ejecuta el comportamiento implementado en la clase concreta.

---
# Ejercicio progresivo: Herencia, clases abstractas, polimorfismo y arquitectura en capas

## Contexto: StreamBox

Una empresa ficticia llamada **StreamBox** está desarrollando una plataforma de entretenimiento que permite a los usuarios acceder a diferentes tipos de contenido audiovisual. Actualmente, la plataforma ofrece películas y documentales, pero el equipo de desarrollo busca organizar mejor el código y reutilizar funcionalidades comunes.

A medida que el proyecto crece, se requiere implementar un modelo que permita representar diferentes tipos de contenido, compartir atributos y comportamientos, y delegar las funcionalidades de reproducción a un servicio.

El objetivo es desarrollar progresivamente una aplicación Java que permita aplicar los conceptos de herencia, clases abstractas, sobrescritura de métodos, polimorfismo y arquitectura en capas.

---

## Ejercicio 1. Identificación del modelo de dominio

Antes de comenzar a escribir código, analiza el contexto de StreamBox.

La plataforma necesita representar dos tipos de contenido:

- **Película:** contenido audiovisual de larga duración.
- **Documental:** contenido audiovisual orientado a presentar información sobre hechos, acontecimientos o temas de interés.

Ambos tipos de contenido comparten características como título, descripción, director, duración y número de reproducciones.

### Actividades

1. Identifica los atributos que deberían compartirse entre ambos tipos de contenido.
2. Identifica qué comportamiento podría ser común para ambos tipos de contenido.
3. Determina qué comportamiento podría tener una implementación particular en cada tipo.
4. Representa mediante un diagrama de clases la relación que consideras apropiada entre las clases `Contenido`, `Pelicula` y `Documental`.

<text color="#D97706" weight="medium">No escribas código todavía. Primero define la estructura que tendrá el modelo.</text>

---

## Ejercicio 2. Creación de la clase abstracta Contenido

A partir del análisis anterior, crea una clase denominada `Contenido` que represente las características y comportamientos comunes de los contenidos audiovisuales de StreamBox.

### Actividades

1. Crea la clase `Contenido`.
2. Define los siguientes atributos privados:

   - `String titulo`
   - `String descripcion`
   - `String director`
   - `int duracionMinutos`
   - `int reproducciones`

3. Implementa un constructor que permita inicializar los atributos necesarios, excepto el contador de reproducciones, que debe iniciar en cero.
4. Implementa los getters correspondientes.
5. Implementa un método denominado `registrarReproduccion()` que permita incrementar el contador de reproducciones.
6. Convierte la clase `Contenido` en una clase abstracta.
7. Declara un método abstracto denominado `reproducir()`.

### Análisis

- ¿Por qué esta clase no debería permitir la creación directa de objetos?
- ¿Qué ventajas tiene centralizar los atributos compartidos en una clase padre?
- ¿Qué diferencia existe entre un método concreto y uno abstracto?

---

## Ejercicio 3. Implementación de la clase Pelicula

StreamBox necesita representar las películas disponibles en su plataforma.

### Actividades

1. Crea la clase `Pelicula`.
2. Establece la relación de herencia con `Contenido`.
3. Implementa el constructor de `Pelicula` para recibir los datos necesarios y enviarlos al constructor de la clase padre.
4. Sobrescribe el método `reproducir()`.
5. En la implementación del método, utiliza el comportamiento heredado para registrar una reproducción.
6. Imprime en consola un mensaje que permita identificar que se está reproduciendo una película, incluyendo su título, director y duración.

### Prueba

Crea una instancia de `Pelicula` y ejecuta el método `reproducir()`.

Verifica que:

- El mensaje de reproducción corresponda a una película.
- El contador de reproducciones se incremente.
- Los atributos heredados puedan consultarse mediante los getters.

---

## Ejercicio 4. Implementación de la clase Documental

StreamBox también dispone de documentales que deben ser representados dentro del modelo de la aplicación.

### Actividades

1. Crea la clase `Documental`.
2. Establece la relación de herencia con `Contenido`.
3. Implementa el constructor correspondiente.
4. Sobrescribe el método `reproducir()`.
5. Utiliza el método heredado para registrar la reproducción.
6. Imprime un mensaje que permita identificar que se está reproduciendo un documental, incluyendo su título, director y duración.

### Prueba

Crea una instancia de `Documental` y ejecuta su método `reproducir()`.

Verifica que la implementación de este método sea diferente a la de `Pelicula`, aunque ambas clases compartan la estructura heredada.

---

## Ejercicio 5. Aplicación del polimorfismo

StreamBox busca que sus funcionalidades puedan trabajar con diferentes tipos de contenido sin tener que conocer de manera explícita si se trata de una película o un documental.

### Actividades

1. Crea una variable de tipo `Contenido`.
2. Asigna a dicha variable una instancia de `Pelicula`.
3. Invoca el método `reproducir()`.
4. Repite el procedimiento utilizando una instancia de `Documental`.
5. Analiza qué implementación del método `reproducir()` se ejecuta en cada caso.
6. Explica por qué es posible utilizar una referencia de tipo `Contenido` para almacenar objetos de las clases `Pelicula` y `Documental`.

### Desafío de análisis

Explica qué ventajas tendría este enfoque si StreamBox incorporara posteriormente otros tipos de contenido, como series, conciertos o cursos audiovisuales.

---

## Ejercicio 6. Creación del Servicio de Reproducción

Hasta este momento, las pruebas de reproducción se han realizado directamente sobre los objetos. StreamBox necesita organizar esta funcionalidad en una clase encargada de coordinar el proceso de reproducción.

### Actividades

1. Crea una clase denominada `ServicioReproduccion`.
2. Implementa un método denominado `reproducirContenido()`.
3. El método debe recibir un parámetro de tipo `Contenido`.
4. Desde este método, invoca el método `reproducir()` del objeto recibido.
5. No utilices condicionales para determinar si el contenido es una película o un documental.
6. Realiza pruebas enviando instancias de ambas clases al servicio.

### Análisis

- ¿Qué responsabilidad tiene ahora `ServicioReproduccion`?
- ¿Por qué el método recibe `Contenido` y no `Pelicula` o `Documental`?
- ¿Qué concepto de POO permite que el servicio ejecute comportamientos diferentes sin conocer el tipo concreto del objeto?

---

## Ejercicio 7. Organización del proyecto mediante paquetes

StreamBox necesita organizar su código para facilitar el mantenimiento y la incorporación de nuevas funcionalidades.

Hasta este momento, las clases pueden encontrarse dentro de un mismo paquete o estructura inicial. Ahora debes reorganizar el proyecto sin alterar el comportamiento que ya has implementado.

### Actividades

1. Crea el paquete `model`.
2. Ubica dentro de este paquete las clases:

   - `Contenido`
   - `Pelicula`
   - `Documental`

3. Crea el paquete `service`.
4. Ubica dentro de este paquete la clase `ServicioReproduccion`.
5. Mantén la clase `Main` como punto de entrada de la aplicación.
6. Ajusta los imports necesarios.
7. Verifica que la aplicación continúe funcionando correctamente.

### Estructura esperada

```text
StreamBox
└── src
    └── streambox
        ├── model
        │   ├── Contenido.java
        │   ├── Pelicula.java
        │   └── Documental.java
        ├── service
        │   └── ServicioReproduccion.java
        └── Main.java
```

### Análisis

Explica brevemente cuál es la responsabilidad de cada paquete y por qué resulta conveniente separar el modelo del servicio.

---

## Ejercicio 8. Integración del proyecto StreamBox

Integra los conceptos desarrollados a lo largo de los ejercicios anteriores en una aplicación funcional.

### Requerimientos

1. Crea al menos dos películas con información diferente.
2. Crea al menos dos documentales con información diferente.
3. Instancia un objeto de `ServicioReproduccion`.
4. Utiliza el servicio para reproducir los cuatro contenidos.
5. Consulta el número de reproducciones de cada contenido.
6. Verifica que el comportamiento de reproducción corresponda con el tipo de objeto.
7. Mantén la organización del proyecto mediante los paquetes `model` y `service`.
8. Evita duplicar atributos y funcionalidades que ya se encuentran implementados en la clase abstracta.

### Entregable

Presenta el proyecto Java organizado, funcional y ejecutable, que permita evidenciar la aplicación de los siguientes conceptos:

- Herencia.
- Clases abstractas.
- Métodos abstractos.
- Sobrescritura de métodos (`@Override`).
- Polimorfismo.
- Separación de responsabilidades.
- Organización mediante paquetes.

---

## Reflexión final

Responde con tus propias palabras:

1. ¿Qué problema resuelve la herencia dentro de este proyecto?
2. ¿Por qué `Contenido` se definió como una clase abstracta?
3. ¿Qué papel desempeña `@Override` en las clases `Pelicula` y `Documental`?
4. ¿Cómo se evidencia el polimorfismo en `ServicioReproduccion`?
5. ¿Qué ventajas aporta organizar el proyecto mediante paquetes?
6. Si StreamBox necesitara incorporar una clase `Serie`, ¿qué partes del proyecto podrían reutilizarse y cuáles tendrían que implementarse nuevamente?

