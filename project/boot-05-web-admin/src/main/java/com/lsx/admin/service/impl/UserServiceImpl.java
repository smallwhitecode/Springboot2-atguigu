package com.lsx.admin.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lsx.admin.bean.User;
import com.lsx.admin.mapper.UserMapper;
import com.lsx.admin.service.UserService;
import org.springframework.stereotype.Service;

/**
 * @Author:lsx
 * @Date:2025/10/18
 * @Description:boot-05-web-admin
 */

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {
}
