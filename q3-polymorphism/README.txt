# QUESTION 3: POLYMORPHISM – STAFF PAYROLL

**Name:** Edward Amissah Nunoo
**Index Number:** 22471365

## Compile-time Polymorphism

Compile-time polymorphism is demonstrated through method overloading in the Payroll class.

The calculateBonus() method has two versions:
- calculateBonus(Employee e)
- calculateBonus(Employee e, double percent)

Java selects the appropriate method based on the arguments supplied.

## Run-time Polymorphism

Run-time polymorphism is demonstrated through method overriding.

The HourlyEmployee, CommissionEmployee and Intern classes override the getRole() method.
The hourly and commission classes also override calculatePay().

## Why Does Each Employee Print the Correct Role?

All employee objects are stored in an Employee[] array.

Although the array uses the Employee type, Java determines the actual object type when an overridden
method is called.

Therefore, each employee displays the correct role and calculates pay according to its own class.

## Conclusion

This assignment demonstrates compile-time polymorphism through method overloading and run-time polymorphism
through method overriding. It also demonstrates inheritance and code reuse.