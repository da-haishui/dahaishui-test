package edu.hut.zh.Questions;

public class Test {
    public static void main(String[] args) {
        Question question = new Question("计算1+1", 1, new String[]{"等于1", "等于2", "等于3"});
        question.printMsg();
    }
}
