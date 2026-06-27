package com.floodpredict;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SafetyTipsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_safety_tips);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Safety Tips");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        TextView tvTips = findViewById(R.id.tvSafetyTips);
        tvTips.setText(getSafetyTipsText());
    }

    private String getSafetyTipsText() {
        return
            "🌊 BEFORE A FLOOD\n" +
            "──────────────────\n" +
            "• Know your area's flood risk level\n" +
            "• Prepare an emergency kit (water, food, medicines)\n" +
            "• Keep important documents in a waterproof bag\n" +
            "• Identify safe evacuation routes\n" +
            "• Charge your mobile phone and power banks\n" +
            "• Move valuables and furniture to higher floors\n\n" +

            "⚠️ DURING A FLOOD\n" +
            "──────────────────\n" +
            "• Never walk through moving floodwater\n" +
            "• Avoid driving through flooded roads\n" +
            "• Turn off electricity at the breaker box\n" +
            "• Move to higher ground immediately\n" +
            "• Do NOT touch electrical equipment if wet\n" +
            "• Listen to emergency broadcast messages\n\n" +

            "✅ AFTER A FLOOD\n" +
            "──────────────────\n" +
            "• Return home only when authorities say it's safe\n" +
            "• Wear rubber boots and gloves\n" +
            "• Do not use tap water until declared safe\n" +
            "• Watch out for snakes and insects in water\n" +
            "• Take photos of damage for insurance claims\n" +
            "• Clean and disinfect your home thoroughly\n\n" +

            "🧰 EMERGENCY KIT CHECKLIST\n" +
            "──────────────────────────\n" +
            "• 3 days supply of water (1 litre/person/day)\n" +
            "• Non-perishable food items\n" +
            "• First aid kit\n" +
            "• Flashlight and extra batteries\n" +
            "• Whistle to signal for help\n" +
            "• Dust mask and plastic sheeting\n" +
            "• Moist towelettes and garbage bags\n" +
            "• Wrench or pliers to turn off utilities\n" +
            "• Manual can opener\n" +
            "• Local maps";
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
