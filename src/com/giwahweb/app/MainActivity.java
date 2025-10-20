package com.giwahweb.app;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

public class MainActivity extends Activity {

    private Button btnHostingOrange;
    private Button btnDomainRed;
    private Button btnHostingGreen;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize buttons
        btnHostingOrange = (Button) findViewById(R.id.btn_hosting_orange);
        btnDomainRed = (Button) findViewById(R.id.btn_domain_red);
        btnHostingGreen = (Button) findViewById(R.id.btn_hosting_green);

        // Set click listeners
        btnHostingOrange.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showToast("Beli Hosting Murah diklik!");
            }
        });

        btnDomainRed.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showToast("CEO Domain Murah diklik!");
            }
        });

        btnHostingGreen.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showToast("Beli Hosting Untuk Semua diklik!");
            }
        });
    }

    /**
     * Helper method to show toast messages
     */
    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}