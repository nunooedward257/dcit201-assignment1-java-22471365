# QUESTION 1: ENCAPSULATION – MOBILE MONEY WALLET

## Why does the class have no setBalance()?

The class does not have a setBalance() method because the balance
should not be changed directly from outside the class. All changes must happen through deposit(), withdraw() and transfer(). These methods check the rules before allowing any change.

## Why does the class have no getPin()?

The class does not have a getPin() method because the PIN is confidential.
Allowing other classes to read the PIN would create a security risk.

## What could go wrong if balance were public?

If balance were public, another programmer could change it directly without
making a deposit or following the withdrawal rules. For example, someone could set the balance to GHS 10,000 without depositing any money.

This would make the wallet unreliable and insecure.

## Conclusion

Encapsulation protects the wallet's sensitive information by keeping its fields
private and allowing access through controlled public methods. This helps maintain data security and prevents invalid changes.