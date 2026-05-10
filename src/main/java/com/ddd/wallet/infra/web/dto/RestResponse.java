package com.ddd.wallet.infra.web.dto;

import java.time.LocalDateTime;

/**
 * Structure de réponse standardisée pour toute l'API.
 */
public record RestResponse<T>(
    LocalDateTime timestamp,
    String status,
    String message,
    T data
) {
    public static <T> RestResponse<T> success(String message, T data) {
        return new RestResponse<>(LocalDateTime.now(), "SUCCESS", message, data);
    }

    public static <T> RestResponse<T> success(String message) {
        return success(message, null);
    }

    public static <T> RestResponse<T> error(String message) {
        return new RestResponse<>(LocalDateTime.now(), "ERROR", message, null);
    }
}