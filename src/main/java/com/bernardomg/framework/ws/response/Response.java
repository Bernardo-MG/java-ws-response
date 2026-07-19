
package com.bernardomg.framework.ws.response;

/**
 * Response.
 *
 * @author Bernardo Mart&iacute;nez Garrido
 *
 * @param <T>
 *            response content type
 */
public record Response<T>(T content) {

    public static final <T> Response<T> empty() {
        return new Response<>(null);
    }

}
