package com.nghoang.banking.mapper;

import com.nghoang.banking.dto.AccountInfo;
import com.nghoang.banking.dto.request.UserRequest;
import com.nghoang.banking.dto.request.UserUpdateRequest;
import com.nghoang.banking.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface UserMapper {

    User toUser(UserRequest request);

    @Mapping(target = "roles", ignore = true)
    void updateUser(@MappingTarget User user, UserUpdateRequest request);

    @Mapping(target = "accountName", expression = "java(buildAccountName(user))")
    AccountInfo toAccountInfo(User user);

    // Đổi từ private thành default để UserMapperImpl có thể gọi được
    default String buildAccountName(User user) {
        if (user == null) return null;
        String name = (user.getFirstName() != null ? user.getFirstName() : "") +
                " " +
                (user.getLastName() != null ? user.getLastName() : "");
        name = name.trim();
        String other = user.getOtherName();

        return (other == null || other.isBlank()) ? name : name + " " + other.trim();
    }
}