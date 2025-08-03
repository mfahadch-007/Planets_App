package com.example.planets_app;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ListView listView;
    ArrayList<PlanetModel> planetArray = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        listView = findViewById(R.id.listView);

        planetArray.add(new PlanetModel(R.drawable.mercury, "Mercury", "Moons: 12"));
        planetArray.add(new PlanetModel(R.drawable.venus, "Venus", "Moons: 2"));
        planetArray.add(new PlanetModel(R.drawable.earth,"Earth", "Moons: 1"));
        planetArray.add(new PlanetModel(R.drawable.mars, "Mars", "Moons: 3"));
        planetArray.add(new PlanetModel(R.drawable.jupiter, "Jupiter", "Moons: 4"));
        planetArray.add(new PlanetModel(R.drawable.saturn, "Saturn", "Moons: 5"));
        planetArray.add(new PlanetModel(R.drawable.uranus,"Uranus", "Moons: 6"));
        planetArray.add(new PlanetModel(R.drawable.neptune, "Neptune", "Moons: 7"));
        planetArray.add(new PlanetModel(R.drawable.pluto, "Pluto", "Moons: 10"));
        planetArray.add(new PlanetModel(R.drawable.mercury, "Mercury", "Moons: 12"));
        planetArray.add(new PlanetModel(R.drawable.venus, "Venus", "Moons: 2"));
        planetArray.add(new PlanetModel(R.drawable.earth,"Earth", "Moons: 1"));
        planetArray.add(new PlanetModel(R.drawable.mars, "Mars", "Moons: 3"));
        planetArray.add(new PlanetModel(R.drawable.jupiter, "Jupiter", "Moons: 4"));
        planetArray.add(new PlanetModel(R.drawable.saturn, "Saturn", "Moons: 5"));
        planetArray.add(new PlanetModel(R.drawable.uranus,"Uranus", "Moons: 6"));
        planetArray.add(new PlanetModel(R.drawable.neptune, "Neptune", "Moons: 7"));
        planetArray.add(new PlanetModel(R.drawable.pluto, "Pluto", "Moons: 10"));

        PlanetAdapter adapter = new PlanetAdapter(MainActivity.this, planetArray);

        listView.setAdapter(adapter);

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Toast.makeText(MainActivity.this, "Planet Name: " + planetArray.get(position).planet_Name ,Toast.LENGTH_SHORT).show();
            }
        });
    }
}