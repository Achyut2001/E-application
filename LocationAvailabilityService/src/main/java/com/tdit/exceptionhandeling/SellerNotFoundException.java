package com.tdit.exceptionhandeling;

public class SellerNotFoundException extends RuntimeException{
   public SellerNotFoundException(String msg){
        super(msg);
    }
}
