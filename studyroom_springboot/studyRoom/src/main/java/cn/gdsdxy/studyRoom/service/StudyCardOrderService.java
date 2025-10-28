package cn.gdsdxy.studyRoom.service;

import cn.gdsdxy.studyRoom.entity.CardTypes;
import cn.gdsdxy.studyRoom.entity.Cards;
import cn.gdsdxy.studyRoom.entity.StudyCardOrder;
import cn.gdsdxy.studyRoom.repository.CardTypesRepository;
import cn.gdsdxy.studyRoom.repository.CardsRepository;
import cn.gdsdxy.studyRoom.repository.StudyCardOrderRepository;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

import static com.baomidou.mybatisplus.extension.toolkit.Db.list;
import static com.baomidou.mybatisplus.extension.toolkit.Db.updateById;

@Service
public class StudyCardOrderService {
    @Autowired
    private StudyCardOrderRepository studyCardOrderRepository;
    // 获取指定用户的订单列表
    public List<StudyCardOrder> getOrdersByUserUseName(String username) {
        QueryWrapper<StudyCardOrder> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_name", username);
        return studyCardOrderRepository.selectList(queryWrapper);
    }

    public StudyCardOrder createOrder(StudyCardOrder studyCardOrder) {
        // 使用 MyBatis 的 insert 方法插入数据
        int result = studyCardOrderRepository.insert(studyCardOrder);
        if (result > 0) {
            // 插入成功，返回插入后的订单信息（可能包含自增主键）
            return studyCardOrder;
        } else {
            // 插入失败，可以抛出自定义异常或返回 null
            return null;
        }
    }


//    // 更新订单状态
//    public boolean updateOrderStatus(Integer orderId, String status) {
//        StudyCardOrder order = new StudyCardOrder();
//        order.setId(orderId);
//        order.setStatus(status);
//        return updateById(order);
//    }

}