package de.cwichlei.showcase.dependencyinjection;

import de.cwichlei.showcase.dependencyinjection.annotation.AddressFactoryType;
import lombok.Getter;
import org.springframework.stereotype.Service;

@Service("streetAddress")
@AddressFactoryType(AddressType.STREET)
public class StreetAddressFactory implements AddressFactory {

    @Getter
    private final AddressType addressType = AddressType.STREET;

    @Override
    public Address create(String address) {
        Address result = new Address();
        String[] addressSplit = address.split(" ");

        result.setAddressLine1(addressSplit[0]);
        result.setAddressLine2(addressSplit[1]);
        result.setZipCode(addressSplit[2]);
        result.setCity(addressSplit[3]);

        return result;
    }
}
