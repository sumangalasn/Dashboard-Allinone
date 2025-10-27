
package com.example.employee.service;

import com.example.employee.dto.ProjectDto;
import com.example.employee.entity.Project;
import com.example.employee.exception.ResourceNotFoundException;
import com.example.employee.repository.ProjectRepository;
import com.example.employee.util.MapperUtil;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRepository repo;

    public ProjectServiceImpl(ProjectRepository repo) { this.repo = repo; }

    @Override
    public List<ProjectDto> getAll() {
        return repo.findAll().stream().map(MapperUtil::toProjectDto).collect(Collectors.toList());
    }

    @Override
    public ProjectDto getById(Long id) {
        return repo.findById(id).map(MapperUtil::toProjectDto)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found: " + id));
    }

    @Override
    public ProjectDto create(ProjectDto dto) {
        Project p = MapperUtil.toProject(dto);
        p.setUpdatedAt(LocalDateTime.now());
        p = repo.save(p);
        return MapperUtil.toProjectDto(p);
    }

    @Override
    public ProjectDto update(Long id, ProjectDto dto) {
        Project existing = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Project not found: " + id));
        existing.setName(dto.getName());
        existing.setStatus(dto.getStatus());
        existing.setUpdatedAt(LocalDateTime.now());
        existing = repo.save(existing);
        return MapperUtil.toProjectDto(existing);
    }

    @Override
    public void delete(Long id) {
        if (!repo.existsById(id)) throw new ResourceNotFoundException("Project not found: " + id);
        repo.deleteById(id);
    }
}
