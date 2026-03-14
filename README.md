# Implementación de WebSockets en Spring Boot

![Java 21](https://img.shields.io/badge/Java-21-E76F00?logo=data:image/svg%2bxml;base64,PHN2ZyB4bWxucz0iaHR0cDovL3d3dy53My5vcmcvMjAwMC9zdmciIHdpZHRoPSI2NCIgaGVpZ2h0PSI2NCIgdmlld0JveD0iMCAwIDMyIDMyIj48cGF0aCBkPSJNMTEuNjIyIDI0Ljc0cy0xLjIzLjc0OC44NTUuOTYyYzIuNTEuMzIgMy44NDcuMjY3IDYuNjI1LS4yNjdhMTAuMDIgMTAuMDIgMCAwIDAgMS43NjMuODU1Yy02LjI1IDIuNjcyLTE0LjE2LS4xNi05LjI0NC0xLjU1em0tLjgtMy40NzNzLTEuMzM2IDEuMDE1Ljc0OCAxLjIzYzIuNzI1LjI2NyA0Ljg2Mi4zMiA4LjU1LS40MjdhMy4yNiAzLjI2IDAgMCAwIDEuMjgyLjgwMWMtNy41MzQgMi4yNDQtMTUuOTc2LjIxNC0xMC41OC0xLjYwM3ptMTQuNzQ3IDYuMDlzLjkwOC43NDgtMS4wMTUgMS4zMzZjLTMuNTggMS4wNy0xNS4wMTQgMS4zOS0xOC4yMiAwLTEuMTIyLS40OCAxLjAxNS0xLjE3NSAxLjctMS4yODIuNjk1LS4xNiAxLjA3LS4xNiAxLjA3LS4xNi0xLjIzLS44NTUtOC4xNzUgMS43NjMtMy41MjYgMi41MSAxMi43NyAyLjA4NCAyMy4yOTYtLjkwOCAxOS45ODMtMi40MDR6TTEyLjIgMTcuNjMzcy01LjgyNCAxLjM5LTIuMDg0IDEuODdjMS42MDMuMjE0IDQuNzU1LjE2IDcuNjk0LS4wNTMgMi40MDQtLjIxNCA0LjgxLS42NCA0LjgxLS42NHMtLjg1NS4zNzQtMS40NDMuNzQ4Yy01LjkzIDEuNTUtMTcuMzEyLjg1NS0xNC4wNTItLjc0OCAyLjc3OC0xLjMzNiA1LjA3Ni0xLjE3NSA1LjA3Ni0xLjE3NXptMTAuNDIgNS44MjRjNS45ODQtMy4xIDMuMjA2LTYuMDkgMS4yODItNS43MTctLjQ4LjEwNy0uNjk1LjIxNC0uNjk1LjIxNHMuMTYtLjMyLjUzNC0uNDI3YzMuNzk0LTEuMzM2IDYuNzg2IDQuMDA3LTEuMjMgNi4wOSAwIDAgLjA1My0uMDUzLjEwNy0uMTZ6bS05LjgzIDguNDQyYzUuNzcuMzc0IDE0LjU4Ny0uMjE0IDE0LjgtMi45NCAwIDAtLjQyNyAxLjA3LTQuNzU1IDEuODctNC45MTYuOTA4LTExLjAwNy44LTE0LjU4Ny4yMTQgMCAwIC43NDguNjQgNC41NDIuODU1eiIgZmlsbD0iIzRlNzg5NiIvPjxwYXRoIGQ9Ik0xOC45OTYuMDAxczMuMzEzIDMuMzY2LTMuMTUyIDguNDQyYy01LjE4MyA0LjExNC0xLjE3NSA2LjQ2NSAwIDkuMTM3LTMuMDQ2LTIuNzI1LTUuMjM2LTUuMTMtMy43NC03LjM3M0MxNC4yOTQgNi44OTMgMjAuMzMyIDUuMyAxOC45OTYuMDAxem0tMS43IDE1LjMzNWMxLjU1IDEuNzYzLS40MjcgMy4zNjYtLjQyNyAzLjM2NnMzLjk1NC0yLjAzIDIuMTM3LTQuNTQyYy0xLjY1Ni0yLjQwNC0yLjk0LTMuNTggNC4wMDctNy41ODcgMCAwLTEwLjk1MyAyLjcyNS01LjcxNyA4Ljc2M3oiIGZpbGw9IiNmNTgyMTkiLz48L3N2Zz4=)
![Spring Boot 4](https://img.shields.io/badge/Spring_Boot-4-6DB33F?logo=springboot)
![Web Sockets](https://img.shields.io/badge/WebSockets-black?logo=data:image/svg%2bxml;base64,PHN2ZyBmaWxsPSIjZmZmZmZmIiB2aWV3Qm94PSIwIDAgMTQgMTQiIHJvbGU9ImltZyIgZm9jdXNhYmxlPSJmYWxzZSIgYXJpYS1oaWRkZW49InRydWUiIHhtbG5zPSJodHRwOi8vd3d3LnczLm9yZy8yMDAwL3N2ZyI+PGcgaWQ9IlNWR1JlcG9fYmdDYXJyaWVyIiBzdHJva2Utd2lkdGg9IjAiPjwvZz48ZyBpZD0iU1ZHUmVwb190cmFjZXJDYXJyaWVyIiBzdHJva2UtbGluZWNhcD0icm91bmQiIHN0cm9rZS1saW5lam9pbj0icm91bmQiPjwvZz48ZyBpZD0iU1ZHUmVwb19pY29uQ2FycmllciI+PHBhdGggZD0ibSAxMC4wMjA2MjUsOS4yNzYyNjc1IDEuNDg5Njg4LDAgMCwtMy41NzY4NTU0IC0xLjY3ODM1OTgsLTEuNjc4MzIwMyAtMS4wNTMzNzUyLDEuMDUzNDE3OSAxLjI0MjA0NywxLjI0MjA4OTkgMCwyLjk1OTY2NzkgeiBtIDEuNDkzNjI1LDAuNzQ3MDcwNSAtNS4xOTYxODc2LDAgLTEuMjQyMDkzNywtMS4yNDE5OTIgMC41MjY3MzQzLC0wLjUyNjM2NzIgMS4wMjU4NTk0LDEuMDI1ODc4OSAyLjExMDY4NzUsMCAtMi4wNzkyMzQ0LC0yLjA4MzIwMzEgMC41MzA2MjUsLTAuNTMwMjczNCAyLjA3OTIzNDMsMi4wNzkyOTY4IDAsLTIuMTEwNzQyMSAtMS4wMjE5MjE4LC0xLjAyMTk3MjYgMC41MjI3NSwtMC41MjI0NjEgLTIuNTgyMzQzNywtMi41OTQxNDA2IC01LjE4ODM1OTMxLDAgMS40ODU3NTAwMSwxLjQ4NTc0MjIgMCwwLjAwMzkxIDMuMDgxNTYyNCwwIDEuMDg4NzY1NiwxLjA4ODc2OTUgLTEuNTkxODc1LDEuNTkxODk0NSAtMS4wODg3NjU2LC0xLjA4ODc2OTUgMCwtMC44NDQ3MjY2IC0xLjQ4OTY4NzQsMCAwLDEuNDYyMjA3IDIuNTc4NDUzLDIuNTc4NDE3OSAtMS4wNDk0ODQzLDEuMDQ5NTExMyAxLjY3ODM1OTMsMS42NzgzMiA3LjMwNjkyMiwwIC0xLjQ4NTc1LC0xLjQ3NzkyOSB6Ij48L3BhdGg+PC9nPjwvc3ZnPg==)

Proyecto donde se desarrolla una implementacion básica de WebSockets con Spring Boot.
Codigo Completo: [Implementacion](src/main/java/com/web/socket/)
## Explicación
### Configuar WebSocket: `WebSocketConfig.java`
```java
@Configuration
@EnableWebSocket
public class WebSocketConfig implements WebSocketConfigurer {

    @Override
    public void registerWebSocketHandlers(WebSocketHandlerRegistry registry) {
        registry.addHandler(new ChatHandler(), "/chat")
                .setAllowedOrigins("*");
    }
}
```
- La anotacion `@EnableWebSocket` habilita el soporte de WebSockets en la aplicación. Sin esta anotación, Spring no activaría la infraestructura necesaria para manejar conexiones WebSocket.
- La clase implementa la interfaz `WebSocketConfigurer`, que a su vez implementa el método `registerWebSocketHandlers`. Esta interfaz es el punto de entrada para registrar endpoints WebSocket personalizados.
- El método `registerWebSocketHandlers` configura que endpoints WebSocket estaran disponibles y que clases los manejaran (handlers) mediante la interfaz `WebSocketHandlerRegistry`.
- El parametros pasado como `WebSocketHandlerRegistry registry` es un registro proporcionado y manejado por Spring donde se asocian los endpoints con sus respecitvos handlers. La implementacion por defecto de esta interfaz es la clase `ServletWebSocketHandlerRegistry`.
- Con `registry.addHandler(new ChatHandler(), "/chat")` definimos que una instancia de la clase `ChatHandler` manejara las conexiones en el endpoint `/chat`. Con esto, cuando un cliente se conecta a `ws://localhost:8080/chat`, Spring delegará la gestión de esa conexión a una instancia de `ChatHandler`.
- Con `.setAllowedOrigins("*")` permitimos conexiones desde cualquier origen (dominio). En producción esto debería restringirse a dominios específicos por seguridad (CORS).


### Configuar Handler: `ChatHandler.java`
```java
public class ChatHandler extends TextWebSocketHandler {

    private static final Set<WebSocketSession> sessions = new HashSet<>();

    @Override
    public void afterConnectionEstablished(WebSocketSession session) throws Exception {
        sessions.add(session);
        System.out.println("Cliente conectado: " + session.getId());
    }

    @Override
    protected void handleTextMessage(WebSocketSession session, TextMessage message) throws Exception {
        var msg = message.getPayload();
        System.out.println("Mensaje recibido: " + msg);

        for (WebSocketSession s : sessions) {
            if (s.isOpen()) {
                s.sendMessage(new TextMessage(msg));
            }
        }
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus status) throws Exception {
        sessions.remove(session);
        System.out.println("Cliente desconectado: " + session.getId());
    }
}
```
- `ChatHandler` extiende `TextWebSocketHandler`, una clase abstracta proporcionada por Spring que simplifica el manejo de mensajes de texto WebSocket. Proporciona métodos de ciclo de vida que podemos sobrescribir para reaccionar a eventos de conexión, mensajes y desconexión.
- La variable `sessions` se encarga de guardar todas la sesiones (`WebSocketSession`) en un `Set<>`.  Al ser `static`, la colección es compartida por todas las instancias de `ChatHandler`. Esto permite que el handler conozca todos los clientes conectados y pueda enviar mensajes a todos (broadcast).


#### Métodos del ciclo de vida

- El método `afterConnectionEstablished()` se ejecuta automáticamente después de que el handshake WebSocket se completa exitosamente.
- El método `handleTextMessage()` Se ejecuta cada vez que un cliente envía un mensaje de texto a través de WebSocket. Recibe como parametros:
  - `WebSocketSession session`: la sesión que envió el mensaje.
  - `TextMessage message`: el mensaje recibido, que contiene el payload (contenido) como String.
- El método `afterConnectionClosed()` Se ejecuta cuando un cliente cierra la conexión WebSocket (voluntariamente o por error). Recibe como parametros:
  - `WebSocketSession session`: la sesión que se cerró.
  - `CloseStatus status`: información sobre el cierre (código y razón).

## Flujo de procesos

1. **Inicio de la aplicación**: Spring carga `WebSocketConfig` y, gracias a `@EnableWebSocket`, prepara la infraestructura WebSocket.
2. **Registro del endpoint**: El método `registerWebSocketHandlers` asocia la ruta `/chat` con `ChatHandler`.
3. **Conexión de clientes**: Cuando un cliente se conecta a `ws://localhost:8080/chat`, Spring crea una nueva `WebSocketSession` y llama a `afterConnectionEstablished`.
4. **Intercambio de mensajes**: Cualquier mensaje enviado por un cliente dispara `handleTextMessage`, que retransmite el mensaje a todos los clientes conectados.
5. **Desconexión**: Al cerrarse la conexión, `afterConnectionClosed` limpia la sesión.

## Prueba de la implementación

1. Iniciar la aplicación Spring Boot. En la raiz del repositorio:
```cmd
./mvnw spring-boot:run
```
2. Con [WebSocket King](https://websocketking.com/) podemos configurar varias conexiones a `ws://localhost:8080/chat` y probar a enviar mensajes en el payload. Todos los mensajes y conexiones tambien aparecen en los logs de spring boot.
