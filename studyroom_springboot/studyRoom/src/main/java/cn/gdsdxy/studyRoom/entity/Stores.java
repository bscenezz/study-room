package cn.gdsdxy.studyRoom.entity;


public class Stores {

  private long id;
  private String name;
  private String address;
  private String startTime;
  private String storeImg;


  public long getId() {
    return id;
  }

  public void setId(long id) {
    this.id = id;
  }


  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }


  public String getAddress() {
    return address;
  }

  public void setAddress(String address) {
    this.address = address;
  }


  public String getStartTime() {
    return startTime;
  }

  public void setStartTime(String startTime) {
    this.startTime = startTime;
  }


  public String getStoreImg() {
    return storeImg;
  }

  public void setStoreImg(String storeImg) {
    this.storeImg = storeImg;
  }

}
