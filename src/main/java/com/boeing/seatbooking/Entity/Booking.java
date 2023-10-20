package com.boeing.seatbooking.Entity;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Column;

@Entity
public class Booking {
  @Id
  @Column(name = "Employee_Id")
  private int employeeId;

  @Column(name = "Seat_no")
  private int seatno;

  @Column(name = "Tower_Name")
  private String towerName;

  @Column(name = "Floor_Name")
  private String floorName;

  @Column(name = "DateofBooking")
  private String dateofBooking;

  public int getEmployeeId() {
    return employeeId;
  }

  public void setEmployeeId(int employeeId) {
    this.employeeId = employeeId;
  }

  public int getSeatno() {
    return seatno;
  }

  public void setSeatno(int seatno) {
    this.seatno = seatno;
  }

  public String getTowerName() {
    return towerName;
  }

  public void setTowerName(String towerName) {
    this.towerName = towerName;
  }

  public String getFloorName() {
    return floorName;
  }

  public void setFloorName(String floorName) {
    this.floorName = floorName;
  }

  public String getDateofBooking() {
    return dateofBooking;
  }

  public void setDateofBooking(String dateofBooking) {
    this.dateofBooking = dateofBooking;
  }
}
