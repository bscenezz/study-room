package cn.gdsdxy.studyRoom.repository;

import cn.gdsdxy.studyRoom.entity.Seats;
import cn.gdsdxy.studyRoom.entity.VSeats;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

@Mapper
@Repository
public interface VSeatsRepository extends BaseMapper<VSeats> {

}

