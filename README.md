# My Design Pattern — Multithreaded Coffee Shop

Java coffee shop simulation implementing 10 design patterns with a multithreaded order processing system.

## Build & Run

```bash
mvn compile
mvn exec:java -Dexec.mainClass="com.coffee.Main"
mvn test
```

## Design Patterns

1. **Singleton** — `CoffeeShop` — thread-safe via initialization-on-demand holder idiom. Single instance managing all orders. `clearOrders()` exists to reset mutable global state between tests — this is the fundamental cost of Singleton and the reason it should be used sparingly in production.
2. **Factory Method** — `CoffeeCreator` (abstract) with `EspressoCreator`, `CappuccinoCreator`, `LatteCreator` concrete subclasses. `CoffeeFactory` acts as a registry mapping type strings to the appropriate creator. This follows GoF Factory Method — not Simple Factory.
3. **Observer** — `OrderNotificationSystem` — notifies customers when orders are completed by baristas.
4. **Strategy** — `PricingStrategy` — `RegularPricing` (full price), `MemberPricing` (10% off), `VIPPricing` (20% off).
5. **Decorator** — `CoffeeDecorator` — wraps `Coffee` to add extras (Milk, Sugar, Whip Cream). Supports recursive cloning through the decorator chain.
6. **Command** — `ProcessOrderCommand` — encapsulates order processing as an executable command.
7. **Adapter** — `PaymentServiceAdapter` — adapts `ThirdPartyPaymentService` to the `PaymentProcessor` interface.
8. **Facade** — `CoffeeShopFacade` — single `placeOrder()` method orchestrating factory, decorators, template method, command, observer, and payment. All dependencies are constructor-injected.
9. **Prototype** — `cloneOrder()` — deep clones coffee orders including the full decorator chain.
10. **Template Method** — `CoffeePreparation` — defines the preparation algorithm (boil → brew → pour → condiments) with `EspressoPreparation`, `CappuccinoPreparation`, and `LattePreparation` providing concrete steps.

## Multithreading

The application implements a producer-consumer architecture for concurrent order processing.

### Components

- **`OrderQueue`** — thread-safe queue built with `ReentrantLock` and `Condition`. Supports blocking `takeOrder()`, graceful `shutdown()`, and proper signaling between producers and consumers.
- **`CustomerThread`** — `Runnable` that simulates customers placing orders into the queue concurrently. Each customer has a list of orders and a random delay between placements.
- **`BaristaThread`** — `Runnable` that continuously pulls orders from the queue, prepares them using the factory/decorator/template method pipeline, processes payment, and notifies observers. Exits gracefully on shutdown signal.
- **`Order`** — encapsulates a customer's order with coffee type, extras, pricing strategy, and status tracking (`PENDING` → `PREPARING` → `READY`).

### Synchronization

- `ReentrantLock` + `Condition` on `OrderQueue` for thread-safe enqueue/dequeue with blocking wait.
- `synchronized` on `CoffeeShop.getInstance()` when baristas add completed orders to the singleton.
- `volatile` shutdown flag on `OrderQueue` for cross-thread visibility.
- Thread-safe Singleton via holder idiom — no synchronization overhead on `getInstance()`.

### Execution Flow

1. Barista threads start and block on the empty queue.
2. Customer threads start and place orders concurrently.
3. Baristas wake up, pull orders, prepare coffee, process payment, notify observers.
4. Main thread waits for all customers to finish, then signals shutdown.
5. Baristas drain remaining orders and exit.

## Structure

```
src/main/java/com/coffee/
├── Main.java
├── model/          Coffee, Espresso, Cappuccino, Latte, Order
├── factory/        CoffeeCreator, EspressoCreator, CappuccinoCreator, LatteCreator, CoffeeFactory
├── decorator/      CoffeeDecorator, MilkDecorator, SugarDecorator, WhipCreamDecorator
├── singleton/      CoffeeShop
├── observer/       OrderObserver, OrderNotificationSystem, Customer
├── strategy/       PricingStrategy, RegularPricing, MemberPricing, VIPPricing
├── command/        OrderCommand, ProcessOrderCommand
├── adapter/        PaymentProcessor, ThirdPartyPaymentService, PaymentServiceAdapter
├── facade/         CoffeeShopFacade
├── template/       CoffeePreparation, EspressoPreparation, CappuccinoPreparation, LattePreparation
├── queue/          OrderQueue
└── threading/      CustomerThread, BaristaThread
```