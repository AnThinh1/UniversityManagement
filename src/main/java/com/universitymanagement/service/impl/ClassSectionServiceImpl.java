package com.universitymanagement.service.impl;

import com.universitymanagement.dto.request.CreateClassSectionRequest;
import com.universitymanagement.dto.request.UpdateClassSectionRequest;
import com.universitymanagement.model.ClassSection;
import com.universitymanagement.model.ClassSection.ClassSectionStatus;
import com.universitymanagement.model.Course;
import com.universitymanagement.model.Lecturer;
import com.universitymanagement.repository.ClassSectionRepository;
import com.universitymanagement.repository.CourseRepository;
import com.universitymanagement.repository.LecturerRepository;
import com.universitymanagement.service.ClassSectionService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClassSectionServiceImpl implements ClassSectionService {

    private final ClassSectionRepository classSectionRepo;
    private final CourseRepository courseRepo;
    private final LecturerRepository lecturerRepo;

    public ClassSectionServiceImpl(
            ClassSectionRepository classSectionRepo,
            CourseRepository courseRepo,
            LecturerRepository lecturerRepo
    ) {
        this.classSectionRepo = classSectionRepo;
        this.courseRepo = courseRepo;
        this.lecturerRepo = lecturerRepo;
    }

    @Override
    public ClassSection create(CreateClassSectionRequest req) {

        if (classSectionRepo.existsById(req.getId())) {
            throw new RuntimeException("ClassSection already exists");
        }

        Course course = courseRepo.findById(req.getCourseId())
                .orElseThrow(() -> new RuntimeException("Course not found"));

        Lecturer lecturer = lecturerRepo.findById(req.getLecturerId())
                .orElseThrow(() -> new RuntimeException("Lecturer not found"));

        ClassSection section = new ClassSection();
        section.setId(req.getId());
        section.setCourse(course);
        section.setLecturer(lecturer);
        section.setSemester(req.getSemester());
        section.setYear(req.getYear());
        section.setMinCapacity(req.getMinCapacity());
        section.setMaxCapacity(req.getMaxCapacity());

        section.setCurrentStudents(0);                  // ✅ mặc định
        section.setStatus(ClassSectionStatus.OPEN);     // ✅ mặc định

        return classSectionRepo.save(section);
    }

    @Override
    public ClassSection update(String id, UpdateClassSectionRequest req) {

        ClassSection section = classSectionRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("ClassSection not found"));

        if (req.getMinCapacity() != null)
            section.setMinCapacity(req.getMinCapacity());

        if (req.getMaxCapacity() != null)
            section.setMaxCapacity(req.getMaxCapacity());

        if (req.getStatus() != null)
            section.setStatus(req.getStatus());

        return classSectionRepo.save(section);
    }

    @Override
    public ClassSection findById(String id) {
        return classSectionRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("ClassSection not found"));
    }

    @Override
    public List<ClassSection> findAll() {
        return classSectionRepo.findAll();
    }
}
