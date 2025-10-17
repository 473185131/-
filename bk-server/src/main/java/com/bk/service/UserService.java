package com.bk.service;

import com.bk.dto.UserLoginDTO;
import com.bk.entity.User;

public interface UserService {
    User wxLogin(UserLoginDTO userLoginDTO);
}
