import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface Poste {
  id?: string; // ID optionnel pour création
  titre: string;
  description: string;
  exigences?: string; // si tu veux le champ
}

@Injectable({
  providedIn: 'root'
})
export class PosteService {
  private baseUrl = 'http://localhost:8080/api/admin/postes'; // endpoint backend sécurisé par rôle ADMIN

  constructor(private http: HttpClient) {}

  getAllPostes(): Observable<Poste[]> {
    return this.http.get<Poste[]>(this.baseUrl);
  }


getPostesCount(): Observable<number> {
  return this.http.get<number>('http://localhost:8080/api/admin/postes/count');
}



  getPosteById(id: string): Observable<Poste> {
    return this.http.get<Poste>(`${this.baseUrl}/${id}`);
  }

  createPoste(poste: Poste): Observable<Poste> {
    return this.http.post<Poste>(this.baseUrl, poste);
  }

  updatePoste(id: string, poste: Poste): Observable<Poste> {
    return this.http.put<Poste>(`${this.baseUrl}/${id}`, poste);
  }

  deletePoste(id: string): Observable<void> {
    return this.http.delete<void>(`${this.baseUrl}/${id}`);
  }
}
