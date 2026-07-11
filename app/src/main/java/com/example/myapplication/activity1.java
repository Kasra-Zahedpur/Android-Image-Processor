package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

public class activity1 extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity1);

        findViewById(R.id.BarcodeReaderBtn).setOnClickListener(v ->
                openReader("barcode", R.drawable.barcode));

        findViewById(R.id.Content).setOnClickListener(v ->
                openReader("content", R.drawable.content));

        findViewById(R.id.Text_Reader).setOnClickListener(v ->
                openReader("text", R.drawable.text));

        findViewById(R.id.viewListBtn).setOnClickListener(v ->
                startActivity(new Intent(this, activity6.class))
        );
    }

    private void openReader(String readerType, int imageResId) {
        Intent intent = new Intent(this, activity2.class);
        intent.putExtra("READER_TYPE", readerType);
        intent.putExtra("IMAGE_ID", imageResId);
        startActivity(intent);
    }
}