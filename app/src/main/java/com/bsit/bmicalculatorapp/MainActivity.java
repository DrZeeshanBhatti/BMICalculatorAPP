package com.bsit.bmicalculatorapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.MobileAds;

public class MainActivity extends AppCompatActivity {

    Button btnC ;
    TextView result;
    EditText txtW, txtH;

    AdView adView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //Google ADD MOB Code
        // Initialize the Google Mobile Ads SDK on a background thread.
        MobileAds.initialize(this, initializationStatus -> {});

        // Request an anchored adaptive banner with a width of 360.
        //adView.setAdSize(AdSize.getCurrentOrientationAnchoredAdaptiveBannerAdSize(this, 360));

        //Link add view container
        FrameLayout adContainerView = findViewById(R.id.ad_view_container);

        // Create a new ad view.
        adView = new AdView(this);
        adView.setAdUnitId("ca-app-pub-3940256099942544/6300978111");
        // Request an anchored adaptive banner with a width of 360.
        adView.setAdSize(AdSize.getCurrentOrientationAnchoredAdaptiveBannerAdSize(this, 360));

        // Replace ad container with new ad view.
        adContainerView.removeAllViews();
        adContainerView.addView(adView);

        //start loading AD in the background
        AdRequest adRequest = new AdRequest.Builder().build();
        adView.loadAd(adRequest);

        adView.setAdListener(new AdListener() {
            @Override
            public void onAdLoaded() {
                super.onAdLoaded();
            }

            @Override
            public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                super.onAdFailedToLoad(loadAdError);
            }
        });



        btnC = findViewById(R.id.btnCalc);
        txtH = findViewById(R.id.txtHeight);
        txtW = findViewById(R.id.txtWeight);
        result = findViewById(R.id.txtResult);


        btnC.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Double weight = Double.parseDouble( txtW.getText().toString());
                Double height = Double.parseDouble( txtH.getText().toString());

                //Feet to Meter Conversion
                Double heightInMeter = height * 0.3048; // 1 Feet = 0.3.48 Meter

                Double bmi = Double.valueOf(Math.round( weight / (heightInMeter * heightInMeter)));

                String category;

                if (bmi < 18.5) {
                    category = "Underweight";
                } else if (bmi < 24.9) {
                    category = "Normal weight";
                } else if (bmi < 29.9) {
                    category = "Overweight";
                } else {
                    category = "Obese";
                }

                result.setText("BMI Score is : " + bmi + "  \n     You are : "+category );
            }
        });

    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if(adView !=null){
            adView.destroy();
        }
    }

}







