package com.sky.service;

import com.sky.dto.NoticeDTO;
import com.sky.dto.NoticePageQueryDTO;
import com.sky.entity.Notice;
import com.sky.result.PageResult;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Transactional
public interface NoticeService {
    void save(NoticeDTO dto);
    PageResult pageQuery(NoticePageQueryDTO dto);
    Notice getById(Long id);
    void update(NoticeDTO dto);
    void deleteById(Long id);
    void startOrStop(Integer status, Long id);
    List<Notice> listActive();
}
