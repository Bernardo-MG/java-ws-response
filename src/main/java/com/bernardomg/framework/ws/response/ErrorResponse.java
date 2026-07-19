
package com.bernardomg.framework.ws.response;

import java.util.Objects;

/**
 * Error response.
 *
 * @author Bernardo Mart&iacute;nez Garrido
 */
public record ErrorResponse(String code, String message) {

    public ErrorResponse {
        Objects.requireNonNull(code, "Received null code");
        Objects.requireNonNull(message, "Received null message");
    }

}
