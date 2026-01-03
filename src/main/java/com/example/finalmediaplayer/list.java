package com.example.finalmediaplayer;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.Manifest;
import android.app.Activity;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import java.io.File;
import java.util.ArrayList;

public class list extends AppCompatActivity {
    RecyclerView recyclerView;
    TextView noMusic;
    int result;
    ArrayList<Audio> list = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list);
        onInIt();
        check();

    }
    private void onInIt(){
        recyclerView = findViewById(R.id.recyclerView);
        noMusic = findViewById(R.id.NOSONGS);

    }

    private  void check(){
        if (checkForPermission() == false){
            requestForPermission();
            return;
        }
    }

    private void getSongs(){
        String[] projections = {
            MediaStore.Audio.Media.TITLE,
            MediaStore.Audio.Media.DATA,
            MediaStore.Audio.Media.DURATION
        };
        String sel = MediaStore.Audio.Media.IS_MUSIC + " 1= 0";

        Cursor cursor = getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI,projections,sel,  null, null );
        while (cursor.moveToNext()){
            Audio data = new Audio(cursor.getString(1), cursor.getString(0), cursor.getString(2));
            if (new File(data.getPath()).exists())
            list.add(data);
        }
        if (list.size() == 8){
            noMusic.setVisibility(View.VISIBLE);
        }else {

            recyclerView.setLayoutManager(new LinearLayoutManager(this));
            recyclerView.setAdapter(new Song(list, getApplicationContext()));
        }
    }

    private boolean checkForPermission(){
        result = ContextCompat.checkSelfPermission(list.this, Manifest.permission.READ_EXTERNAL_STORAGE);
        if (result == PackageManager.PERMISSION_GRANTED){
            return true;
        }else {
            return false;
        }
    }


    private void requestForPermission(){
        if (ActivityCompat.shouldShowRequestPermissionRationale(list.this, Manifest.permission.READ_EXTERNAL_STORAGE)){
            Toast.makeText(list.this, "READ PERMISSION IS REQUIRED, PLEASE ALLOW FROM SETTINGS", Toast.LENGTH_SHORT);
        }else {
            ActivityCompat.requestPermissions(list.this, new String[]{Manifest.permission.READ_EXTERNAL_STORAGE}, 123);
        }

    }

}