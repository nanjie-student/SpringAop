package org.practice.springcoreaopandconcurrence.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
public class OrderService {

    @Autowired
    private StockService stockService;

    @Autowired
    private NotificationService notificationService;

    @Autowired
    private ItemService itemService;



    public String createOrder(Long userId,Long itemId){
        System.out.println("---收到下单请求（主线程：" + Thread.currentThread().getName());
        //1.查商品
        String item = itemService.getItemById(itemId);
        //2.异步通知
        notificationService.sendOrderSms(userId);
        //3.扣库存
        stockService.reduceStock(itemId);



        return "下单成功";
    }




    /*
    正确操作流程：跨类调用代理对象
    **/
//    public void createOrderCorrect(Long userId, Long itemId){
//        System.out.println("----收到下单请求（主线程：" + Thread.currentThread().getName());
//        //1.异步发送短信,成功开启task - 1线程
//        notificationService.sendOrderSms(userId);
//        //2.跨类调用事务
//        stockService.reduceStock(itemId);
//    }
}
