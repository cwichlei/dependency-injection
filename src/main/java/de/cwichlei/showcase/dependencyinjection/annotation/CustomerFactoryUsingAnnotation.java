package de.cwichlei.showcase.dependencyinjection.annotation;

import de.cwichlei.showcase.dependencyinjection.*;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
class CustomerFactoryUsingAnnotation extends AbstractCustomerFactory {
    private final AddressFactory poBox;
    private final AddressFactory streetAddress;

    CustomerFactoryUsingAnnotation(@AddressFactoryType(AddressType.PO) AddressFactory poBoxFactory,
                                   @AddressFactoryType(AddressType.STREET) AddressFactory streetAddressFactory) {
        this.poBox = poBoxFactory;
        this.streetAddress = streetAddressFactory;
    }

    protected Address getAddress(final CustomerCreationRequest customerCreationRequest) {
        if (Objects.equals(AddressType.PO.getValue(), customerCreationRequest.getAddressType().getValue())) {
            return poBox.create(customerCreationRequest.getAddress());
        } else {
            return streetAddress.create(customerCreationRequest.getAddress());
        }
    }
}
