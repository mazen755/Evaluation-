import { Component, Input } from '@angular/core';

@Component({
  selector: 'app-students-evaluated',
  standalone: true,
  templateUrl: './students-evaluated.html',
  styleUrl: './students-evaluated.css',
})
export class StudentsEvaluated {
    @Input() profile: any;
}
