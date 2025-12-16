package de.cwichlei.showcase.dependencyinjection;

public interface CustomerFactory {
    Customer create(CustomerCreationRequest customerCreationRequest);
}
