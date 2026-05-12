package com.sami.domain;

import java.util.Objects;

public class Area {
    private final double value;

    public Area(double value) {
        if (value <= 0) {
            throw new IllegalArgumentException("Area must be greater than zero");
        }
        this.value = value;
    }

    public double getValue() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Area area = (Area) o;
        return Double.compare(area.value, value) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
}
