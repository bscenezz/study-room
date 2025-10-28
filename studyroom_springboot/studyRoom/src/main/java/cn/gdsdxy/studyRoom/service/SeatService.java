package cn.gdsdxy.studyRoom.service;

import cn.gdsdxy.studyRoom.entity.Seats;
import cn.gdsdxy.studyRoom.entity.VSeats;
import cn.gdsdxy.studyRoom.repository.SeatRepository;
import cn.gdsdxy.studyRoom.repository.VSeatsRepository;
import cn.gdsdxy.studyRoom.util.FwResult;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SeatService {

    @Autowired
    private SeatRepository seatRepository;


    /**
     * 检索全部座位数据
     * @return 返回所有座位信息的列表
     */
    public List<Seats> findAllSeats() {
        return seatRepository.selectList(null);
    }

    public List<Seats> getSeatsByStoreId(long storeId) {
        return seatRepository.selectList(
                new QueryWrapper<Seats>().eq("store_id", storeId)
        );
    }

}