package edu.hut.zh;

class AgeOutOfBoundsException extends Exception {
    //空参构造
    public AgeOutOfBoundsException() {
    }

    //        有参构造
    public AgeOutOfBoundsException(String message) {
        super(message);
    }
}
