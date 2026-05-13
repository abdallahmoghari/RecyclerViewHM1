package com.example.recyclerviewhm1;

import android.app.Activity;
import android.os.Bundle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        RecyclerView appsRecyclerView = findViewById(R.id.appsRecyclerView);

        ArrayList<AppItem> appList = new ArrayList<>();

        appList.add(new AppItem(
                1,
                R.drawable.block_blast,
                "Block Blast!",
                "Puzzle • Block • Casual • Offline",
                "4.5",
                "161 MB",
                "",
                ""

        ));

        appList.add(new AppItem(
                2,
                R.drawable.vita_mahjong,
                "Vita Mahjong",
                "Board • Puzzle • Mahjong solitaire",
                "4.6",
                "142 MB",
                "",
                ""
        ));

        appList.add(new AppItem(
                3,
                R.drawable.jigsolitaire,
                "Jigsolitaire",
                "Puzzle",
                "4.3",
                "71 MB",
                "",
                ""
        ));

        appList.add(new AppItem(
                4,
                R.drawable.tile_explorer,
                "Tile Explorer - Triple Match",
                "Puzzle • Match 3 • Casual • Offline",
                "4.5",
                "",
                "Event",
                "Ends in 6 days"
        ));

        appList.add(new AppItem(
                5,
                R.drawable.water_match,
                "Water Match™ - ASMR Water Sort",
                "Casual",
                "4.7",
                "174 MB",
                "",
                ""
        ));

        appList.add(new AppItem(
                6,
                R.drawable.roblox,
                "Roblox",
                "Adventure • Simulation • Sandbox",
                "4.4",
                "",
                "Event",
                "Ends in 3 days"
        ));

        appList.add(new AppItem(
                7,
                R.drawable.happy_color,
                "Happy Color®: Colouring Game",
                "Board • Art • Casual",
                "4.6",
                "89 MB",
                "",
                ""
        ));

        appList.add(new AppItem(
                8,
                R.drawable.candy_match,
                "Candy Match",
                "Puzzle • Match 3 • Offline",
                "4.5",
                "120 MB",
                "",
                ""
        ));

        AppAdapter appAdapter = new AppAdapter(appList);

        appsRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        appsRecyclerView.setAdapter(appAdapter);
    }
}