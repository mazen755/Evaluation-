import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';

@Injectable({
  providedIn: 'root',
})
export class StudentService {

  private apiUrl = 'http://localhost:8080/api/evaluator';

  constructor(private http: HttpClient) {}

  getStudentDashboard(studentId: number) {
    return this.http.get<any>(`${this.apiUrl}/students/${studentId}`);
  }
  
  // مؤقتًا عشان باقي الـ Components متكسرش
  getGrades() {
    return this.getStudentDashboard(1);
  }

}