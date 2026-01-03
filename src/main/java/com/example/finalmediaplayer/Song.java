package com.example.finalmediaplayer;


import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;


import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class Song extends RecyclerView.Adapter<Song.viewHolder>{
ArrayList<Model> songlist;
Context context;

  public Song(ArrayList<Model> songlist, Context context) {
    this.songlist = songlist;
    this.context = context;
  }

  @Override
  public viewHolder onCreateViewHolder( ViewGroup parent, int viewType) {
   View view = LayoutInflater.from(context).inflate(R.layout.recycleritem, parent, false);
   return new Song(view);
  }

  @Override
  public void onBindViewHolder(viewHolder holder, @SuppressLint("RecyclerView") int position) {
    Model Data = songlist.get(position);
    holder.musicText.setText(Data.getName());

    holder.itemView.setOnClickListener(new View.OnClickListener() {
      @Override
      public void onClick(View view) {

        Player.getInstance().reset();
        Player.index = position;
        Intent intent = new Intent(context, MusicPlayer.class);
        intent.putExtra("LIST", songlist);
        context.startActivity(intent);
      }
    });
  }

  @Override
  public int getItemCount() {
    return songlist.size();
  }


  public class viewHolder extends RecyclerView.ViewHolder{
    TextView musicText;
    ImageView iconimage;

    public viewHolder( View itemView) {
      super(itemView);
      musicText = itemView.findViewById(R.id.musictext);
      iconimage = itemView.findViewById(R.id.iconimage);
    }
  }
}
