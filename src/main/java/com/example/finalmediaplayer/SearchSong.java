package com.example.finalmediaplayer;


import android.os.Environment;
import android.widget.ListView;

import java.io.File;
import java.lang.reflect.Array;
import java.util.ArrayList;

public class SearchSong {
    String[] newsongs;

    private ArrayList findSong(File file) {
        ArrayList<File> arrayList = new ArrayList<>();
        File[] files = file.listFiles();

        for (File single : files) {
            if (single.getName().endsWith("mp3")) {
                arrayList.addAll(findSong(single));

            } else {
                if (single.getName().endsWith(".mp3")) {
                    arrayList.add(single);
                }
            }
        }
        return arrayList;
    }

    private void showSongName() {
        final ArrayList<File> songs = findSong(Environment.getExternalStorageDirectory());

        newsongs = new String[songs.size()];
        for (int i = 0; i < songs.size(); i++) {
            newsongs[i] = songs.get(i).getName().toString().replace("mp3", "");

        }

    }
}






