package de.cwichlei.showcase.dependencyinjection.objectprovider;

import de.cwichlei.showcase.dependencyinjection.Customer;
import de.cwichlei.showcase.dependencyinjection.CustomerCreationRequestTestUtil;
import de.cwichlei.showcase.dependencyinjection.PoBoxFactory;
import de.cwichlei.showcase.dependencyinjection.StreetAddressFactory;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoSpyBean;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;

@SpringBootTest
class CustomerFactoryUsingObjectProviderTest {
    @MockitoSpyBean("poBox")
    private PoBoxFactory poBoxFactory;

    @MockitoSpyBean("streetAddress")
    private StreetAddressFactory streetAddressFactory;

    @Autowired
    private CustomerFactoryUsingObjectProvider underTest;

    @Test
    void beanInjection_poBox() {
        Customer result = underTest.create(CustomerCreationRequestTestUtil.createPoBoxRequest());

        assertThat(result).isNotNull();
        verify(poBoxFactory).create(anyString());
        verify(streetAddressFactory, never()).create(anyString());
    }

    @Test
    void beanInjection_streetAddress() {
        Customer result = underTest.create(CustomerCreationRequestTestUtil.createStreetAddressRequest());

        assertThat(result).isNotNull();
        verify(poBoxFactory, never()).create(anyString());
        verify(streetAddressFactory).create(anyString());
    }
}