package com.address_service.service;

import com.address_service.addressEntity.AddressDetails;
import com.address_service.dto.ResposneDto;
import org.springframework.stereotype.Service;

@Service
public interface AddressService {

    ResposneDto addressById(int id);
}
