import { Component } from '@angular/core';
import { Sidebar } from "../../components/sidebar/sidebar";
import { RouterOutlet } from "@angular/router";
import { Nav } from "../../components/nav/nav";

@Component({
  selector: 'app-dashboard-layout',
  imports: [Sidebar, RouterOutlet, Nav],
  templateUrl: './dashboard-layout.html',
  styleUrl: './dashboard-layout.css',
})
export class DashboardLayout {}
