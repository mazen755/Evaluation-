package com.ntg.sms.Entities.Dtos.Response;

import lombok.Data;
import java.util.List;

@Data
public class EvaluationStudentDashboardResponse {

    private EvaluationStudentInfoResponse student;

    private EvaluationSummaryResponse summary;

    private List<MonthlyScoreResponse> monthlyScores;

    private List<GradeDistributionResponse> gradeDistribution;

    private List<AttendanceOverviewResponse> attendanceOverview;

    private List<SubjectGradeResponse> subjectGrades;

}