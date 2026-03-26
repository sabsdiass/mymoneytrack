package com.mymoneytrack.mymoneytrack.read.infrastructure;

import com.mymoneytrack.mymoneytrack.domain.model.Movement;
import com.mymoneytrack.mymoneytrack.read.application.ReadMovementService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/movements")
@RequiredArgsConstructor
public class ReadMovementController {

    private final ReadMovementService service;

    @GetMapping
    public List<Movement> getAll() {
        return service.execute();
    }
}