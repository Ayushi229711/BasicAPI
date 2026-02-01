package com.ayushi.hello.world.Controller;

import com.ayushi.hello.world.MessageResponse.MessageResponse;
import com.ayushi.hello.world.Service.HelloService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloWorldController {
    private final HelloService helloService;

    public HelloWorldController(HelloService helloService){
        this.helloService = helloService;
    }

    @GetMapping("/hello")
    public MessageResponse sayHello(){
        return helloService.getHelloMessage();
    }
}
