package de.cwichlei.showcase.dependencyinjection;

public abstract class AbstractCustomerFactory implements CustomerFactory {

    public Customer create(CustomerCreationRequest customerCreationRequest) {
        Customer customer = new Customer();
        String name = customerCreationRequest.getName();
        String[] nameSplit = name.split(" ");
        customer.setFirstName(nameSplit[0]);
        customer.setLastName(nameSplit[1]);
        customer.setAddress(getAddress(customerCreationRequest));

        return customer;
    }

    protected abstract Address getAddress(CustomerCreationRequest customerCreationRequest);
}
