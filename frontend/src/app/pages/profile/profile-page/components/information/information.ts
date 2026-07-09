import { Component, Input } from '@angular/core';

@Component({
  selector: 'app-information',
  standalone: true,
  templateUrl: './information.html',
  styleUrl: './information.css',
})
export class Information {
    @Input() profile: any;
}
