package in.ashokit.app.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name="ORDERS")
@NoArgsConstructor
@AllArgsConstructor
@Data
@NamedQuery(name = "Order.findAllByOrderDate",
        query = "SELECT o FROM Order o WHERE o.orderDate = ?1")
public class Order {
    @Id
    private Long id;
    private LocalDate orderDate;
    private Double amount;
    /*
     Java enum is not directly understood by DB
     JPA needs to know how to convert
       enum ---> DB value and back.
      @Enumerated tells JPA about this.
     */
    @Enumerated(EnumType.STRING)
    private OrderStatus status;

}
