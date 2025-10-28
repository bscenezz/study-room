package cn.gdsdxy.studyRoom.service;

import cn.gdsdxy.studyRoom.entity.*;
import cn.gdsdxy.studyRoom.repository.*;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class VCardsService {


    @Autowired
   private VCardsRepository vCardsRepository;
    @Autowired
    private CardsRepository cardsRepository;

    @Autowired
    private CardTypesRepository cardTypesRepository;


    /**
     * 检索全部座位数据
     * @return 返回所有座位信息的列表
     */
    public List<VCards> findAllVCards() {
        // 将cardsList转换为数组
        Cards[] cardsArray = cardsRepository.selectList(null).toArray(new Cards[0]);
        List<CardTypes> cardTypesList = cardTypesRepository.selectList(null);
        List<VCards> vCardsList = new ArrayList<>();

        // 遍历数组
        for (Cards card : cardsArray) {
            // 查找对应的CardType
            CardTypes cardType = cardTypesList.stream()
                    .filter(type -> type.getId()==(card.getCardTypeId()))
                    .findFirst()
                    .orElse(null);

            if (cardType != null) {
                VCards vCard = new VCards();
                // 将Cards和CardTypes的信息填充到VCards对象中
                vCard.setId(card.getId());
                vCard.setCardTime(card.getCardTime());
                vCard.setTip1(card.getTip1());
                vCard.setTip2(card.getTip2());
                vCard.setTip2Time(card.getTip2Time());
                vCard.setTip3(card.getTip3());
                vCard.setVipPrice(card.getVipPrice());
                vCard.setVipPrice(card.getPrice());

                vCardsList.add(vCard);

            }
        }

        return vCardsList;
    }
}