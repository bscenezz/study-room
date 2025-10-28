package cn.gdsdxy.studyRoom.entity;

import lombok.Data;

import java.util.Date;

@Data
public class User {

  private long id;
  private String username;
  private String password;
  private String nickname;
  private String phone;
  private String email;
  private Date birthdate;
  private String address;
}
