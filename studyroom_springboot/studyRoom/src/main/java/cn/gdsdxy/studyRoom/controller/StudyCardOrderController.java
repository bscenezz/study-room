package cn.gdsdxy.studyRoom.controller;

import cn.gdsdxy.studyRoom.entity.Seats;
import cn.gdsdxy.studyRoom.entity.StudyCardOrder;
import cn.gdsdxy.studyRoom.entity.VSeats;
import cn.gdsdxy.studyRoom.service.SeatService;
import cn.gdsdxy.studyRoom.service.StudyCardOrderService;
import cn.gdsdxy.studyRoom.service.VSeatsService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudyCardOrderController {

    @Autowired
    private StudyCardOrderService studyCardOrderService;

    // 获取指定用户的订单列表
    @GetMapping("/api/user/{userName}")
    public ResponseEntity<List<StudyCardOrder>> getOrdersByUserName(@PathVariable("userName") String useName) {
        List<StudyCardOrder> orders = studyCardOrderService.getOrdersByUserUseName(useName);
        return ResponseEntity.ok(orders);
    }

    @PostMapping("/api/purchase")
    public ResponseEntity<?> purchaseItem(@RequestBody StudyCardOrder studyCardOrder) {
        try {
            StudyCardOrder savedOrder = studyCardOrderService.createOrder(studyCardOrder);
            return ResponseEntity.ok("购买成功");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("购买失败: " + e.getMessage());
        }
    }

//    // 更新订单状态
//    @PutMapping("/{orderId}/status")
//    public ResponseEntity<Void> updateOrderStatus(@PathVariable Integer orderId, @RequestParam String status) {
//        boolean result = studyCardOrderService.updateOrderStatus(orderId, status);
//        if (result) {
//            return ResponseEntity.ok().build();
//        } else {
//            return ResponseEntity.badRequest().build();
//        }
//    }

}