package cn.gdsdxy.studyRoom.entity;

import lombok.Data;


public class Seats {

  private long id;
  private long storeId;
  private String seatName;
  private long occupied;


  public long getId() {
    return id;
  }

  public void setId(long id) {
    this.id = id;
  }


  public long getStoreId() {
    return storeId;
  }

  public void setStoreId(long storeId) {
    this.storeId = storeId;
  }


  public String getSeatName() {
    return seatName;
  }

  public void setSeatName(String seatName) {
    this.seatName = seatName;
  }


  public long getOccupied() {
    return occupied;
  }

  public void setOccupied(long occupied) {
    this.occupied = occupied;
  }

}
