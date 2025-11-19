import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class DuplicateIdException extends Exception {
    public DuplicateIdException(String message) {
        super(message);
    }
}

class InvalidPriceException extends Exception {
    public InvalidPriceException(String message) {
        super(message);
    }
}

class NonRefundableException extends Exception {
    public NonRefundableException(String message) {
        super(message);
    }
}

class NotFoundException extends Exception {
    public NotFoundException(String message) {
        super(message);
    }
}

interface Deliverable {
    void deliver();
}

interface Refundable {
    void refund() throws NonRefundableException;
}

interface Payment {
    void pay(Order order);
}

abstract class Product {
    protected String id;
    protected String name;
    protected double price;

    public Product(String id, String name, double price) throws InvalidPriceException {
        if (price < 0) {
            throw new InvalidPriceException("Giá sản phẩm không được âm: " + price);
        }
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) throws InvalidPriceException {
        if (price < 0) {
            throw new InvalidPriceException("Giá sản phẩm không được âm: " + price);
        }
        this.price = price;
    }

    @Override
    public String toString() {
        return "ID: " + id + ", Tên: " + name + ", Giá: " + price + " VNĐ";
    }
}

class Book extends Product implements Deliverable, Refundable {
    private String author;

    public Book(String id, String name, double price, String author) throws InvalidPriceException {
        super(id, name, price);
        this.author = author;
    }

    public String getAuthor() {
        return author;
    }

    @Override
    public void deliver() {
        System.out.println("✓ Giao sách '" + name + "' của tác giả " + author);
    }

    @Override
    public void refund() throws NonRefundableException {
        System.out.println("✓ Hoàn tiền sách '" + name + "' thành công");
    }

    @Override
    public String toString() {
        return "Sách - " + super.toString() + ", Tác giả: " + author;
    }
}

class Phone extends Product implements Deliverable, Refundable {
    private String brand;

    public Phone(String id, String name, double price, String brand) throws InvalidPriceException {
        super(id, name, price);
        this.brand = brand;
    }

    public String getBrand() {
        return brand;
    }

    @Override
    public void deliver() {
        System.out.println("✓ Giao điện thoại '" + name + "' hãng " + brand);
    }

    @Override
    public void refund() throws NonRefundableException {
        System.out.println("✓ Hoàn tiền điện thoại '" + name + "' thành công");
    }

    @Override
    public String toString() {
        return "Điện thoại - " + super.toString() + ", Hãng: " + brand;
    }
}

class Laptop extends Product implements Deliverable {
    private String brand;

    public Laptop(String id, String name, double price, String brand) throws InvalidPriceException {
        super(id, name, price);
        this.brand = brand;
    }

    public String getBrand() {
        return brand;
    }

    @Override
    public void deliver() {
        System.out.println("✓ Giao laptop '" + name + "' hãng " + brand);
    }

    public void refund() throws NonRefundableException {
        throw new NonRefundableException("✗ Laptop '" + name + "' không thể hoàn tiền!");
    }

    @Override
    public String toString() {
        return "Laptop - " + super.toString() + ", Hãng: " + brand;
    }
}

class CreditCardPayment implements Payment {
    private String cardNumber;

    public CreditCardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    public void pay(Order order) {
        System.out.println("💳 Thanh toán qua Credit Card (****" + cardNumber.substring(cardNumber.length() - 4) +
                "): " + order.getTotalAmount() + " VNĐ cho đơn hàng #" + order.getId());
    }
}

class PaypalPayment implements Payment {
    private String email;

    public PaypalPayment(String email) {
        this.email = email;
    }

    @Override
    public void pay(Order order) {
        System.out.println("💰 Thanh toán qua PayPal (" + email +
                "): " + order.getTotalAmount() + " VNĐ cho đơn hàng #" + order.getId());
    }
}

class CashPayment implements Payment {
    @Override
    public void pay(Order order) {
        System.out.println("💵 Thanh toán bằng tiền mặt: " + order.getTotalAmount() +
                " VNĐ cho đơn hàng #" + order.getId());
    }
}

class MoMoPayment implements Payment {
    private String phoneNumber;

    public MoMoPayment(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @Override
    public void pay(Order order) {
        System.out.println("📱 Thanh toán qua MoMo (" + phoneNumber +
                "): " + order.getTotalAmount() + " VNĐ cho đơn hàng #" + order.getId());
    }
}

class Customer {
    private String id;
    private String name;
    private String email;
    private String phone;

