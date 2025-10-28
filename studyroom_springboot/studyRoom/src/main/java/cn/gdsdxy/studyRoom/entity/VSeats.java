package cn.gdsdxy.studyRoom.entity;

import lombok.Data;

import java.util.List;


@Data
public class VSeats {

  private String name;
  private String seatName;
  private long occupied;
  private Integer storeId;
  private long id;

}
