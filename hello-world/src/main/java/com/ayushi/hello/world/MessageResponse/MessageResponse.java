package com.ayushi.hello.world.MessageResponse;

public class MessageResponse {
    private String message;

    public MessageResponse(String message){   //paramertized CONSTRUCTOR -> encapsulation messsage cant be changed later
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
