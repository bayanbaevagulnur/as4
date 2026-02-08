package com.example.as4.service.Impl;


import com.example.as4.model.dto.KarateGroupDTO;
import com.example.as4.model.entity.KarateGroup;
import com.example.as4.repository.KarateGroupRepository;
import com.example.as4.service.KarateGroupService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
class KarateGroupServiceImpl implements KarateGroupService {
    private final KarateGroupRepository karategroupRepository;
@Autowired
    public KarateGroupServiceImpl(KarateGroupRepository karategroupRepository){
        this.karategroupRepository = karategroupRepository;
}
    @Override
    public KarateGroupDTO create(KarateGroupDTO dto){
        KarateGroup karategroup = KarateGroup.builder()
                .groupName(dto.getGroupName())
                .days(dto.getDays())
                .lessonTime(dto.getLessonTime())
                .students(dto.getStudents())
                .sempaiName(dto.getSempaiName())
                .maxStudents(dto.getMaxStudents())
                .build();

        karategroup = karategroupRepository.save(karategroup);

        return mapToDTO(karategroup);
    }
    @Override
    public KarateGroupDTO getById(Long id) {
         KarateGroup karategroup = karategroupRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("KarateGroup not found"));
         return mapToDTO(karategroup);
    }
    @Override
    public List<KarateGroupDTO> getAll() {
         return karategroupRepository.findAll()
                 .stream()
                 .map(this::mapToDTO)
                 .collect(Collectors.toList());
    }
    @Override
    public KarateGroupDTO update(Long id, KarateGroupDTO dto) {
        KarateGroup karategroup = karategroupRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("KarateGroup not found"));

        karategroup.setGroupName(dto.getGroupName());
        karategroup.setDays(dto.getDays());
        karategroup.setLessonTime(dto.getLessonTime());
        karategroup.setStudents(dto.getStudents());
        karategroup.setSempaiName(dto.getSempaiName());
        karategroup.setMaxStudents(dto.getMaxStudents());

        KarateGroup updated = karategroupRepository.save(karategroup);
        return mapToDTO(updated);
    }

    @Override
    public void delete(Long id) {
        karategroupRepository.deleteById(id);
    }

    private KarateGroupDTO mapToDTO(KarateGroup karategroup) {
         return KarateGroupDTO.builder()
                 .id(karategroup.getId())
                 .groupName(karategroup.getGroupName())
                 .days(karategroup.getDays())
                 .lessonTime(karategroup.getLessonTime())
                 .students(karategroup.getStudents())
                 .sempaiName(karategroup.getSempaiName())
                 .maxStudents(karategroup.getMaxStudents())
                 .build();
    }
}
