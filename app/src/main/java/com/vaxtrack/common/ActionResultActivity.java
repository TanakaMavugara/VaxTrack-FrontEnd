package com.vaxtrack.common;

import android.os.Bundle;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.vaxtrack.R;

public class ActionResultActivity extends AppCompatActivity {

    private TextView txtMessage;
    private Button btnBack;
    private ImageView imgSuccess;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_action_result);

        txtMessage = findViewById(R.id.txtMessage);
        btnBack = findViewById(R.id.btnBack);
        imgSuccess = findViewById(R.id.imgSuccess);

        // Set message from intent
        String msg = getIntent().getStringExtra("message");
        txtMessage.setText(msg != null ? msg : "Done");

        // Back button
        btnBack.setOnClickListener(v -> finish());

        // Optional: Animate tick
        animateTick();
    }

    private void animateTick() {
        Animation scaleAnimation = AnimationUtils.loadAnimation(this, R.anim.scale_up);
        imgSuccess.startAnimation(scaleAnimation);
    }
}
