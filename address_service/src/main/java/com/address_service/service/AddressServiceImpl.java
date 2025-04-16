package com.address_service.service;

import com.address_service.addressEntity.AddressDetails;
import com.address_service.dto.AddressDto;
import com.address_service.dto.ResposneDto;
import com.address_service.repository.AddressRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AddressServiceImpl implements AddressService{

    @Autowired
    AddressRepo addressRepo;

    @Override
    public ResposneDto addressById(int id) {

        AddressDetails addressDetails = addressRepo.findById(id);
        return ResposneDto.getResponse("","");
    }
}
