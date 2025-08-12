package com.chakray.leapyear.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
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

    @PostMapping
    public ResponseEntity<?> checkLeapYear(@RequestBody Map<String, String> data) {
        try {
            String year   = data.get("year");
            String result = this.service.checkLeapYear(Integer.parseInt(year.trim()));
            return ResponseEntity.ok().body(Map.of("message", result));
        } catch (NumberFormatException e1) {
            return ResponseEntity.badRequest().body(Map.of("message", "Ingresa un año válido."));
        } catch (InvalidYearException e2) {
            return ResponseEntity.badRequest().body(Map.of("message", e2.getMessage()));
        } catch (Exception e3) {
            return ResponseEntity.internalServerError().body(Map.of("message", "Error interno del servidor."));
        }
    }
}