package com.chuangda.ai.service.strategy;

import com.chuangda.ai.service.vo.CourseCard;

import java.util.List;

public interface CourseSearchStrategy {
    List<CourseCard> search(String query);
}
