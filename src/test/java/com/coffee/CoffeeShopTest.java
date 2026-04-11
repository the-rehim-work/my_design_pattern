package com.coffee;

import com.coffee.adapter.*;
import com.coffee.command.*;
import com.coffee.decorator.*;
import com.coffee.factory.CoffeeFactory;
import com.coffee.facade.CoffeeShopFacade;
import com.coffee.model.*;
import com.coffee.observer.*;
import com.coffee.singleton.CoffeeShop;
import com.coffee.strategy.*;
import com.coffee.template.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CoffeeShopTest {

    @BeforeEach
    void setUp() {
        CoffeeShop.getInstance().clearOrders();
    }

    @Test
    void testSingleton() {
        CoffeeShop shop1 = CoffeeShop.getInstance();
        CoffeeShop shop2 = CoffeeShop.getInstance();
        assertSame(shop1, shop2);
    }

    @Test
    void testFactory() {
        CoffeeFactory factory = new CoffeeFactory();
        Coffee espresso = factory.createCoffee("espresso");
        Coffee cappuccino = factory.createCoffee("cappuccino");
        Coffee latte = factory.createCoffee("latte");
        assertEquals("Espresso", espresso.getDescription());
        assertEquals("Cappuccino", cappuccino.getDescription());
        assertEquals("Latte", latte.getDescription());
    }

    @Test
    void testFactoryInvalidType() {
        CoffeeFactory factory = new CoffeeFactory();
        assertThrows(IllegalArgumentException.class, () -> factory.createCoffee("mocha"));
    }

    @Test
    void testFactoryNullType() {
        CoffeeFactory factory = new CoffeeFactory();
        assertThrows(IllegalArgumentException.class, () -> factory.createCoffee(null));
    }

    @Test
    void testDecorator() {
        Coffee coffee = new Espresso();
        coffee = new MilkDecorator(coffee);
        coffee = new SugarDecorator(coffee);
        coffee = new WhipCreamDecorator(coffee);
        assertEquals("Espresso, Milk, Sugar, Whip Cream", coffee.getDescription());
        assertEquals(4.50, coffee.getCost(), 0.01);
    }

    @Test
    void testStrategyRegular() {
        PricingStrategy strategy = new RegularPricing();
        assertEquals(10.00, strategy.calculatePrice(10.00), 0.01);
    }

    @Test
    void testStrategyMember() {
        PricingStrategy strategy = new MemberPricing();
        assertEquals(9.00, strategy.calculatePrice(10.00), 0.01);
    }

    @Test
    void testStrategyVIP() {
        PricingStrategy strategy = new VIPPricing();
        assertEquals(8.00, strategy.calculatePrice(10.00), 0.01);
    }

    @Test
    void testObserver() {
        OrderNotificationSystem system = new OrderNotificationSystem();
        Customer customer = new Customer("Rehim");
        system.addObserver(customer);
        assertDoesNotThrow(() -> system.notifyObservers("Order ready"));
    }

    @Test
    void testCommand() {
        OrderNotificationSystem system = new OrderNotificationSystem();
        Coffee coffee = new Espresso();
        ProcessOrderCommand command = new ProcessOrderCommand(coffee, system);
        command.execute();
        assertEquals(1, CoffeeShop.getInstance().getOrders().size());
    }

    @Test
    void testPrototype() {
        Coffee original = new MilkDecorator(new Espresso());
        Coffee cloned = original.cloneOrder();
        assertEquals(original.getDescription(), cloned.getDescription());
        assertEquals(original.getCost(), cloned.getCost(), 0.01);
        assertNotSame(original, cloned);
    }

    @Test
    void testTemplateMethod() {
        CoffeePreparation espressoPrep = new EspressoPreparation();
        CoffeePreparation cappuccinoPrep = new CappuccinoPreparation();
        assertDoesNotThrow(espressoPrep::prepare);
        assertDoesNotThrow(cappuccinoPrep::prepare);
    }

    @Test
    void testAdapter() {
        PaymentProcessor processor = new PaymentServiceAdapter(new ThirdPartyPaymentService());
        assertDoesNotThrow(() -> processor.processPayment(5.00));
    }

    @Test
    void testFacade() {
        OrderNotificationSystem system = new OrderNotificationSystem();
        PaymentProcessor processor = new PaymentServiceAdapter(new ThirdPartyPaymentService());
        CoffeeShopFacade facade = new CoffeeShopFacade(new CoffeeFactory(), system, processor);
        Coffee result = facade.placeOrder("espresso", true, false, false, new VIPPricing());
        assertNotNull(result);
        assertEquals("Espresso, Milk", result.getDescription());
    }
}