    public Customer(String id, String name, String email, String phone) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    @Override
    public String toString() {
        return "Khách hàng [ID: " + id + ", Tên: " + name + ", Email: " + email + ", SĐT: " + phone + "]";
    }
}

class Order {
    private String id;
    private Customer customer;
    private List<Product> products;
    private double totalAmount;

    public Order(String id, Customer customer) {
        this.id = id;
        this.customer = customer;
        this.products = new ArrayList<>();
        this.totalAmount = 0;
    }

    public String getId() {
        return id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public List<Product> getProducts() {
        return products;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void addProduct(Product product) {
        products.add(product);
        totalAmount += product.getPrice();
    }

    public void removeProduct(Product product) {
        if (products.remove(product)) {
            totalAmount -= product.getPrice();
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Đơn hàng #").append(id).append("\n");
        sb.append("Khách hàng: ").append(customer.getName()).append("\n");
        sb.append("Sản phẩm:\n");
        for (Product p : products) {
            sb.append("  - ").append(p.toString()).append("\n");
        }
        sb.append("Tổng tiền: ").append(totalAmount).append(" VNĐ");
        return sb.toString();
    }
}

interface Repository<T> {
    void add(T item) throws DuplicateIdException;

    void update(T item) throws NotFoundException;

    void delete(String id) throws NotFoundException;

    List<T> findAll();

    T findById(String id) throws NotFoundException;
}

class ProductRepository implements Repository<Product> {
    private List<Product> products = new ArrayList<>();

    @Override
    public void add(Product item) throws DuplicateIdException {
        for (Product p : products) {
            if (p.getId().equals(item.getId())) {
                throw new DuplicateIdException("Sản phẩm với ID '" + item.getId() + "' đã tồn tại!");
            }
        }
        products.add(item);
    }

    @Override
    public void update(Product item) throws NotFoundException {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getId().equals(item.getId())) {
                products.set(i, item);
                return;
            }
        }
        throw new NotFoundException("Không tìm thấy sản phẩm với ID '" + item.getId() + "'");
    }

    @Override
    public void delete(String id) throws NotFoundException {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getId().equals(id)) {
                products.remove(i);
                return;
            }
        }
        throw new NotFoundException("Không tìm thấy sản phẩm với ID '" + id + "'");
    }

    @Override
    public List<Product> findAll() {
        return new ArrayList<>(products);
    }

    @Override
    public Product findById(String id) throws NotFoundException {
        for (Product p : products) {
            if (p.getId().equals(id)) {
                return p;
            }
        }
        throw new NotFoundException("Không tìm thấy sản phẩm với ID '" + id + "'");
    }
}

class CustomerRepository implements Repository<Customer> {
    private List<Customer> customers = new ArrayList<>();

    @Override
    public void add(Customer item) throws DuplicateIdException {
        for (Customer c : customers) {
            if (c.getId().equals(item.getId())) {
                throw new DuplicateIdException("Khách hàng với ID '" + item.getId() + "' đã tồn tại!");
            }
        }
        customers.add(item);
    }

    @Override
    public void update(Customer item) throws NotFoundException {
        for (int i = 0; i < customers.size(); i++) {
            if (customers.get(i).getId().equals(item.getId())) {
                customers.set(i, item);
                return;
            }
        }
        throw new NotFoundException("Không tìm thấy khách hàng với ID '" + item.getId() + "'");
    }

    @Override
    public void delete(String id) throws NotFoundException {
        for (int i = 0; i < customers.size(); i++) {
            if (customers.get(i).getId().equals(id)) {
                customers.remove(i);
                return;
            }
        }
        throw new NotFoundException("Không tìm thấy khách hàng với ID '" + id + "'");
    }

    @Override
    public List<Customer> findAll() {
        return new ArrayList<>(customers);
    }

    @Override
    public Customer findById(String id) throws NotFoundException {
        for (Customer c : customers) {
            if (c.getId().equals(id)) {
                return c;
            }
        }
        throw new NotFoundException("Không tìm thấy khách hàng với ID '" + id + "'");
    }
}

class OrderRepository implements Repository<Order> {
    private List<Order> orders = new ArrayList<>();

    @Override
    public void add(Order item) throws DuplicateIdException {
        for (Order o : orders) {
            if (o.getId().equals(item.getId())) {
                throw new DuplicateIdException("Đơn hàng với ID '" + item.getId() + "' đã tồn tại!");
            }
        }
        orders.add(item);
    }

