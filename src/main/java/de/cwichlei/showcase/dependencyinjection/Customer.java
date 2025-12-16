package de.cwichlei.showcase.dependencyinjection;

import lombok.Data;

@Data
public class Customer {
    private String firstName;
    private String lastName;
    private Address address;
}
