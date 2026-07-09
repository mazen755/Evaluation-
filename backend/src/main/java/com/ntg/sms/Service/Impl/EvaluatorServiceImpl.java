package com.ntg.sms.Service.Impl;

import com.ntg.sms.Entities.Attendance;
import com.ntg.sms.Entities.Dtos.Response.*;
import com.ntg.sms.Entities.Student;
import com.ntg.sms.Repositories.AttendanceRepository;
import com.ntg.sms.Repositories.MarkRepository;
import com.ntg.sms.Repositories.StudentRepository;
import com.ntg.sms.Service.EvaluatorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.ntg.sms.Entities.Mark;
import java.util.List;
import java.util.Objects;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import com.ntg.sms.Entities.Course;

import java.util.ArrayList;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EvaluatorServiceImpl implements EvaluatorService {

    private final StudentRepository studentRepository;

    private final AttendanceRepository attendanceRepository;

    private final MarkRepository markRepository;

    private EvaluationSummaryResponse buildSummary(Student student) {

        EvaluationSummaryResponse summary = new EvaluationSummaryResponse();

        List<Mark> monthlyMarks = markRepository.findByUser(student.getUser())
                .stream()
                .filter(mark ->
                        mark.getType() != null &&
                                mark.getType().getType() != null &&
                                mark.getType().getType().trim().equalsIgnoreCase("MONTH") &&
                                mark.getCalculatedScore() != null &&
                                mark.getCalculatedMaxScore() != null &&
                                mark.getCalculatedMaxScore() > 0)
                .toList();

        double average = monthlyMarks.stream()
                .mapToDouble(mark ->
                        (mark.getCalculatedScore() * 100.0) / mark.getCalculatedMaxScore())
                .average()
                .orElse(0);
        average = Math.round(average * 100.0) / 100.0;

        double lowest = monthlyMarks.stream()
                .mapToDouble(mark ->
                        (mark.getCalculatedScore() * 100.0) / mark.getCalculatedMaxScore())
                .min()
                .orElse(0);
        lowest = Math.round(lowest * 100.0) / 100.0;

        summary.setAverageScore(average);
        summary.setLowestScore(lowest);

        long totalAttendance = attendanceRepository.countByStudent(student);

        long presentAttendance =
                attendanceRepository.countByStudentAndStatus(student, 'P');

        double attendancePercentage = 0;

        if (totalAttendance > 0) {
            attendancePercentage =
                    (presentAttendance * 100.0) / totalAttendance;
            attendancePercentage = Math.round(attendancePercentage * 100.0) / 100.0;
        }

        summary.setAttendancePercentage(attendancePercentage);

        List<Student> classmates =
                studentRepository.findByStudentClass(student.getStudentClass());

        Map<Long, Double> averages = new HashMap<>();

        for (Student classmate : classmates) {

            List<Mark> classmateMonthlyMarks =
                    markRepository.findByUser(classmate.getUser())
                            .stream()
                            .filter(mark ->
                                    mark.getType() != null &&
                                            mark.getType().getType() != null &&
                                            mark.getType().getType().trim().equalsIgnoreCase("MONTH") &&
                                            mark.getCalculatedScore() != null &&
                                            mark.getCalculatedMaxScore() != null &&
                                            mark.getCalculatedMaxScore() > 0)
                            .toList();

            double classmateAverage = classmateMonthlyMarks.stream()
                    .mapToDouble(mark ->
                            (mark.getCalculatedScore() * 100.0) / mark.getCalculatedMaxScore())
                    .average()
                    .orElse(0);

            averages.put(classmate.getId(), classmateAverage);
        }

        List<Map.Entry<Long, Double>> ranking = averages.entrySet()
                .stream()
                .sorted(Map.Entry.<Long, Double>comparingByValue(Comparator.reverseOrder()))
                .toList();

        int rank = 1;

        for (Map.Entry<Long, Double> entry : ranking) {

            if (entry.getKey().equals(student.getId())) {
                break;
            }

            rank++;
        }

        summary.setClassRanking(rank);

        return summary;
    }
    private List<SubjectGradeResponse> buildSubjectGrades(Student student) {

        List<Mark> marks = markRepository.findByUser(student.getUser());

        Map<Course, List<Mark>> marksByCourse = marks.stream()
                .collect(Collectors.groupingBy(Mark::getCourse));

        List<SubjectGradeResponse> result = new ArrayList<>();

        for (Map.Entry<Course, List<Mark>> entry : marksByCourse.entrySet()) {

            Course course = entry.getKey();
            List<Mark> courseMarks = entry.getValue();

            SubjectGradeResponse response = new SubjectGradeResponse();

            response.setSubjectName(course.getCourseName());
            double monthlyScore = 0;
            double monthlyMaxScore = 0;
            double calculatedMonthlyScore = 0;
            double calculatedMonthlyMaxScore = 0;
            int monthlyCount = 0;

            double participationScore = 0;
            double participationMaxScore = 0;
            double calculatedParticipationScore = 0;
            double calculatedParticipationMaxScore = 0;
            int participationCount = 0;

            double midtermScore = 0;
            double midtermMaxScore = 0;
            double calculatedMidtermScore = 0;
            double calculatedMidtermMaxScore = 0;
            int midtermCount = 0;

            double finalScore = 0;
            double finalMaxScore = 0;
            double calculatedFinalScore = 0;
            double calculatedFinalMaxScore = 0;
            int finalCount = 0;

            for (Mark mark : courseMarks) {

                if (mark.getType() == null || mark.getType().getType() == null) {
                    continue;
                }

                String type = mark.getType().getType().trim().toUpperCase();

                switch (type) {

                    case "MONTH":
                        monthlyScore += mark.getScore() == null ? 0 : mark.getScore();
                        monthlyMaxScore += mark.getMaxScore() == null ? 0 : mark.getMaxScore();
                        calculatedMonthlyScore += mark.getCalculatedScore() == null ? 0 : mark.getCalculatedScore();
                        calculatedMonthlyMaxScore += mark.getCalculatedMaxScore() == null ? 0 : mark.getCalculatedMaxScore();
                        monthlyCount++;
                        break;

                    case "MIDTERM":
                        midtermScore += mark.getScore() == null ? 0 : mark.getScore();
                        midtermMaxScore += mark.getMaxScore() == null ? 0 : mark.getMaxScore();
                        calculatedMidtermScore += mark.getCalculatedScore() == null ? 0 : mark.getCalculatedScore();
                        calculatedMidtermMaxScore += mark.getCalculatedMaxScore() == null ? 0 : mark.getCalculatedMaxScore();
                        midtermCount++;
                        break;

                    case "FINAL":
                        finalScore += mark.getScore() == null ? 0 : mark.getScore();
                        finalMaxScore += mark.getMaxScore() == null ? 0 : mark.getMaxScore();
                        calculatedFinalScore += mark.getCalculatedScore() == null ? 0 : mark.getCalculatedScore();
                        calculatedFinalMaxScore += mark.getCalculatedMaxScore() == null ? 0 : mark.getCalculatedMaxScore();
                        finalCount++;
                        break;

                    case "PARTICIPATION":
                        participationScore += mark.getScore() == null ? 0 : mark.getScore();
                        participationMaxScore += mark.getMaxScore() == null ? 0 : mark.getMaxScore();
                        calculatedParticipationScore += mark.getCalculatedScore() == null ? 0 : mark.getCalculatedScore();
                        calculatedParticipationMaxScore += mark.getCalculatedMaxScore() == null ? 0 : mark.getCalculatedMaxScore();
                        participationCount++;
                        break;
                }
            }
            if (monthlyCount > 0) {
                response.setMonthlyScore(monthlyScore / monthlyCount);
                response.setMonthlyMaxScore(monthlyMaxScore / monthlyCount);
                response.setCalculatedMonthlyScore(calculatedMonthlyScore / monthlyCount);
                response.setCalculatedMonthlyMaxScore(calculatedMonthlyMaxScore / monthlyCount);
            }

            if (participationCount > 0) {
                response.setParticipationScore(participationScore / participationCount);
                response.setParticipationMaxScore(participationMaxScore / participationCount);

                response.setCalculatedParticipationScore(calculatedParticipationScore / participationCount);
                response.setCalculatedParticipationMaxScore(calculatedParticipationMaxScore / participationCount);
            }
            double participationPercentage = 0;

            if (response.getCalculatedParticipationMaxScore() != null
                    && response.getCalculatedParticipationMaxScore() > 0) {

                participationPercentage =
                        (response.getCalculatedParticipationScore() * 100.0)
                                / response.getCalculatedParticipationMaxScore();
            }
            response.setParticipationPercentage(participationPercentage);

            if (midtermCount > 0) {
                response.setMidtermScore(midtermScore / midtermCount);
                response.setMidtermMaxScore(midtermMaxScore / midtermCount);
                response.setCalculatedMidtermScore(calculatedMidtermScore / midtermCount);
                response.setCalculatedMidtermMaxScore(calculatedMidtermMaxScore / midtermCount);
            }

            if (finalCount > 0) {
                response.setFinalScore(finalScore / finalCount);
                response.setFinalMaxScore(finalMaxScore / finalCount);
                response.setCalculatedFinalScore(calculatedFinalScore / finalCount);
                response.setCalculatedFinalMaxScore(calculatedFinalMaxScore / finalCount);
            }

            double totalScore =
                    (response.getMonthlyScore() == null ? 0 : response.getMonthlyScore()) +
                            (response.getMidtermScore() == null ? 0 : response.getMidtermScore()) +
                            (response.getFinalScore() == null ? 0 : response.getFinalScore());

            double totalMaxScore =
                    (response.getMonthlyMaxScore() == null ? 0 : response.getMonthlyMaxScore()) +
                            (response.getMidtermMaxScore() == null ? 0 : response.getMidtermMaxScore()) +
                            (response.getFinalMaxScore() == null ? 0 : response.getFinalMaxScore());

            double calculatedTotalScore =
                    (response.getCalculatedMonthlyScore() == null ? 0 : response.getCalculatedMonthlyScore()) +
                            (response.getCalculatedMidtermScore() == null ? 0 : response.getCalculatedMidtermScore()) +
                            (response.getCalculatedFinalScore() == null ? 0 : response.getCalculatedFinalScore());

            double calculatedTotalMaxScore =
                    (response.getCalculatedMonthlyMaxScore() == null ? 0 : response.getCalculatedMonthlyMaxScore()) +
                            (response.getCalculatedMidtermMaxScore() == null ? 0 : response.getCalculatedMidtermMaxScore()) +
                            (response.getCalculatedFinalMaxScore() == null ? 0 : response.getCalculatedFinalMaxScore());

            response.setTotalScore(totalScore);
            response.setTotalMaxScore(totalMaxScore);

            response.setCalculatedTotalScore(calculatedTotalScore);
            response.setCalculatedTotalMaxScore(calculatedTotalMaxScore);

            if (calculatedTotalMaxScore > 0) {

                double percentage = (calculatedTotalScore / calculatedTotalMaxScore) * 100;

                if (percentage >= 90) {
                    response.setGrade("A");
                } else if (percentage >= 80) {
                    response.setGrade("B");
                } else if (percentage >= 70) {
                    response.setGrade("C");
                } else if (percentage >= 60) {
                    response.setGrade("D");
                } else {
                    response.setGrade("F");
                }
            }

            result.add(response);
        }

        return result;
    }
    private List<MonthlyScoreResponse> buildMonthlyScores(Student student) {

        List<Mark> marks = markRepository.findByUser(student.getUser());

        Map<Integer, List<Mark>> monthlyMarks = marks.stream()
                .filter(mark ->
                        mark.getMonthNumber() != null &&
                                mark.getCalculatedScore() != null &&
                                mark.getType() != null &&
                                mark.getType().getType() != null &&
                                mark.getType().getType().trim().equalsIgnoreCase("MONTH"))
                .collect(Collectors.groupingBy(Mark::getMonthNumber));
        List<MonthlyScoreResponse> result = new ArrayList<>();

        for (Map.Entry<Integer, List<Mark>> entry : monthlyMarks.entrySet()) {

            Integer month = entry.getKey();

            List<Mark> monthMarks = entry.getValue();

            MonthlyScoreResponse response = new MonthlyScoreResponse();

            response.setMonthNumber(month);

            switch (month) {
                case 1 -> response.setMonthName("Jan");
                case 2 -> response.setMonthName("Feb");
                case 3 -> response.setMonthName("Mar");
                case 4 -> response.setMonthName("Apr");
                case 5 -> response.setMonthName("May");
                case 6 -> response.setMonthName("Jun");
                case 7 -> response.setMonthName("Jul");
                case 8 -> response.setMonthName("Aug");
                case 9 -> response.setMonthName("Sep");
                case 10 -> response.setMonthName("Oct");
                case 11 -> response.setMonthName("Nov");
                case 12 -> response.setMonthName("Dec");
            }

            response.setAverageScore(
                    monthMarks.stream()
                            .map(Mark::getScore)
                            .filter(Objects::nonNull)
                            .mapToDouble(Double::doubleValue)
                            .average()
                            .orElse(0)
            );

            response.setAverageMaxScore(
                    monthMarks.stream()
                            .map(Mark::getMaxScore)
                            .filter(Objects::nonNull)
                            .mapToDouble(Double::doubleValue)
                            .average()
                            .orElse(0)
            );

            response.setCalculatedAverageScore(
                    monthMarks.stream()
                            .map(Mark::getCalculatedScore)
                            .filter(Objects::nonNull)
                            .mapToDouble(Double::doubleValue)
                            .average()
                            .orElse(0)
            );

            response.setCalculatedAverageMaxScore(
                    monthMarks.stream()
                            .map(Mark::getCalculatedMaxScore)
                            .filter(Objects::nonNull)
                            .mapToDouble(Double::doubleValue)
                            .average()
                            .orElse(0)
            );

            result.add(response);
        }

        result.sort(Comparator.comparing(MonthlyScoreResponse::getMonthNumber));

        return result;
    }
    private List<AttendanceOverviewResponse> buildAttendanceOverview(Student student) {

        List<Attendance> attendances = attendanceRepository.findByStudent(student);

        Map<Integer, List<Attendance>> attendanceByMonth = attendances.stream()
                .filter(attendance -> attendance.getDateTime() != null)
                .collect(Collectors.groupingBy(
                        attendance -> attendance.getDateTime().getMonthValue()
                ));

        List<AttendanceOverviewResponse> result = new ArrayList<>();

        for (Map.Entry<Integer, List<Attendance>> entry : attendanceByMonth.entrySet()) {

            Integer month = entry.getKey();
            List<Attendance> monthAttendance = entry.getValue();

            long present = monthAttendance.stream()
                    .filter(a -> a.getStatus() != null && a.getStatus() == 'P')
                    .count();

            double percentage = 0;

            if (!monthAttendance.isEmpty()) {
                percentage = (present * 100.0) / monthAttendance.size();
                percentage = Math.round(percentage * 100.0) / 100.0;
            }

            AttendanceOverviewResponse response = new AttendanceOverviewResponse();

            switch (month) {
                case 1 -> response.setPeriod("Jan");
                case 2 -> response.setPeriod("Feb");
                case 3 -> response.setPeriod("Mar");
                case 4 -> response.setPeriod("Apr");
                case 5 -> response.setPeriod("May");
                case 6 -> response.setPeriod("Jun");
                case 7 -> response.setPeriod("Jul");
                case 8 -> response.setPeriod("Aug");
                case 9 -> response.setPeriod("Sep");
                case 10 -> response.setPeriod("Oct");
                case 11 -> response.setPeriod("Nov");
                case 12 -> response.setPeriod("Dec");
            }

            response.setAttendancePercentage(percentage);

            result.add(response);
        }

        result.sort(Comparator.comparing(AttendanceOverviewResponse::getPeriod));

        return result;
    }
    private List<GradeDistributionResponse> buildGradeDistribution(Student student) {

        List<SubjectGradeResponse> subjects = buildSubjectGrades(student);

        Map<String, Long> gradeCounts = subjects.stream()
                .filter(subject -> subject.getGrade() != null)
                .collect(Collectors.groupingBy(
                        SubjectGradeResponse::getGrade,
                        Collectors.counting()
                ));

        List<GradeDistributionResponse> result = new ArrayList<>();

        for (String grade : List.of("A", "B", "C", "D", "F")) {

            GradeDistributionResponse response = new GradeDistributionResponse();

            response.setGrade(grade);
            response.setCount(gradeCounts.getOrDefault(grade, 0L));

            result.add(response);
        }

        return result;
    }
    @Override
    public EvaluationStudentDashboardResponse getStudentDashboard(Long studentId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        EvaluationStudentDashboardResponse response = new EvaluationStudentDashboardResponse();

        EvaluationStudentInfoResponse studentInfo = new EvaluationStudentInfoResponse();

        studentInfo.setId(student.getId());

        if (student.getUser() != null) {
            studentInfo.setFullName(
                    student.getUser().getFirstName() + " " +
                            student.getUser().getLastName()
            );
        }

        studentInfo.setStudentCode(String.valueOf(student.getId()));

        if (student.getStudentClass() != null) {
            studentInfo.setClassName(student.getStudentClass().getName());

            if (student.getStudentClass().getGrade() != null) {
                studentInfo.setGrade(student.getStudentClass().getGrade().getName());
            }
        }

        response.setStudent(studentInfo);
        response.setSummary(buildSummary(student));
        response.setSubjectGrades(buildSubjectGrades(student));
        response.setMonthlyScores(buildMonthlyScores(student));
        response.setAttendanceOverview(buildAttendanceOverview(student));
        response.setGradeDistribution(buildGradeDistribution(student));

        return response;
    }

}