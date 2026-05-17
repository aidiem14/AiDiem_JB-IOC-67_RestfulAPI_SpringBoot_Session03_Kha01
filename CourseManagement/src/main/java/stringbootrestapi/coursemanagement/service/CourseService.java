package stringbootrestapi.coursemanagement.service;

import stringbootrestapi.coursemanagement.model.dto.request.CourseRequest;
import stringbootrestapi.coursemanagement.model.dto.respone.CourseRespone;

import java.util.List;

public interface CourseService {
    List<CourseRespone> getAllCourses();
    CourseRespone createCourse(CourseRequest request);
}
