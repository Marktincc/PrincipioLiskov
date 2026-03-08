# Principio de Sustitución de Liskov (LSP)

El Principio de Sustitución de Liskov es uno de los cinco principios SOLID de la programación orientada a objetos. Este principio establece que los objetos de una superclase deben poder ser reemplazados por objetos de una subclase sin afectar la corrección del programa.

## Ejemplo

En este proyecto, hemos creado un ejemplo para ilustrar el LSP, mostrando una implementación que no cumple con el principio y otra que sí lo hace.

### Clases

*   `Bird`: Una clase base que representa un pájaro.
*   `Ostrich`: Una subclase de `Bird` que representa un avestruz. Esta clase viola el LSP.
*   `FlyingBird`: Una subclase de `Bird` que representa un pájaro que puede volar.
*   `Sparrow`: Una subclase de `FlyingBird` que representa un gorrión. Esta clase cumple con el LSP.

### Violación del LSP

En el ejemplo que no cumple con el LSP, la clase `Ostrich` extiende `Bird` y sobrescribe el método `fly()`. Sin embargo, un avestruz no puede volar, por lo que el método `fly()` en `Ostrich` lanza una `UnsupportedOperationException`. Esto viola el LSP porque el comportamiento de la subclase `Ostrich` no es el esperado por un cliente que utiliza la superclase `Bird`.

Cuando ejecutamos el método `makeBirdFly()` con un objeto `Ostrich`, el programa lanza una excepción, lo que demuestra que `Ostrich` no es un sustituto adecuado para `Bird`.

### Cumplimiento del LSP

Para solucionar este problema, hemos creado una nueva subclase de `Bird` llamada `FlyingBird`. Esta clase representa a los pájaros que pueden volar. La clase `Sparrow` extiende `FlyingBird` y hereda el método `fly()`. De esta manera, cualquier subclase de `FlyingBird` será un pájaro que puede volar, y el LSP no se violará.

La clase `Ostrich` podría extender directamente de `Bird`, pero sin implementar un método `fly` que no le corresponde.

Al ejecutar el método `makeBirdFly()` con un objeto `Sparrow`, el programa se ejecuta correctamente, lo que demuestra que `Sparrow` es un sustituto adecuado para `FlyingBird` y `Bird`.

## Ejecutar el código

Para ejecutar el ejemplo, puedes compilar y ejecutar la clase `Main` en el paquete `org.example`. Verás la salida de los dos ejemplos, el que no cumple con el LSP y el que sí lo cumple.
