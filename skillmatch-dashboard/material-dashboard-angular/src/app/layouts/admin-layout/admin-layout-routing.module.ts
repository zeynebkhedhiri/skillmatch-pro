// admin-layout-routing.module.ts
import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';

import { DashboardComponent } from '../../dashboard/dashboard.component';
import { UserProfileComponent } from '../../user-profile/user-profile.component';
import { PosteListComponent } from '../../components/poste-list/poste-list.component';
import { PosteFormComponent } from '../../components/postes/poste-form/poste-form.component';

const AdminLayoutRoutes: Routes = [
  { path: 'dashboard', component: DashboardComponent },
  { path: 'user-profile', component: UserProfileComponent },
  { path: 'postes', component: PosteListComponent },
  { path: 'postes/add', component: PosteFormComponent }
];

@NgModule({
  imports: [RouterModule.forChild(AdminLayoutRoutes)],
  exports: [RouterModule]
})
export class AdminLayoutRoutingModule {}

// ✅ Il faut absolument exporter cette constante :
export { AdminLayoutRoutes };
