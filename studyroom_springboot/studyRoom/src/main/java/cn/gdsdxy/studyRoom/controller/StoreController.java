package cn.gdsdxy.studyRoom.controller;

import cn.gdsdxy.studyRoom.entity.Seats;
import cn.gdsdxy.studyRoom.entity.Stores;
import cn.gdsdxy.studyRoom.entity.VSeats;
import cn.gdsdxy.studyRoom.entity.VStore;
import cn.gdsdxy.studyRoom.service.SeatService;
import cn.gdsdxy.studyRoom.service.StoreService;
import cn.gdsdxy.studyRoom.service.VSeatsService;
import cn.gdsdxy.studyRoom.service.VStoreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class StoreController {

    @Autowired
    private StoreService storeService;
    @Autowired
    private VStoreService vStoreService;

    @GetMapping("/api/stores")
    public List<Stores> getAllStores() {
        return storeService.findAllStores();
    }

    @GetMapping("/api/rooms/{storeId}")
    public List<VStore> getAllStores2(@PathVariable("storeId") Integer storeId) {
        return vStoreService.getStoreByStoreId(storeId);
    }
}