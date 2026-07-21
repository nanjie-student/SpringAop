package org.practice.springcoreaopandconcurrence.service;


import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class ItemService {

    //查商品详情，第一次去数据库，之后走redis/内部缓存
    @Cacheable(value= "itemCache",key="#itemId")
    public String getItemById(Long itemId){
        System.out.println("---没命中缓存！正在查询数据库...itemId:" + itemId + "---");
        return "商品详情: iPhone 17 (ID: " + itemId + ")";
    }
}
