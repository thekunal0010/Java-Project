package com.events.exception;

// Topic 7: User Defined Exception
public class EventException extends Exception {

    private int errorCode;

    public EventException(String message) {
        super(message);
        this.errorCode = 0;
    }

    public EventException(String message, int errorCode) {
        super(message);
        this.errorCode = errorCode;
    }

    public int getErrorCode() {
        return errorCode;
    }
}
