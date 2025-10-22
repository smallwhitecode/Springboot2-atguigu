package com.lsx.admin.service;

import com.lsx.admin.bean.City;
import com.lsx.admin.mapper.CityMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @Author:lsx
 * @Date:2025/10/17
 * @Description:boot-05-web-admin
 */

public interface CityService {

    City getById(Long id);

    void saveCity(City city);
}
