package com.chuangda.ai.controller;

import com.chuangda.ai.service.strategy.CourseSearchStrategy;
import com.chuangda.ai.service.vo.CourseCard;
import com.chuangda.common.web.ApiResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/ai/search")
public class AiSearchController {
    private static final Logger log = LoggerFactory.getLogger(AiSearchController.class);
    private final CourseSearchStrategy courseSearchStrategy;

    public AiSearchController(CourseSearchStrategy courseSearchStrategy) {
        this.courseSearchStrategy = courseSearchStrategy;
    }

    @GetMapping("/courses")
    public ApiResponse<List<CourseCard>> searchCourses(@RequestParam("q") String query) {
        log.info("AiSearchController.searchCourses >>> q={}", query);
        return ApiResponse.ok(courseSearchStrategy.search(query));
    }
}
