package com.sibsutis.devices;

public class Phone extends Device {
    public Phone(int id, int price, String ip) {
        super(id, price, ip);
    }

    public Phone(int id, int price) {
        this(id, price, null);
    }

    @Override
    public String getDeviceType() {
        return "Phone";
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(getId()) + Integer.hashCode(getPrice()) + getIp().hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (getDeviceType() != ((Phone) obj).getDeviceType()) return false;
        Phone phone = (Phone) obj;
        return getId() == phone.getId() && getPrice() == phone.getPrice() && getIp().equals(phone.getIp());
    }
}