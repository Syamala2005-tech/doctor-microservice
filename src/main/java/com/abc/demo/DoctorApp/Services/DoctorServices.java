package com.abc.demo.DoctorApp.Services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

import com.abc.demo.DoctorApp.Entity.DoctorEntity;
import com.abc.demo.DoctorApp.Repository.DoctorRepository;
import com.abc.demo.DoctorDTO.HospitalDTO;

@Service
public class DoctorServices {

    @Autowired
    DoctorRepository doctorrepo;
    @Autowired
    RestTemplate template;
//    @Autowired
//    WebClient webClient;

    public void createDoctor(DoctorEntity doctorDetails) {
        doctorrepo.save(doctorDetails);
    }

    public List<DoctorEntity> readAllDoctors() {
        return doctorrepo.findAll();
    }

   
    public ArrayList readParticularDoctor(int id) {
        DoctorEntity doctorInfo=doctorrepo.findById(id).get();
        int receivedHospitalID=doctorInfo.getHospitalId();
       RestTemplate template=new RestTemplate();
        HospitalDTO hospitalDetails=template.getForEntity("http://localhost:8080/hospital/"+receivedHospitalID, HospitalDTO.class).getBody();
//        HospitalDTO hospitalDetails=WebClient.create().get().uri("http://HospitalApp/hospital/read/"+receivedHospitalID).retrieve().bodyToMono(HospitalDTO.class).block();
        ArrayList allDetails=new ArrayList();
        allDetails.add(doctorInfo);
        allDetails.add(hospitalDetails);
        return allDetails;
        
    }
    
    public void deleteParticularDoctor(int id) {
        doctorrepo.deleteById(id);
    }
    
}