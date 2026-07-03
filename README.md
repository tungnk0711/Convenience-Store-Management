# Convenience Store Management System (Java SE Console)

Tài liệu này hướng dẫn sử dụng chi tiết cho code base mẫu phục vụ thực hành Lập trình Hướng đối tượng nâng cao với Java Core (không dùng Spring/Hibernate).

## 1. Mục tiêu dự án

- Làm template chuẩn kiến trúc phân tầng (Layered Architecture).
- Rèn luyện OOP nâng cao: kế thừa, đa hình, interface, abstract class, generic, exception, tách lớp trách nhiệm.
- Thực hành mở rộng nghiệp vụ theo hướng clean code và dễ bảo trì.

## 2. Yêu cầu môi trường

- JDK 17 trở lên.
- Terminal (zsh/bash/cmd) để biên dịch và chạy thủ công.
- IDE khuyến nghị: VS Code hoặc IntelliJ.

Kiểm tra Java:

    java -version
    javac -version

## 3. Cấu trúc thư mục

    src/main/java/com/store
    ├── exception
    │   ├── BaseStoreException.java
    │   ├── DuplicateIdException.java
    │   ├── ExpiredProductException.java
    │   ├── InsufficientStockException.java
    │   ├── ProductNotFoundException.java
    │   └── package-info.java
    ├── model
    │   ├── Electronics.java
    │   ├── FreshFood.java
    │   ├── IDiscountable.java
    │   ├── Order.java
    │   ├── OrderItem.java
    │   ├── Product.java
    │   └── package-info.java
    ├── repository
    │   ├── GenericRepository.java
    │   ├── IRepository.java
    │   └── package-info.java
    ├── service
    │   ├── IOrderService.java
    │   ├── IProductService.java
    │   ├── OrderServiceImpl.java
    │   ├── ProductServiceImpl.java
    │   └── package-info.java
    ├── ui
    │   ├── Main.java
    │   ├── MenuConsole.java
    │   └── package-info.java
    └── util
        ├── FileHandler.java
        └── package-info.java

## 4. Vai trò từng tầng

### 4.1 Tầng Model (Domain)

- Chứa các đối tượng nghiệp vụ cốt lõi: Product, FreshFood, Electronics, Order, OrderItem.
- Product là abstract class bắt buộc lớp con override calculateSellingPrice().
- FreshFood triển khai IDiscountable để áp dụng giảm giá linh hoạt.

### 4.2 Tầng Repository (Data Access)

- Chuẩn hóa CRUD qua generic interface IRepository<T, ID>.
- GenericRepository<T, ID> triển khai lưu trữ tạm bằng Map trong RAM.
- Có thể thay thế bằng repository đọc/ghi file hoặc database trong tương lai mà không đổi logic ở service.

### 4.3 Tầng Service (Business)

- Chứa luật nghiệp vụ:
  - kiểm tra hết hạn,
  - tính giá bán cuối cùng,
  - kiểm tra tồn kho,
  - trừ kho khi checkout.
- Là tầng trung gian giữa UI và Repository.

### 4.4 Tầng Exception (Error Handling)

- Chuẩn hóa lỗi nghiệp vụ riêng của hệ thống, tránh ném Exception chung chung.
- Dùng BaseStoreException làm exception cha.

### 4.5 Tầng Util (Hỗ trợ kỹ thuật)

- FileHandler chứa phương thức generic để đọc/ghi text/csv.
- Tách khỏi business để tái sử dụng và test dễ hơn.

### 4.6 Tầng UI (Presentation)

- MenuConsole hiển thị menu, đọc input và gọi service.
- Main thực hiện manual dependency injection.

## 5. Luồng chạy tổng quát

1. Main khởi tạo repository in-memory cho Product và Order.
2. Main khởi tạo ProductServiceImpl và OrderServiceImpl.
3. Main truyền service vào MenuConsole.
4. MenuConsole chạy vòng lặp menu, nhận lựa chọn người dùng.
5. Service xử lý nghiệp vụ và gọi repository để CRUD.

