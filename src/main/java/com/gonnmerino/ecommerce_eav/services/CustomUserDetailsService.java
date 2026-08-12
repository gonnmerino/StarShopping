package com.gonnmerino.ecommerce_eav.services;

import com.gonnmerino.ecommerce_eav.models.User;
import com.gonnmerino.ecommerce_eav.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.stream.Collectors;

@Service
public class CustomUserDetailsService implements UserDetailsService, AuthenticationProvider {

  @Autowired
  private UserRepository userRepository;

  @Autowired
  @Lazy
  private PasswordEncoder passwordEncoder;

  @Override
  public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
    User user = userRepository.findByEmail(email)
      .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado con email: " + email));

    Set<GrantedAuthority> authorities = user.getUsersRole().stream()
      .map(userRole -> new SimpleGrantedAuthority(userRole.getRole().getName()))
      .collect(Collectors.toSet());

    return new org.springframework.security.core.userdetails.User(
      user.getEmail(),
      user.getPassword(),
      user.getActive(),
      true, true, true,
      authorities
    );
  }

  @Override
  public Authentication authenticate(Authentication authentication) throws AuthenticationException {
    String email = authentication.getName();
    String rawPassword = authentication.getCredentials().toString();

    UserDetails userDetails = loadUserByUsername(email);

    if (!passwordEncoder.matches(rawPassword, userDetails.getPassword())) {
      throw new BadCredentialsException("Contraseña incorrecta");
    }

    return new UsernamePasswordAuthenticationToken(
      userDetails,
      userDetails.getPassword(),
      userDetails.getAuthorities()
    );
  }

  @Override
  public boolean supports(Class<?> authentication) {
    return UsernamePasswordAuthenticationToken.class.isAssignableFrom(authentication);
  }
}