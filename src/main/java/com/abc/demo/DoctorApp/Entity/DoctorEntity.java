package com.abc.demo.DoctorApp.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "doctors")
public class DoctorEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@NotBlank
	@Size(
			min=3,
			max=50,
			message="please enter above 3 characters"+"entered value is out of range"
		  )
	private String doctorName;
	

	
	@Min(value=25, message="min age is 25")
	@Max(value=60, message="maximun age is 60")
	private int doctorAge;
	
	@NotBlank
	private String speciality;
	
	
	@Min(value=10000,message=" don't lie")
	private int salary;
	
	private int hospitalId;

	public DoctorEntity(int id,
			@NotBlank @Size(min = 3, max = 50, message = "please enter above 3 charactersentered value is out of range") String doctorName,
			@Min(value = 25, message = "min age is 25") @Max(value = 60, message = "maximun age is 60") int doctorAge,
			@NotBlank String speciality, @Min(value = 10000, message = " don't lie") int salary, int hospitalId) {
		super();
		this.id = id;
		this.doctorName = doctorName;
		this.doctorAge = doctorAge;
		this.speciality = speciality;
		this.salary = salary;
		this.hospitalId = hospitalId;
	}

	public DoctorEntity() {
		super();
		// TODO Auto-generated constructor stub
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getDoctorName() {
		return doctorName;
	}

	public void setDoctorName(String doctorName) {
		this.doctorName = doctorName;
	}

	public int getDoctorAge() {
		return doctorAge;
	}

	public void setDoctorAge(int doctorAge) {
		this.doctorAge = doctorAge;
	}

	public String getSpeciality() {
		return speciality;
	}

	public void setSpeciality(String speciality) {
		this.speciality = speciality;
	}

	public int getSalary() {
		return salary;
	}

	public void setSalary(int salary) {
		this.salary = salary;
	}

	public int getHospitalId() {
		return hospitalId;
	}

	public void setHospitalId(int hospitalId) {
		this.hospitalId = hospitalId;
	}

	
}
