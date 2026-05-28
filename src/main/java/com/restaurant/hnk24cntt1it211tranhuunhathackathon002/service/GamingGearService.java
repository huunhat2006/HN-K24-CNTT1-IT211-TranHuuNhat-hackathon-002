package com.restaurant.hnk24cntt1it211tranhuunhathackathon002.service;

import com.restaurant.hnk24cntt1it211tranhuunhathackathon002.dto.request.GamingGearRequestDTO;
import com.restaurant.hnk24cntt1it211tranhuunhathackathon002.dto.response.GamingGearResponseDTO;
import java.util.List;

public interface GamingGearService {
    GamingGearResponseDTO createGear(GamingGearRequestDTO request);
    List<GamingGearResponseDTO> getAllGears(String keyword);
    GamingGearResponseDTO updateFullGear(Long id, GamingGearRequestDTO request);
    GamingGearResponseDTO updatePartialGear(Long id, GamingGearRequestDTO request);
    void deleteGear(Long id);
}