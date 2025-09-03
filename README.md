# Spring Dependency Injection Points Demo

This project demonstrates various Spring dependency injection techniques and how to resolve ambiguity 
when multiple beans of the same type exist in the application context.

## Project Overview

This is a Spring Boot application that showcases different approaches to dependency injection when dealing 
with multiple implementations of the same interface. The project uses a payment processing scenario with 
different payment processors to illustrate the concepts.

## Key Components

### Core Interface

- `PaymentProcessor` - Interface defining a common contract for payment processing

### Implementations

- `CreditCardProcessor` - Processes credit card payments (simple `@Component`)
- `VenmoProcessor` - Processes Venmo payments (annotated with custom qualifier)

### Controllers

- `PaymentController` - Demonstrates custom qualifier usage
- `AnotherPaymentController` - Demonstrates `ObjectProvider` usage

## Dependency Injection Concepts Demonstrated

### 1. Multiple Beans of the Same Type

When you have multiple beans implementing the same interface:

```java
@Component
public class CreditCardProcessor implements PaymentProcessor { ... }

@Component 
@PaymentProcessorQualifier(PaymentType.VENMO)
public class VenmoProcessor implements PaymentProcessor { ... }
```

Without qualification, Spring would throw a `NoUniqueBeanDefinitionException` because it can't determine which bean to inject.

### 2. Standard @Qualifier Annotation

The `@Qualifier` annotation can be used to specify which bean to inject by name or custom qualifier.

### 3. Custom @Qualifier Annotation

The project defines a custom qualifier annotation:

```java
@PaymentProcessorQualifier.java:10-16
@Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Qualifier
public @interface PaymentProcessorQualifier {
    PaymentType value();
}
```

This custom qualifier uses an enum `PaymentType` (CREDIT_CARD, VENMO) to provide type-safe bean qualification.

### 4. Bean Injection with Custom Qualifier

The `PaymentController` demonstrates how to inject a specific bean using the custom qualifier:

```java
PaymentController.java:14
public PaymentController(@PaymentProcessorQualifier(PaymentType.VENMO) PaymentProcessor paymentProcessor) {
```

This ensures that the `VenmoProcessor` bean (marked with `@PaymentProcessorQualifier(PaymentType.VENMO)`) gets injected.

### 5. ObjectProvider<T> for Multiple Beans

The `AnotherPaymentController` shows how to work with all beans of a given type using `ObjectProvider`:

```java
AnotherPaymentController.java:14-18
public AnotherPaymentController(ObjectProvider<PaymentProcessor> paymentProcesser) {
    paymentProcesser.stream().forEach(pp -> {
        log.info("Payment Processor Type: " +  pp.getClass().getName());
    });
}
```

`ObjectProvider` allows you to:
- Access all beans of a specific type
- Iterate through them programmatically
- Handle optional dependencies
- Avoid `NoUniqueBeanDefinitionException`

## Running the Application

This is a standard Spring Boot application. Run it using:

```bash
./mvnw spring-boot:run
```

## Key Learning Points

1. **Ambiguity Resolution**: When multiple beans of the same type exist, you need qualification
2. **Type Safety**: Custom qualifiers with enums provide compile-time safety
3. **Flexibility**: `ObjectProvider` gives you programmatic access to all matching beans
4. **Performance**: Bean name matching can optimize Spring's resolution algorithm
5. **Best Practices**: Custom qualifiers are more maintainable than string-based qualifiers

This demo effectively illustrates the various strategies Spring provides for handling dependency injection in complex scenarios with multiple bean candidates.