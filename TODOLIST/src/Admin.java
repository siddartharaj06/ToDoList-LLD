public class Admin extends User {

    private int adminId;

    public void setAdminId(int adminId){
        this.adminId = adminId;
    }

    public int getAdminId(){
        return adminId;
    }

    public void displayAdminInfo(){
        System.out.println("\n===== Admin Details =====");
        System.out.println("ID : " + adminId);
        System.out.println("Name : " + getName());
        System.out.println("Email : " + getEmail());
    }

    
}