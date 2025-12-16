package de.cwichlei.showcase.dependencyinjection.qualifier;

import de.cwichlei.showcase.dependencyinjection.*;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
class CustomerFactoryUsingQualifier extends AbstractCustomerFactory {
    private final AddressFactory poBox;
    private final AddressFactory streetAddress;

    CustomerFactoryUsingQualifier(@Qualifier("poBox") AddressFactory poBoxFactory,
                                  @Qualifier("streetAddress") AddressFactory streetAddressFactory) {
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
