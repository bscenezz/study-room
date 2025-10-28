package cn.gdsdxy.studyRoom.service;

import cn.gdsdxy.studyRoom.entity.Seats;
import cn.gdsdxy.studyRoom.entity.Stores;
import cn.gdsdxy.studyRoom.repository.SeatRepository;
import cn.gdsdxy.studyRoom.repository.StoreRepository;
import cn.gdsdxy.studyRoom.repository.VSeatsRepository;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StoreService {

    @Autowired
    private StoreRepository storeRepository;

    /**
     * 检索全部座位数据
     * @return 返回所有座位信息的列表
     */
    public List<Stores> findAllStores() {
        return storeRepository.selectList(null);
    }



}