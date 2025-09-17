package com.replit.app;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    private TextView statusText;
    private Button startButton;
    private Button quantumButton;
    private boolean nexusActive = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        
        statusText = findViewById(R.id.statusText);
        startButton = findViewById(R.id.startButton);
        quantumButton = findViewById(R.id.quantumButton);
        
        startButton.setOnClickListener(v -> {
            nexusActive = !nexusActive;
            if (nexusActive) {
                statusText.setText("NEXUS: ACTIVE");
                Toast.makeText(this, "NEXUS Activated!", Toast.LENGTH_SHORT).show();
                startButton.setText("STOP NEXUS");
            } else {
                statusText.setText("NEXUS: INACTIVE");
                Toast.makeText(this, "NEXUS Deactivated!", Toast.LENGTH_SHORT).show();
                startButton.setText("START NEXUS");
            }
        });
        
        quantumButton.setOnClickListener(v -> {
            statusText.setText("QUANTUM BOOST: ACTIVE");
            Toast.makeText(this, "Quantum Boost Activated!", Toast.LENGTH_SHORT).show();
        });
    }
}
