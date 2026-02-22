package com.estudo.services;

import org.springframework.stereotype.Service;

import com.estudo.DTO.request.UserRequestDTO;
import com.estudo.entity.User;
import com.estudo.exception.UserNotFoundException;
import com.estudo.repository.UserRepository;

@Service
public class UserService {
	
	private UserRepository repository;
	
	public UserService (UserRepository repository) {
		this.repository = repository;
	}

	public User findById(Long id) {		
		return repository.findById(id)
				.orElseThrow(() -> new UserNotFoundException());
	}
	
	public User create(UserRequestDTO dto) {
		
		User user = new User();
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
