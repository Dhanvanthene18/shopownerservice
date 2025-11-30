import { Component, signal, ViewEncapsulation } from '@angular/core';
import { NgForm } from '@angular/forms';
import { ShopOwnerService } from './shopowner.service';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { HttpClientModule } from '@angular/common/http';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CommonModule, FormsModule, HttpClientModule],
  templateUrl: './app.html',
  styleUrls: ['./app.css'],
  encapsulation: ViewEncapsulation.None
})
export class App {

  protected readonly title = signal('shopownerservice');

  // List
  shopOwners: any[] = [];

  // OBJECT FOR REGISTER
  shopOwner = {
    ownerName: '',
    shopName: '',
    email: '',
    phoneNumber: '',
    address: '',
    gstNumber: '',
    password: ''
  };

  // OBJECT FOR UPDATE
  shopOwnerToUpdate = {
    id: null as any,
    ownerName: '',
    shopName: '',
    email: '',
    phoneNumber: '',
    address: '',
    gstNumber: '',
    password: ''
  };

  constructor(private shopOwnerService: ShopOwnerService) {
    this.getShopOwners();
  }

  //  REGISTER
  register(form: NgForm) {
    this.shopOwnerService.addShopOwner(this.shopOwner).subscribe(
      () => {
        form.resetForm();
        this.getShopOwners();
      },
      (err: any) => console.error(err)
    );
  }

  //  GET ALL
  getShopOwners() {
    this.shopOwnerService.getShopOwners().subscribe(
      (resp: any) => {
        this.shopOwners = resp;
      },
      (err: any) => console.error(err)
    );
  }

  //  DELETE
  deleteShopOwner(owner: any) {
    this.shopOwnerService.deleteShopOwner(owner.id).subscribe(
      () => this.getShopOwners(),
      (err: any) => console.error(err)
    );
  }

  //  EDIT
  edit(owner: any) {
    this.shopOwnerToUpdate = { ...owner };
  }

  //  UPDATE
  updateShopOwner() {
    this.shopOwnerService.updateShopOwner(this.shopOwnerToUpdate).subscribe(
      () => this.getShopOwners(),
      (err: any) => console.error(err)
    );
  }
}