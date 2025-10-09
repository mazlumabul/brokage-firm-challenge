package com.mazlumabul.brokagefirmchallenge.loader;

import com.mazlumabul.brokagefirmchallenge.model.entity.Customer;
import com.mazlumabul.brokagefirmchallenge.repo.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class Loader implements CommandLineRunner {

    private final CustomerRepository customerRepository;

    @Override
    public void run(String... args) throws Exception {
        Customer customer1 = Customer.builder()
                .name("Mazlum Abul")
                .email("mazlum@abul.com")
                .password("123456")
                .isAdmin(false)
                .build();

        Customer customer2 = Customer.builder()
                .name("Admin User")
                .email("admin@example.com")
                .password("admin")
                .isAdmin(true)
                .build();

        Customer customer3 = Customer.builder()
                .name("John Doe")
                .email("john@example.com")
                .password("123456")
                .isAdmin(false)
                .build();

        customerRepository.saveAll(List.of(customer1, customer2,customer3));
    }

}
