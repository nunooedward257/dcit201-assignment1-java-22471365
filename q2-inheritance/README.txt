# QUESTION 2: INHERITANCE – TRANSPORT FARES

**Name:** Edward Amissah Nunoo
**Index Number:** 22471365

## Class Hierarchy

Vehicle
- Trotro
- Taxi
- IntercityBus
  - VipBus

## Explanation of Inheritance

Inheritance allows a child class to reuse fields and methods from a parent class.

In this assignment, Vehicle is the parent class. Trotro, Taxi and IntercityBus inherit from Vehicle.
VipBus inherits from IntercityBus.

The subclasses reuse common vehicle information and provide their own fare calculations or additional
details where necessary.

## Attempting to Override getRegistrationNumber()

The getRegistrationNumber() method in Vehicle is declared final.

When I attempted to override it in Taxi, Java produced a compilation error similar to:

`getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle. Overridden method is final.`

This happens because a final method cannot be overridden by a subclass.

The final keyword prevents subclasses from changing the implementation of this method.

## Conclusion

This assignment demonstrates inheritance through the reuse of common vehicle properties and methods.
It also demonstrates method overriding, the super keyword and final methods.