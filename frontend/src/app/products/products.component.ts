import {Component, OnInit} from '@angular/core';
import {HttpClient} from '@angular/common/http';
import {CurrencyPipe, NgForOf, NgIf} from '@angular/common';

@Component({
  selector: 'app-products',
  imports: [
    NgForOf,
    NgIf,
    CurrencyPipe
  ],
  templateUrl: './products.component.html',
  styleUrl: './products.component.css'
})
export class ProductsComponent implements OnInit{
  products: any;

  constructor(
    private http: HttpClient
  ) {}

  ngOnInit(): void {
    this.http.get('http://localhost:8888/inventory-service/api/products')
      .subscribe({
        next: (data) => {
          this.products = data;
        },
        error: (error) => {
          console.error('Error fetching products:', error);
        }
      });
    }


}
