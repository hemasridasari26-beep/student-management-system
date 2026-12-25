package com.example.demo.service.serviceimple;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.demo.models.registration;
import com.example.demo.repository.registration_repository;
import com.example.demo.service.registration_service;
@Service
public class registration_serviceimple implements registration_service {
	final registration_repository repo;

	registration_serviceimple(registration_repository repo) {
		this.repo = repo;
	}
	@Override
	public String registration(com.example.demo.models.registration r) {
		repo.save(r);
		return "Successfully Inserted";
	}

	@Override
	public String registrations(List<com.example.demo.models.registration> re) {
		repo.saveAll(re);
		return "Successfully Inserted";
	}

	@Override
	public String deletebyid(Integer id) {
		repo.deleteById(id);
		return "Successfully Deleted:"+id;
	}

	@Override
	public String deletebyemail(String email) {
		repo.deleteByEmail(email);
		return "Successfully Deleted:"+email;
	}

	@Override
	public String deletebymobilenumber(Long mobilenumber) {
		repo.deleteByMobilenumber(mobilenumber);
		return "Successfully Deleted:"+mobilenumber;
	}

	@Override
	public String deletebyusername(String username) {
		repo.deleteByUsername(username);
		return "Successfully Deleted:"+username;
	}

	@Override
	public Optional<com.example.demo.models.registration> registrationdatabyid(Integer id) {
		return repo.findById(id);
	}

	@Override
	public com.example.demo.models.registration registrationbyemail(String email) {
		return repo.findByEmail(email);
	}

	@Override
	public com.example.demo.models.registration registrationdatabymobilenumber(Long mobilenumber) {
		return repo.findByMobilenumber(mobilenumber);
	}

	@Override
	public com.example.demo.models.registration registrationdatabyusername(String username) {
		return repo.findByUsername(username);
	}
	public List<registration>getalldetails(){
		return repo.findAll();
	}
}