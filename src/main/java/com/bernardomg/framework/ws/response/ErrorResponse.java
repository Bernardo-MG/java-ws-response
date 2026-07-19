
package com.bernardomg.framework.ws.response;

import java.util.Objects;

/**
 * Error response.
 *
 * @author Bernardo Mart&iacute;nez Garrido
 */
public record ErrorResponse(String code, String message) {

    public ErrorResponse(final String code, final String message) {
        Objects.requireNonNull(code, "Received null code");
        Objects.requireNonNull(message, "Received null message");
        
        this.code = code.trim();
        this.message = message.trim();
    }

}
