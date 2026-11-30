package cs157a.ecommerce157a;

import java.math.BigDecimal;

public record Employee(
    Integer employeeId,
    String firstName,
    String lastName,
    String password,
    String email,
    BigDecimal salary
) {}