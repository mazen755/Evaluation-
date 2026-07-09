import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';

@Injectable({
  providedIn: 'root'
})
export class ProfileService {

  private apiUrl = 'http://localhost:8080/profile';

  constructor(private http: HttpClient) {}

  getMyProfile() {
    return this.http.get(`${this.apiUrl}/me`);
  }

  updateMyProfile(profile: any) {
    return this.http.put(`${this.apiUrl}/me`, profile);
  }

}