package com.abc.demo.DoctorApp.Controller;

import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.abc.demo.DoctorApp.Entity.DoctorEntity;
import com.abc.demo.DoctorApp.Services.DoctorServices;
import com.abc.demo.DoctorDTO.DoctorDTO;

@RestController
@RequestMapping("/doctor")
public class DoctorController {

    @Autowired
    DoctorServices doctorService;
    DoctorDTO DoctorDTO;

    // CREATE
    @PostMapping("/create")
    public void recieveData(@RequestBody DoctorEntity doctorDetails) {
        doctorService.createDoctor(doctorDetails);
    }

    // READ ALL
    @GetMapping("/all")
    public List<DoctorEntity> getAllDoctors() {
        return doctorService.readAllDoctors();
    }

    // READ PARTICULAR
    @GetMapping("/{id}")
    public ArrayList getDoctorById(@PathVariable int id) {
        return doctorService.readParticularDoctor(id);
    }

    // DELETE PARTICULAR
    @DeleteMapping("/{id}")
    public String deleteDoctor(@PathVariable int id) {
        doctorService.deleteParticularDoctor(id);
        return "Doctor deleted successfully";
    }
}