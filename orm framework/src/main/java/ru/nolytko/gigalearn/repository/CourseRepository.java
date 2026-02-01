package ru.nolytko.gigalearn.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.nolytko.gigalearn.entity.Course;

import java.util.List;

public interface CourseRepository extends JpaRepository<Course, Long> {

    List<Course> findByCategoryId(Long categoryId);

    List<Course> findByTeacherId(Long teacherId);
}

