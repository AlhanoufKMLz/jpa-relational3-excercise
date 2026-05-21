package com.example.jparelationalexcercise.Service;

import com.example.jparelationalexcercise.Api.ApiException;
import com.example.jparelationalexcercise.DTO.IN.AddressDTOIN;
import com.example.jparelationalexcercise.DTO.OUT.AddressDTOOUT;
import com.example.jparelationalexcercise.Model.Address;
import com.example.jparelationalexcercise.Model.Teacher;
import com.example.jparelationalexcercise.Repository.AddressRepository;
import com.example.jparelationalexcercise.Repository.TeacherRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AddressService {

    private final ModelMapper modelMapper;
    private final AddressRepository addressRepository;
    private final TeacherRepository teacherRepository;


    //BASIC CRUD
    public List<AddressDTOOUT> getAllAddresses(){
        List<AddressDTOOUT> address = new ArrayList<>();
        for(Address a: addressRepository.findAll()){
            address.add(modelMapper.map(a, AddressDTOOUT.class));
        }
        return address;
    }

    public void addAddress(Integer teacherId, AddressDTOIN addressDTOIN){
        Teacher teacher = checkTeacher(teacherId);
        Address address = modelMapper.map(addressDTOIN, Address.class);
        address.setTeacher(teacher);
        addressRepository.save(address);
    }

    public void updateAddress(Integer id, AddressDTOIN addressDTOIN){
        Address oldAddress = checkAddress(id);

        oldAddress.setArea(addressDTOIN.getArea());
        oldAddress.setStreet(addressDTOIN.getStreet());
        oldAddress.setBuildingNumber(addressDTOIN.getBuildingNumber());

        addressRepository.save(oldAddress);
    }

    public void deleteAddress(Integer id) {
        Address address = checkAddress(id);

        Teacher teacher = address.getTeacher();
        teacher.setAddress(null);
        teacherRepository.save(teacher);
    }


    //HELPER METHODS
    private Teacher checkTeacher(Integer id){
        Teacher teacher = teacherRepository.findTeacherById(id);
        if(teacher == null) throw new ApiException("Teacher not found"); //check teacher

        return teacher;
    }

    private Address checkAddress(Integer id){
        Address address = addressRepository.findAddressById(id);
        if(address == null) throw new ApiException("Address profile not found"); //check address

        return address;
    }
}
