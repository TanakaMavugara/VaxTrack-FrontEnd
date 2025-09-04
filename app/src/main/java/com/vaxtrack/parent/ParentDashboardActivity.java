package com.vaxtrack.parent;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.vaxtrack.R;

import com.vaxtrack.models.Parent;
import com.vaxtrack.net.ApiService;

import com.vaxtrack.net.TokenManager;
import com.vaxtrack.services.RetrofitClient;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ParentDashboardActivity extends AppCompatActivity {
    private TextView w;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_parent_dashboard);

        w = findViewById(R.id.txtWelcome);

        Long parentId = 1L; // you can get this from token/session
        loadParentDetails(parentId);

        findViewById(R.id.btnAddChild).setOnClickListener(
                v -> startActivity(new Intent(this, AddChildActivity.class)));
        findViewById(R.id.btnBook).setOnClickListener(
                v -> startActivity(new Intent(this, BookVaccineActivity.class)));
        findViewById(R.id.btnChildren).setOnClickListener(
                v -> startActivity(new Intent(this, ChildrenListActivity.class)));
        findViewById(R.id.btnBookings).setOnClickListener(
                v -> startActivity(new Intent(this, ParentBookingsActivity.class)));
    }

    private void loadParentDetails(Long parentId) {
        ApiService api = RetrofitClient.getClient().create(ApiService.class);
        api.getParentById(parentId).enqueue(new Callback<Parent>() {
            @Override
            public void onResponse(Call<Parent> call, Response<Parent> response) {
                if (response.isSuccessful() && response.body() != null) {
                    Parent parent = response.body();
                    w.setText("Welcome, " + parent.getFirstName());
                } else {
                    Toast.makeText(ParentDashboardActivity.this,
                            "Failed to load parent details", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Parent> call, Throwable t) {
                Toast.makeText(ParentDashboardActivity.this,
                        "Error: " + t.getMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }
}
