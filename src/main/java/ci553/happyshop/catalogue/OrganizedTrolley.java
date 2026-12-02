package ci553.happyshop.catalogue;

/**
 * A specialized shopping trolley that automatically merges duplicate products
 * by combining their ordered quantities instead of adding separate entries.
 */

public class OrganizedTrolley extends Trolley {
    /**
     * Adds a product to the trolley. If a product with the same ID already exists,
     * its ordered quantity is increased; otherwise, the new product is added to the list.
     *
     * @param product the {@link Product} to add or merge into the trolley
     */
    @Override
    public void addProduct(Product product){
        for (Product existing : getProducts()){
            if (existing.getProductId().equals(product.getProductId())){
                existing.setOrderedQuantity(existing.getOrderedQuantity() + product.getOrderedQuantity());
                return;
            }
        }
        super.addProduct(product);
    }
}
