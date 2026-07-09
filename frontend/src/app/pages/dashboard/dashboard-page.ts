import { Component } from '@angular/core';
import { Sidebar } from "../../components/sidebar/sidebar";
import { Nav } from "../../components/nav/nav";
import { Table } from "../dashboard/components/table/table";
import { Pie } from "../dashboard/components/pie/pie";
import { ChartComponent } from "../dashboard/components/chart/chart";
import { Cards } from "../dashboard/components/cards/cards";

@Component({
  selector: 'app-dashboard-page',
  templateUrl: './dashboard-page.html',
  styleUrls: ['./dashboard-page.css'],
  imports: [Table, Pie, ChartComponent, Cards, Nav, Sidebar],
})
export class DashboardPage {
  pageName: string = "Dash board";
}
