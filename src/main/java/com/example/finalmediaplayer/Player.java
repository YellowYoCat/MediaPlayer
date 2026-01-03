package com.example.finalmediaplayer;

import android.media.MediaPlayer;

public class Player {
    static MediaPlayer instance;

    public static MediaPlayer getInstance() {
        if (instance == null)  {
            instance = new MediaPlayer();
        }
        return instance;
    }

    public static int index = -1;
}
