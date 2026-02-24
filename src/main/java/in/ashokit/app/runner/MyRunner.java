package in.ashokit.app.runner;

import in.ashokit.app.entity.Order;
import in.ashokit.app.entity.OrderStatus;
import in.ashokit.app.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
public class MyRunner implements ApplicationRunner {

    @Autowired
    OrderRepository repo;

    @Override
    public void run(ApplicationArguments arguments) {

        /*List<Order> entities = List.of(
                new Order(10101L, LocalDate.of(2026,2,19), 6000.0, OrderStatus.SHIPPED),
                new Order(21012L, LocalDate.of(2026,2,21), 3000.0, OrderStatus.PLACED),
                new Order(10189L, LocalDate.of(2026,2,15), 8999.0, OrderStatus.DELIVERED),
                new Order(21675L, LocalDate.of(2026,2,20), 2000.0, OrderStatus.CANCELLED),
                new Order(17648L, LocalDate.of(2026,2,18), 4999.0, OrderStatus.DELIVERED),
                new Order(20017L, LocalDate.of(2026,2,21), 2000.0, OrderStatus.PLACED)
        );
        repo.saveAll(entities);*/

        // fetch order by id
//        repo.findById(10189L).ifPresent(System.out::println);

        // fetch orders by status
//        repo.findByStatus(OrderStatus.PLACED).forEach(System.out::println);

        // fetch orders by amount > 3000
//        repo.findByAmountGreaterThan(3000.0).forEach(System.out::println);

        // fetch the orders given between two dates.
        /*LocalDate startDate = LocalDate.of(2026, 2, 18);
        LocalDate endDate = LocalDate.of(2026, 2, 21);
        repo.findByOrderDateBetween(startDate, endDate).forEach(System.out::println);*/

        // fetch orders from Database
//        repo.retrieveOrdersFromDB(3000).forEach(System.out::println);

        // update order amount by status
        int count = repo.updateAmountByStatus(OrderStatus.DELIVERED, 7999.0);
        System.out.println("The no of orders updated :  " + count);

        // find order by order date
        repo.findAllByOrderDate(LocalDate.of(2026,2,21))
                .forEach(System.out::println);
    }
}
