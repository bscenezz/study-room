package cn.gdsdxy.studyRoom.repository;

import cn.gdsdxy.studyRoom.entity.CardTypes;
import cn.gdsdxy.studyRoom.entity.Cards;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;

import java.util.List;

@Mapper
@Repository
public interface CardTypesRepository extends BaseMapper<CardTypes> {
    @Select("SELECT * FROM Card_types")
    List<CardTypes> selectAllCardTypes();
}

