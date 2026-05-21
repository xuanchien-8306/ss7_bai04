package com.bai_04.service;

import com.bai_04.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CourseService {

    public String getCourseById(Long id) {

        throw new ResourceNotFoundException(
                "Không tìm thấy khóa học với id = " + id
        );

    }
}
