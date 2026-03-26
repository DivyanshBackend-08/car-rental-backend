package com.carrental.car_rental.Exception;

public class UnauthorizedException extends RuntimeException
{
    public UnauthorizedException(String message) 
    {
        super(message);
    }    
}
