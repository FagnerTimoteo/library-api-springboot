package com.estudo.services;

import org.springframework.stereotype.Service;

import com.estudo.DTO.request.UserRequestDTO;
import com.estudo.entities.User;
import com.estudo.exception.UserNotFoundException;
import com.estudo.repository.UserRepository;

import jakarta.validation.Valid;

@Service
public class UserService {
	
	private UserRepository repository;

	public UserService (UserRepository repository) {
		this.repository = repository;
	}

	public User create(UserRequestDTO dto) {

		User user = new User();
		user.setName(dto.getName());
		
		return repository.save(user);
	}

	public User findById(Long id) {		
		return repository.findById(id)
				.orElseThrow(() -> new UserNotFoundException());
	}

	public User updateById(Long id, UserRequestDTO dto) {
        User user = repository.findById(id)
            .orElseThrow(() -> new UserNotFoundException());
        user.setName(dto.getName());
        return repository.save(user);
    }  

	public void deleteById(Long id) {
	    if (!repository.existsById(id)) {
	        throw new UserNotFoundException();
	    }
	    repository.deleteById(id);
	}
}
