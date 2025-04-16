package com.address_service.repository;

import com.address_service.addressEntity.AddressDetails;
import com.address_service.dto.ResposneDto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AddressRepo extends JpaRepository<AddressDetails, Integer> {
    AddressDetails findById(int id);
}
