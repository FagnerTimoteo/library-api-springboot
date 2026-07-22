package com.estudo.mapper;

import com.estudo.DTO.UserDTO;
import com.estudo.entities.User;

public class UserMapper {

    public static UserDTO toDTO(User user) {
        UserDTO dto = new UserDTO();
        dto.setId(user.getId());
        dto.setName(user.getName());
        return dto;
    }

}
