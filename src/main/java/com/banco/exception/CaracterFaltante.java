package com.banco.exception;

public class CaracterFaltante extends RuntimeException {
    public CaracterFaltante(String message) {
        super(message);
    }
}
