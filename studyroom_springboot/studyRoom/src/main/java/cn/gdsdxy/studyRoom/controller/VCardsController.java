package cn.gdsdxy.studyRoom.controller;

import cn.gdsdxy.studyRoom.entity.Seats;
import cn.gdsdxy.studyRoom.entity.VCards;
import cn.gdsdxy.studyRoom.entity.VSeats;
import cn.gdsdxy.studyRoom.service.SeatService;
import cn.gdsdxy.studyRoom.service.VCardsService;
import cn.gdsdxy.studyRoom.service.VSeatsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class VCardsController {

    @Autowired
    private VCardsService vCardsService;


    @GetMapping("/api/vCards/1")
    public VCards[] getAllVCards() {
        List<VCards> vCardsList = vCardsService.findAllVCards();
        // 将List转换为数组
        return vCardsList.toArray(new VCards[0]);
    }

}