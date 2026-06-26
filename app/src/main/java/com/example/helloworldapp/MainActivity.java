package com.example.helloworldapp;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.appbar.MaterialToolbar;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // layout file for this activity
        setContentView(R.layout.activity_main);

        // Connect the toolbar from the XML layout
        MaterialToolbar toolbar = findViewById(R.id.toolbar);

        // Set the toolbar as the ActionBar for this activity
        setSupportActionBar(toolbar);

        // Make sure the title text is white
        toolbar.setTitleTextColor(getResources().getColor(android.R.color.white));

        // Enable and set title text
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayShowTitleEnabled(true);
            getSupportActionBar().setTitle("HelloWorld");
        }
    }
}

