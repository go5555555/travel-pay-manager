package com.example.travelpay.mapper;

import com.example.travelpay.domain.entity.GroupMembers;
import com.example.travelpay.presentation.dto.MemberResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface GroupMapper {
    @Mapping(source = "groupMemberId.userId", target = "userId")
    MemberResponse toResponse(GroupMembers entity);

    List<MemberResponse> toResponseList(List<GroupMembers> entities);
}
