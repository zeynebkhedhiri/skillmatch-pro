import { Component, OnInit } from '@angular/core';
import { PosteService } from '../services/poste.service'; // adapte ce chemin si besoin

@Component({
  selector: 'app-dashboard',
  templateUrl: './dashboard.component.html'
})
export class DashboardComponent implements OnInit {

  totalPostes: number = 0;
  postes: any[] = [];

  constructor(private posteService: PosteService) {}

  ngOnInit(): void {
    this.posteService.getAllPostes().subscribe((data) => {
      this.postes = data;
      this.totalPostes = data.length;
    });
  }
}
