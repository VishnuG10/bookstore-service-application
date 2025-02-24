package com.books.bookstore.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.Length;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "Users")
public class User implements UserDetails {

	@Id
	@Email(regexp = "^[a-zA-z0-9_.-}]+@[a-zA-z0-9.-]+$", message = "Invalid email address")
	@NotBlank(message = "Email is required")
	@Column(unique = true, name = "Email")
	private String email;

	@NotBlank(message = "Name Is required")
	@Size(min = 2, max = 50, message = "Min 2 and Max 50 character allow")
	@Pattern(regexp = "^[a-zA-Z][a-zA-Z\\s]{0,50}[a-zA-Z]$", message = "Name must be in alphabets only")
	@Column(name = "Name7")
	private String name;

	@DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
	@Column(name = "dob")
	private LocalDate dateOfBirth;

	@NotBlank(message = "Password is required")
	@Length(min = 6, message = "Password must be at least 6 characters")
	@Pattern(regexp = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=])(?=\\S+$).{8,}$", message = "At least use 1 uppercase, 1 lowercase alphabet, 1 special symbol and 1 Number  ")
	@Column(name = "Password")
	private String password;

	@Column(name = "contactNo")
	@NotNull(message = "Phone number cannot be null")
	private long contactNo;

	@Column(name = "role")
	@NotBlank(message = "role should not be null or empty")
	private String role;

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		List<SimpleGrantedAuthority> authorities = new ArrayList<>();
		authorities.add(new SimpleGrantedAuthority("ROLE_" + role));
		return authorities;
	}

	@Override
	public String getPassword() {
		return password;
	}

	@Override
	public String getUsername() {
		return email;
	}

	@Override
	public boolean isAccountNonExpired() {
		return true;
	}

	@Override
	public boolean isAccountNonLocked() {
		return true;
	}

	@Override
	public boolean isCredentialsNonExpired() {
		return true;
	}

	@Override
	public boolean isEnabled() {
		return true;
	}
}