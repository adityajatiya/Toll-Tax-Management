package com.example.tollmanagement.service;

import com.example.tollmanagement.dto.TollBoothDTO;
import com.example.tollmanagement.exception.ResourceAlreadyExistsException;
import com.example.tollmanagement.exception.ResourceNotFoundException;
import com.example.tollmanagement.model.TollBooth;
import com.example.tollmanagement.repository.TollBoothRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class TollBoothService {

    private final TollBoothRepository tollBoothRepository;

    public TollBoothDTO registerTollBooth(TollBoothDTO tollBoothDTO) {
        if (tollBoothRepository.existsByBoothCode(tollBoothDTO.getBoothCode())) {
            throw new ResourceAlreadyExistsException(
                "Toll booth with code '" + tollBoothDTO.getBoothCode() + "' already exists"
            );
        }

        TollBooth tollBooth = new TollBooth();
        tollBooth.setBoothCode(tollBoothDTO.getBoothCode());
        tollBooth.setLocationName(tollBoothDTO.getLocationName());
        tollBooth.setLaneCount(tollBoothDTO.getLaneCount());

        TollBooth savedTollBooth = tollBoothRepository.save(tollBooth);
        return convertToDTO(savedTollBooth);
    }

    @Transactional(readOnly = true)
    public List<TollBoothDTO> getAllTollBooths() {
        return tollBoothRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public TollBoothDTO getTollBoothById(Long id) {
        TollBooth tollBooth = tollBoothRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Toll booth not found with id: " + id));
        return convertToDTO(tollBooth);
    }

    @Transactional(readOnly = true)
    public TollBooth getTollBoothEntityByBoothCode(String boothCode) {
        return tollBoothRepository.findByBoothCode(boothCode)
                .orElseThrow(() -> new ResourceNotFoundException("Toll booth not found with code: " + boothCode));
    }

    private TollBoothDTO convertToDTO(TollBooth tollBooth) {
        return new TollBoothDTO(
                tollBooth.getId(),
                tollBooth.getBoothCode(),
                tollBooth.getLocationName(),
                tollBooth.getLaneCount()
        );
    }
}

