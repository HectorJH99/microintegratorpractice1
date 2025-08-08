package com.chakray.leapyear.service;

import org.springframework.stereotype.Service;

import com.chakray.leapyear.exception.InvalidYearException;

/**
 * @Autor: Chakray
 * @fecha: 4 ago 2025
 */
@Service
public class LeapYearService implements ILeapYearService {

    @Override
    public String checkLeapYear(int year) throws InvalidYearException {
        if (year <= 0) throw new InvalidYearException("El año debe ser positivo.");
        return this.isValid(year) ? "BISIESTO" : "NO BISIESTO";
    }

    private boolean isValid(int year) {
        return year % 4 == 0 && (year % 100 != 0 || year % 400 == 0);
    }
}