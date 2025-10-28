package cn.gdsdxy.studyRoom.repository;

import cn.gdsdxy.studyRoom.entity.Cards;
import cn.gdsdxy.studyRoom.entity.Seats;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;

import java.util.List;

@Mapper
@Repository
public interface CardsRepository extends BaseMapper<Cards> {
    @Select("SELECT * FROM cards WHERE card_type_id = #{card_type_id}")
    List<Cards> selectItemsByCardTypeId(Integer cardTypeId);

}

