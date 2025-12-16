package de.cwichlei.showcase.dependencyinjection;

import lombok.Getter;

@Getter
public enum AddressType {
    PO(1),
    STREET(2);

    private final Integer value;

    AddressType(Integer value) {
        this.value = value;
    }
}
