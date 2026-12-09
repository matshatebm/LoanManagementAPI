package com.loanmanagement.loanmanagementapi.customer.repository;

import com.loanmanagement.loanmanagementapi.customer.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long>{
}
