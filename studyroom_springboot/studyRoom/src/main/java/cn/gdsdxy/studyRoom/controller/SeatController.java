package cn.gdsdxy.studyRoom.controller;

import cn.gdsdxy.studyRoom.entity.SeatUpdateRequest;
import cn.gdsdxy.studyRoom.entity.Seats;
import cn.gdsdxy.studyRoom.entity.VSeats;
import cn.gdsdxy.studyRoom.service.SeatService;
import cn.gdsdxy.studyRoom.service.VSeatsService;
import cn.gdsdxy.studyRoom.util.FwResult;
import cn.gdsdxy.studyRoom.vo.VSeatsVo;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class SeatController {

    @Autowired
    private SeatService seatService;
    @Autowired
    private VSeatsService vSeatsService;

    @GetMapping("/api/seats")
    public Seats[] getAllSeats() {
        List<Seats> seatList = seatService.findAllSeats();
        // 将List转换为数组
        return seatList.toArray(new Seats[0]);
    }
    @GetMapping("/api/seat/{storeId}")
    public List<VSeats> getSeatsByStoreId(@PathVariable("storeId") String storeId) {
        Integer StoreId=Integer.parseInt(storeId);
        return vSeatsService.getSeatsByStoreId(StoreId);
    }

    @PostMapping ("/api/update-occupied/")
    public ResponseEntity<String> updateSeatOccupied(@RequestBody  List<Seats> seatIds) {
        boolean updated = vSeatsService.updateSeatOccupiedStatus(seatIds);
        if (updated) {
            return ResponseEntity.ok("座位状态更新成功！");
        } else {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("座位状态更新失败。");
        }
    }

}