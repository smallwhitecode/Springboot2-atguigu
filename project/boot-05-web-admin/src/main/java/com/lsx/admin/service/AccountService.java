package com.lsx.admin.service;

import com.lsx.admin.bean.Account;
import com.lsx.admin.mapper.AccountMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @Author:lsx
 * @Date:2025/10/17
 * @Description:boot-05-web-admin
 */

public interface AccountService {

    Account getAccountById(Long id);
}
