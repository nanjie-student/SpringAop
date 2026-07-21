package org.practice.springcoreaopandconcurrence.service;


import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class StockService {
    @Transactional
    public void reduceStock(Long itemId){
        System.out.println("1.开始扣减库存" + itemId);
        throw new RuntimeException("库存不足，扣减失败");
    }
}
