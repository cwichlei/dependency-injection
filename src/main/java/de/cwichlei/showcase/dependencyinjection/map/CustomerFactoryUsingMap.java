package de.cwichlei.showcase.dependencyinjection.map;

import de.cwichlei.showcase.dependencyinjection.*;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
class CustomerFactoryUsingMap extends AbstractCustomerFactory {

    private final Map<AddressType, AddressFactory> addressFactories = new HashMap<>();

    CustomerFactoryUsingMap(List<AddressFactory> factories) {
        factories.forEach(addressFactory -> {
            addressFactories.put(addressFactory.getAddressType(), addressFactory);
        });
    }

    protected Address getAddress(final CustomerCreationRequest customerCreationRequest) {
        return addressFactories.get(customerCreationRequest.getAddressType()).create(customerCreationRequest.getAddress());
    }
}
