import { TestBed } from '@angular/core/testing';

import { ShopOwnerService } from './shopowner.service';

describe('ShopOwner', () => {
  let service: ShopOwnerService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(ShopOwnerService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});