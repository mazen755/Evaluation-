import { Component } from '@angular/core';
import { StudentsEvaluated } from '../students-evaluated/students-evaluated';
import { Information } from '../information/information';
import { YearsOfService } from '../years-of-service/years-of-service';
import { Input } from '@angular/core';

@Component({
  selector: 'app-section2',
  imports: [StudentsEvaluated, Information, YearsOfService],
  templateUrl: './section2.html',
  styleUrl: './section2.css',
})
export class Section2 {
  @Input() profile: any;
}
