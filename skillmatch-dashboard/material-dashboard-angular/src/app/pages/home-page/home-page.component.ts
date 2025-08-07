import { Component } from '@angular/core';

@Component({
  selector: 'app-home-page',
  templateUrl: './home-page.component.html',
  styleUrls: ['./home-page.component.scss']
})
export class HomePageComponent {
  staffMembers = [
    {
      name: 'Amira Bensalem',
      role: 'CEO',
   
    },
    {
      name: 'Walid Bouzid',
      role: 'CTO',
      
    },
    {
      name: 'Faten Jouini',
      role: 'HR Manager',
    },
    {
      name: 'Oussama Chater',
      role: 'Lead Developer',
     
    }
  ];
}
