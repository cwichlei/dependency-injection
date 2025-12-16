package de.cwichlei.showcase.dependencyinjection;

public final class CustomerCreationRequestTestUtil {
    public static CustomerCreationRequest createPoBoxRequest() {
        return createRequest()
                .addressType(AddressType.PO)
                .build();
    }

    public static CustomerCreationRequest createStreetAddressRequest() {
        return createRequest()
                .addressType(AddressType.STREET)
                .build();
    }

    private static CustomerCreationRequest.CustomerCreationRequestBuilder createRequest() {
        return CustomerCreationRequest
                .builder()
                .name("Maria Mustermann")
                .address("1234 Test 11111 Berlin");
    }
}
