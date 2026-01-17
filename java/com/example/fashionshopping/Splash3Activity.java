package com.example.fashionshopping;

import android.Manifest;
import android.animation.ObjectAnimator;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.os.Bundle;
import android.os.Handler;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;

import java.util.List;
import java.util.Locale;

public class Splash3Activity extends AppCompatActivity {

    private ImageView imgFlag;
    private TextView txtWelcome;

    private String welcomeText = "Welcome";
    private int index = 0;

    private Handler handler = new Handler();
    private ObjectAnimator flagBlink;

    private FusedLocationProviderClient locationClient;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash3);

        imgFlag = findViewById(R.id.imgFlag);
        txtWelcome = findViewById(R.id.txtWelcome);

        locationClient = LocationServices.getFusedLocationProviderClient(this);

        getUserCountry();
    }

    // ================== DETEKSI NEGARA ==================
    private void getUserCountry() {

        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {

            ActivityCompat.requestPermissions(
                    this,
                    new String[]{Manifest.permission.ACCESS_FINE_LOCATION},
                    100
            );
            return;
        }

        locationClient.getLastLocation().addOnSuccessListener(location -> {
            if (location != null) {
                detectCountry(location);
            } else {
                setDefaultLanguage();
                startTypingEffect();
            }
        });
    }

    private void detectCountry(Location location) {
        try {
            Geocoder geocoder = new Geocoder(this, Locale.getDefault());
            List<Address> addresses =
                    geocoder.getFromLocation(location.getLatitude(), location.getLongitude(), 1);

            if (addresses != null && !addresses.isEmpty()) {
                String countryCode = addresses.get(0).getCountryCode();

                switch (countryCode) {
                    case "ID":
                        imgFlag.setImageResource(R.drawable.bendera);
                        welcomeText = "Selamat Datang";
                        break;

                    case "US":
                        imgFlag.setImageResource(R.drawable.flagus);
                        welcomeText = "Welcome";
                        break;

                    default:
                        setDefaultLanguage();
                        break;
                }
            } else {
                setDefaultLanguage();
            }

        } catch (Exception e) {
            setDefaultLanguage();
        }

        startTypingEffect();
    }

    private void setDefaultLanguage() {
        imgFlag.setImageResource(R.drawable.bendera);
        welcomeText = "Welcome";
    }

    // ================== TYPING EFFECT ==================
    private void startTypingEffect() {

        flagBlink = ObjectAnimator.ofFloat(imgFlag, "alpha", 0f, 1f);
        flagBlink.setDuration(300);
        flagBlink.setRepeatMode(ObjectAnimator.REVERSE);
        flagBlink.setRepeatCount(ObjectAnimator.INFINITE);
        flagBlink.start();

        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                if (index < welcomeText.length()) {
                    txtWelcome.setText(welcomeText.substring(0, index + 1));
                    index++;
                    handler.postDelayed(this, 120);
                } else {
                    flagBlink.cancel();
                    imgFlag.setAlpha(1f);
                }
            }
        }, 300);

        // PINDAH KE LOGIN
        new Handler().postDelayed(() -> {
            startActivity(new Intent(Splash3Activity.this, LoginActivity.class));
            finish();
        }, 6000);
    }
}
