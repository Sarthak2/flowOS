package io.flowos.webhook;

import io.flowos.webhook.service.WebhookDeduplicationService;
import io.flowos.webhook.service.WebhookRouter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

/**
 * Single inbound controller — receives all webhook POSTs and routes to provider-specific handlers.
 * Path: POST /webhooks/{provider}
 */
@RestController
@RequestMapping("/webhooks")
@RequiredArgsConstructor
public class WebhookController {

    private final WebhookRouter router;
    private final WebhookDeduplicationService deduplication;

    @PostMapping("/{provider}")
    public Mono<ResponseEntity<Void>> receive(
            @PathVariable String provider,
            @RequestHeader(value = "X-Webhook-Event-Id", required = false) String eventId,
            @RequestBody String rawPayload) {

        return deduplication.isDuplicate(provider, eventId, rawPayload)
                .flatMap(duplicate -> {
                    if (duplicate) {
                        return Mono.just(ResponseEntity.<Void>ok().build());
                    }
                    return router.route(provider, rawPayload, eventId)
                            .thenReturn(ResponseEntity.<Void>ok().build());
                });
    }
}
