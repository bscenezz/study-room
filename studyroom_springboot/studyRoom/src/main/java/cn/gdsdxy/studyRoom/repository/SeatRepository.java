package cn.gdsdxy.studyRoom.repository;

import cn.gdsdxy.studyRoom.entity.Seats;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Update;
import org.springframework.stereotype.Repository;

import java.util.List;

@Mapper
@Repository
public interface SeatRepository extends BaseMapper<Seats> {

}

