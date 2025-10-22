package com.lsx.admin.service.impl;

import com.lsx.admin.bean.City;
import com.lsx.admin.mapper.CityMapper;
import com.lsx.admin.service.CityService;
import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @Author:lsx
 * @Date:2025/10/17
 * @Description:boot-05-web-admin
 */

@Service
public class CityServiceImpl implements CityService {

    @Autowired
    CityMapper cityMapper;

    Counter counter;
    //1、通过有参构造器，利用第三方micrometer添加metrics指标
    public CityServiceImpl(MeterRegistry meterRegistry){
        //参数就是ip:port/actuator/metrics中展示的
        counter = meterRegistry.counter("CityService.insertOne.count");
    }

    @Override
    public City getById(Long id) {
        return cityMapper.getById(id);
    }

    @Override
    public void saveCity(City city) {
        //2、每次调用insertOne方法，都增加1次计数
        counter.increment();
        int insert = cityMapper.insert(city);
        System.out.println("insert " + insert);
    }
}
