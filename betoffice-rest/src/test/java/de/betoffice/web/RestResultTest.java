package de.betoffice.web;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;

import de.betoffice.validation.ServiceResult;
import de.betoffice.validation.ValidationMessage;
import de.betoffice.validation.ValidationMessage.MessageType;

class RestResultTest {

    @Test
    void toResponseEntityShouldReturnProblemDetailForFailure() {
        final ServiceResult<String> serviceResult = ServiceResult
                .failure(ValidationMessage.error(MessageType.USER_NOT_FOUND, "tester"));

        final ResponseEntity<?> response = RestResult.of(serviceResult, value -> value).toResponseEntity();

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        final ProblemDetail problemDetail = assertInstanceOf(ProblemDetail.class, response.getBody());
        assertEquals("Validation failed", problemDetail.getTitle());
        assertEquals("One or more validation errors occurred.", problemDetail.getDetail());
        assertTrue(problemDetail.getProperties().containsKey("USER_NOT_FOUND"));
    }
}
