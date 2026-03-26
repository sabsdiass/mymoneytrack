package com.mymoneytrack.mymoneytrack.delete.infrastructure;

import com.mymoneytrack.mymoneytrack.delete.application.DeleteMovementService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/movements")
@RequiredArgsConstructor
public class DeleteMovementController {

    private final DeleteMovementService service;

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.execute(id);
    }
}