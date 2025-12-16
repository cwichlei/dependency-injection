package de.cwichlei.showcase.dependencyinjection;

import lombok.Builder;
import lombok.Getter;

@Builder
@Getter
public class CustomerCreationRequest {
    private final String name;
    private final AddressType addressType;
    private final String address;
}
