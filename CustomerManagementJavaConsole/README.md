# Customer Management - Java Console (Thuần Java)

Project Java Console quản lý khách hàng, đáp ứng yêu cầu:
- OOP, Access modifier, static method/property
- Kế thừa (abstract class) & Interface
- Custom Exception
- Collection (List/ArrayList)
- CRUD (Create/Read/Update/Delete)
- Tìm kiếm & Sắp xếp (Tên/Tuổi)
- Validate dữ liệu (Regex) + nhập sai cho nhập lại
- Đọc/Ghi file (lưu dữ liệu dạng `|`)

## 1) Cấu trúc thư mục

```
CustomerManagementJavaConsole/
  data/
    customers.db
  src/
    app/
    config/
    exception/
    model/
    repository/
    service/
    util/
```

## 2) Yêu cầu môi trường
- JDK 8+ (khuyến nghị JDK 17)

## 3) Cách chạy (không dùng Maven/Gradle)

### Windows (PowerShell)
```powershell
cd CustomerManagementJavaConsole
javac -encoding UTF-8 -d out (Get-ChildItem -Recurse -Filter *.java | % FullName)
java -cp out app.Main
```

### macOS / Linux (bash)
```bash
cd CustomerManagementJavaConsole
find src -name "*.java" > sources.txt
javac -encoding UTF-8 -d out @sources.txt
java -cp out app.Main
```

## 4) Format dữ liệu file
Dữ liệu lưu ở: `data/customers.db`

Mỗi dòng:
```
id|fullName|age|phone|email|address|type
```

Ví dụ:
```
C001|Nguyễn Văn A|25|0912345678|a@gmail.com|Quận 1, TP.HCM|REGULAR
```

## 5) Quy tắc validate
- ID: theo mẫu `C` + 3-10 chữ số (vd: C001, C000123) & không trùng
- Họ tên: không rỗng, <= 50 ký tự
- Tuổi: > 6 và < 100 (7..99)
- SĐT: đúng 10 số
- Email: đúng định dạng cơ bản
- Địa chỉ: không rỗng

## 6) Gợi ý dùng
- Chương trình tự **load** dữ liệu từ file khi khởi động.
- Sau khi **thêm/sửa/xóa**, chương trình tự **save** ra file (để tránh mất dữ liệu).
- Menu chỉ quay lại sau khi thao tác hoàn tất; nếu nhập sai sẽ được nhắc nhập lại.


