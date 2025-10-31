package com.ecommerce.project.exceptions;

public class APIException extends RuntimeException{
    //unique identifier used during Java object serialization and deserialization
    /*
    It’s a subclass of RuntimeException, which is Serializable.
    When you serialize an object (convert it into a byte stream to save or transfer),
    Java stores the serialVersionUID with it. Later, when you deserialize (reconstruct the object),
    Java checks if the serialVersionUID of the class matches the one in the stream.
    If they match: Deserialization proceeds.
    If they don't match: Java throws an InvalidClassException.
    * */

    //serialVersionUID is a primitive long value, not an object. Therefore, we used long instead of Long
    private static final long serialVersionUID = 1L;

    public APIException() {
    }

    public APIException(String message) {
        super(message);
    }
}
