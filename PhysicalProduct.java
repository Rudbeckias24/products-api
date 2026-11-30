package uk.ac.westminster.products_api;
///A physicalProduct IS-A Product because it is shipped in a box that can only hold  shipped items.
///A class like SoldProduct would not work as this is about the currency of the product that does not associate with the parent class.``
public class PhysicalProduct extends Product
        implements Discountable {
    private double discountedPrice;

    @Override
    public void applyDiscount(double rate) {
        double cappedRate = Math.min(rate,0.20);
        discountedPrice = getPrice()*(1-cappedRate);

    }

    @Override
    public double getDiscountedPrice() {
        return discountedPrice;
    }

    private double weightKg;
    private String dimensions;
    public PhysicalProduct(){

    }
    public PhysicalProduct(Long id, String name, double price,double weightKG,String dimensions){
        super(id,name,price);
        this.weightKg= weightKG;
        this.dimensions =dimensions;
    }

    public double getWeightKg() {
        return weightKg;
    }

    public String getDimensions() {
        return dimensions;
    }
    @Override
    public String getSummary(){
        return "Physical: " + getName()
                +"|Weight:"+weightKg;
    }
}
