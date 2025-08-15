package com.example.usermanagement.controller;

import com.example.usermanagement.entity.Group;
import com.example.usermanagement.service.GroupService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/groups")
public class GroupController {
    private final GroupService groupService;
    public GroupController(GroupService groupService) {
        this.groupService = groupService;
    }
    @GetMapping
    public List<Group> getAllGroups() {
        return groupService.getAllGroups();
    }
    @PostMapping
    public Group createGroup(@RequestBody Group group) {
        return groupService.createGroup(group);
    }
    @DeleteMapping
    public void deleteGroup(@RequestBody Long id) {
        groupService.deleteGroup(id);
    }
}
