package stringbootrestapi.coursemanagement.service;

import stringbootrestapi.coursemanagement.model.dto.respone.InstructorRespone;
import java.util.List;

public interface InstructorService {
    List<InstructorRespone> getAllInstructors();
}
