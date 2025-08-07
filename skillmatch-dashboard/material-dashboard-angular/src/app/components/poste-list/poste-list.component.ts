import { Component, OnInit } from '@angular/core';
import { PosteService, Poste } from '../../services/poste.service';

@Component({
  selector: 'app-poste-list',
  templateUrl: './poste-list.component.html',
})
export class PosteListComponent implements OnInit {
  postes: Poste[] = [];
  displayedColumns: string[] = ['id', 'titre', 'description', 'actions'];

  constructor(private posteService: PosteService) {}

  ngOnInit(): void {
    this.loadPostes();
  }

  loadPostes(): void {
    this.posteService.getAllPostes().subscribe((data) => {
      this.postes = data;
    });
  }

  deletePoste(id: string): void {
    if (confirm('Voulez-vous vraiment supprimer ce poste ?')) {
      this.posteService.deletePoste(id).subscribe(() => {
        this.loadPostes(); // recharge la liste après suppression
      });
    }
  }
}