    @Override
    public void update(Order item) throws NotFoundException {
        for (int i = 0; i < orders.size(); i++) {
            if (orders.get(i).getId().equals(item.getId())) {
                orders.set(i, item);
                return;
            }
        }
        throw new NotFoundException("Không tìm thấy đơn hàng với ID '" + item.getId() + "'");
    }

    @Override
    public void delete(String id) throws NotFoundException {
        for (int i = 0; i < orders.size(); i++) {
            if (orders.get(i).getId().equals(id)) {
                orders.remove(i);
                return;
            }
        }
        throw new NotFoundException("Không tìm thấy đơn hàng với ID '" + id + "'");
    }

    @Override
    public List<Order> findAll() {
        return new ArrayList<>(orders);
    }

    @Override
    public Order findById(String id) throws NotFoundException {
        for (Order o : orders) {
            if (o.getId().equals(id)) {
                return o;
            }
        }
        throw new NotFoundException("Không tìm thấy đơn hàng với ID '" + id + "'");
    }
}

public class Main {
    private static Scanner scanner = new Scanner(System.in);

    // Hàm nhập sản phẩm
    private static Product nhapSanPham() throws InvalidPriceException {
        System.out.println("\n=== NHẬP SẢN PHẨM ===");
        System.out.println("Chọn loại sản phẩm:");
        System.out.println("1. Sách (Book)");
        System.out.println("2. Điện thoại (Phone)");
        System.out.println("3. Laptop");
        System.out.print("Lựa chọn: ");
        int choice = Integer.parseInt(scanner.nextLine());

        System.out.print("Nhập ID: ");
        String id = scanner.nextLine();
        System.out.print("Nhập tên: ");
        String name = scanner.nextLine();
        System.out.print("Nhập giá: ");
        double price = Double.parseDouble(scanner.nextLine());

        switch (choice) {
            case 1:
                System.out.print("Nhập tác giả: ");
                String author = scanner.nextLine();
                return new Book(id, name, price, author);
            case 2:
                System.out.print("Nhập hãng: ");
                String phoneBrand = scanner.nextLine();
                return new Phone(id, name, price, phoneBrand);
            case 3:
                System.out.print("Nhập hãng: ");
                String laptopBrand = scanner.nextLine();
                return new Laptop(id, name, price, laptopBrand);
            default:
                throw new IllegalArgumentException("Lựa chọn không hợp lệ!");
        }
    }

    // Hàm nhập khách hàng
    private static Customer nhapKhachHang() {
        System.out.println("\n=== NHẬP KHÁCH HÀNG ===");
        System.out.print("Nhập ID: ");
        String id = scanner.nextLine();
        System.out.print("Nhập tên: ");
        String name = scanner.nextLine();
        System.out.print("Nhập email: ");
        String email = scanner.nextLine();
        System.out.print("Nhập số điện thoại: ");
        String phone = scanner.nextLine();
        return new Customer(id, name, email, phone);
    }

    // Hàm tạo đơn hàng
    private static Order taoDonHang(CustomerRepository customerRepo, ProductRepository productRepo)
            throws NotFoundException {
        System.out.println("\n=== TẠO ĐƠN HÀNG ===");
        System.out.print("Nhập ID đơn hàng: ");
        String orderId = scanner.nextLine();

        System.out.print("Nhập ID khách hàng: ");
        String customerId = scanner.nextLine();
        Customer customer = customerRepo.findById(customerId);

        Order order = new Order(orderId, customer);

        System.out.print("Số lượng sản phẩm trong đơn: ");
        int soLuong = Integer.parseInt(scanner.nextLine());

        for (int i = 0; i < soLuong; i++) {
            System.out.print("Nhập ID sản phẩm thứ " + (i + 1) + ": ");
            String productId = scanner.nextLine();
            Product product = productRepo.findById(productId);
            order.addProduct(product);
        }

        return order;
    }

    // Hàm chọn phương thức thanh toán
    private static Payment chonThanhToan() {
        System.out.println("\n=== CHỌN PHƯƠNG THỨC THANH TOÁN ===");
        System.out.println("1. Credit Card");
        System.out.println("2. PayPal");
        System.out.println("3. Tiền mặt");
        System.out.println("4. MoMo");
        System.out.print("Lựa chọn: ");
        int choice = Integer.parseInt(scanner.nextLine());

        switch (choice) {
            case 1:
                System.out.print("Nhập số thẻ: ");
                String cardNumber = scanner.nextLine();
                return new CreditCardPayment(cardNumber);
            case 2:
                System.out.print("Nhập email PayPal: ");
                String email = scanner.nextLine();
                return new PaypalPayment(email);
            case 3:
                return new CashPayment();
            case 4:
                System.out.print("Nhập số điện thoại MoMo: ");
                String phone = scanner.nextLine();
                return new MoMoPayment(phone);
            default:
                throw new IllegalArgumentException("Lựa chọn không hợp lệ!");
        }
    }

