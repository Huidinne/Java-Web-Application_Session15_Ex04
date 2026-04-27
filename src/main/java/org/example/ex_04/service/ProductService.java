package org.example.ex_04.service;

import org.example.ex_04.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public int applyDiscount(String categoryName, double discount) {

        if (discount <= 0 || discount > 100) {
            throw new RuntimeException("Discount không hợp lệ");
        }

        int updated = productRepository.updatePriceByCategory(categoryName, discount);

        if (updated == 0) {
            throw new RuntimeException("Không tìm thấy sản phẩm nào để cập nhật");
        }

        return updated;
    }
}

