package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

// Activity5.java
public class activity5 extends AppCompatActivity {
    private EditText resultEditText;
    private ImageView imageView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity5);

        resultEditText = findViewById(R.id.resultEditText);
        imageView = findViewById(R.id.imageView);

        resultEditText.setText(getIntent().getStringExtra("RESULT_TEXT"));
        imageView.setImageBitmap(ImageHolder.getBitmap());

        findViewById(R.id.saveBtn).setOnClickListener(v -> saveToFirebase());
    }

    private void saveToFirebase() {
        String result = resultEditText.getText().toString();
        // Save result to Firebase Realtime DB
        // Save image to internal storage with unique filename
        startActivity(new Intent(this, activity6.class));
    }
}
