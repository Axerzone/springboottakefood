package com.sky.mapper;

import com.sky.annotation.AutoFill;
import com.sky.entity.StoreSettings;
import com.sky.enumeration.OperationType;
import org.apache.ibatis.annotations.*;

@Mapper
public interface StoreSettingsMapper {
    @Select("select * from store_settings where id = 1")
    StoreSettings get();

    @AutoFill(OperationType.UPDATE)
    void update(StoreSettings storeSettings);
}
