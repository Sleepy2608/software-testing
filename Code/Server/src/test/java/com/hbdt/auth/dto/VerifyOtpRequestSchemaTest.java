package com.hbdt.auth.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

import static org.assertj.core.api.Assertions.assertThat;

class VerifyOtpRequestSchemaTest {

    @Test
    void authAndOwnerVerifyOtpDtosUseDistinctOpenApiSchemaNames() {
        Schema authSchema = com.hbdt.auth.dto.VerifyOtpRequest.class.getAnnotation(Schema.class);
        Schema ownerSchema = com.hbdt.owner.dto.VerifyOtpRequest.class.getAnnotation(Schema.class);

        assertThat(authSchema).isNotNull();
        assertThat(ownerSchema).isNotNull();
        assertThat(authSchema.name()).isEqualTo("AuthVerifyOtpRequest");
        assertThat(ownerSchema.name()).isEqualTo("OwnerVerifyOtpRequest");
        assertThat(authSchema.name()).isNotEqualTo(ownerSchema.name());
    }

    @Test
    void authVerifyOtpRequestDeclaresBothUsernameAndOtpFields() {
        Set<String> fieldNames = Arrays.stream(com.hbdt.auth.dto.VerifyOtpRequest.class.getDeclaredFields())
                .map(Field::getName)
                .collect(Collectors.toSet());

        assertThat(fieldNames).contains("username", "otp");
    }
}
