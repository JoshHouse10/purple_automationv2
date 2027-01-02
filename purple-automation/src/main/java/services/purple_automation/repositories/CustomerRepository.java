package services.purple_automation.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import services.purple_automation.entities.customer.Customer;

import java.util.Optional;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

  Optional<Customer> findCustomerByReference(String reference);
}
