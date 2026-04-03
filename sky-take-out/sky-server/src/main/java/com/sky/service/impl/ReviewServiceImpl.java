package com.sky.service.impl;

import com.sky.dto.ReviewPageQueryDTO;
import com.sky.dto.ReviewReplyDTO;
import com.sky.dto.ReviewSubmitDTO;
import com.sky.entity.Review;
import com.sky.mapper.ReviewMapper;
import com.sky.result.PageResult;
import com.sky.service.ReviewService;
import com.sky.vo.ReviewVO;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class ReviewServiceImpl implements ReviewService {

    @Autowired
    private ReviewMapper reviewMapper;

    @Override
    public void submit(ReviewSubmitDTO dto, Long userId) {
        Review review = new Review();
        BeanUtils.copyProperties(dto, review);
        if (dto.getImages() != null && !dto.getImages().isEmpty()) {
            review.setImages(String.join(",", dto.getImages()));
        }
        review.setUserId(userId);
        review.setStatus(1);
        reviewMapper.insert(review);
    }

    @Override
    public List<ReviewVO> myReviews(Long userId) {
        List<Review> list = reviewMapper.listByUserId(userId);
        return list.stream().map(r -> toVO(r)).collect(Collectors.toList());
    }

    @Override
    public ReviewVO getById(Long id) {
        Review review = reviewMapper.getById(id);
        return toVO(review);
    }

    @Override
    public PageResult pageQuery(ReviewPageQueryDTO dto) {
        PageHelper.startPage(dto.getPage(), dto.getPageSize());
        Page<ReviewVO> page = reviewMapper.pageQuery(dto);
        return new PageResult(page.getTotal(), page.getResult());
    }

    @Override
    public void reply(ReviewReplyDTO dto) {
        Review review = new Review();
        review.setId(dto.getId());
        review.setReplyContent(dto.getReplyContent());
        reviewMapper.update(review);
    }

    @Override
    public void updateStatus(Long id, Integer status) {
        Review review = new Review();
        review.setId(id);
        review.setStatus(status);
        reviewMapper.update(review);
    }

    private ReviewVO toVO(Review r) {
        if (r == null) return null;
        ReviewVO vo = new ReviewVO();
        BeanUtils.copyProperties(r, vo);
        if (r.getImages() != null && !r.getImages().isEmpty()) {
            vo.setImageList(Arrays.asList(r.getImages().split(",")));
        }
        return vo;
    }
}
