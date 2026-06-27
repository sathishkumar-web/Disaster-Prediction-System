package com.floodpredict;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.os.Build;

public class MainActivity extends AppCompatActivity implements LocationListener {

    private TextView tvRiskLevel, tvRiskDescription, tvLocation, tvRainfall, tvWaterLevel;
    private Button btnAlert, btnSafetyTips, btnEmergency, btnRefresh;
    private LocationManager locationManager;
    private static final int LOCATION_PERMISSION_REQUEST = 1001;
    private static final String CHANNEL_ID = "flood_alerts";

    // Simulated sensor/API data
    private int rainfallMM = 0;
    private int waterLevelCM = 0;
    private String riskLevel = "LOW";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        createNotificationChannel();
        initViews();
        requestLocationPermission();
        simulateFloodData();
        setListeners();
    }

    private void initViews() {
        tvRiskLevel       = findViewById(R.id.tvRiskLevel);
        tvRiskDescription = findViewById(R.id.tvRiskDescription);
        tvLocation        = findViewById(R.id.tvLocation);
        tvRainfall        = findViewById(R.id.tvRainfall);
        tvWaterLevel      = findViewById(R.id.tvWaterLevel);
        btnAlert          = findViewById(R.id.btnAlert);
        btnSafetyTips     = findViewById(R.id.btnSafetyTips);
        btnEmergency      = findViewById(R.id.btnEmergency);
        btnRefresh        = findViewById(R.id.btnRefresh);
    }

    private void setListeners() {
        btnAlert.setOnClickListener(v -> sendFloodAlert());
        btnSafetyTips.setOnClickListener(v -> {
            startActivity(new Intent(this, SafetyTipsActivity.class));
        });
        btnEmergency.setOnClickListener(v -> {
            startActivity(new Intent(this, EmergencyContactsActivity.class));
        });
        btnRefresh.setOnClickListener(v -> {
            simulateFloodData();
            Toast.makeText(this, "Data refreshed!", Toast.LENGTH_SHORT).show();
        });
    }

    // Simulates flood prediction data (replace with real API/sensor in production)
    private void simulateFloodData() {
        rainfallMM    = (int)(Math.random() * 200);
        waterLevelCM  = (int)(Math.random() * 300);

        tvRainfall.setText("Rainfall: " + rainfallMM + " mm");
        tvWaterLevel.setText("Water Level: " + waterLevelCM + " cm");

        updateRiskLevel();
    }

    private void updateRiskLevel() {
        if (rainfallMM > 150 || waterLevelCM > 200) {
            riskLevel = "HIGH";
            tvRiskLevel.setText("🔴 HIGH RISK");
            tvRiskLevel.setTextColor(getColor(R.color.risk_high));
            tvRiskDescription.setText("Severe flooding likely! Evacuate low-lying areas immediately.");
            sendFloodAlert();
        } else if (rainfallMM > 80 || waterLevelCM > 100) {
            riskLevel = "MEDIUM";
            tvRiskLevel.setText("🟡 MEDIUM RISK");
            tvRiskLevel.setTextColor(getColor(R.color.risk_medium));
            tvRiskDescription.setText("Moderate flood risk. Stay alert and avoid waterways.");
        } else {
            riskLevel = "LOW";
            tvRiskLevel.setText("🟢 LOW RISK");
            tvRiskLevel.setTextColor(getColor(R.color.risk_low));
            tvRiskDescription.setText("Conditions are safe. Continue monitoring weather updates.");
        }
    }

    private void sendFloodAlert() {
        String message = riskLevel.equals("HIGH")
                ? "⚠️ FLOOD WARNING: Evacuate immediately!"
                : "Flood alert: Stay cautious. Rainfall: " + rainfallMM + "mm";

        NotificationCompat.Builder builder = new NotificationCompat.Builder(this, CHANNEL_ID)
                .setSmallIcon(android.R.drawable.ic_dialog_alert)
                .setContentTitle("Flood Prediction Alert")
                .setContentText(message)
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .setAutoCancel(true);

        NotificationManagerCompat notificationManager = NotificationManagerCompat.from(this);
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS)
                == PackageManager.PERMISSION_GRANTED || Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU) {
            notificationManager.notify(1, builder.build());
        }
        Toast.makeText(this, "Alert sent!", Toast.LENGTH_SHORT).show();
    }

    private void createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(
                    CHANNEL_ID, "Flood Alerts", NotificationManager.IMPORTANCE_HIGH);
            channel.setDescription("Flood prediction alerts and warnings");
            NotificationManager manager = getSystemService(NotificationManager.class);
            manager.createNotificationChannel(channel);
        }
    }

    private void requestLocationPermission() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.ACCESS_FINE_LOCATION},
                    LOCATION_PERMISSION_REQUEST);
        } else {
            startLocationUpdates();
        }
    }

    private void startLocationUpdates() {
        locationManager = (LocationManager) getSystemService(LOCATION_SERVICE);
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                == PackageManager.PERMISSION_GRANTED) {
            locationManager.requestLocationUpdates(LocationManager.GPS_PROVIDER,
                    5000, 10, this);
        }
    }

    @Override
    public void onLocationChanged(Location location) {
        String lat = String.format("%.4f", location.getLatitude());
        String lon = String.format("%.4f", location.getLongitude());
        tvLocation.setText("📍 Location: " + lat + ", " + lon);
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == LOCATION_PERMISSION_REQUEST && grantResults.length > 0
                && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            startLocationUpdates();
        } else {
            tvLocation.setText("📍 Location: Permission denied");
        }
    }

    @Override protected void onPause()  { super.onPause();  if (locationManager != null) locationManager.removeUpdates(this); }
    @Override protected void onResume() { super.onResume(); requestLocationPermission(); }
    @Override public void onProviderEnabled(String p)  {}
    @Override public void onProviderDisabled(String p) {}
}
