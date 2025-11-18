package com.tnsif.shopownerservice.service;

import com.tnsif.shopownerservice.entity.ShopOwner;
import java.util.List;
import java.util.Optional;

public interface ShopOwnerService {

    // Get all shop owners
    List<ShopOwner> getAllShopOwners();

    // Get a specific shop owner by ID
    Optional<ShopOwner> getShopOwnerById(Long id);

    // Add a new shop owner
    ShopOwner createShopOwner(ShopOwner shopOwner);

    // Update existing shop owner
    ShopOwner updateShopOwner(Long id, ShopOwner shopOwner);

    // Delete a shop owner by ID
    String deleteShopOwner(Long id);
}
