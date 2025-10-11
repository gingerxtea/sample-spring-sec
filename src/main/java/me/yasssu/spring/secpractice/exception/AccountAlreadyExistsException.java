package me.yasssu.spring.secpractice.exception;

public class AccountAlreadyExistsException extends RuntimeException{
    public AccountAlreadyExistsException(){
        super();
    }

    public AccountAlreadyExistsException(String message){
        super(message);
    }

    public AccountAlreadyExistsException(String message, RuntimeException e){
        super(message, e);
    }
}
