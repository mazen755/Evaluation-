import { Component, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { HttpErrorResponse } from '@angular/common/http';
import { UserService } from '../settings/service/passwordService';

@Component({
  selector: 'app-change-password',
  standalone: true,
  imports: [FormsModule],
  templateUrl: './change-password.html',
  styleUrl: './change-password.css',
})
export class ChangePassword {

  currentPassword = signal('');
  newPassword = signal('');
  confirmPassword = signal('');

  constructor(private userService: UserService) { }

  save(): void {

    const request = {
      currentPassword: this.currentPassword(),
      newPassword: this.newPassword(),
      confirmPassword: this.confirmPassword(),
    };

    this.userService.changePassword(request).subscribe({
      next: (res) => {
        console.log(res);


        this.currentPassword.set('');
        this.newPassword.set('');
        this.confirmPassword.set('');

        this.successMessage.set('Password updated successfully ✅');

      },

      error: (err) => {
        console.log(err);

      }
    });
  }
  successMessage = signal('');


}