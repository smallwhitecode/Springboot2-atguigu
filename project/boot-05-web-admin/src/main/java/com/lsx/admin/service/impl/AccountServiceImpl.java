package com.lsx.admin.service.impl;

import com.lsx.admin.bean.Account;
import com.lsx.admin.mapper.AccountMapper;
import com.lsx.admin.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @Author:lsx
 * @Date:2025/10/17
 * @Description:boot-05-web-admin
 */

@Service
public class AccountServiceImpl implements AccountService {

    @Autowired
    AccountMapper accountMapper;

    public Account getAccountById(Long id) {
        return accountMapper.getAccount(id);
    }
}