    private static void hienThiMenu() {
        System.out.println("\n========== MENU CHÍNH ==========");
        System.out.println("1. Thêm sản phẩm");
        System.out.println("2. Xem danh sách sản phẩm");
        System.out.println("3. Thêm khách hàng");
        System.out.println("4. Xem danh sách khách hàng");
        System.out.println("5. Tạo đơn hàng");
        System.out.println("6. Thanh toán đơn hàng");
        System.out.println("7. Test giao hàng & hoàn tiền");
        System.out.println("8. Test Repository operations");
        System.out.println("9. Xem tổng kết");
        System.out.println("0. Thoát");
        System.out.print("Lựa chọn: ");
    }

    public static void main(String[] args) {
        System.out.println("========== HỆ THỐNG QUẢN LÝ CỬA HÀNG TRỰC TUYẾN ==========\n");

        ProductRepository productRepo = new ProductRepository();
        CustomerRepository customerRepo = new CustomerRepository();
        OrderRepository orderRepo = new OrderRepository();
        List<Order> unpaidOrders = new ArrayList<>();

        boolean running = true;
        while (running) {
            try {
                hienThiMenu();
                int choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1: 
                        try {
                            Product product = nhapSanPham();
                            productRepo.add(product);
                            System.out.println("✓ Thêm sản phẩm thành công!");
                        } catch (DuplicateIdException e) {
                            System.out.println("✗ " + e.getMessage());
                        } catch (InvalidPriceException e) {
                            System.out.println("✗ " + e.getMessage());
                        }
                        break;

                    case 2: // Xem danh sách sản phẩm
                        System.out.println("\n=== DANH SÁCH SẢN PHẨM ===");
                        if (productRepo.findAll().isEmpty()) {
                            System.out.println("Chưa có sản phẩm nào!");
                        } else {
                            for (Product p : productRepo.findAll()) {
                                System.out.println(p);
                            }
                        }
                        break;

                    case 3: // Thêm khách hàng
                        try {
                            Customer customer = nhapKhachHang();
                            customerRepo.add(customer);
                            System.out.println("✓ Thêm khách hàng thành công!");
                        } catch (DuplicateIdException e) {
                            System.out.println("✗ " + e.getMessage());
                        }
                        break;

                    case 4: // Xem danh sách khách hàng
                        System.out.println("\n=== DANH SÁCH KHÁCH HÀNG ===");
                        if (customerRepo.findAll().isEmpty()) {
                            System.out.println("Chưa có khách hàng nào!");
                        } else {
                            for (Customer c : customerRepo.findAll()) {
                                System.out.println(c);
                            }
                        }
                        break;

                    case 5: // Tạo đơn hàng
                        try {
                            Order order = taoDonHang(customerRepo, productRepo);
                            orderRepo.add(order);
                            unpaidOrders.add(order);
                            System.out.println("✓ Tạo đơn hàng thành công!");
                            System.out.println(order);
                        } catch (NotFoundException e) {
                            System.out.println("✗ " + e.getMessage());
                        } catch (DuplicateIdException e) {
                            System.out.println("✗ " + e.getMessage());
                        }
                        break;

                    case 6: // Thanh toán đơn hàng
                        if (unpaidOrders.isEmpty()) {
                            System.out.println("✗ Không có đơn hàng nào chưa thanh toán!");
                        } else {
                            System.out.println("\n=== ĐƠN HÀNG CHƯA THANH TOÁN ===");
                            for (int i = 0; i < unpaidOrders.size(); i++) {
                                System.out.println((i + 1) + ". " + unpaidOrders.get(i).getId() +
                                        " - " + unpaidOrders.get(i).getTotalAmount() + " VNĐ");
                            }
                            System.out.print("Chọn đơn hàng: ");
                            int orderIndex = Integer.parseInt(scanner.nextLine()) - 1;

                            if (orderIndex >= 0 && orderIndex < unpaidOrders.size()) {
                                Order selectedOrder = unpaidOrders.get(orderIndex);
                                Payment payment = chonThanhToan();
                                payment.pay(selectedOrder);
                                unpaidOrders.remove(orderIndex);
                                System.out.println("✓ Thanh toán thành công!");
                            } else {
                                System.out.println("✗ Lựa chọn không hợp lệ!");
                            }
                        }
                        break;

                    case 7: // Test giao hàng & hoàn tiền
                        System.out.println("\n=== TEST GIAO HÀNG & HOÀN TIỀN ===");
                        if (productRepo.findAll().isEmpty()) {
                            System.out.println("Chưa có sản phẩm nào để test!");
                        } else {
                            System.out.print("Nhập ID sản phẩm: ");
                            String productId = scanner.nextLine();
                            try {
                                Product p = productRepo.findById(productId);

                                // Test giao hàng
                                if (p instanceof Deliverable) {
                                    ((Deliverable) p).deliver();
                                } else {
                                    System.out.println("Sản phẩm không hỗ trợ giao hàng");
                                }

                                // Test hoàn tiền
                                if (p instanceof Refundable) {
                                    try {
                                        ((Refundable) p).refund();
                                    } catch (NonRefundableException e) {
                                        System.out.println(e.getMessage());
                                    }
                                } else if (p instanceof Laptop) {
                                    try {
                                        ((Laptop) p).refund();
                                    } catch (NonRefundableException e) {
                                        System.out.println(e.getMessage());
                                    }
                                }
                            } catch (NotFoundException e) {
                                System.out.println("✗ " + e.getMessage());
                            }
                        }
                        break;

                    case 8: // Test Repository operations
                        System.out.println("\n=== TEST REPOSITORY OPERATIONS ===");
                        System.out.println("1. Update sản phẩm");
                        System.out.println("2. Delete sản phẩm");
                        System.out.println("3. FindById sản phẩm");
                        System.out.print("Lựa chọn: ");
                        int testChoice = Integer.parseInt(scanner.nextLine());

                        switch (testChoice) {
                            case 1:
                                System.out.print("Nhập ID sản phẩm cần update: ");
                                String updateId = scanner.nextLine();
                                try {
                                    Product existingProduct = productRepo.findById(updateId);
                                    System.out.print("Nhập giá mới: ");
                                    double newPrice = Double.parseDouble(scanner.nextLine());
                                    existingProduct.setPrice(newPrice);
                                    productRepo.update(existingProduct);
                                    System.out.println("✓ Cập nhật thành công!");
                                } catch (NotFoundException e) {
                                    System.out.println("✗ " + e.getMessage());
                                } catch (InvalidPriceException e) {
                                    System.out.println("✗ " + e.getMessage());
                                }
                                break;
                            case 2:
                                System.out.print("Nhập ID sản phẩm cần xóa: ");
                                String deleteId = scanner.nextLine();
                                try {
                                    productRepo.delete(deleteId);
                                    System.out.println("✓ Xóa thành công!");
                                } catch (NotFoundException e) {
                                    System.out.println("✗ " + e.getMessage());
                                }
                                break;
                            case 3:
                                System.out.print("Nhập ID sản phẩm cần tìm: ");
                                String findId = scanner.nextLine();
                                try {
                                    Product found = productRepo.findById(findId);
                                    System.out.println("✓ Tìm thấy: " + found);
                                } catch (NotFoundException e) {
                                    System.out.println("✗ " + e.getMessage());
                                }
                                break;
                        }
                        break;

                    case 9: // Xem tổng kết
                        System.out.println("\n========== TỔNG KẾT ==========");
                        System.out.println("Tổng số sản phẩm: " + productRepo.findAll().size());
                        System.out.println("Tổng số khách hàng: " + customerRepo.findAll().size());
                        System.out.println("Tổng số đơn hàng: " + orderRepo.findAll().size());

                        double totalRevenue = 0;
                        for (Order order : orderRepo.findAll()) {
                            totalRevenue += order.getTotalAmount();
                        }
                        System.out.println("Tổng doanh thu: " + totalRevenue + " VNĐ");
                        System.out.println("Đơn hàng chưa thanh toán: " + unpaidOrders.size());
                        break;

                    case 0: // Thoát
                        running = false;
                        System.out.println("\n========== CẢM ƠN ĐÃ SỬ DỤNG HỆ THỐNG ==========");
                        break;

                    default:
                        System.out.println("✗ Lựa chọn không hợp lệ!");
                }
            } catch (Exception e) {
                System.out.println("✗ Lỗi: " + e.getMessage());
                scanner.nextLine(); // Clear buffer
            }
        }

        scanner.close();
    }
}
