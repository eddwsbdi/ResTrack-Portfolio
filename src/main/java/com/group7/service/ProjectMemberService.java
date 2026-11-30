
package com.group7.service;

import com.group7.model.ProjectMember;
import com.group7.model.ProjectMemberId;
import com.group7.repository.ProjectMemberRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProjectMemberService {

    private final ProjectMemberRepository projectMemberRepository;

    public ProjectMemberService(ProjectMemberRepository projectMemberRepository) {
        this.projectMemberRepository = projectMemberRepository;
    }

    public List<ProjectMember> getAllProjectMembers() {
        return projectMemberRepository.findAll();
    }

    public Optional<ProjectMember> getProjectMemberById(ProjectMemberId id) {
        return projectMemberRepository.findById(id);
    }

    public ProjectMember saveProjectMember(ProjectMember projectMember) {
        return projectMemberRepository.save(projectMember);
    }

    public void deleteProjectMember(ProjectMemberId id) {
        projectMemberRepository.deleteById(id);
    }
}
