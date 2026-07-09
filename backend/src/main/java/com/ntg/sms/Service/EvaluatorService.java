package com.ntg.sms.Service;

import com.ntg.sms.Entities.Dtos.Response.EvaluationStudentDashboardResponse;

public interface EvaluatorService {

    EvaluationStudentDashboardResponse getStudentDashboard(Long studentId);

}