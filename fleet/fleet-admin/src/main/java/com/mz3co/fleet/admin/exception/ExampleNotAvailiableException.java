package com.mz3co.fleet.admin.exception;

/**
 * Created by Apple on 8/3/15.
 */
public class ExampleNotAvailiableException extends Exception{
    @Override
    public String getMessage() {
        return "Example not found, should be ignored";
    }
}
