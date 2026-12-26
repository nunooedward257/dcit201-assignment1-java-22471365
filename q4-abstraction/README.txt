# Question 4: Abstraction – Student Notification Service

## 1. Overview

This program demonstrates abstraction in Java using an abstract class and an interface. It manages SMS, Email and Push notifications.

## 2. Classes and Interface

- **Notification:** An abstract parent class containing the recipient and message. It declares abstract methods for getting the channel, validating recipients and calculating costs.
- **Schedulable:** An interface that defines the scheduling method.
- **SmsNotification:** Extends Notification and implements Schedulable. It validates 10-digit phone numbers starting with zero and charges GHS 0.05 per 160 characters or part thereof.
- **EmailNotification:** Extends Notification and implements Schedulable. It validates email addresses and has no sending cost.
- **PushNotification:** Extends Notification. It validates device tokens beginning with `tok_` and has no sending cost.
- **NotificationService:** Stores notifications, sends them, calculates total cost and schedules valid notifications that support scheduling.
- **NotificationTest:** Tests all notification types, including an invalid recipient and a long SMS.

## 3. Attempting to Instantiate the Abstract Class

I attempted to create an object directly from the Notification class:

```java
Notification notification = new Notification("0241234567", "Hello");
```

The compiler reports an error similar to:

```text
Notification is abstract; cannot be instantiated
```

**Explanation:** An abstract class cannot be instantiated directly. It is designed to serve
as a parent class for other classes. Its subclasses provide implementations for the abstract methods.

## 4. Why Notification Is an Abstract Class and Schedulable Is an Interface

Notification is an abstract class because SMS, Email and Push notifications share common data and behaviour,
such as the recipient, message and send method. It provides a common structure while allowing subclasses to
implement their own channel, validation and cost methods.

Schedulable is an interface because scheduling is a capability that only some notification types support.
SMS and Email implement this interface, while Push does not.

## 5. Conclusion

The program demonstrates abstraction, inheritance, interfaces and polymorphism. It also shows how different
notification types can be managed through one common Notification reference.