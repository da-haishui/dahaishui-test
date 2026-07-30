package edu.hut.zh.Questions;

import java.util.Arrays;

public class Question {
    private int id;
    private String text;
    private String[] choices;

    public Question(String text, int id, String[] choices) {
        this.text = text;
        this.id = id;
        this.choices = choices;
    }

    public Question() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public String[] getChoices() {
        return choices;
    }

    public void setChoices(String[] choices) {
        this.choices = choices;
    }

    public void printMsg() {
        System.out.print("第 " + id + "题:  " + text + " Choices: ");
        for (String choice : choices) {
            System.out.print(choice + " ");
        }
    }

    public boolean check(String answer) {
        if (answer.equals(choices[0])) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public String toString() {
        return "Question{" +
                "id=" + id +
                ", text='" + text + '\'' +
                ", choices=" + Arrays.toString(choices) +
                '}';
    }
}