## 6. Cách biên dịch và chạy

Từ thư mục gốc dự án:

Biên dịch:

    javac $(find src/main/java -name "*.java")

Chạy ứng dụng:

    java -cp src/main/java com.store.ui.Main

Gợi ý dọn file class sau khi thử:

    find src/main/java -name "*.class" -delete

## 7. Hướng dẫn sử dụng menu Console

Menu hiện có:

- 1. Create product
- 2. List products
- 3. Create order
- 4. Checkout order
- 0. Exit

Lưu ý: tính năng Create product đã được triển khai mẫu hoàn chỉnh. Các chức năng còn lại như Create order và Checkout order vẫn là skeleton để sinh viên tự hoàn thiện.

## 8. Tài liệu tính năng Thêm mới Sản phẩm (đã hoàn thiện mẫu)

### 8.1 Mục tiêu tính năng

- Cho phép người dùng thêm mới sản phẩm từ Console theo 2 loại:
  - FreshFood
  - Electronics
- Đảm bảo dữ liệu đầu vào hợp lệ trước khi lưu.
- Tuân thủ đúng luồng Layered Architecture: UI -> Service -> Repository.

### 8.2 Các lớp tham gia

- UI:
  - MenuConsole.handleCreateProduct()
  - MenuConsole.readProductFromInput()
  - Các hàm nhập liệu an toàn: readRequiredString, readNonNegativeInt, readNonNegativeDouble, readDate
- Service:
  - ProductServiceImpl.createProduct(Product product)
  - ProductServiceImpl.validateProductForCreation(Product product)
- Repository:
  - GenericRepository.create(T entity)
- Util:
  - FileHandler.writeToCsv(Path path, List<T> data, Function<T, String> csvMapper)

### 8.3 Luồng xử lý chi tiết

1. Người dùng chọn menu 1 (Create product).
2. UI hỏi loại sản phẩm (1=FreshFood, 2=Electronics).
3. UI đọc các trường chung: id, name, basePrice, quantity.
4. UI đọc trường riêng theo loại:
   - FreshFood: expiryDate (yyyy-MM-dd)
   - Electronics: warrantyMonths
5. UI tạo object Product tương ứng và gọi productService.createProduct(product).
6. Service validate nghiệp vụ:
   - product != null
   - id và name không rỗng
   - basePrice >= 0
   - quantity >= 0
   - nếu là FreshFood thì expiryDate bắt buộc có và không được nhỏ hơn ngày hiện tại
7. Service gọi repository.create(product).
8. Repository kiểm tra trùng id trong Map:
   - Nếu trùng -> ném DuplicateIdException
   - Nếu hợp lệ -> lưu vào storage
9. Service thực hiện persist toàn bộ danh sách sản phẩm ra file CSV tại data/products.csv.
10. Nếu ghi file lỗi I/O:
  - service rollback bản ghi vừa tạo trong bộ nhớ tạm
  - ném lỗi ra UI để hiển thị thông báo thất bại
11. UI bắt lỗi và in thông báo thành công/thất bại ra Console.

### 8.4 Quy tắc validate hiện tại

- Trường bắt buộc: id, name.
- Số hợp lệ:
  - basePrice phải >= 0
  - quantity phải >= 0
  - warrantyMonths phải >= 0
- FreshFood:
  - expiryDate phải đúng định dạng yyyy-MM-dd
  - không cho thêm hàng đã hết hạn (ExpiredProductException)

### 8.5 Exception có thể phát sinh khi thêm sản phẩm

- IllegalArgumentException:
  - dữ liệu thiếu hoặc sai định dạng/ngữ nghĩa.
- ExpiredProductException:
  - thêm FreshFood đã hết hạn.
- DuplicateIdException:
  - id sản phẩm bị trùng trong repository.
- IOException:
  - lỗi ghi file CSV, service sẽ rollback dữ liệu vừa thêm trong memory.

