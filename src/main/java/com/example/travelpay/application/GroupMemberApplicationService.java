package com.example.travelpay.application;

import com.example.travelpay.domain.entity.GroupMembers;
import com.example.travelpay.domain.repository.GroupMemberRepository;
import com.example.travelpay.presentation.dto.GroupMemberResponse;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GroupMemberApplicationService {

    private final GroupMemberRepository groupMemberRepository;

    @Transactional
    public List<GroupMemberResponse> getGroupsMembers(Integer groupId) {
        List<GroupMembers> groupMembers = groupMemberRepository.findByGroupMemberId_GroupId(groupId);

        return groupMembers.stream().map(groupMember -> new GroupMemberResponse(groupMember)).toList();
    }

}