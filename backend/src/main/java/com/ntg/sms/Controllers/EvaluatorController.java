package com.ntg.sms.Controllers;

import com.ntg.sms.Entities.Dtos.Response.EvaluationStudentDashboardResponse;
import com.ntg.sms.Service.EvaluatorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/evaluator")
@RequiredArgsConstructor
public class EvaluatorController {

    private final EvaluatorService evaluatorService;

    @GetMapping("/students/{studentId}")
    public ResponseEntity<EvaluationStudentDashboardResponse> getStudentDashboard(
            @PathVariable Long studentId) {

        return ResponseEntity.ok(
                evaluatorService.getStudentDashboard(studentId));
    }
}