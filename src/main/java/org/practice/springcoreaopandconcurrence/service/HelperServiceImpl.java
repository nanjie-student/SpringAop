package org.practice.springcoreaopandconcurrence.service;


import org.practice.springcoreaopandconcurrence.entity.User;
import org.practice.springcoreaopandconcurrence.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class HelperServiceImpl {

    @Autowired
    private UserRepository userRepository;


    @Transactional(rollbackFor = Exception.class)
    public void doSaveCorrectly(){
        userRepository.save(new User("Correct User"));
        throw new RuntimeException("故意抛出异常");
    }
    @Async
    public void doAsyncWorkCorrectly(){
        System.out.println("Correct thread name:" + Thread.currentThread().getName());
    }


}
