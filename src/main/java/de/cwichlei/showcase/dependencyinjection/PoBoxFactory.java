package de.cwichlei.showcase.dependencyinjection;

import de.cwichlei.showcase.dependencyinjection.annotation.AddressFactoryType;
import lombok.Getter;
import org.springframework.stereotype.Service;

@Service("poBox")
@AddressFactoryType(AddressType.PO)
public class PoBoxFactory extends StreetAddressFactory {

    @Getter
    private final AddressType addressType = AddressType.PO;

    @Override
    public Address create(String address) {
        Address result = super.create(address);
        result.setAddressLine1("PO Box: " + result.getAddressLine1());
        return result;
    }
}
