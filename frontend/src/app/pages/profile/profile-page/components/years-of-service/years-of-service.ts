import { Component, Input } from '@angular/core';

@Component({
  selector: 'app-years-of-service',
  standalone: true,
  templateUrl: './years-of-service.html',
  styleUrl: './years-of-service.css',
})
export class YearsOfService {
    @Input() profile: any;
}
