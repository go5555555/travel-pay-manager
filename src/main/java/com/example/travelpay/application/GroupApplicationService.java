package com.example.travelpay.application;

import com.example.travelpay.domain.entity.Groups;
import com.example.travelpay.domain.repository.GroupMemberRepository;
import com.example.travelpay.domain.repository.GroupRepository;
import com.example.travelpay.presentation.dto.GroupRequest;
import com.example.travelpay.presentation.dto.GroupResponse;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GroupApplicationService {

    private final GroupRepository groupRepository;
    private final GroupMemberRepository groupMemberRepository;

    @Transactional
    public GroupResponse getMyGroup(Integer groupId) {
        Groups group = groupRepository.findById(groupId).orElseThrow(() -> new EntityNotFoundException("グループが見つかりません"));

        return new GroupResponse(group);
    }

    @Transactional
    public List<GroupResponse> getMyGroups(GroupRequest request) {
        List<Integer> groupIds = groupMemberRepository.findByGroupMemberId_UserId(request.userId());
        List<Groups> groups = groupRepository.findByGroupIdIn(groupIds);

        return groups.stream().map(group -> new GroupResponse(group)).toList();
    }

}