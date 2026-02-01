package repository;

import config.AppConfig;
import exception.DataAccessException;
import model.Customer;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

public class FileCustomerRepository implements CustomerRepository {

    private void ensureDataFileExists() throws IOException {
        Path folder = Paths.get(AppConfig.DATA_FOLDER);
        if (!Files.exists(folder)) {
            Files.createDirectories(folder);
        }
        Path file = Paths.get(AppConfig.DATA_FILE);
        if (!Files.exists(file)) {
            Files.createFile(file);
        }
    }

    @Override
    public void saveAll(List<Customer> customers) throws DataAccessException {
        try {
            ensureDataFileExists();
            Path file = Paths.get(AppConfig.DATA_FILE);
            try (BufferedWriter bw = Files.newBufferedWriter(file, StandardCharsets.UTF_8,
                    StandardOpenOption.TRUNCATE_EXISTING, StandardOpenOption.WRITE)) {
                for (Customer c : customers) {
                    bw.write(c.toPipeLine());
                    bw.newLine();
                }
            }
        } catch (IOException e) {
            throw new DataAccessException("Không thể ghi file dữ liệu.", e);
        }
    }

    @Override
    public List<Customer> loadAll() throws DataAccessException {
        try {
            ensureDataFileExists();
            Path file = Paths.get(AppConfig.DATA_FILE);
            List<Customer> customers = new ArrayList<>();
            try (BufferedReader br = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
                String line;
                while ((line = br.readLine()) != null) {
                    line = line.trim();
                    if (line.isEmpty()) continue;
                    try {
                        customers.add(Customer.fromPipeLine(line));
                    } catch (RuntimeException ex) {
                        // Skip bad line, continue loading others
                        System.out.println("Cảnh báo: bỏ qua dòng lỗi trong file: " + line);
                    }
                }
            }
            return customers;
        } catch (IOException e) {
            throw new DataAccessException("Không thể đọc file dữ liệu.", e);
        }
    }
}
