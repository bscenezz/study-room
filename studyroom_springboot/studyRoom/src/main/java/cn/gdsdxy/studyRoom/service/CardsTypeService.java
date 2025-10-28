package cn.gdsdxy.studyRoom.service;

import cn.gdsdxy.studyRoom.entity.CardTypes;
import cn.gdsdxy.studyRoom.entity.Cards;
import cn.gdsdxy.studyRoom.entity.VCards;
import cn.gdsdxy.studyRoom.repository.CardTypesRepository;
import cn.gdsdxy.studyRoom.repository.CardsRepository;
import cn.gdsdxy.studyRoom.repository.VCardsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CardsTypeService {
    @Autowired
    private CardTypesRepository cardTypesRepository;
    @Autowired
    private CardsRepository cardsRepository;


    public List<CardTypes> getAllTabsWithItems() {
        List<CardTypes> cardTypesList = cardTypesRepository.selectAllCardTypes();
        for (CardTypes cardTypes : cardTypesList) {
            // 假设每个Tab都有一个唯一的ID，用于查询对应的Items
            List<Cards> cardsList= cardsRepository.selectItemsByCardTypeId(cardTypes.getId());
            cardTypes.setCardsList(cardsList);
        }
        return cardTypesList;
    }

//    public List<CardTypes> getAllCardTypes() {
//        return cardTypesRepository.selectAllCardTypes();
//    }
}