package org.example.bai2.repository;

import jakarta.transaction.Transactional;
import org.example.bai2.model.Order;
import org.example.bai2.model.Product;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

@Repository
@Transactional
public class TransactionRepository {

    private final SessionFactory sessionFactory;

    public TransactionRepository(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public void cancelOrder(Long orderId) {

        Session session = sessionFactory.getCurrentSession();


        Order order = session.get(Order.class, orderId);
        if (order == null) {
            throw new RuntimeException("Đơn hàng không tồn tại!");
        }

        order.setStatus("CANCELLED");

        Product product = session.get(Product.class, order.getProductId());
        if (product == null) {
            throw new RuntimeException("Sản phẩm không tồn tại!");
        }

        product.setStock(product.getStock() + order.getQuantity());
    }
}