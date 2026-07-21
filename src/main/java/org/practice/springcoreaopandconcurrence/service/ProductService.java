package org.practice.springcoreaopandconcurrence.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class ProductService {
//    public String getProductDetailWrong(Long id){
//        return this.getItemByIdInner(id);
//    }
//
//    @Cacheable(value="itemCache",key = "#id")
//    private String getItemByIdInner(Long id) {
//        System.out.println("---正在查找数据库---");
//        return "商品详情";
//    }

    //正确示范
    @Autowired
    private ItemService itemService;

    public String getProductDetailCorrect(Long id){
        return itemService.getItemById(id);
    }


}
