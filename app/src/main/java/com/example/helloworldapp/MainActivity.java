package com.example.helloworldapp;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.appbar.MaterialToolbar;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Connect this activity to the XML layout file
        setContentView(R.layout.activity_main);

       // Find the toolbar from the layout so we can customize it
        MaterialToolbar toolbar = findViewById(R.id.toolbar);

        // Set the toolbar as the ActionBar for this activity
        setSupportActionBar(toolbar);

        // Make sure the title text is white
        toolbar.setTitleTextColor(getResources().getColor(android.R.color.white));

        // Enable the title and set it to "HelloWorld"
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayShowTitleEnabled(true);
            getSupportActionBar().setTitle("HelloWorld");
        }
    }
}

