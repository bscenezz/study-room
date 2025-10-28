package cn.gdsdxy.studyRoom.entity;


import lombok.Data;

import java.util.List;

@Data
public class CardTypes {

  private Integer id;
  private String title;
  private List<Cards> cardsList;
}
