package com.web.socket;


import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

import java.util.HashSet;
import java.util.Set;

// este handler controlara los mensajes que llegan
public class ChatHandler extends TextWebSocketHandler {

    // Lista de sesiones, es static parque todas la instancias del handler tengan acceso a ella.
    private static final Set<WebSocketSession> sessions = new HashSet<>();

    // afterrConnectionEstablished() se ejecuta cuando se completa el handshake
    @Override
    public void afterConnectionEstablished(WebSocketSession session) throws Exception {
        // agregar nueva sesion a la lista
        sessions.add(session);
        System.out.println("Cliente conectado: " + session.getId());
    }

    // handleTextMessage() se ejecuta cuando se envia un mensaje
    @Override
    protected void handleTextMessage(WebSocketSession session, TextMessage message) throws Exception {
        // obtener mensaje (payload(
        var msg = message.getPayload();
        System.out.println("Mensaje recibido: " + msg);

        // iterar sobre cada sesion y enviar le mensaje si la sesion esta abierta
        for (WebSocketSession s : sessions) {
            if (s.isOpen()) {
                s.sendMessage(new TextMessage(msg));
            }
        }
    }

    // afterConnectionClosed() se ejecuta cuando un cliente se desconecta
    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus status) throws Exception {
        sessions.remove(session); // eliminar sesion
        System.out.println("Cliente desconectado: " + session.getId());
    }
}
