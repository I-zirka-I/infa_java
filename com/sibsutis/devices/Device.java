package com.sibsutis.devices;

public abstract class Device implements Printable {
    private int id;
    private int price;
    private String ip;

    public Device(int id, int price, String ip) {
        this.id = id;
        this.price = price;
        this.ip = ip;
    }

    public int getId() {
        return id;
    }
    
    public int getPrice() {
        return price;
    }

    public String getIp() {
        return ip;
    }

    @Override
    public String print() {
        return String.format("id:%d, price:%d, ip:%s", id, price, ip);
    }

    public abstract String getDeviceType();
}