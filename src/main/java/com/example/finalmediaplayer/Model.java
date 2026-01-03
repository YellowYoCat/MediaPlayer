package com.example.finalmediaplayer;
import java.io.Serializable;


public class Model implements Serializable {
    private String way;
    private String name;
    private String time;

    public String getWay() {
        return way;
    }

    public void setWay(String way) {
        this.way = way;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }
}
