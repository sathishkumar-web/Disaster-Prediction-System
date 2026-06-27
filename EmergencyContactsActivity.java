package com.floodpredict;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class EmergencyContactsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_emergency_contacts);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Emergency Contacts");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        setupCallButton(R.id.btnCallNDRF,    "1078");
        setupCallButton(R.id.btnCallPolice,  "100");
        setupCallButton(R.id.btnCallFire,    "101");
        setupCallButton(R.id.btnCallAmbulance,"108");
        setupCallButton(R.id.btnCallDisaster, "1070");
        setupCallButton(R.id.btnCallCoast,   "1554");
    }

    private void setupCallButton(int buttonId, String phoneNumber) {
        Button btn = findViewById(buttonId);
        btn.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_DIAL);
            intent.setData(Uri.parse("tel:" + phoneNumber));
            startActivity(intent);
        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
