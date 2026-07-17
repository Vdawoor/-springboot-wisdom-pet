package com.example.wisdompet.services;

import com.example.wisdompet.data.entities.CustomerEntity;
import com.example.wisdompet.data.repositories.CustomerRepository;
import com.example.wisdompet.web.errors.NotFoundException;
import com.example.wisdompet.web.modals.Customer;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {
    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository){
        this.customerRepository = customerRepository;
    }

    public List<Customer> getAllCustomers(String filterEmailer){
        List<Customer> customers = new ArrayList<>();

        if(StringUtils.hasLength(filterEmailer)){
            CustomerEntity entity = this.customerRepository.findByEmail(filterEmailer);
            customers.add(this.translateDbToWeb(entity));
        } else {
            Iterable<CustomerEntity> entities = this.customerRepository.findAll();

            entities.forEach(entity -> {
                customers.add(this.translateDbToWeb(entity));
            });
        }
        return customers;
    }

    public Customer getCustomer(long id){
        Optional<CustomerEntity> optional = this.customerRepository.findById(id);
        if(optional.isEmpty()){
            throw new NotFoundException("customer not found with given id");
        }

        return this.translateDbToWeb(optional.get());
    }

    public Customer createOrUpdate(Customer customer){
        CustomerEntity entity = this.translateWebToDb(customer);
        entity = this.customerRepository.save(entity);

        return this.translateDbToWeb(entity);
    }

    private CustomerEntity translateWebToDb(Customer customer){
        CustomerEntity entity = new CustomerEntity();

        entity.setId(customer.getCustomerId());
        entity.setFirstName(customer.getFirstName());
        entity.setLastName(customer.getLastname());
        entity.setEmail(customer.getEmail());
        entity.setPhone(customer.getPhoneNumber());
        entity.setAddress(customer.getAddress());

        return entity;
    }

    private Customer translateDbToWeb(CustomerEntity entity){
        return new Customer(entity.getId(), entity.getFirstName(), entity.getLastName(), entity.getEmail(), entity.getPhone(), entity.getAddress());
    }
}
