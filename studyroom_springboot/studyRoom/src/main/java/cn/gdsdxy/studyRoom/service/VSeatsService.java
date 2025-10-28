package cn.gdsdxy.studyRoom.service;

import cn.gdsdxy.studyRoom.entity.Seats;
import cn.gdsdxy.studyRoom.entity.VSeats;
import cn.gdsdxy.studyRoom.repository.SeatRepository;
import cn.gdsdxy.studyRoom.repository.VSeatsRepository;
import cn.gdsdxy.studyRoom.vo.VSeatsVo;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class VSeatsService {


    @Autowired
    private VSeatsRepository vSeatsRepository;
    @Autowired
    private SeatRepository seatRepository;
    public List<VSeats> getSeatsByStoreId(Integer StoreId) {
        return vSeatsRepository.selectList(
                new QueryWrapper<VSeats>().eq("store_id", StoreId)
        );
    }
    public boolean updateSeatOccupiedStatus(List<Seats> seatIds) {
        boolean isUpdated = false;

        for (Seats  seatId : seatIds) {
            // 创建更新条件
            UpdateWrapper<Seats> updateWrapper = new UpdateWrapper<>();
            updateWrapper.eq("id", seatId).set("occupied", 1);

            // 执行更新操作
            isUpdated = seatRepository.update(null, updateWrapper) > 0;

            // 如果更新失败，可以选择立即返回或继续尝试更新其他座位
            if (!isUpdated) {
                // 根据业务需求，决定是否中断循环
                // break; // 如果需要中断更新，取消注释此行
            }
        }

        return isUpdated;
    }
}