package com.ntg.sms.Entities.Dtos.Response;

import lombok.Data;


@Data
public class SubjectGradeResponse {

    private String subjectName;

    // Month
    private Double monthlyScore;
    private Double monthlyMaxScore;

    private Double calculatedMonthlyScore;
    private Double calculatedMonthlyMaxScore;

    // Midterm
    private Double midtermScore;
    private Double midtermMaxScore;

    private Double calculatedMidtermScore;
    private Double calculatedMidtermMaxScore;

    // Final
    private Double finalScore;
    private Double finalMaxScore;

    private Double calculatedFinalScore;
    private Double calculatedFinalMaxScore;

    // Total
    private Double totalScore;
    private Double totalMaxScore;

    private Double calculatedTotalScore;
    private Double calculatedTotalMaxScore;

    // Participation
    private Double participationScore;
    private Double participationMaxScore;

    private Double calculatedParticipationScore;
    private Double calculatedParticipationMaxScore;

    private Double participationPercentage;

    private String grade;
}