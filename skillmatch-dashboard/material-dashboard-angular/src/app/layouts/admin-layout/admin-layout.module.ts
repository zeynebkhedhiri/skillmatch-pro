import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';

import { AdminLayoutRoutes } from './admin-layout-routing.module';
import { ComponentsModule } from 'app/components/components.module';



@NgModule({
  imports: [
    CommonModule,
    RouterModule.forChild(AdminLayoutRoutes),
    ComponentsModule // ✅ Pour utiliser Footer, Navbar, Sidebar, PosteList, etc.
  ],
  declarations: [
    // ❌ Aucun composant ici si tous sont déjà dans ComponentsModule
  ]
})
export class AdminLayoutModule { }
