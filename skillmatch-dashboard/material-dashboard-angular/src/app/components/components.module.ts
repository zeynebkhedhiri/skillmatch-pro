import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';

import { FooterComponent } from './footer/footer.component';
import { NavbarComponent } from './navbar/navbar.component';
import { SidebarComponent } from './sidebar/sidebar.component';
import { PosteListComponent } from './poste-list/poste-list.component';
import { MatCardModule } from '@angular/material/card';
import { MatTableModule } from '@angular/material/table';
import { PosteFormComponent } from './postes/poste-form/poste-form.component';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatButtonModule } from '@angular/material/button';

import { ReactiveFormsModule } from '@angular/forms';


@NgModule({
  imports: [
    CommonModule,
    RouterModule,
    MatCardModule,      // ✅ Ajouté ici
    MatTableModule, 
    ReactiveFormsModule,
    MatFormFieldModule,
    MatInputModule,
    MatButtonModule

  ],
  declarations: [
    FooterComponent,
    NavbarComponent,
    SidebarComponent,
    PosteListComponent,
    PosteFormComponent
  ],
  exports: [
    FooterComponent,
    NavbarComponent,
    SidebarComponent,
     PosteListComponent
  ]
})
export class ComponentsModule { }
