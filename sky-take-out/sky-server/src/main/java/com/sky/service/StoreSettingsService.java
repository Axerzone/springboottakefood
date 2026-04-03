package com.sky.service;

import com.sky.dto.StoreSettingsDTO;
import com.sky.entity.StoreSettings;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface StoreSettingsService {
    StoreSettings get();
    void update(StoreSettingsDTO dto);
}
