package com.example.pizzarecipes.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.AnimatorSet;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.pizzarecipes.R;

public class SplashActivity extends AppCompatActivity {

    private ImageView splashLogo;
    private TextView splashAppName;
    private TextView splashTagline;
    private View dot1, dot2, dot3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        splashLogo    = findViewById(R.id.splashLogo);
        splashAppName = findViewById(R.id.splashAppName);
        splashTagline = findViewById(R.id.splashTagline);
        dot1          = findViewById(R.id.dot1);
        dot2          = findViewById(R.id.dot2);
        dot3          = findViewById(R.id.dot3);

        splashLogo.setAlpha(0f);
        splashAppName.setAlpha(0f);
        splashTagline.setAlpha(0f);
        dot1.setAlpha(0f);
        dot2.setAlpha(0f);
        dot3.setAlpha(0f);

        startLogoSequence();
    }

    private void startLogoSequence() {

        // Step 1 — logo bounces in
        splashLogo.setScaleX(0f);
        splashLogo.setScaleY(0f);
        splashLogo.setAlpha(1f);

        splashLogo.animate()
                .scaleX(1.15f)
                .scaleY(1.15f)
                .setDuration(600)
                .withEndAction(() -> splashLogo.animate()
                        .scaleX(1f)
                        .scaleY(1f)
                        .setDuration(250)
                        .withEndAction(() -> {

                            // Step 2 — title slides in from left
                            splashAppName.setTranslationX(-80f);
                            splashAppName.animate()
                                    .alpha(1f)
                                    .translationX(0f)
                                    .setDuration(500)
                                    .start();

                            // Step 3 — tagline fades up
                            splashTagline.setTranslationY(30f);
                            splashTagline.animate()
                                    .alpha(1f)
                                    .translationY(0f)
                                    .setDuration(500)
                                    .setStartDelay(200)
                                    .withEndAction(this::animateDots)
                                    .start();
                        })
                        .start())
                .start();
    }

    private void animateDots() {
        animateSingleDot(dot1, 0);
        animateSingleDot(dot2, 200);
        animateSingleDot(dot3, 400);

        // navigate after dots finish
        dot3.postDelayed(() -> {
            Intent launchList = new Intent(SplashActivity.this, ListPizzaActivity.class);
            startActivity(launchList);
            overridePendingTransition(R.anim.fade_slide_up, R.anim.fade_out);
            finish();
        }, 1400);
    }

    private void animateSingleDot(View dot, long delay) {
        dot.postDelayed(() -> dot.animate()
                .alpha(1f)
                .scaleX(1.4f)
                .scaleY(1.4f)
                .setDuration(300)
                .withEndAction(() -> dot.animate()
                        .scaleX(1f)
                        .scaleY(1f)
                        .setDuration(200)
                        .start())
                .start(), delay);
    }
}