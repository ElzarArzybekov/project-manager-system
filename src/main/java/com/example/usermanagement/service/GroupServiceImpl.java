package com.example.usermanagement.service;

import com.example.usermanagement.entity.Group;
import com.example.usermanagement.repository.GroupRepository;
import com.example.usermanagement.repository.ProjectRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GroupServiceImpl implements GroupService {
    private GroupRepository groupRepository;
    public GroupServiceImpl(GroupRepository groupRepository) {
        this.groupRepository = groupRepository;
    }
    @Override
    public List<Group> getAllGroups() {
        return groupRepository.findAll();
    }
    @Override
    public Group createGroup(Group group) {
        return groupRepository.save(group);
    }
    @Override
    public void deleteGroup(Long id) {
        groupRepository.deleteById(id);
    }
}
