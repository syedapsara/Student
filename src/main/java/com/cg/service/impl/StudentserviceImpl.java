package com.cg.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import com.cg.entity.Student;
import com.cg.repository.StudentRepository;
import com.cg.service.StudentService;
import com.cg.service.student;

@Service
public class StudentserviceImpl implements StudentService {

    private final StudentRepository studentRepository;

    public StudentserviceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

	@Override
	public Student saveStudent(Student student) {
		
		return studentRepository.save(student);
	}

	@Override
	public Student getStudentById(Long id) {
		
		return studentRepository.findById(id).get();
	}

	@Override
	public Student updateStudent(Student student) {
		return studentRepository.save(student);
	}

	@Override
	public void deleteStudentById(Long id) {
		studentRepository.deleteById(id);
		
	}
}
