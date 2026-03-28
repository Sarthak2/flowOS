package io.flowos.connectors.shared;

import io.flowos.shared.connector.FlowConnector;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Spring-managed registry that maps provider slug → FlowConnector bean.
 * All FlowConnector implementations are auto-discovered via @Component injection.
 */
@Component
@RequiredArgsConstructor
public class ConnectorRegistry {

    private final Map<String, FlowConnector> connectors;

    public ConnectorRegistry(List<FlowConnector> connectorList) {
        this.connectors = connectorList.stream()
                .collect(Collectors.toMap(FlowConnector::getProvider, Function.identity()));
    }

    public Optional<FlowConnector> get(String provider) {
        return Optional.ofNullable(connectors.get(provider));
    }

    public FlowConnector getOrThrow(String provider) {
        return get(provider).orElseThrow(() ->
                new IllegalArgumentException("No connector registered for provider: " + provider));
    }

    public boolean has(String provider) {
        return connectors.containsKey(provider);
    }
}
