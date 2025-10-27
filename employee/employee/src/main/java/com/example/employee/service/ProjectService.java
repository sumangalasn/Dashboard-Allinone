
package com.example.employee.service;

import com.example.employee.dto.ProjectDto;
import java.util.List;

public interface ProjectService {
    List<ProjectDto> getAll();
    ProjectDto getById(Long id);
    ProjectDto create(ProjectDto dto);
    ProjectDto update(Long id, ProjectDto dto);
    void delete(Long id);
}
