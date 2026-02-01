package service;

import exception.DataAccessException;
import exception.DuplicateIdException;
import exception.NotFoundException;
import exception.ValidationException;
import model.Customer;
import util.Validator;

import java.text.Collator;
import java.util.*;
import repository.CustomerRepository;

public class CustomerServiceImpl implements CustomerService {

    private final List<Customer> customers = new ArrayList<>();
    private final CustomerRepository repository;

    public CustomerServiceImpl(CustomerRepository repository) {
        this.repository = repository;
    }

    @Override
    public void load() throws DataAccessException {
        customers.clear();
        customers.addAll(repository.loadAll());
    }

    @Override
    public void save() throws DataAccessException {
        repository.saveAll(customers);
    }

    private void validateCustomer(Customer c) throws ValidationException {
        Validator.validateIdFormat(c.getId());
        Validator.validateFullName(c.getFullName());
        Validator.validateAge(c.getAge());
        Validator.validatePhone(c.getPhone());
        Validator.validateEmail(c.getEmail());
        Validator.validateAddress(c.getAddress());
        if (c.getType() == null) {
            throw new ValidationException("Loại khách hàng không được để trống.");
        }
    }

    private boolean existsId(String id) {
        for (Customer c : customers) {
            if (c.getId().equalsIgnoreCase(id)) return true;
        }
        return false;
    }

    @Override
    public void add(Customer customer) throws ValidationException, DuplicateIdException, DataAccessException {
        validateCustomer(customer);

        if (existsId(customer.getId())) {
            throw new DuplicateIdException("ID đã tồn tại. Vui lòng nhập ID khác.");
        }

        customers.add(customer);
        save(); // auto save
    }

    @Override
    public void update(Customer newCustomer) throws ValidationException, NotFoundException, DuplicateIdException, DataAccessException {
        validateCustomer(newCustomer);

        int idx = -1;
        for (int i = 0; i < customers.size(); i++) {
            if (customers.get(i).getId().equalsIgnoreCase(newCustomer.getId())) {
                idx = i;
                break;
            }
        }
        if (idx == -1) {
            throw new NotFoundException("Không tìm thấy khách hàng với ID: " + newCustomer.getId());
        }

        // Nếu đổi ID thì cần kiểm tra trùng (trường hợp update id - ở UI mình không cho đổi, nhưng vẫn check cho chắc)
        if (!customers.get(idx).getId().equalsIgnoreCase(newCustomer.getId()) && existsId(newCustomer.getId())) {
            throw new DuplicateIdException("ID mới bị trùng với khách hàng khác.");
        }

        customers.set(idx, newCustomer);
        save(); // auto save
    }

    @Override
    public void deleteById(String id) throws NotFoundException, DataAccessException {
        boolean removed = customers.removeIf(c -> c.getId().equalsIgnoreCase(id));
        if (!removed) {
            throw new NotFoundException("Không tìm thấy khách hàng với ID: " + id);
        }
        save(); // auto save
    }

    @Override
    public List<Customer> getAll() {
        return Collections.unmodifiableList(customers);
    }

    @Override
    public Customer findById(String id) throws NotFoundException {
        for (Customer c : customers) {
            if (c.getId().equalsIgnoreCase(id)) return c;
        }
        throw new NotFoundException("Không tìm thấy khách hàng với ID: " + id);
    }

    @Override
    public List<Customer> findByName(String keyword) {
        String k = keyword == null ? "" : keyword.trim().toLowerCase(Locale.ROOT);
        List<Customer> result = new ArrayList<>();
        for (Customer c : customers) {
            if (c.getFullName() != null && c.getFullName().toLowerCase(Locale.ROOT).contains(k)) {
                result.add(c);
            }
        }
        return result;
    }

    @Override
    public void sortByNameAsc() {
        final Collator viCollator = Collator.getInstance(new Locale("vi", "VN"));
        customers.sort((a, b) -> viCollator.compare(a.getFullName(), b.getFullName()));
    }

    @Override
    public void sortByAgeAsc() {
        customers.sort(Comparator.comparingInt(Customer::getAge));
    }
}
