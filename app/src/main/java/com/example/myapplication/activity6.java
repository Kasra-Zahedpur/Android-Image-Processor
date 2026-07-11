package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

// Activity6.java
public class activity6 extends AppCompatActivity {
    private ListView listView;
    private List<ItemModel> items;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity6);

        listView = findViewById(R.id.listView);
        items = new ArrayList<>();

        loadItemsFromFirebase();

        findViewById(R.id.addBtn).setOnClickListener(v -> startActivity(new Intent(this, activity1.class)));

        listView.setOnItemClickListener((parent, view, position, id) -> {
            Intent i = new Intent(this, activity7.class);
            i.putExtra("ITEM_ID", items.get(position).getId());
            startActivity(i);
        });
    }

    private void loadItemsFromFirebase() {
        // Query Firebase DB and load data into 'items'
        // Display images from local path associated with each item
    }
}
