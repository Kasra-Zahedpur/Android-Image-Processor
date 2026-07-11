package com.example.myapplication;

import android.Manifest;
import android.content.ContentValues;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.text.Html;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.mlkit.vision.barcode.BarcodeScanner;
import com.google.mlkit.vision.barcode.BarcodeScannerOptions;
import com.google.mlkit.vision.barcode.BarcodeScanning;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.google.mlkit.vision.common.InputImage;
import com.google.mlkit.vision.label.ImageLabel;
import com.google.mlkit.vision.label.ImageLabeling;
import com.google.mlkit.vision.label.defaults.ImageLabelerOptions;
import com.google.mlkit.vision.text.Text;
import com.google.mlkit.vision.text.TextRecognition;
import com.google.mlkit.vision.text.latin.TextRecognizerOptions;

import java.io.IOException;
import java.util.List;

public class activity3 extends AppCompatActivity {

    private static final int REQUEST_PERMISSION = 3000;
    private Uri imageFileUri;
    private ImageView imageView;
    private TextView textViewOutput;

    enum ScanMode {
        BARCODE, CONTENT, TEXT
    }

    private ScanMode scanMode = ScanMode.BARCODE; // Change this to CONTENT or TEXT as needed

    ActivityResultLauncher<Intent> activityResultLauncher =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(),
                    new ActivityResultCallback<ActivityResult>() {
                        @Override
                        public void onActivityResult(ActivityResult result) {
                            if (result.getResultCode() == RESULT_OK) {
                                Intent data = result.getData();
                                if (data != null && data.getData() != null) {
                                    imageFileUri = data.getData();
                                }
                                imageView.setImageURI(imageFileUri);
                                try {
                                    InputImage image = InputImage.fromFilePath(getBaseContext(), imageFileUri);
                                    processImage(image);
                                } catch (IOException e) {
                                    e.printStackTrace();
                                }
                            }
                        }
                    });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity3); // Ensure layout name matches
        imageView = findViewById(R.id.imageViewMLKit);
        textViewOutput = findViewById(R.id.textViewMLKit);
    }

    public void openCamera(View view) {
        if (!checkPermission()) return;
        Intent takePhotoIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        imageFileUri = getContentResolver().insert(
                MediaStore.Images.Media.EXTERNAL_CONTENT_URI, new ContentValues());
        takePhotoIntent.putExtra(MediaStore.EXTRA_OUTPUT, imageFileUri);
        activityResultLauncher.launch(takePhotoIntent);
    }

    public void loadImage(View view) {
        Intent galleryIntent = new Intent(Intent.ACTION_PICK,
                MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        activityResultLauncher.launch(galleryIntent);
    }

    private boolean checkPermission() {
        boolean granted = ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
                == PackageManager.PERMISSION_GRANTED;
        if (!granted) {
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.CAMERA}, REQUEST_PERMISSION);
        }
        return granted;
    }

    private void processImage(InputImage image) {
        textViewOutput.setText("");
        switch (scanMode) {
            case BARCODE:
                processImageFromBarcodeReader(image);
                break;
            case CONTENT:
                processImageFromContentReader(image);
                break;
            case TEXT:
                processImageFromTextReader(image);
                break;
        }
    }

    // === ML Kit Barcode ===
    public void processImageFromBarcodeReader(InputImage image) {
        BarcodeScannerOptions options =
                new BarcodeScannerOptions.Builder()
                        .setBarcodeFormats(Barcode.FORMAT_ALL_FORMATS).build();
        BarcodeScanner scanner = BarcodeScanning.getClient(options);
        scanner.process(image)
                .addOnSuccessListener(barcodes -> {
                    textViewOutput.append(Html.fromHtml("<font color='navy'><b>Detected barcode:</b></font><br>", Html.FROM_HTML_MODE_LEGACY));
                    if (barcodes.isEmpty()) {
                        textViewOutput.append("  No barcode found.\n");
                    } else {
                        for (Barcode barcode : barcodes) {
                            textViewOutput.append("  " + barcode.getRawValue() + "\n");
                        }
                    }
                })
                .addOnFailureListener(e -> textViewOutput.setText("Failed"));
    }

    // === ML Kit Content Reader ===
    public void processImageFromContentReader(InputImage image) {
        ImageLabeling.getClient(ImageLabelerOptions.DEFAULT_OPTIONS)
                .process(image)
                .addOnSuccessListener(labels -> {
                    if (labels.isEmpty()) {
                        textViewOutput.append("Nothing found in the image\n");
                        return;
                    }
                    textViewOutput.append(Html.fromHtml("<font color='navy'><b>Detected image content:</b></font><br>", Html.FROM_HTML_MODE_LEGACY));
                    int counter = 1;
                    for (ImageLabel label : labels) {
                        String result = label.getText();
                        float confidence = label.getConfidence();
                        textViewOutput.append("  " + counter++ + ". " + result + " (" + String.format("%.1f", confidence * 100) + "% confidence)\n");
                    }
                })
                .addOnFailureListener(e -> textViewOutput.setText("Failed"));
    }

    // === ML Kit Text Reader ===
    public void processImageFromTextReader(InputImage image) {
        TextRecognition.getClient(TextRecognizerOptions.DEFAULT_OPTIONS)
                .process(image)
                .addOnSuccessListener(visionText -> {
                    textViewOutput.append(Html.fromHtml("<font color='navy'><b>Detected text:</b></font><br>", Html.FROM_HTML_MODE_LEGACY));
                    String result = visionText.getText();
                    if (result.length() > 1)
                        textViewOutput.append("  " + result + "\n");
                    else
                        textViewOutput.append("  No text found.\n");
                })
                .addOnFailureListener(e -> textViewOutput.setText("Failed"));
    }
}
