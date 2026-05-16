package com.ptit.ecommerce.config;

import com.ptit.ecommerce.model.entity.*;
import com.ptit.ecommerce.model.enums.OrderStatus;
import com.ptit.ecommerce.model.enums.RoleName;
import com.ptit.ecommerce.repository.*;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {
    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;

    @Override
    @Transactional
    public void run(String... args) throws Exception {
        if (roleRepository.count() == 0) {
            seedData();
        }
    }

    private void seedData() {
        System.out.println("Bắt đầu khởi tạo dữ liệu mẫu...");

        // 1. KHỞI TẠO ROLE
        Role adminRole = new Role();
        adminRole.setName(RoleName.ROLE_ADMIN);

        Role userRole = new Role();
        userRole.setName(RoleName.ROLE_USER);

        roleRepository.saveAll(List.of(adminRole, userRole));

        // 2. KHỞI TẠO USER & USER_ROLE
        User admin = new User();
        admin.setUsername("admin");
        admin.setPassword("admin123");
        admin.setEmail("admin@ptit.edu.vn");
        admin.setBalance(new BigDecimal("100000000"));

        UserRole adminUserRole = new UserRole();
        adminUserRole.setUser(admin);
        adminUserRole.setRole(adminRole);
        admin.getUserRoles().add(adminUserRole);

        User customer = new User();
        customer.setUsername("nguyenvana");
        customer.setPassword("password123");
        customer.setEmail("vana@gmail.com");
        customer.setBalance(new BigDecimal("5000000"));

        UserRole customerUserRole = new UserRole();
        customerUserRole.setUser(customer);
        customerUserRole.setRole(userRole);
        customer.getUserRoles().add(customerUserRole);

        userRepository.saveAll(List.of(admin, customer));

        // 3. KHỞI TẠO CATEGORY
        Category catElectronics = new Category();
        catElectronics.setName("Điện tử");

        Category catFashion = new Category();
        catFashion.setName("Thời trang");

        categoryRepository.saveAll(List.of(catElectronics, catFashion));

        // 4. KHỞI TẠO PRODUCT
        Product laptop = new Product();
        laptop.setName("Laptop Macbook Pro M3");
        laptop.setPrice(new BigDecimal("40000000"));
        laptop.setQuantity(50);
        laptop.setCategory(catElectronics);

        Product phone = new Product();
        phone.setName("iPhone 15 Pro Max");
        phone.setPrice(new BigDecimal("30000000"));
        phone.setQuantity(100);
        phone.setCategory(catElectronics);

        Product shirt = new Product();
        shirt.setName("Áo thun PTIT");
        shirt.setPrice(new BigDecimal("150000"));
        shirt.setQuantity(200);
        shirt.setCategory(catFashion);

        productRepository.saveAll(List.of(laptop, phone, shirt));

        // 5. KHỞI TẠO ORDER & ORDER_DETAIL (Khách hàng Nguyễn Văn A mua hàng)
        Order order = new Order();
        order.setUser(customer);
        order.setStatus(OrderStatus.PENDING);

        // Chi tiết: Mua 1 chiếc Macbook
        OrderDetail detail1 = new OrderDetail();
        detail1.setOrder(order);
        detail1.setProduct(laptop);
        detail1.setQuantity(1);
        detail1.setUnitPrice(laptop.getPrice());

        // Chi tiết: Mua 2 cái áo thun
        OrderDetail detail2 = new OrderDetail();
        detail2.setOrder(order);
        detail2.setProduct(shirt);
        detail2.setQuantity(2);
        detail2.setUnitPrice(shirt.getPrice());

        // Gắn chi tiết vào Order
        order.getOrderDetails().add(detail1);
        order.getOrderDetails().add(detail2);

        // Tính tổng tiền cho Order
        BigDecimal total1 = detail1.getUnitPrice().multiply(new BigDecimal(detail1.getQuantity()));
        BigDecimal total2 = detail2.getUnitPrice().multiply(new BigDecimal(detail2.getQuantity()));
        order.setTotalAmount(total1.add(total2));

        // Save Order
        orderRepository.save(order);

        System.out.println("Khởi tạo dữ liệu mẫu thành công!");
    }
}
