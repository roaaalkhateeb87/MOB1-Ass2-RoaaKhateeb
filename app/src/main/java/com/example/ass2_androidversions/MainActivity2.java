package com.example.ass2_androidversions;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity2 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        ImageView imgDetail = findViewById(R.id.imgDetail);
        TextView tvDetailName = findViewById(R.id.tvDetailName);
        TextView tvDetailVersion = findViewById(R.id.tvDetailVersion);

        String codeName = getIntent().getStringExtra("code_name");
        String versionNumber = getIntent().getStringExtra("version_number");
        int imageResId = getIntent().getIntExtra("image_res_id", 0);

        tvDetailName.setText(codeName);
        tvDetailVersion.setText("Version: " + versionNumber);
        if (imageResId != 0) {
            imgDetail.setImageResource(imageResId);
        }
        Button btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> finish());
    }
}