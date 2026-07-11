package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

// Activity7.java
public class activity7 extends AppCompatActivity {
    private ImageView imageView;
    private TextView resultText;
    private String itemId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity7);

        imageView = findViewById(R.id.imageView);
        resultText = findViewById(R.id.resultText);
        itemId = getIntent().getStringExtra("ITEM_ID");

        loadData();

        findViewById(R.id.OpenCameraBtn).setOnClickListener(v -> {
            Intent i = new Intent(this, activity5.class);
            i.putExtra("ITEM_ID", itemId);
            startActivity(i);
        });

        findViewById(R.id.deleteBtn).setOnClickListener(v -> {
            deleteFromFirebase();
            startActivity(new Intent(this, activity6.class));
        });

        findViewById(R.id.cancelBtn).setOnClickListener(v -> startActivity(new Intent(this, activity6.class)));
    }

    private void loadData() {
        // Load data using itemId from Firebase and image from local storage
    }

    private void deleteFromFirebase() {
        // Delete item from Firebase and image from internal storage
    }
}
