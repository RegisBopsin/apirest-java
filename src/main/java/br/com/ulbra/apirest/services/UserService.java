package br.com.ulbra.apirest.services;

import br.com.ulbra.apirest.dto.UserDTO;
import br.com.ulbra.apirest.entities.UserEntity;
import br.com.ulbra.apirest.repositories.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserDTO getUser(Long id) {
        UserEntity user = this.userRepository.findById(id).orElseThrow();
        return new UserDTO(user.getId(), user.getName(), user.getEmail());
    }

    public Page<UserDTO> getUsers(Pageable pageable) {
        return this.userRepository.findAll(pageable)
                .map(item -> new UserDTO(item.getId(), item.getName(), item.getEmail()));
    }

    public UserEntity createUser(UserEntity user) {
        return this.userRepository.save(user);
    }

    public void deleteUser(Long id) {
        UserEntity user = this.userRepository.findById(id).orElseThrow();
        this.userRepository.delete(user);
    }
}