### 8.6 Cơ chế Ghi File CSV (mới bổ sung)

- File đích mặc định: data/products.csv
- Thời điểm ghi file: ngay sau khi create thành công vào repository.
- Cách ghi: ghi đè toàn bộ snapshot hiện tại của danh sách sản phẩm (không append từng dòng).
- Lý do chọn snapshot:
  - giảm rủi ro file thiếu đồng bộ với trạng thái trong memory
  - đơn giản để sinh viên theo dõi và debug
- Nếu thư mục data chưa tồn tại, hệ thống tự tạo trước khi ghi file.

Định dạng mỗi dòng CSV:

- FreshFood:
  - FRESH_FOOD,id,name,basePrice,quantity,expiryDate
- Electronics:
  - ELECTRONICS,id,name,basePrice,quantity,warrantyMonths

Ví dụ:

- ELECTRONICS,E100,Keyboard,199000.0,8,24

### 8.7 Kiểm tra nhanh dữ liệu file sau khi thêm sản phẩm

Chạy lệnh tại thư mục gốc dự án:

    ls -la data
    cat data/products.csv

### 8.8 Kịch bản kiểm thử thủ công (manual test)

Ca 1 - Thêm FreshFood hợp lệ:

- Input: id=F001, name=Milk, basePrice=25000, quantity=10, expiryDate=ngày tương lai
- Expected: Product created successfully: F001

Ca 2 - Thêm Electronics hợp lệ:

- Input: id=E001, name=Headphones, basePrice=450000, quantity=5, warrantyMonths=12
- Expected: Product created successfully: E001

Ca 3 - id rỗng:

- Input: id=""
- Expected: Create product failed với thông báo id bắt buộc.

Ca 4 - basePrice âm:

- Input: basePrice=-1
- Expected: bị chặn tại UI (nhập lại cho đến khi hợp lệ).

Ca 5 - FreshFood hết hạn:

- Input: expiryDate là ngày quá khứ
- Expected: Create product failed: Cannot create expired fresh food product.

Ca 6 - Trùng id:

- Thêm lại sản phẩm có id đã tồn tại.
- Expected: Create product failed: Duplicate id.

Ca 7 - Lỗi ghi file (mô phỏng):

- Làm thư mục data hoặc file products.csv không thể ghi (permission denied).
- Thực hiện Create product.
- Expected:
  - Create product failed với thông báo liên quan đến persist file
  - dữ liệu vừa thêm không còn trong memory do đã rollback

### 8.9 Hướng mở rộng cho sinh viên từ mẫu hiện tại

- Chuẩn hóa thông báo lỗi đa ngôn ngữ (VN/EN).
- Bổ sung rule id theo regex (ví dụ Fxxx, Exxx).
- Validate nâng cao cho name (độ dài, ký tự cấm).
- Ghi log thao tác thêm sản phẩm.

## 9. Danh sách TODO quan trọng cho sinh viên

### 9.1 Model

- FreshFood.applyDiscount(double percentage)
  - Validate phạm vi giảm giá hợp lệ.
  - Cập nhật discountPercentage theo quy tắc nghiệp vụ.

- FreshFood.calculateSellingPrice()
  - Tính giá sau giảm dựa trên basePrice.
  - Có thể kết hợp chính sách cận date.

- Electronics.calculateSellingPrice()
  - Tính giá theo basePrice và chính sách phụ thu/bảo hành (nếu có).

- Order.removeItemByProductId(String productId)
  - Xóa item theo productId.

- Order.getTotalAmount()
  - Đảm bảo tính tổng chính xác từ line total.

### 9.2 Repository

- GenericRepository.readById(ID id)
  - Cân nhắc ném ProductNotFoundException hoặc exception phù hợp khi không tìm thấy.

- GenericRepository.update(ID id, T entity)
  - Kiểm tra tồn tại trước khi update.
  - Tránh cập nhật sai id.

