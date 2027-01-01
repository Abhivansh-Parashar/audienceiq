package com.audienceiq.event;
import jakarta.validation.constraints.*;
import java.time.Instant;

public record EventRequest(
    @NotBlank @Size(max=80) String sourceEventId,
    @NotBlank @Size(max=80) String viewerId,
    @NotBlank @Size(max=120) String contentTitle,
    @NotNull Platform platform,
    @NotBlank @Size(max=80) String region,
    @NotNull Instant viewedAt,
    @Min(1) @Max(86400) int watchSeconds
) {}
