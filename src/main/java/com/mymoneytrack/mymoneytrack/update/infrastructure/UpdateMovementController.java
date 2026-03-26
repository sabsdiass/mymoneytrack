package com.mymoneytrack.mymoneytrack.update.infrastructure;

import com.mymoneytrack.mymoneytrack.domain.model.Movement;
import com.mymoneytrack.mymoneytrack.update.application.UpdateMovementService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/movements")
@RequiredArgsConstructor
public class UpdateMovementController {

    private final UpdateMovementService service;

    @PutMapping("/{id}")
    public Movement update(@PathVariable Long id, @RequestBody Movement movement) {
        return service.execute(id, movement);
    }
}