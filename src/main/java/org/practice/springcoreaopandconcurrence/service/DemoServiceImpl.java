package org.practice.springcoreaopandconcurrence.service;

import org.practice.springcoreaopandconcurrence.entity.User;
import org.practice.springcoreaopandconcurrence.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DemoServiceImpl implements DemoService{

    @Autowired
    private UserRepository userRepository;



    //练习1.@Transactional不回滚
    @Override
    public void testTxFailure() {
        //错误：this滋调用
        this.doSave();

    }
    @Transactional(rollbackFor = Exception.class)
    public void doSave(){
        userRepository.save(new User("Test user"));
        throw new RuntimeException("故障抛出异常");

    }

    @Override
    public void testAsyncFailure() {
        System.out.println("1.主线程名字：" + Thread.currentThread().getName());
        //wrong:this 子调用，绕过了Spring AOP代理
        this.doAsyncWork();

    }
    @Async
    public void doAsyncWork(){
        System.out.println("异步线程的名字：" + Thread.currentThread().getName());
    }
}
