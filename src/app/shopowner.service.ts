import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class ShopOwnerService {

  private http = inject(HttpClient);
  private API = 'http://localhost:8080/api/shopowners';

  addShopOwner(data: any): Observable<any> {
    return this.http.post(this.API, data);
  }

  getShopOwners(): Observable<any> {
    return this.http.get(this.API);
  }

  getShopOwnerById(id: number): Observable<any> {
    return this.http.get(`${this.API}/${id}`);
  }

  updateShopOwner(data: any): Observable<any> {
    return this.http.put(`${this.API}/${data.id}`, data);
  }

  deleteShopOwner(id: number): Observable<any> {
    return this.http.delete(`${this.API}/${id}`);
  }
}
