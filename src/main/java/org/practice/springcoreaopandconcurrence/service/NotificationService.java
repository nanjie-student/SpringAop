package org.practice.springcoreaopandconcurrence.service;


import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    @Async
    public void sendOrderSms(Long userId){
        System.out.println("2.[异步准备]发送下单信息，userId：" + userId +",线程："+ Thread.currentThread().getName());
    }
}
