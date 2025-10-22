package com.lsx.admin.mapper;

import com.lsx.admin.bean.Account;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

@Mapper
public interface AccountMapper {

    Account getAccount(Long id);
}
