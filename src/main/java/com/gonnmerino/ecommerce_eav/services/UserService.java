package com.gonnmerino.ecommerce_eav.services;

import com.gonnmerino.ecommerce_eav.dtos.RegisterUserDTO;
import com.gonnmerino.ecommerce_eav.dtos.UserFormDTO;
import com.gonnmerino.ecommerce_eav.models.Category;
import com.gonnmerino.ecommerce_eav.models.Role;
import com.gonnmerino.ecommerce_eav.models.User;
import com.gonnmerino.ecommerce_eav.models.UserRole;
import com.gonnmerino.ecommerce_eav.repositories.RoleRepository;
import com.gonnmerino.ecommerce_eav.repositories.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {

  @Autowired
  private UserRepository userRepository;

  @Autowired
  private RoleRepository roleRepository;

  @Autowired
  private PasswordEncoder passwordEncoder;

  @Transactional
  public void registerUser(RegisterUserDTO dto) {
    if (userRepository.existsByEmail(dto.getEmail())) {
      throw new IllegalArgumentException("El email ya se encuentra registrado.");
    }

    User user = new User();
    user.setName(dto.getName());
    user.setEmail(dto.getEmail());
    user.setPassword(passwordEncoder.encode(dto.getPassword()));
    user.setShippingAddress(dto.getShippingAddress());
    user.setPhoneNumber(dto.getPhoneNumber());
    user.setActive(true);

    Role defaultRole = roleRepository.findByName("ROLE_USER")
      .orElseThrow(() -> new RuntimeException("Rol por defecto no encontrado"));

    UserRole userRole = new UserRole();
    userRole.setUser(user);
    userRole.setRole(defaultRole);

    user.getUsersRole().add(userRole);

    userRepository.save(user);
  }
  @Transactional(readOnly = true)
  public Page<UserFormDTO> getPaginatedUserDtos(Pageable pageable) {
    Page<User> usersPage = userRepository.findAll(pageable);
    return usersPage.map(this::convertToFormDTO);
  }

  private UserFormDTO convertToFormDTO(User user) {
    UserFormDTO dto = new UserFormDTO();
    dto.setId(user.getId());
    dto.setName(user.getName());
    dto.setEmail(user.getEmail());
    dto.setPhoneNumber(user.getPhoneNumber());
    dto.setShippingAddress(user.getShippingAddress());
    dto.setActive(user.getActive());

    if (user.getUsersRole() != null && !user.getUsersRole().isEmpty()) {
      Role mainRole = user.getUsersRole().get(0).getRole();
      dto.setRole(mainRole != null ? mainRole.getName() : "ROLE_USER");
    } else {
      dto.setRole("ROLE_USER");
    }

    return dto;
  }

  @Transactional
  public void delete(Long id){
    User user = userRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Esta id de usuario no existe!"));
    userRepository.delete(user);
  }
  @Transactional
  public void toggleActive(Long id){
    User user = userRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Esta id de usuario no existe!"));
    user.setActive(!user.getActive());
  }

  @Transactional
  public void updateUserRole(Long userId, String roleName) {
    User user = userRepository.findById(userId)
      .orElseThrow(() -> new EntityNotFoundException("Usuario no encontrado con ID: " + userId));

    Role role = roleRepository.findByName(roleName)
      .orElseThrow(() -> new EntityNotFoundException("El rol '" + roleName + "' no existe."));

    if (user.getUsersRole() != null && !user.getUsersRole().isEmpty()) {
      UserRole userRole = user.getUsersRole().get(0);
      userRole.setRole(role);
    } else {
      UserRole userRole = new UserRole();
      userRole.setUser(user);
      userRole.setRole(role);
      user.getUsersRole().add(userRole);
    }

    userRepository.save(user);
  }

  @Transactional(readOnly = true)
  public UserFormDTO getUserDtoById(Long id) {
    User user = userRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Usuario no encontrado: " + id));

    UserFormDTO dto = new UserFormDTO();
    dto.setId(user.getId());
    dto.setName(user.getName());
    dto.setEmail(user.getEmail());
    String roleName = !user.getUsersRole().isEmpty() ? user.getUsersRole().get(0).getRole().getName() : "ROLE_USER";

    dto.setRole(roleName);

    return dto;
  }
}
