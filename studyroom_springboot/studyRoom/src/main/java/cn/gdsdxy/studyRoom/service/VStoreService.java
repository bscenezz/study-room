package cn.gdsdxy.studyRoom.service;

import cn.gdsdxy.studyRoom.entity.VSeats;
import cn.gdsdxy.studyRoom.entity.VStore;
import cn.gdsdxy.studyRoom.repository.VSeatsRepository;
import cn.gdsdxy.studyRoom.repository.VStoreRepository;
import cn.gdsdxy.studyRoom.vo.VSeatsVo;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VStoreService {


    @Autowired
    private VStoreRepository vStoreRepository;

    public List<VStore> getStoreByStoreId(Integer storeId) {
        return vStoreRepository.selectList(
                new QueryWrapper<VStore>().eq("store_id", storeId)
        );
    }
}