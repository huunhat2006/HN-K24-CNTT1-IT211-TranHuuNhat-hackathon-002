package com.restaurant.hnk24cntt1it211tranhuunhathackathon002.service.impl;

import com.restaurant.hnk24cntt1it211tranhuunhathackathon002.dto.request.GamingGearRequestDTO;
import com.restaurant.hnk24cntt1it211tranhuunhathackathon002.dto.response.GamingGearResponseDTO;
import com.restaurant.hnk24cntt1it211tranhuunhathackathon002.entity.GamingGear;
import com.restaurant.hnk24cntt1it211tranhuunhathackathon002.exception.ResourceNotFoundException;
import com.restaurant.hnk24cntt1it211tranhuunhathackathon002.repository.GamingGearRepository;
import com.restaurant.hnk24cntt1it211tranhuunhathackathon002.service.GamingGearService;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class GamingGearServiceImpl implements GamingGearService {

    private final GamingGearRepository gearRepository;

    public GamingGearServiceImpl(GamingGearRepository gearRepository) {
        this.gearRepository = gearRepository;
    }

    @Override
    public GamingGearResponseDTO createGear(GamingGearRequestDTO request) {
        GamingGear gear = GamingGear.builder()
                .productName(request.getProductName())
                .serialCode(request.getSerialCode())
                .price(request.getPrice())
                .type(request.getType())
                .deleted(false)
                .build();

        GamingGear savedGear = gearRepository.save(gear);
        return mapToResponseDTO(savedGear);
    }

    @Override
    public List<GamingGearResponseDTO> getAllGears(String keyword) {
        List<GamingGear> gears = (keyword == null || keyword.trim().isEmpty())
                ? gearRepository.findAllByDeletedFalse()
                : gearRepository.searchGears(keyword);
        return gears.stream().map(this::mapToResponseDTO).collect(Collectors.toList());
    }

    @Override
    public GamingGearResponseDTO updateFullGear(Long id, GamingGearRequestDTO request) {
        GamingGear gear = gearRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy thiết bị"));

        if (gear.isDeleted()) {
            throw new ResourceNotFoundException("Không tìm thấy thiết bị");
        }

        gear.setProductName(request.getProductName());
        gear.setSerialCode(request.getSerialCode());
        gear.setPrice(request.getPrice());
        gear.setType(request.getType());

        GamingGear updatedGear = gearRepository.save(gear);
        return mapToResponseDTO(updatedGear);
    }

    @Override
    public GamingGearResponseDTO updatePartialGear(Long id, GamingGearRequestDTO request) {
        GamingGear gear = gearRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy thiết bị"));

        if (gear.isDeleted()) {
            throw new ResourceNotFoundException("Không tìm thấy thiết bị");
        }

        if (request.getProductName() != null && !request.getProductName().trim().isEmpty()) {
            gear.setProductName(request.getProductName());
        }
        if (request.getSerialCode() != null && !request.getSerialCode().trim().isEmpty()) {
            gear.setSerialCode(request.getSerialCode());
        }
        if (request.getPrice() != null && request.getPrice() > 0) {
            gear.setPrice(request.getPrice());
        }
        if (request.getType() != null) {
            gear.setType(request.getType());
        }

        GamingGear updatedGear = gearRepository.save(gear);
        return mapToResponseDTO(updatedGear);
    }

    @Override
    public void deleteGear(Long id) {
        GamingGear gear = gearRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy thiết bị"));
        gear.setDeleted(true);
        gearRepository.save(gear);
    }

    private GamingGearResponseDTO mapToResponseDTO(GamingGear gear) {
        return GamingGearResponseDTO.builder()
                .id(gear.getId())
                .productName(gear.getProductName())
                .serialCode(gear.getSerialCode())
                .price(gear.getPrice())
                .type(gear.getType())
                .deleted(gear.isDeleted())
                .build();
    }
}