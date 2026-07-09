import { Component, OnInit } from '@angular/core';
import { Section1 } from './components/section1/section1';
import { Section2 } from './components/section2/section2';
import { ProfileService } from '../ProfileService/ProfileService';
import { Sidebar } from '../../../components/sidebar/sidebar';
import { Nav } from '../../../components/nav/nav';
import { NgIf } from '@angular/common';

@Component({
  selector: 'app-profile-page',
  standalone: true,
  imports: [Sidebar, Nav, Section1, Section2, NgIf],
  templateUrl: './profile-page.html',
  styleUrl: './profile-page.css'
})
export class ProfilePage implements OnInit {

  profile: any;

  constructor(private profileService: ProfileService) {}

  ngOnInit(): void {
    this.profileService.getMyProfile().subscribe({
      next: (data: any) => {
        this.profile = data;
      },
      error: (err: any) => {
        console.error('Error loading profile:', err);
      }
    });
  }
}