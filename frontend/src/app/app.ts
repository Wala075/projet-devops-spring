import { Component, inject, signal } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-root',
  imports: [FormsModule],
  templateUrl: './app.html',
  styleUrl: './app.css',
})
export class App {
  private http = inject(HttpClient);

  resources = ['clients', 'vehicules', 'agences', 'reservations', 'contrats',
               'paiements', 'equipements', 'maintenances', 'employes'];
  current = signal('clients');
  rows = signal<any[]>([]);
  columns = signal<string[]>([]);
  error = signal('');
  newJson = '{}';

  constructor() { this.load(); }

  select(r: string) { this.current.set(r); this.load(); }

  load() {
    this.error.set('');
    this.http.get<any[]>(`/api/${this.current()}`).subscribe({
      next: (d) => {
        this.rows.set(d);
        this.columns.set(d.length ? Object.keys(d[0]) : []);
      },
      error: (e) => this.error.set(e.message),
    });
  }

  add() {
    try {
      const body = JSON.parse(this.newJson);
      this.http.post(`/api/${this.current()}/add`, body).subscribe({
        next: () => this.load(),
        error: (e) => this.error.set(e.message),
      });
    } catch { this.error.set('JSON invalide'); }
  }

  remove(row: any) {
    const id = row.id ?? row[this.columns()[0]];
    this.http.delete(`/api/${this.current()}/${id}`).subscribe({
      next: () => this.load(),
      error: (e) => this.error.set(e.message),
    });
  }

  cell(v: any) { return typeof v === 'object' && v !== null ? JSON.stringify(v) : v; }
}
