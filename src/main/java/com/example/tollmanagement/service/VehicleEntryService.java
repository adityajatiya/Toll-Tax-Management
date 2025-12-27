package com.example.tollmanagement.service;

import com.example.tollmanagement.dto.VehicleEntryDTO;
import com.example.tollmanagement.dto.VehicleEntryRequestDTO;
import com.example.tollmanagement.exception.ResourceNotFoundException;
import com.example.tollmanagement.model.VehicleEntry;
import com.example.tollmanagement.model.VehicleType;
import com.example.tollmanagement.repository.VehicleEntryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class VehicleEntryService {

    private final VehicleEntryRepository vehicleEntryRepository;
    private final TollBoothService tollBoothService;

    public VehicleEntryDTO registerVehicleEntry(VehicleEntryRequestDTO requestDTO) {
        // Validate that entry and exit toll booths exist
        tollBoothService.getTollBoothEntityByBoothCode(requestDTO.getEntryTollBooth());
        tollBoothService.getTollBoothEntityByBoothCode(requestDTO.getExitTollBooth());

        VehicleEntry vehicleEntry = new VehicleEntry();
        vehicleEntry.setVehicleNumber(requestDTO.getVehicleNumber());
        vehicleEntry.setVehicleType(requestDTO.getVehicleType());
        vehicleEntry.setEntryTollBooth(requestDTO.getEntryTollBooth());
        vehicleEntry.setExitTollBooth(requestDTO.getExitTollBooth());
        vehicleEntry.setDistanceTravelled(requestDTO.getDistanceTravelled());

        // Auto-calculate ratePerKm based on vehicleType
        VehicleType vehicleType = requestDTO.getVehicleType();
        vehicleEntry.setRatePerKm(vehicleType.getRatePerKm());

        // Calculate totalToll = distanceTravelled × ratePerKm
        vehicleEntry.setTotalToll(
                vehicleEntry.getDistanceTravelled() * vehicleEntry.getRatePerKm()
        );

        VehicleEntry savedEntry = vehicleEntryRepository.save(vehicleEntry);
        return convertToDTO(savedEntry);
    }

    @Transactional(readOnly = true)
    public List<VehicleEntryDTO> getAllVehicleEntries() {
        return vehicleEntryRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<VehicleEntryDTO> getVehicleHistoryByVehicleNumber(String vehicleNumber) {
        List<VehicleEntry> entries = vehicleEntryRepository.findByVehicleNumber(vehicleNumber);
        if (entries.isEmpty()) {
            throw new ResourceNotFoundException("No entries found for vehicle number: " + vehicleNumber);
        }
        return entries.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public void deleteVehicleEntry(Long id) {
        if (!vehicleEntryRepository.existsById(id)) {
            throw new ResourceNotFoundException("Vehicle entry not found with id: " + id);
        }
        vehicleEntryRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public VehicleEntryDTO getVehicleEntryById(Long id) {
        VehicleEntry vehicleEntry = vehicleEntryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicle entry not found with id: " + id));
        return convertToDTO(vehicleEntry);
    }

    private VehicleEntryDTO convertToDTO(VehicleEntry vehicleEntry) {
        return new VehicleEntryDTO(
                vehicleEntry.getId(),
                vehicleEntry.getVehicleNumber(),
                vehicleEntry.getVehicleType(),
                vehicleEntry.getEntryTollBooth(),
                vehicleEntry.getExitTollBooth(),
                vehicleEntry.getDistanceTravelled(),
                vehicleEntry.getRatePerKm(),
                vehicleEntry.getTotalToll(),
                vehicleEntry.getTimestamp()
        );
    }
}

