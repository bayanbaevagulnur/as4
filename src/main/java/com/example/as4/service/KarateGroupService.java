package com.example.as4.service;

import com.example.as4.model.dto.KarateGroupDTO;
import java.util.List;

public interface KarateGroupService {

    KarateGroupDTO create(KarateGroupDTO dto);
    KarateGroupDTO getById(Long id);
    List<KarateGroupDTO> getAll();
    KarateGroupDTO update(Long id, KarateGroupDTO dto);
    void delete(Long id);
}
