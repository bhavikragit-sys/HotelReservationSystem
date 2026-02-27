package com.Hotel.Model;

public class Reservation {
    int Id;
    String GuestName;
    int roomNo;
    String contactNo;


    public Reservation(int id, String guestName, int roomNo, String contactNo, String date) {
        Id = id;
        GuestName = guestName;
        this.roomNo = roomNo;
        this.contactNo = contactNo;

    }

    public int getId() {
        return Id;
    }

    public void setId(int id) {
        Id = id;
    }

    public String getGuestName() {
        return GuestName;
    }

    public void setGuestName(String guestName) {
        GuestName = guestName;
    }

    public int getRoomNo() {
        return roomNo;
    }

    public void setRoomNo(int roomNo) {
        this.roomNo = roomNo;
    }

    public String getContactNo() {
        return contactNo;
    }

    public void setContactNo(String contactNo) {
        this.contactNo = contactNo;
    }

    @Override
    public String toString() {
        return "Reservation{" +
                "Id=" + Id +
                ", GuestName='" + GuestName + '\'' +
                ", roomNo=" + roomNo +
                ", contactNo='" + contactNo + '\'' +
                '}';
    }
}

