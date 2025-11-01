package com.example.myapplication;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;

public class HeroActivity extends AppCompatActivity {
    private RecyclerView recyclerHero;
    private ArrayList<Hero> heroes;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hero);
        recyclerHero = findViewById(R.id.recyclerHero);
        recyclerHero.setLayoutManager(new LinearLayoutManager(this));
        heroes = new ArrayList<>();
        createHeroList();
        HeroAdapter adapter = new HeroAdapter(this, heroes);
        recyclerHero.setAdapter(adapter);
    }
    private void createHeroList() {
        heroes.add(new Hero("Thor", R.drawable.image_thor,
                Arrays.asList("Thần Sấm Sét", "Cầm búa Mjolnir", "Thành viên Avengers")));
        heroes.add(new Hero("Iron Man", R.drawable.image_ironman,
                Arrays.asList("Thiên tài công nghệ", "Bộ giáp bay", "Người sáng lập Avengers")));
        heroes.add(new Hero("Hulk", R.drawable.image_hulk,
                Arrays.asList("Sức mạnh khổng lồ", "Hóa xanh khi tức giận", "Nhà khoa học Bruce Banner")));
        heroes.add(new Hero("Spider Man", R.drawable.image_spiderman,
                Arrays.asList("Leo tường", "Giác quan nhện", "Tuổi teen năng động")));
    }
}
