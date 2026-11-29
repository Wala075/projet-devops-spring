import { Component, inject, signal } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { JsonPipe } from '@angular/common';

@Component({
  selector: 'app-root',
  imports: [JsonPipe],
  templateUrl: './app.html',
})
export class App {
  private http = inject(HttpClient);
  data = signal<unknown>(null);
  error = signal('');

  constructor() {
    this.http.get('/api/clients').subscribe({
      next: (d) => this.data.set(d),
      error: (e) => this.error.set(e.message),
    });
  }
}
