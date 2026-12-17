package com.example.springbootAPI.dto;

import jakarta.validation.constraints.*;

public record BookPatchRequest(
        @Pattern(regexp = ".*\\s.*", message = "must not be blank") String author,
        @Pattern(regexp = ".*\\s.*", message = "must not be blank") String title
) {}
