import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, ReactiveFormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { ProfileService } from '../../../ProfileService/ProfileService';

@Component({
  selector: 'app-form',
  standalone: true,
  imports: [ReactiveFormsModule],
  templateUrl: './form.html',
  styleUrl: './form.css',
})
export class Form implements OnInit {

  profileForm!: FormGroup;

  constructor(
    private fb: FormBuilder,
    private profileService: ProfileService,
    private router: Router
  ) {}

  ngOnInit(): void {

    this.profileForm = this.fb.group({
      fullName: [''],
      email: [''],
      phoneNumber: [''],
      address: ['']
    });

    this.profileService.getMyProfile().subscribe({
      next: (data: any) => {
        this.profileForm.patchValue(data);
      },
      error: (err: any) => {
        console.error(err);
      }
    });
  }

  saveProfile(): void {

    console.log('Data:', this.profileForm.value);

    this.profileService.updateMyProfile(this.profileForm.value).subscribe({
      next: (res: any) => {
        console.log('Updated:', res);
        alert('Profile updated successfully');
        this.router.navigate(['/profile']);
      },
      error: (err: any) => {
        console.error('Update Error:', err);
      }
    });
  }
}