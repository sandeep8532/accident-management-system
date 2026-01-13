
package com.traffic;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

    @Override
    public void configureMessageBroker(MessageBrokerRegistry config) {
        // This sets up our "radio channels".
        // The server will broadcast messages on topics starting with "/topic".
        config.enableSimpleBroker("/topic");
        // This sets up the prefix for messages bound for the server (we won't use this in our simple case).
        config.setApplicationDestinationPrefixes("/app");
    }

    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        // This sets up our "radio tower" endpoint.
        // The frontend will connect to the server at "/ws".
        registry.addEndpoint("/ws").withSockJS();
    }
}
