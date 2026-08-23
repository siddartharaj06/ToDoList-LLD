public class Customer extends User {

    private int customerId;

    public void setCustomerId(int customerId){
        this.customerId = customerId;
    }

    public int getCustomerId(){
        return customerId;
    }

    public void displayCustomerInfo(){
        System.out.println("\nCustomer Details:");
        System.out.println("ID : " + customerId);
        System.out.println("Name : " + getName());
        System.out.println("Email : " + getEmail());
    }
}