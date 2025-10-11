package com.noobinsystemdesign.authservice.configurations;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
import org.springframework.validation.annotation.Validated;

@Component
@ConfigurationProperties(prefix = "security.jwt")
@Validated
@Data
public class SecurityProperties {
    @NotBlank
    private String secret;
    private long expiration;
}
