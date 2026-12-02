package ci553.happyshop.client.customer;
/**
 * A specialized customer model that uses the Factory Method pattern to instantiate
 * an {@link OrganizedTrolley} instead of a standard {@link Trolley}.
 */

import ci553.happyshop.catalogue.OrganizedTrolley;
import ci553.happyshop.catalogue.Trolley;
import ci553.happyshop.storageAccess.DatabaseRW;

public class OrganizedCustomerModel extends CustomerModel {
    public OrganizedCustomerModel(DatabaseRW databaseRW) {
        super(databaseRW);
    }

    @Override
    protected Trolley createTrolley() {
        return new OrganizedTrolley();
    }
}
