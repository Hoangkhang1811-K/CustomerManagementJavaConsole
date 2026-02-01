package repository;

import exception.DataAccessException;
import model.Customer;

import java.util.List;

public interface CustomerRepository {
    void saveAll(List<Customer> customers) throws DataAccessException;
    List<Customer> loadAll() throws DataAccessException;
}
