package com.attraction.session12bai05.service;

import com.attraction.session12bai05.model.Doctor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class DoctorServiceTest {
    private DoctorService doctorService;

    @BeforeEach
    void setUp() {
        doctorService = new DoctorService();
        doctorService.save(new Doctor(101, "Pham Van A", "Noi tong quat", 6,
                "0911222333", "HCM", LocalDate.of(2020, 1, 1), "doctor-default.svg"));
    }

    @Test
    void findByPhone_shouldReturnDoctor() {
        Optional<Doctor> result = doctorService.findByPhone("0911222333");

        assertTrue(result.isPresent());
        assertEquals(101, result.get().getDoctorId());
    }

    @Test
    void updateById_shouldUpdateExistingDoctor() {
        Doctor updated = new Doctor(999, "Pham Van B", "Noi noi tiet", 8,
                "0911222333", "Can Tho", LocalDate.of(2022, 5, 1), "doctor-1.svg");

        boolean success = doctorService.updateById(101, updated);

        assertTrue(success);
        assertEquals("Pham Van B", doctorService.findById(101).orElseThrow().getName());
        assertEquals(101, doctorService.findById(101).orElseThrow().getDoctorId());
    }

    @Test
    void updateById_shouldFailWhenDoctorMissing() {
        boolean success = doctorService.updateById(404, new Doctor());

        assertFalse(success);
    }
}

