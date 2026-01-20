package com.eatm.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import com.eatm.entity.Address;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

@Component
public class AddressDao {

    @Autowired
    private EntityManager entityManager;

    @Autowired
    private EntityTransaction entityTransaction;

    // Save Address
    public Address saveAddress(Address address) {
        entityTransaction.begin();
        entityManager.persist(address);
        entityTransaction.commit();
        return address;
    }

    // Get Address by Id
    public Address getAddressById(int id) {
        return entityManager.find(Address.class, id);
    }

    // Update Address
    public Address updateAddress(Address address) {
        entityTransaction.begin();
        Address updated = entityManager.merge(address);
        entityTransaction.commit();
        return updated;
    }

    // Delete Address
    public boolean deleteAddress(int id) {
        Address address = entityManager.find(Address.class, id);
        if (address != null) {
            entityTransaction.begin();
            entityManager.remove(address);
            entityTransaction.commit();
            return true;
        }
        return false;
    }
}
