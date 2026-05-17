package com.example.travelpay.domain.repository;

import com.example.travelpay.domain.entity.Events;
import com.example.travelpay.domain.entity.GroupMemberId;
import com.example.travelpay.domain.entity.GroupMembers;
import com.example.travelpay.domain.entity.Groups;
import org.apache.commons.lang3.EnumUtils;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GroupMemberRepository extends JpaRepository<GroupMembers, GroupMemberId> {

    List<GroupMembers> findByGroupMemberId_GroupId(Integer groupId);

    @Query("SELECT gm.groupMemberId.groupId FROM GroupMembers gm WHERE gm.groupMemberId.userId = :userId")
    List<Integer> findByGroupMemberId_UserId(@Param("userId") Integer userId);
}
