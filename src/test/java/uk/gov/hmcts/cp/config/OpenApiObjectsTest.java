package uk.gov.hmcts.cp.config;

import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import uk.gov.hmcts.cp.openapi.api.CaseDetailsApi;
import uk.gov.hmcts.cp.openapi.model.CaseDetailResponse;
import uk.gov.hmcts.cp.openapi.model.ErrorResponse;
import org.springframework.web.bind.annotation.RequestHeader;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.time.Instant;
import static org.assertj.core.api.Assertions.assertThat;

@Slf4j
class OpenApiObjectsTest {
    @Test
    void generated_error_response_should_have_expected_fields() {
        assertThat(ErrorResponse.class).hasDeclaredMethods("error", "message", "details", "traceId");
    }

    @Test
    void generated_case_details_should_have_expected_fields() {
        assertThat(CaseDetailResponse.class).hasDeclaredFields("caseStatus", "reportingRestrictions");
    }

    @Test
    void generated_caseDetails_api_should_have_expected_methods() {
        assertThat(CaseDetailsApi.class).hasDeclaredMethods("getCaseDetailsByCaseUrn");
    }

    @Test
    void correlation_id_should_be_an_optional_string_request_header() throws Exception {
        final Method method = CaseDetailsApi.class.getDeclaredMethod("getCaseDetailsByCaseUrn", String.class, String.class);
        final RequestHeader header = method.getParameters()[1].getAnnotation(RequestHeader.class);

        assertThat(header.value()).isEqualTo("X-Correlation-Id");
        assertThat(header.required()).isFalse();
    }
    @Test
    void generated_error_response_timestamp_should_be_instant() throws Exception {
        Field timestampField = ErrorResponse.class.getDeclaredField("timestamp");

        assertThat(timestampField.getType())
                .as("timestamp field type")
                .isEqualTo(Instant.class);
    }
}