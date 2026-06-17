package com.mealfind.mealfind.service;

import com.mealfind.mealfind.model.Recept;
import com.mealfind.mealfind.repository.ReceptRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ReceptServiceTest {

    @Mock
    private ReceptRepository receptRepository;

    @InjectMocks
    private ReceptService receptService;

    @Test
    void testGetAll() {
        when(receptRepository.findAll()).thenReturn(List.of(new Recept()));
        List<Recept> rezultat = receptService.getAll();
        assertFalse(rezultat.isEmpty());
    }

    @Test
    void testSearchByViseSastojaka() {
        Recept r = new Recept();
        r.setSastojci("jaja, brašno, mlijeko");
        when(receptRepository.findAll()).thenReturn(List.of(r));

        List<Recept> rezultat = receptService.searchByViseSastojaka("jaja, mlijeko");
        assertEquals(1, rezultat.size());
    }
}