package pl.pp;
public class Warehouse {
    private int warehouseNumber;
    private int totalSpace;
    private int occupiedSpace;
    private String ownerName;
    private String email;
    private String phoneNumber;
    public Warehouse(int warehouseNumber, int totalSpace, String ownerName,
                     String email, String phoneNumber) {
        this.warehouseNumber = warehouseNumber;
        this.totalSpace = totalSpace;
        this.ownerName = ownerName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.occupiedSpace = 0;
    }
    public int getWarehouseNumber() {
        return warehouseNumber;
    }
    public void setWarehouseNumber(int warehouseNumber) {
        this.warehouseNumber = warehouseNumber;
    }
    public int getTotalSpace() {
        return totalSpace;
    }
    public void setTotalSpace(int totalSpace) {
        this.totalSpace = totalSpace;
    }
    public int getOccupiedSpace() {
        return occupiedSpace;
    }
    public String getOwnerName() {
        return ownerName;
    }
    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getPhoneNumber() {
        return phoneNumber;
    }
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    public void addGoods(int amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount");
            return;
        }
        if (occupiedSpace + amount > totalSpace) {
            System.out.println("Not enough space");
        } else {
            occupiedSpace += amount;
            System.out.println("Added " + amount + " units of goods. Remaining warehouse space: " + (totalSpace - occupiedSpace));
        }
    }
    public void removeGoods(int amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount");
            return;
        }
        if (amount > occupiedSpace) {
            System.out.println("Cannot remove more than stored goods");
        } else {
            occupiedSpace -= amount;
            System.out.println("Removed " + amount + " units of goods. Remaining warehouse space: " + (totalSpace - occupiedSpace));
        }
    }
    public void checkOccupancy() {
        System.out.println("Occupied warehouse space: " + occupiedSpace);
        System.out.println("Available warehouse space: " + (totalSpace - occupiedSpace));
    }
    public void updateContact(String newEmail, String newPhoneNumber) {
        email = newEmail;
        phoneNumber = newPhoneNumber;
        System.out.println("Owner's contact details updated");
        System.out.println("New email: " + email);
        System.out.println("New phone number: " + phoneNumber);
    }
}