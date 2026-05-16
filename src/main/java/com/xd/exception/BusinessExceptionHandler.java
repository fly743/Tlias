package com.xd.exception;

public class BusinessExceptionHandler  extends RuntimeException{

        public BusinessExceptionHandler() {
            super();
        }

        public BusinessExceptionHandler(String message) {
            super(message);
        }

}
