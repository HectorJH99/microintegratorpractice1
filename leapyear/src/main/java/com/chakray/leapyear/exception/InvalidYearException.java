package com.chakray.leapyear.exception;

/**
 * @Autor: Chakray
 * @fecha: 7 ago 2025
 */

public class InvalidYearException extends RuntimeException {
    public InvalidYearException(String message) {
        super(message);
    }
}