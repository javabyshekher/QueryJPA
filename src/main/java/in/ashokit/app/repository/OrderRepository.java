package in.ashokit.app.repository;

import in.ashokit.app.entity.Order;
import in.ashokit.app.entity.OrderStatus;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository // optional
public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByStatus(OrderStatus status);
    List<Order> findByAmountGreaterThan(Double amount);
    List<Order> findByOrderDateBetween(LocalDate startDate, LocalDate endDate);

    @Query(value = "SELECT * FROM ORDERS WHERE ID BETWEEN ? AND ?", nativeQuery = true)
    List<Order> fetchOrdersBetween(Long id1, Long id2);

    @Query(value = "SELECT o FROM Order o where o.amount <= ?1")
    List<Order> retrieveOrdersFromDB(double amount);

    @Query(value = "UPDATE Order o set o.amount = :amount where o.status = :status")
    @Modifying
    @Transactional
    int updateAmountByStatus(@Param("status") OrderStatus status, @Param("amount")double newAmount);

    List<Order> findAllByOrderDate(LocalDate orderDate);
}












