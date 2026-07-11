package com.example.myapplication;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.io.IOException;


public class activity2 extends AppCompatActivity {
    private ImageView imageView;
    private TextView resultText;
    private String readerType;
    private Bitmap selectedImage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity2);

        imageView = findViewById(R.id.imageView);
        resultText = findViewById(R.id.resultText);

        // Get reader type (e.g. "barcode", "text", "content")
        readerType = getIntent().getStringExtra("READER_TYPE");

        // Get image resource ID passed from Activity1
        int imageResId = getIntent().getIntExtra("IMAGE_ID", -1);

        if (imageResId != -1) {
            // Display image
            imageView.setImageResource(imageResId);

            // Convert drawable resource to Bitmap for ML Kit
            selectedImage = BitmapFactory.decodeResource(getResources(), imageResId);
        } else {
            resultText.setText("No image ID passed.");
            return;
        }

        // Run analysis
        if (selectedImage != null) {
            analyzeImage(selectedImage, readerType);
        }

        // Open camera via Activity3
        findViewById(R.id.OpenCameraBtn).setOnClickListener(v -> {
            Intent intent = new Intent(this, activity3.class);
            intent.putExtra("READER_TYPE", readerType); // Optional if needed
            startActivity(intent);
        });
// Load Image from Gallery
        findViewById(R.id.LoadImageBtn).setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_PICK, android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
            startActivityForResult(intent, 101);
        });

        @Override
        protected void onActivityResult(int requestCode, int resultCode, Intent data) {
            super.onActivityResult(requestCode, resultCode, data);

            if (requestCode == 101 && resultCode == RESULT_OK && data != null && data.getData() != null) {
                try {
                    Uri imageUri = data.getData();

                    // Show the selected image
                    imageView.setImageURI(imageUri);

                    // Convert to InputImage for ML Kit (optional analysis)
                    selectedImage = MediaStore.Images.Media.getBitmap(this.getContentResolver(), imageUri);

                    // You can re-analyze it
                    analyzeImage(selectedImage, readerType);

                } catch (IOException e) {
                    e.printStackTrace();
                    resultText.setText("Failed to load image.");
                }
            }
        }

    }

    private void analyzeImage(Bitmap image, String type) {
        // Placeholder — insert ML Kit logic here
        resultText.setText("Analyzing with: " + type);
    }
}