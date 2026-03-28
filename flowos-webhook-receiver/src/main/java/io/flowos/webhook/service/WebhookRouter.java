package io.flowos.webhook.service;

import io.flowos.webhook.handler.WebhookHandler;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Routes inbound webhook payloads to the correct WebhookHandler by provider slug.
 */
@Component
public class WebhookRouter {

    private final Map<String, WebhookHandler> handlers;

    public WebhookRouter(List<WebhookHandler> handlerList) {
        this.handlers = handlerList.stream()
                .collect(Collectors.toMap(WebhookHandler::getProvider, Function.identity()));
    }

    public Mono<Void> route(String provider, String rawPayload, String eventId) {
        WebhookHandler handler = handlers.get(provider);
        if (handler == null) {
            return Mono.error(new IllegalArgumentException("No handler for provider: " + provider));
        }
        return handler.handle(rawPayload, eventId);
    }
}
