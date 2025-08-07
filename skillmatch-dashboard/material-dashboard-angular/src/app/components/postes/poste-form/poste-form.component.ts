import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { Poste, PosteService } from '../../../services/poste.service';

import { FormBuilder, FormGroup, Validators } from '@angular/forms';

@Component({
  selector: 'app-poste-form',
  templateUrl: './poste-form.component.html',
   // ajoute si tu as ce fichier
})
export class PosteFormComponent implements OnInit {
  posteForm!: FormGroup;
  isEditMode = false;
  posteId!: string | null;

  constructor(
    private fb: FormBuilder,
    private posteService: PosteService,
    private route: ActivatedRoute,
    private router: Router
  ) {}

  ngOnInit(): void {
    this.posteForm = this.fb.group({
      titre: ['', Validators.required],
      description: ['', Validators.required],
      exigences: ['']
    });

    this.posteId = this.route.snapshot.paramMap.get('id');
    this.isEditMode = !!this.posteId;

    if (this.isEditMode && this.posteId) {
      this.posteService.getPosteById(this.posteId).subscribe((poste) => {
        this.posteForm.patchValue(poste);
      });
    }
  }

  onSubmit(): void {
    if (this.posteForm.invalid) return;

    const poste: Poste = this.posteForm.value;

    if (this.isEditMode && this.posteId) {
      this.posteService.updatePoste(this.posteId, poste).subscribe(() => {
        this.router.navigate(['/postes']);
      });
    } else {
      this.posteService.createPoste(poste).subscribe(() => {
        this.router.navigate(['/postes']);
      });
    }
  }
}
