package com.ntg.sms.Entities.Dtos.Response;

import lombok.Data;

@Data
public class EvaluationSummaryResponse {

    private Double averageScore;

    private Integer classRanking;

    private Double attendancePercentage;

    private Double lowestScore;

}