package com.ayushi.hello.world.Service;

import com.ayushi.hello.world.MessageResponse.MessageResponse;
import org.springframework.stereotype.Service;

@Service
public class HelloService {

    public MessageResponse getHelloMessage(){
        return new MessageResponse("hello world form spring boot");
    }
}
