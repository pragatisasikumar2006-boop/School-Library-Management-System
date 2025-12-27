package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.model.Fine;

public interface FineService {

    Fine addFine(Fine fine);

    List<Fine> getAll();

    Fine getById(Long id);

    Fine updateFine(Long id, Fine fine);

    void deleteFine(Long id);
}
