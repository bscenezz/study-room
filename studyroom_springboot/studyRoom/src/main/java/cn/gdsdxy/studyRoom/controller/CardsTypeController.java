package cn.gdsdxy.studyRoom.controller;

import cn.gdsdxy.studyRoom.entity.CardTypes;
import cn.gdsdxy.studyRoom.entity.VCards;
import cn.gdsdxy.studyRoom.service.CardsTypeService;
import cn.gdsdxy.studyRoom.service.VCardsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class CardsTypeController {

    @Autowired
    private CardsTypeService cardsTypeService;


    @GetMapping("/api/vCards")
        public List<CardTypes> getTabs() {
            return cardsTypeService.getAllTabsWithItems();
        }

}