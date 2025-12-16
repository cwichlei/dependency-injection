package de.cwichlei.showcase.dependencyinjection.objectprovider;

import de.cwichlei.showcase.dependencyinjection.*;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CustomerFactoryUsingObjectProvider extends AbstractCustomerFactory {
    private final ObjectProvider<AddressFactory> addressFactoryProvider;

    CustomerFactoryUsingObjectProvider(ObjectProvider<AddressFactory> addressFactoryProvider) {
        this.addressFactoryProvider = addressFactoryProvider;
    }

    @Override
    protected Address getAddress(CustomerCreationRequest customerCreationRequest) {
        AddressType addressType = customerCreationRequest.getAddressType();

        Optional<AddressFactory> addressFactory = addressFactoryProvider
                .stream()
                .filter(factory -> factory.getAddressType().equals(addressType))
                .findFirst();

        if (addressFactory.isPresent()) {
            return addressFactory.get().create(customerCreationRequest.getAddress());
        } else {
            throw new RuntimeException(String.format("No proper address factory for address type %d found", addressType.getValue()));
        }

    }
}
