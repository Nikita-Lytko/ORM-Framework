package ru.nolytko.gigalearn.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ru.nolytko.gigalearn.dto.GradeDto;
import ru.nolytko.gigalearn.service.SubmissionService;

@RestController
@RequestMapping("/api/submissions")
@RequiredArgsConstructor
public class SubmissionController {

    private final SubmissionService submissionService;

    @PostMapping("/{id}/grade")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void gradeSubmission(@PathVariable Long id, @Valid @RequestBody GradeDto dto) {
        submissionService.grade(id, dto.getScore(), dto.getFeedback());
    }
}

