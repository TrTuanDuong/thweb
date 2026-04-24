package com.tt.houses.model;

public class House {
    private String id;
    private String address;
    private int area;
    private String type;
    private int sold;

    public House(String id, String address, int area, String type, int sold) {
        this.id = id;
        this.address = address;
        this.area = area;
        this.type = type;
        this.sold = sold;
    }

    public String getId() {
        return id;
    }

    public String getAddress() {
        return address;
    }

    public int getArea() {
        return area;
    }

    public String getType() {
        return type;
    }

    public int getSold() {
        return sold;
    }

    public boolean isSold() {
        return sold == 1;
    }
}
