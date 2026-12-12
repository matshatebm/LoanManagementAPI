package com.loanmanagement.loanmanagementapi.customer.service;

import com.loanmanagement.loanmanagementapi.customer.entity.Customer;
import com.loanmanagement.loanmanagementapi.customer.repository.CustomerRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.dao.DataIntegrityViolationException;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository)
    {
        this.customerRepository = customerRepository;
    }

    public List<Customer> getAllCustomers()
    {
        return customerRepository.findAll();
    }

    public Customer getCustomerById(Long id)
    {
        return customerRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer not found"));
    }

    public Customer createCustomer(Customer customer)
    {
        if(customerRepository.existsByIdNumber(customer.getIdNumber()))
        {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "A customer with this ID number already exists."
            );
        }

        try {
            return customerRepository.save(customer);
        } catch (DataIntegrityViolationException exception) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "A customer with this ID number already exists."
            );
        }
    }

    public Customer updateCustomer(Long id, Customer customerDetails)
    {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Customer not found"));

        if (customerRepository.existsByIdNumberAndIdNot(
                customerDetails.getIdNumber(), id)) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "A customer with this ID number already exists."
            );
        }

        customer.setFirstName(customerDetails.getFirstName());
        customer.setLastName(customerDetails.getLastName());
        customer.setPhoneNumber(customerDetails.getPhoneNumber());
        customer.setIdNumber(customerDetails.getIdNumber());
        customer.setEmail(customerDetails.getEmail());
        customer.setAddress(customerDetails.getAddress());

        try {
            return customerRepository.save(customer);
        } catch (DataIntegrityViolationException exception) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "A customer with this ID number already exists."
            );
        }
    }

    public void deleteCustomer(Long id)
    {
        customerRepository.deleteById(id);
    }


}
