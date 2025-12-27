package com.example.tollmanagement.controller;

import com.example.tollmanagement.dto.VehicleEntryDTO;
import com.example.tollmanagement.dto.VehicleEntryRequestDTO;
import com.example.tollmanagement.service.VehicleEntryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/vehicles")
@RequiredArgsConstructor
public class VehicleEntryController {

    private final VehicleEntryService vehicleEntryService;

    @PostMapping("/entry")
    public ResponseEntity<VehicleEntryDTO> registerVehicleEntry(@Valid @RequestBody VehicleEntryRequestDTO requestDTO) {
        VehicleEntryDTO createdEntry = vehicleEntryService.registerVehicleEntry(requestDTO);
        return new ResponseEntity<>(createdEntry, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<VehicleEntryDTO>> getAllVehicleEntries() {
        List<VehicleEntryDTO> entries = vehicleEntryService.getAllVehicleEntries();
        return new ResponseEntity<>(entries, HttpStatus.OK);
    }

    @GetMapping("/{vehicleNumber}")
    public ResponseEntity<List<VehicleEntryDTO>> getVehicleHistoryByVehicleNumber(@PathVariable String vehicleNumber) {
        List<VehicleEntryDTO> entries = vehicleEntryService.getVehicleHistoryByVehicleNumber(vehicleNumber);
        return new ResponseEntity<>(entries, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVehicleEntry(@PathVariable Long id) {
        vehicleEntryService.deleteVehicleEntry(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}

