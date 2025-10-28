package cn.gdsdxy.studyRoom.repository;

import cn.gdsdxy.studyRoom.entity.Cards;
import cn.gdsdxy.studyRoom.entity.StudyCardOrder;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;

import java.util.List;

@Mapper
@Repository
public interface StudyCardOrderRepository extends BaseMapper<StudyCardOrder> {


}