- GenericRepository.delete(ID id)
  - Kiểm tra tồn tại trước khi xóa.

### 9.3 Service

- ProductServiceImpl.createProduct(Product product)
  - Đã có mẫu triển khai validate cơ bản. Sinh viên có thể mở rộng thêm rule (regex id, giới hạn giá, chuẩn tiền tệ).

- ProductServiceImpl.updateProduct/deleteProduct(...)
  - Bổ sung kiểm tra tồn tại và exception rõ nghĩa.

- ProductServiceImpl.isExpired(Product product)
  - Hoàn thiện điều kiện hết hạn cho fresh food.

- ProductServiceImpl.calculateFinalSellingPrice(Product product, double taxRate)
  - Validate taxRate.
  - Làm tròn tiền tệ nếu cần.

- OrderServiceImpl.createOrder/getOrderById(...)
  - Validate order id và dữ liệu item.

- OrderServiceImpl.checkout(String orderId)
  - Chặn checkout khi thiếu hàng.
  - Đồng bộ trừ kho cho từng item.
  - Cân nhắc trạng thái order đã thanh toán/chưa thanh toán.

### 9.4 Util

- FileHandler.read/write text/csv
  - Xử lý khi file chưa tồn tại.
  - Xử lý header csv, encoding, dòng lỗi.
  - Bổ sung logging hoặc thông báo lỗi rõ ràng.

### 9.5 UI

- MenuConsole.handleCreateProduct()
  - Đã có mẫu triển khai hoàn chỉnh cho luồng nhập và tạo sản phẩm.

- MenuConsole.handleListProducts()
  - In danh sách sản phẩm có định dạng đẹp.

- MenuConsole.handleCreateOrder()
  - Cho nhập order id, thêm nhiều item.

- MenuConsole.handleCheckoutOrder()
  - Nhập order id, gọi checkout, hiển thị kết quả hoặc lỗi.

## 10. Quy ước kiến trúc bắt buộc khi mở rộng

- Không viết logic nghiệp vụ ở UI.
- Không cho UI gọi repository trực tiếp, bắt buộc qua service.
- Repository chỉ làm CRUD, không cài business rules.
- Mọi lỗi nghiệp vụ dùng custom exception.
- Ưu tiên mở rộng qua interface để giảm phụ thuộc cứng.

## 11. Bài tập đề xuất cho sinh viên

1. Hoàn thiện toàn bộ TODO theo đúng phân tầng.
2. Thêm ProductType mới (ví dụ Beverage) mà không phá vỡ mã cũ.
3. Lưu/đọc sản phẩm và đơn hàng bằng FileHandler (CSV).
4. Viết unit test cho ProductServiceImpl và OrderServiceImpl.
5. Thêm chức năng tìm kiếm sản phẩm theo tên và lọc theo loại.

## 12. Lỗi thường gặp và cách xử lý

- Lỗi ClassNotFound khi chạy Main:
  - Kiểm tra classpath và package name com.store.ui.Main.

- Lỗi parse input trong menu:
  - Bọc parse bằng try-catch và yêu cầu nhập lại.

- Lỗi duplicate id:
  - Bắt DuplicateIdException tại UI để báo thân thiện.

- Lỗi thiếu hàng khi checkout:
  - Bắt InsufficientStockException và in thông báo rõ product id.

## 13. Định hướng nâng cấp sau template

- Thêm enum trạng thái đơn hàng.
- Tách mapper để chuyển đổi object <-> csv line.
- Thay in-memory repository bằng file-based repository.
- Bổ sung logging chuẩn (java.util.logging hoặc SLF4J nếu cho phép thư viện ngoài).

---

Nếu dùng tài liệu này để giảng dạy theo buổi, có thể chia thành 4 chặng:

- Buổi 1: Model + OOP (abstract/interface/polymorphism).
- Buổi 2: Generic Repository + Exception.
- Buổi 3: Service + nghiệp vụ checkout.
- Buổi 4: UI Console + File I/O + refactor + test.