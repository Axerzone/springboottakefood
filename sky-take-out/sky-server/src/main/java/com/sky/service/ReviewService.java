package com.sky.service;

import com.sky.dto.ReviewPageQueryDTO;
import com.sky.dto.ReviewReplyDTO;
import com.sky.dto.ReviewSubmitDTO;
import com.sky.result.PageResult;
import com.sky.vo.ReviewVO;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Transactional
public interface ReviewService {
    void submit(ReviewSubmitDTO dto, Long userId);
    List<ReviewVO> myReviews(Long userId);
    ReviewVO getById(Long id);
    PageResult pageQuery(ReviewPageQueryDTO dto);
    void reply(ReviewReplyDTO dto);
    void updateStatus(Long id, Integer status);
}
