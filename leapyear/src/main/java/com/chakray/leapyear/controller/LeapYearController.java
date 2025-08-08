package com.chakray.leapyear.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.chakray.leapyear.exception.InvalidYearException;
import com.chakray.leapyear.service.LeapYearService;

/**
 * @Autor: Chakray
 * @fecha: 4 ago 2025
 */
@RestController
@RequestMapping("/leapyear")
public class LeapYearController {
    private final LeapYearService service;

    @Autowired
    public LeapYearController(LeapYearService service) {
        this.service = service;
    }

    @GetMapping({"", "/", "/{year}"})
    public ResponseEntity<?> chekcLeapYear(@PathVariable(name = "year", required = false) String year) {
        try {
            String result = this.service.checkLeapYear(Integer.parseInt(year));
            return ResponseEntity.ok().body(Map.of("message", result));
        } catch (InvalidYearException e1) {
            return ResponseEntity.badRequest().body(Map.of("message", e1.getMessage()));
        } catch (IllegalArgumentException e2) {
            return ResponseEntity.internalServerError().body(Map.of("message", "Error interno del servidor."));
        }
    }
}