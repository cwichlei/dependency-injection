package de.cwichlei.showcase.dependencyinjection.objectprovider;

import de.cwichlei.showcase.dependencyinjection.Customer;
import de.cwichlei.showcase.dependencyinjection.CustomerCreationRequestTestUtil;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class CustomerFactoryUsingObjectProviderIT {

    @Autowired
    private CustomerFactoryUsingObjectProvider underTest;

    @Test
    void create_poBox() {
        Customer result = underTest.create(CustomerCreationRequestTestUtil.createPoBoxRequest());

        assertThat(result).isNotNull();
        assertThat(result.getFirstName()).isEqualTo("Maria");
        assertThat(result.getLastName()).isEqualTo("Mustermann");
        assertThat(result.getAddress()).isNotNull();
        assertThat(result.getAddress().getAddressLine1()).startsWith("PO Box:");
    }

    @Test
    void create_streetAddress() {
        Customer result = underTest.create(CustomerCreationRequestTestUtil.createStreetAddressRequest());

        assertThat(result).isNotNull();
        assertThat(result.getFirstName()).isEqualTo("Maria");
        assertThat(result.getLastName()).isEqualTo("Mustermann");
        assertThat(result.getAddress()).isNotNull();
        assertThat(result.getAddress().getAddressLine1()).doesNotStartWith("PO Box:");
    }
}