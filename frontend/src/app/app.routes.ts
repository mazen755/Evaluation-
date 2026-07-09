import { Routes } from '@angular/router';
import { Login } from './pages/login/login';
import { AuthLayout } from './layouts/auth-layout/auth-layout';
import { DashboardLayout } from './layouts/dashboard-layout/dashboard-layout';

export const routes: Routes = [
  {
    path: '',
    component: AuthLayout,
    children: [
        {
            path: "login",
            component:Login
        },
        {
            path: "",
            component:Login
        }
    ]
  },
  {
    path: "",
    component: DashboardLayout,
    children: [
        {
            path: "dashboard",
            loadComponent: () => import("../app/pages/dashboard/dashboard").then(c => c.Dashboard)
        },
        {
            path: "profile",
            loadComponent: () => import("../app/pages/profile/profile-page/profile-page").then(c => c.ProfilePage)
        },
        {
            path: "profile/edit-profile",
            loadComponent: () => import("../app/pages/profile/edit-profile/edit-profile").then(c => c.EditProfile)
        },
        {
          path:"students",
          loadComponent: () => import("../app/pages/student-page/student-page").then(c => c.StudentPage)
        },
        {
          path:"settings",
          loadComponent: () => import("../app/pages/settings/settings").then(c => c.Settings)
        },
        {
          path:"settings/change-password",
          loadComponent: () => import("../app/pages/change-password/change-password").then(c => c.ChangePassword)
        },
    ]
  }
];