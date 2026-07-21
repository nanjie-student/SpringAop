package org.practice.springcoreaopandconcurrence.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AopTestService {


    @Autowired
    private ItemService itemService;

    /*
    错误示范
    **/
    public String getItemWrong(Long id){
        System.out.println("---收到内部调用请求----");
        return this.innerGetItem(id);
    }

    @Cacheable(value = "itemCache",key="#id")
    public String innerGetItem(Long id) {
        System.out.println("内部数据库查询 itemId = " + id);
        return "商品详情: iPhone 17 (ID: " + id + ")";
    }
    // 跨类调用：缓存生效
    public String getItemCorrect(Long id) {
        System.out.println("--- 收到跨类调用请求 ---");
        return itemService.getItemById(id);
    }


    /*
    错误示范的类内部自调用
    **/
    public void createOrderWrong(){
        System.out.println("---收到下单请求（主线程：" + Thread.currentThread().getName());
        //1.内部类调用事务会失败
        try{
            this.innerReduceStock();

        }catch(Exception e){
            System.out.println("捕获到了内部异常，但是事务不会回滚");

        }
        //2.内部类调用异步会失败(失效，不会开启新线程)
        this.innerSendSms();

    }
    @Async
    private void innerSendSms() {
        System.out.println("1.执行扣库存");
        throw new RuntimeException("库存不够啦");
    }
    @Transactional
    private void innerReduceStock() {
        System.out.println("2.发送短信，当前线程：" + Thread.currentThread().getName());
    }
}
