package com.example.usermanagement.service;

import com.example.usermanagement.entity.Group;

import java.util.List;

public interface GroupService {
    List<Group> getAllGroups();
    Group createGroup(Group group);
    void deleteGroup(Long id);
}
