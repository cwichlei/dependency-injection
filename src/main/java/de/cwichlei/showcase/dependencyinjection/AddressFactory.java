package de.cwichlei.showcase.dependencyinjection;

public interface AddressFactory {
    AddressType getAddressType();
    Address create(String address);
}
