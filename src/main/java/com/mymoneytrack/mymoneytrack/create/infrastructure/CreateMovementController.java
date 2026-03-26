package com.mymoneytrack.mymoneytrack.create.infrastructure;

import com.mymoneytrack.mymoneytrack.create.application.CreateMovementService;
import com.mymoneytrack.mymoneytrack.domain.model.Movement;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/movements")
@RequiredArgsConstructor
public class CreateMovementController {

    private final CreateMovementService service;

    @PostMapping
    public Movement create(@RequestBody Movement movement) {
        return service.execute(movement);
    }
}