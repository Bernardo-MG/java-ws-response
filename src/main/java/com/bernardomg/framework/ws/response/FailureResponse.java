
package com.bernardomg.framework.ws.response;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

import com.bernardomg.validation.domain.model.FieldFailure;

/**
 * Failure response.
 *
 * @author Bernardo Mart&iacute;nez Garrido
 */
public record FailureResponse(String code, String message, Map<String, ? extends Collection<FieldFailure>> failures) {

    public FailureResponse(final String code, final String message,
            final Map<String, ? extends Collection<FieldFailure>> failures) {
        Objects.requireNonNull(code, "Received null code");
        Objects.requireNonNull(message, "Received null message");
        Objects.requireNonNull(failures, "Received null failures");

        this.code = code.trim();
        this.message = message.trim();
        this.failures = failures.entrySet()
            .stream()
            .collect(Collectors.toUnmodifiableMap(Map.Entry::getKey, entry -> List.copyOf(entry.getValue())));
    }

}
