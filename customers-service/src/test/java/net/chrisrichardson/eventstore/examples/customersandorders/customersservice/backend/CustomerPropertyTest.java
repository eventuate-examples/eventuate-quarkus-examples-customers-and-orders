package net.chrisrichardson.eventstore.examples.customersandorders.customersservice.backend;

import io.eventuate.Aggregates;
import io.eventuate.DefaultMissingApplyEventMethodStrategy;
import io.eventuate.Event;
import net.chrisrichardson.eventstore.examples.customersandorders.common.customer.CustomerCreatedEvent;
import net.chrisrichardson.eventstore.examples.customersandorders.common.customer.CustomerCreditLimitExceededEvent;
import net.chrisrichardson.eventstore.examples.customersandorders.common.customer.CustomerCreditReservedEvent;
import net.chrisrichardson.eventstore.examples.customersandorders.common.domain.Money;
import net.jqwik.api.ForAll;
import net.jqwik.api.Property;
import net.jqwik.api.constraints.IntRange;

import java.util.List;

import static java.util.Collections.singletonList;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CustomerPropertyTest {

  @Property
  public void reserveCredit(@ForAll @IntRange(min = 1) int orderTotal) {
    Customer customer = Aggregates.recreateAggregate(Customer.class,
            singletonList(new CustomerCreatedEvent(CustomerMother.name, CustomerMother.creditLimit)), DefaultMissingApplyEventMethodStrategy.INSTANCE);

    List<Event> events = customer.process(new ReserveCreditCommand(new Money(orderTotal), CustomerMother.orderId));

    assertEquals(1, events.size());
    Class<? extends Event> eventClass = events.get(0).getClass();

    if (CustomerMother.creditLimit.isGreaterThanOrEqual(new Money(orderTotal))) {
      assertEquals(CustomerCreditReservedEvent.class, eventClass);
    } else
      assertEquals(CustomerCreditLimitExceededEvent.class, eventClass);

  }
}
