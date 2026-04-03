package com.sky.service.impl;

import com.sky.dto.StoreSettingsDTO;
import com.sky.entity.StoreSettings;
import com.sky.mapper.StoreSettingsMapper;
import com.sky.service.StoreSettingsService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class StoreSettingsServiceImpl implements StoreSettingsService {

    @Autowired
    private StoreSettingsMapper storeSettingsMapper;

    @Override
    public StoreSettings get() {
        return storeSettingsMapper.get();
    }

    @Override
    public void update(StoreSettingsDTO dto) {
        StoreSettings settings = new StoreSettings();
        BeanUtils.copyProperties(dto, settings);
        settings.setId(1L);
        storeSettingsMapper.update(settings);
    }
}
