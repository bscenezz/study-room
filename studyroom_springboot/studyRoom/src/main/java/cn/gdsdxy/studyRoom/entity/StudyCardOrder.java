package cn.gdsdxy.studyRoom.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("study_card_order")
public class StudyCardOrder {
  @TableId(type = IdType.AUTO)
  private Integer id;
  private String userName;
  private String cardName;
  private String duration;
  private double price;
  private java.sql.Timestamp purchaseTime;
  private String status;
}
