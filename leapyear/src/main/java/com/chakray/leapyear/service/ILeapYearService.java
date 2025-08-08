package com.chakray.leapyear.service;

import com.chakray.leapyear.exception.InvalidYearException;

/**
 * @Autor: Chakray
 * @fecha: 7 ago 2025
 */

public interface ILeapYearService {
    String checkLeapYear(int year) throws InvalidYearException;
}