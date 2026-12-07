package com.electromove.platform.eb7737u202111461.shared.domain.model.valueobjects;

import java.math.BigDecimal;
import java.util.Objects;

public record Energy(BigDecimal amount, String unit) {
    public Energy {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) < 0 || amount.scale() > 2 || amount.precision() > 15) {
            throw new IllegalArgumentException("Invalid energy amount.");
        }
        if (unit == null || (!unit.equals("KWH") && !unit.equals("WH"))) {
            throw new IllegalArgumentException("Unit must be KWH or WH.");
        }
    }

    public Energy subtract(Energy other) {
        if (other == null || !this.unit.equals(other.unit)) {
            throw new IllegalStateException("UNIT_MISMATCH");
        }
        BigDecimal result = this.amount.subtract(other.amount);
        if (result.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalStateException("INSUFFICIENT_ENERGY");
        }
        return new Energy(result, this.unit);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Energy(BigDecimal otherAmount, String otherUnit))) return false;
        return Objects.equals(unit, otherUnit) && amount.compareTo(otherAmount) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(amount.stripTrailingZeros(), unit);
    
    }
}
