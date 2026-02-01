package ru.nolytko.gigalearn.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.nolytko.gigalearn.entity.Question;

import java.util.List;

public interface QuestionRepository extends JpaRepository<Question, Long> {

    List<Question> findByQuizId(Long quizId);
}

