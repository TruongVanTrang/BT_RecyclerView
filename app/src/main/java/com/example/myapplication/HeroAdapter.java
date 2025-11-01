package com.example.myapplication;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import java.util.ArrayList;

public class HeroAdapter extends RecyclerView.Adapter<HeroAdapter.ViewHolder> {
    private final Context context;
    private final ArrayList<Hero> heroes;
    public HeroAdapter(Context context, ArrayList<Hero> heroes) {
        this.context = context;
        this.heroes = heroes;
    }
    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imageHero;
        TextView textName;
        RecyclerView recyclerDetails;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            imageHero = itemView.findViewById(R.id.image_hero);
            textName = itemView.findViewById(R.id.text_name);
            recyclerDetails = itemView.findViewById(R.id.recyclerDetails);
        }
    }
    @NonNull
    @Override
    public HeroAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_hero, parent, false);
        return new ViewHolder(view);
    }
    @Override
    public void onBindViewHolder(@NonNull HeroAdapter.ViewHolder holder, int position) {
        Hero hero = heroes.get(position);
        holder.textName.setText(hero.getName());
        Glide.with(context).load(hero.getImage()).into(holder.imageHero);
        holder.recyclerDetails.setLayoutManager(
                new LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false)
        );
        holder.recyclerDetails.setAdapter(new DetailAdapter(context, hero.getDetails()));
    }
    @Override
    public int getItemCount() {
        return heroes.size();
    }
}
