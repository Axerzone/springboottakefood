package com.sky.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.sky.dto.NoticeDTO;
import com.sky.dto.NoticePageQueryDTO;
import com.sky.entity.Notice;
import com.sky.mapper.NoticeMapper;
import com.sky.result.PageResult;
import com.sky.service.NoticeService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;

@Service
@Slf4j
public class NoticeServiceImpl implements NoticeService {

    @Autowired
    private NoticeMapper noticeMapper;

    @Override
    @Transactional
    public void save(NoticeDTO dto) {
        Notice notice = new Notice();
        BeanUtils.copyProperties(dto, notice);
        notice.setStatus(1);
        notice.setPublishTime(LocalDateTime.now());
        noticeMapper.insert(notice);
    }

    @Override
    public PageResult pageQuery(NoticePageQueryDTO dto) {
        PageHelper.startPage(dto.getPage(), dto.getPageSize());
        Page<Notice> page = noticeMapper.pageQuery(dto);
        return new PageResult(page.getTotal(), page.getResult());
    }

    @Override
    public Notice getById(Long id) {
        return noticeMapper.getById(id);
    }

    @Override
    @Transactional
    public void update(NoticeDTO dto) {
        Notice notice = new Notice();
        BeanUtils.copyProperties(dto, notice);
        noticeMapper.update(notice);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        noticeMapper.deleteById(id);
    }

    @Override
    public void startOrStop(Integer status, Long id) {
        Notice notice = new Notice();
        notice.setId(id);
        notice.setStatus(status);
        noticeMapper.update(notice);
    }

    @Override
    public List<Notice> listActive() {
        return noticeMapper.listActive();
    }
}
