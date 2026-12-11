package net.chrisrichardson.eventstore.examples.customersandorders.common.domain;

import net.jqwik.api.ForAll;
import net.jqwik.api.Property;
import net.jqwik.api.constraints.IntRange;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MoneyPropertyTest {

  @Property
  public void add(@ForAll @IntRange(min = 0, max = Integer.MAX_VALUE / 2) int x,
                  @ForAll @IntRange(min = 0, max = Integer.MAX_VALUE / 2) int y) {
    assertEquals(new Money(x).add(new Money(y)), new Money(x + y));
  }

  @Property
  public void isGreaterThanOrEqual(@ForAll int x, @ForAll int y) {
    assertEquals(new Money(x).isGreaterThanOrEqual(new Money(y)), x >=  y);
  }

  @Property
  public void equals(@ForAll int x, @ForAll int y) {
    assertEquals(new Money(x).equals(new Money(y)), x ==  y);
  }
}
