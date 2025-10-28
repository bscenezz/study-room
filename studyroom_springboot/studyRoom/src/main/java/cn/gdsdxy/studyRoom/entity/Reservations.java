package cn.gdsdxy.studyRoom.entity;

public class Reservations {

  private long id;
  private long seatId;
  private long userId;
  private java.sql.Timestamp reservationTime;


  public long getId() {
    return id;
  }

  public void setId(long id) {
    this.id = id;
  }


  public long getSeatId() {
    return seatId;
  }

  public void setSeatId(long seatId) {
    this.seatId = seatId;
  }


  public long getUserId() {
    return userId;
  }

  public void setUserId(long userId) {
    this.userId = userId;
  }


  public java.sql.Timestamp getReservationTime() {
    return reservationTime;
  }

  public void setReservationTime(java.sql.Timestamp reservationTime) {
    this.reservationTime = reservationTime;
  }

}
