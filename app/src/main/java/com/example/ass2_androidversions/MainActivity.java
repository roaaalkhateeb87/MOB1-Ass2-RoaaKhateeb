package com.example.ass2_androidversions;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        RecyclerView rvVersions = findViewById(R.id.rvVersions);
        rvVersions.setLayoutManager(new LinearLayoutManager(this));

        List<AndroidVersion> versions = new ArrayList<>();
        versions.add(new AndroidVersion(R.drawable.ic_donut, "Donut", "1.6"));
        versions.add(new AndroidVersion(R.drawable.ic_eclair, "Éclair", "2.0-2.1"));
        versions.add(new AndroidVersion(R.drawable.ic_froyo, "Froyo", "2.2-2.2.3"));
        versions.add(new AndroidVersion(R.drawable.ic_gingerbread, "Gingerbread", "2.3-2.3.7"));
        versions.add(new AndroidVersion(R.drawable.ic_honeycomb, "Honeycomb", "3.0-3.2.6"));
        versions.add(new AndroidVersion(R.drawable.ic_ice_cream, "Ice Cream Sandwich", "4.0-4.0.4"));
        versions.add(new AndroidVersion(R.drawable.ic_jelly_bean, "Jelly Bean", "4.1-4.3.1"));
        versions.add(new AndroidVersion(R.drawable.ic_kitkat, "KitKat", "4.4-4.4.4"));
        versions.add(new AndroidVersion(R.drawable.ic_lollipop, "Lollipop", "5.0-5.1.1"));
        versions.add(new AndroidVersion(R.drawable.ic_marshmallow, "Marshmallow", "6.0-6.0.1"));
        versions.add(new AndroidVersion(R.drawable.ic_nougat, "Nougat", "7.0-7.1.2"));
        versions.add(new AndroidVersion(R.drawable.ic_oreo, "Oreo", "8.0-8.1"));

        VersionAdapter adapter = new VersionAdapter(this, versions);
        rvVersions.setAdapter(adapter);
    }
}