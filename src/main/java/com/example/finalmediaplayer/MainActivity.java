package com.example.finalmediaplayer;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.ListView;

public class MainActivity extends AppCompatActivity {
    ListView listView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Model musicPlayer = new Model();
        onInIt();

    }

    public void onInIt(){
        listView = findViewById(R.id.listViewSong);
    }



}