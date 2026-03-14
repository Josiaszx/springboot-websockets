package com.web.socket;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.socket.config.annotation.EnableWebSocket;
import org.springframework.web.socket.config.annotation.WebSocketConfigurer;
import org.springframework.web.socket.config.annotation.WebSocketHandlerRegistry;

// COMPONENTE DE CONFIGURACION DE WEBSOCKETS
@Configuration
@EnableWebSocket // activar soporte de websockets
public class WebSocketConfig implements WebSocketConfigurer {

    @Override
    // registrar endpoints de websocket y sus handlers
    public void registerWebSocketHandlers(WebSocketHandlerRegistry registry) {
        registry.addHandler(new ChatHandler(), "/chat")
                .setAllowedOrigins("*");
    }
}
