package com.sibsutis.devices;

public class PersonalComputer extends Device {
    public PersonalComputer(int id, int price, String ip) {
        super(id, price, ip);
    }

    public PersonalComputer(int id, int price) {
        this(id, price, null);
    }

    @Override
    public String getDeviceType() {
        return "PersonalComputer";
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(getId()) + Integer.hashCode(getPrice()) + getIp().hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (getDeviceType() != ((PersonalComputer) obj).getDeviceType()) return false;
        PersonalComputer pc = (PersonalComputer) obj;
        return getId() == pc.getId() && getPrice() == pc.getPrice() && getIp().equals(pc.getIp());
    }
}