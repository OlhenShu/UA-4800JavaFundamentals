package com.softserve.academy.module10.pracTask.task1;

public class HeavyBox {

    private int weight;
    private String content;

    public HeavyBox() {
    }

    public HeavyBox(String content, int weight) {
        this.content = content;
        this.weight = weight;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public int getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

     @Override
    public String toString() {
         return "Weight: " + weight + ", content: " + content;
    }

}
