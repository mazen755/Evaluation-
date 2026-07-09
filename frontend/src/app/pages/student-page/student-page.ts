import { Component, OnInit } from '@angular/core';
import { Nav } from '../../components/nav/nav';
import { Card } from './components/card/card';
import { ChartsMonthly } from './components/chart-monthly/chart-monthly';
import { ChartsOverview } from './components/chart-overview/chart-overview';
import { Header } from './components/header/header';
import { Sidebar } from '../../components/sidebar/sidebar';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { SubjectGrade } from "./components/subjects-grade/subjects-grade";
import { StudentService } from './service/student-service';

@Component({
  selector: 'app-student-page',
  standalone: true,
  imports: [
    Card,
    ChartsMonthly,
    ChartsOverview,
    Header,
    Nav,
    Sidebar,
    CommonModule,
    FormsModule,
    SubjectGrade
  ],
  templateUrl: './student-page.html',
  styleUrl: './student-page.css',
})
export class StudentPage implements OnInit {

  dashboard: any;
  student: any = null;

  constructor(private studentService: StudentService) { }

  ngOnInit(): void {
    
    this.studentService.getStudentDashboard(2).subscribe({
      next: (data) => {
        console.log(data);

        this.dashboard = data;
        this.student = data.student;
      },
      error: (err) => console.error(err)
    });
  }
  
}
