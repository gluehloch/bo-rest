package de.betoffice.web;

import java.util.function.Function;

import org.springframework.http.ResponseEntity;

import de.betoffice.validation.ServiceResult;
import de.betoffice.validation.ValidationMessages;

/**
 * Erstellt aus einem ServiceResult ein RestResult, das dann in einen ResponseEntity umgewandelt werden kann.
 * 
 * @param <T>
 */
public class RestResult<T> {
    private final boolean successful;
    private final T result;
    private final ValidationMessages messages;

    public static <T> RestResult<T> of(final ServiceResult<T> serviceResult) {
        if (serviceResult.isSuccessful()) {
            return new RestResult<T>(serviceResult.result().orElseThrow(), serviceResult.messages(), true);
        } else {
            return new RestResult<T>(null, serviceResult.messages(), false);
        }
    }

    public static <T, R> RestResult<T> of(final ServiceResult<R> serviceResult, final Function<R, T> mapper) {
        if (serviceResult.isSuccessful()) {
            final R resultObject = serviceResult.result().get();
            final T mappedResultObject = mapper.apply(resultObject);
            return new RestResult<T>(mappedResultObject, serviceResult.messages(), true);
        } else {
            return new RestResult<T>(null, serviceResult.messages(), false);
        }
    }

    private RestResult(final T result, final ValidationMessages messages, final boolean successful) {
        this.result = result;
        this.messages = messages;
        this.successful = successful;
    }

    public ResponseEntity<T> toResponseEntity() {
        if (successful) {
            return ResponseEntity.ok(result);
        } else {
            return ResponseEntity.of(ResponseEntityBuilder.toProblemDetail(messages)).build();
        }
    }
}
