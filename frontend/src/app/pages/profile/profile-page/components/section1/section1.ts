import { Component } from '@angular/core';
import { RouterLink } from '@angular/router';
import { Input } from '@angular/core';
import { DatePipe } from '@angular/common';

@Component({
  selector: 'app-section1',
  imports: [RouterLink, DatePipe],
  templateUrl: './section1.html',
  styleUrl: './section1.css',
})
export class Section1 {
  @Input() profile: any;
}