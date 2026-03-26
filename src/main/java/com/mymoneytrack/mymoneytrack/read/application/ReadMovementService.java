package com.mymoneytrack.mymoneytrack.read.application;

import com.mymoneytrack.mymoneytrack.domain.model.Movement;
import com.mymoneytrack.mymoneytrack.domain.repository.MovementRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReadMovementService {

    private final MovementRepository repository;

    public List<Movement> execute() {
        return repository.findAll();
    }
}