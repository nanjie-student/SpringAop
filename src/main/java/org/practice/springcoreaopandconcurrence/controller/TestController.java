package org.practice.springcoreaopandconcurrence.controller;


import org.practice.springcoreaopandconcurrence.repository.UserRepository;
import org.practice.springcoreaopandconcurrence.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/test")
public class TestController {

    @Autowired
    private DemoService demoService;


    @Autowired
    private HelperServiceImpl helperService;


    @Autowired
    private UserRepository userRepository;

    @Autowired
    private OrderService orderService;


    @Autowired
    private AopTestService aopTestService;




    //test1: @Transactional doesn't roll back,this is wrong situation
    @GetMapping("/tx-fail")
    public String testTxFail(){
        try {
            demoService.testTxFailure();;
        }catch(Exception e){
            System.out.println("catch up the exception:" + e.getMessage());
        }
        long count = userRepository.count();
        return "事务失效测试完成，当前数据库记录总数：" + count;


    }
    //test2:@Transacyional 正常回滚(对比修复)
    @GetMapping("/tx-success")
    public String testTxSuccess(){
        try{
            helperService.doSaveCorrectly();
        }catch(Exception e){
            System.out.println("catch up the exception:" + e.getMessage());
        }
        long count = userRepository.count();
        return "事务正常测试完成！当前数据库记录总数：" + count;
    }
    //test3: @Async同步执行失效
    @GetMapping("/async-fail")
    public String testAsyncFail(){
        demoService.testAsyncFailure();
        return "请查看控制台打印的线程名字！";
    }

    //---test4:@Async异步执行对比修复
    @GetMapping("/async-success")
    public String testAsyncSuccess(){
        System.out.println("1.main thread name:" + Thread.currentThread().getName());
        helperService.doAsyncWorkCorrectly();
        return "Please check print thread name";
    }

    @GetMapping("/order/wrong")
    public String orderWrong(){
        aopTestService.createOrderWrong();
        return "错误逻辑执行完毕";
    }


    @GetMapping("/order/correct")
    public String orderCorrect(@RequestParam(defaultValue = "1001") Long userId, @RequestParam(defaultValue = "200") Long itemId){

        try{
            orderService.createOrder(userId,itemId);
        }catch(Exception e){
            return "正确逻辑扑捉到异常，事务已经回滚";
        }
        return "下单成功";


    }
    @GetMapping("/cache/wrong")
    public String cacheWrong() {
        // 调用两次内部方法
        aopTestService.getItemWrong(100L);
        aopTestService.getItemWrong(100L);
        return "请看控制台：内部调用了两次，数据库也被查了两次（缓存失效）！";
    }

    @GetMapping("/cache/correct")
    public String cacheCorrect() {
        // 调用两次跨类方法
        aopTestService.getItemCorrect(200L);
        aopTestService.getItemCorrect(200L);
        return "请看控制台：跨类调用了两次，但数据库只查了一次（缓存生效）！";
    }



}
