package ma.fst.studentapi.service;

import ma.fst.studentapi.dto.CourResponseDTO;
import ma.fst.studentapi.dto.StudentResponseDTO;
import ma.fst.studentapi.exception.ResourceNotFoundException;
import ma.fst.studentapi.mapper.CourMapper;
import ma.fst.studentapi.mapper.StudentMapper;
import ma.fst.studentapi.repository.CourRepository;
import ma.fst.studentapi.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class CourService {

    private final CourRepository courRepository;
    private final CourMapper courMapper;
    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;

    public CourService(CourRepository courRepository, CourMapper courMapper,
                       StudentRepository studentRepository, StudentMapper studentMapper) {
        this.courRepository = courRepository;
        this.courMapper = courMapper;
        this.studentRepository = studentRepository;
        this.studentMapper = studentMapper;
    }


    public List<StudentResponseDTO> getStudentsByCourId(int courId) {

        return studentRepository.findByCourId(courId)
                .stream()
                .map(studentMapper::toResponseDTO)
                .toList();
    }

    public List<CourResponseDTO> getCoursBetweenDates(Date dateDebut, Date dateFin) {
        return courRepository.findCoursBetweenDates(dateDebut, dateFin)
                .stream()
                .map(courMapper::toResponseDTO)
                .toList();
    }
}