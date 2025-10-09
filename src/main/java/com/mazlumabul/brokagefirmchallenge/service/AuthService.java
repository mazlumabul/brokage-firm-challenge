package com.mazlumabul.brokagefirmchallenge.service;

import com.mazlumabul.brokagefirmchallenge.configuration.JwtUtil;
import com.mazlumabul.brokagefirmchallenge.model.dto.request.LoginRequest;
import com.mazlumabul.brokagefirmchallenge.model.dto.response.LoginResponse;
import com.mazlumabul.brokagefirmchallenge.model.entity.Customer;
import com.mazlumabul.brokagefirmchallenge.repo.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private JwtUtil jwtUtil;

    public LoginResponse login(LoginRequest request) {
        Customer customer = customerRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid email or password"));

        if (!customer.getPassword().equals(request.getPassword())) {
            throw new RuntimeException("Invalid email or password");
        }

        String token = jwtUtil.generateToken(customer);
        return new LoginResponse(customer.getId(), customer.getName(), customer.getEmail(), customer.isAdmin(), token);
    }
}
