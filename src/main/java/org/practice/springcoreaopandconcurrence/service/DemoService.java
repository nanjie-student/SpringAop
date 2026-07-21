package org.practice.springcoreaopandconcurrence.service;

public interface DemoService {

    //this wrong method lead @transactional not rolling back
    void testTxFailure();
    //this wrong method lead @Async
    void testAsyncFailure();
}
