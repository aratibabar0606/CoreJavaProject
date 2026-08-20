package Polymorphism;

class Shopping {

    // Calculate total price
    public void calculatePrice(double price) {
        System.out.println("Total Price = " + price);
    }

    // Calculate price after percentage discount
    public void calculatePrice(double price, double discount) {
        double finalPrice = price - (price * discount / 100);
        System.out.println("Price after " + discount + "% Discount = " + finalPrice);
    }

    // Calculate price after percentage discount and GST
    public void calculatePrice(double price, double discount, double gst) {
        double discountPrice = price - (price * discount / 100);
        double finalPrice = discountPrice + (discountPrice * gst / 100);
        System.out.println("Price after " + discount + "% Discount and " + gst + "% GST = " + finalPrice);
    }
}


public class ShoppingDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

        Shopping s = new Shopping();

        s.calculatePrice(1000);
        s.calculatePrice(1000, 10);
        s.calculatePrice(1000, 10, 18);

	}

}
