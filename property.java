package model;

public class Property {
    private int id;
    private String address;
    private boolean isRented;

    public Property(int id, String address) {
        this.id = id;
        this.address = address;
        this.isRented = false;
    }

    public int getId() {
        return id;
    }

    public String getAddress() {
        return address;
    }

    public boolean isRented() {
        return isRented;
    }

    public void setRented(boolean rented) {
        isRented = rented;
    }

    @Override
    public String toString() {
        return "Property ID: " + id + ", Address: " + address + ", Rented: " + isRented;
    }
}
