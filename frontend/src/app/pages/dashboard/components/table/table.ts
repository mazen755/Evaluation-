import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-table',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './table.html',
  styleUrls: ['./table.css']
})
export class Table{


  tableRows = [
    { grade: 'Grade 10', students: 47, score: 85 },
    { grade: 'Grade 11', students: 29, score: 78 },
    { grade: 'Grade 12', students: 38, score: 90 }
  ];

  view(grade: string) {
    console.log('View details for:', grade);

    alert(`Showing details for ${grade}`);
  }
}