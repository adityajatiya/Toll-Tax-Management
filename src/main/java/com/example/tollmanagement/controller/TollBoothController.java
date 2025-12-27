package com.example.tollmanagement.controller;

import com.example.tollmanagement.dto.TollBoothDTO;
import com.example.tollmanagement.service.TollBoothService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tollbooths")
@RequiredArgsConstructor
public class TollBoothController {

    private final TollBoothService tollBoothService;

    @PostMapping
    public ResponseEntity<TollBoothDTO> registerTollBooth(@Valid @RequestBody TollBoothDTO tollBoothDTO) {
        TollBoothDTO createdTollBooth = tollBoothService.registerTollBooth(tollBoothDTO);
        return new ResponseEntity<>(createdTollBooth, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<TollBoothDTO>> getAllTollBooths() {
        List<TollBoothDTO> tollBooths = tollBoothService.getAllTollBooths();
        return new ResponseEntity<>(tollBooths, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TollBoothDTO> getTollBoothById(@PathVariable Long id) {
        TollBoothDTO tollBooth = tollBoothService.getTollBoothById(id);
        return new ResponseEntity<>(tollBooth, HttpStatus.OK);
    }
}

