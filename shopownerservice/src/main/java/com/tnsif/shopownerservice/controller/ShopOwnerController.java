package com.tnsif.shopownerservice.controller;

import com.tnsif.shopownerservice.entity.ShopOwner;
import com.tnsif.shopownerservice.repository.ShopOwnerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/shopowners")
public class ShopOwnerController {

    @Autowired
    private ShopOwnerRepository repository;

    // ✅ Get all shop owners
    @GetMapping
    public List<ShopOwner> getAllShopOwners() {
        return repository.findAll();
    }

    // ✅ Get shop owner by ID
    @GetMapping("/{id}")
    public Optional<ShopOwner> getShopOwnerById(@PathVariable Long id) {
        return repository.findById(id);
    }

    // ✅ Add new shop owner
    @PostMapping
    public ShopOwner createShopOwner(@RequestBody ShopOwner shopOwner) {
        return repository.save(shopOwner);
    }

    // ✅ Update existing shop owner
    @PutMapping("/{id}")
    public ShopOwner updateShopOwner(@PathVariable Long id, @RequestBody ShopOwner updatedOwner) {
        return repository.findById(id)
                .map(owner -> {
                    owner.setOwnerName(updatedOwner.getOwnerName());
                    owner.setShopName(updatedOwner.getShopName());
                    owner.setEmail(updatedOwner.getEmail());
                    owner.setPhoneNumber(updatedOwner.getPhoneNumber());
                    owner.setAddress(updatedOwner.getAddress());
                    owner.setGstNumber(updatedOwner.getGstNumber());
                    owner.setPassword(updatedOwner.getPassword());
                    return repository.save(owner);
                })
                .orElseGet(() -> {
                    updatedOwner.setId(id);
                    return repository.save(updatedOwner);
                });
    }

    // ✅ Delete shop owner by ID
    @DeleteMapping("/{id}")
    public String deleteShopOwner(@PathVariable Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return "Shop owner with ID " + id + " deleted successfully.";
        } else {
            return "Shop owner with ID " + id + " not found.";
        }
    }
}
