package com.example.travelpay.domain.repository;

import com.example.travelpay.domain.entity.GroupMemberId;
import com.example.travelpay.domain.entity.GroupMembers;
import com.example.travelpay.domain.entity.Groups;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GroupMemberRepository extends JpaRepository<GroupMembers, GroupMemberId> {

    List<GroupMembers> findByGroupMemberId_GroupId(Integer groupId);
}
