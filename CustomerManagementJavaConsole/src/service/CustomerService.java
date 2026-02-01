package service;

import exception.DataAccessException;
import exception.DuplicateIdException;
import exception.NotFoundException;
import exception.ValidationException;
import model.Customer;

import java.util.List;

public interface CustomerService {
    void load() throws DataAccessException;
    void save() throws DataAccessException;

    void add(Customer customer) throws ValidationException, DuplicateIdException, DataAccessException;

    void update(Customer newCustomer) throws ValidationException, NotFoundException, DuplicateIdException, DataAccessException;

    void deleteById(String id) throws NotFoundException, DataAccessException;

    List<Customer> getAll();

    Customer findById(String id) throws NotFoundException;

    List<Customer> findByName(String keyword);

    void sortByNameAsc();
    void sortByAgeAsc();
}
