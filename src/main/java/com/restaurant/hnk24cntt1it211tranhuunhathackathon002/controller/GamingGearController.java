package com.restaurant.hnk24cntt1it211tranhuunhathackathon002.controller;

import com.restaurant.hnk24cntt1it211tranhuunhathackathon002.dto.request.GamingGearRequestDTO;
import com.restaurant.hnk24cntt1it211tranhuunhathackathon002.dto.response.GamingGearResponseDTO;
import com.restaurant.hnk24cntt1it211tranhuunhathackathon002.service.GamingGearService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/gears")
public class GamingGearController {

    private final GamingGearService gearService;

    public GamingGearController(GamingGearService gearService) {
        this.gearService = gearService;
    }

    @PostMapping
    public ResponseEntity<GamingGearResponseDTO> createGear(@Valid @RequestBody GamingGearRequestDTO request) {
        return new ResponseEntity<>(gearService.createGear(request), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<GamingGearResponseDTO>> getAllGears(@RequestParam(value = "keyword", required = false) String keyword) {
        return ResponseEntity.ok(gearService.getAllGears(keyword));
    }

    @PutMapping("/{id}")
    public ResponseEntity<GamingGearResponseDTO> updateFullGear(@PathVariable Long id, @Valid @RequestBody GamingGearRequestDTO request) {
        return ResponseEntity.ok(gearService.updateFullGear(id, request));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<GamingGearResponseDTO> updatePartialGear(@PathVariable Long id,@Valid @RequestBody GamingGearRequestDTO request) {
        return ResponseEntity.ok(gearService.updatePartialGear(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGear(@PathVariable Long id) {
        gearService.deleteGear(id);
        return ResponseEntity.noContent().build();
    }
}