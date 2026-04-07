# My Design Pattern

Java coffee shop simulation implementing 10 design patterns.

## Build & Run
```bash
mvn compile
mvn exec:java -Dexec.mainClass="com.coffee.Main"
mvn test
```

## Design Patterns

1. **Singleton** - `CoffeeShop` — single instance managing all orders
2. **Factory Method** - `CoffeeFactory` — creates Espresso, Cappuccino, Latte
3. **Observer** - `OrderNotificationSystem` — notifies customers on order status
4. **Strategy** - `PricingStrategy` — Regular, Member (10% off), VIP (20% off)
5. **Decorator** - `CoffeeDecorator` — adds extras (Milk, Sugar, Whip Cream)
6. **Command** - `ProcessOrderCommand` — encapsulates order processing
7. **Adapter** - `PaymentServiceAdapter` — adapts third-party payment API
8. **Facade** - `CoffeeShopFacade` — single `placeOrder()` orchestrating all patterns
9. **Prototype** - `cloneOrder()` — clones coffee orders with extras
10. **Template Method** - `CoffeePreparation` — boil → brew → pour → condiments

## Structure
```
src/main/java/com/coffee/
├── Main.java
├── model/          Coffee, Espresso, Cappuccino, Latte
├── factory/        CoffeeFactory
├── decorator/      CoffeeDecorator, Milk, Sugar, WhipCream
├── singleton/      CoffeeShop
├── observer/       OrderObserver, OrderNotificationSystem, Customer
├── strategy/       PricingStrategy, Regular, Member, VIP
├── command/        OrderCommand, ProcessOrderCommand
├── adapter/        PaymentProcessor, ThirdPartyPaymentService, PaymentServiceAdapter
├── facade/         CoffeeShopFacade
└── template/       CoffeePreparation, EspressoPreparation, CappuccinoPreparation
```