package com.carrental.car_rental.Exception;

public class ResourceNotFoundException extends RuntimeException
{
    public ResourceNotFoundException(String message) 
    {
        super(message);
    }
}
