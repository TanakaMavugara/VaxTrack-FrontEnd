package com.vaxtrack.doctor;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.vaxtrack.R;
import com.vaxtrack.models.DoctorResponse;
import com.vaxtrack.net.ApiClient;
import com.vaxtrack.net.ApiService;
import com.vaxtrack.net.TokenManager;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class DoctorDashboardActivity extends AppCompatActivity {

    private TextView txtWelcome, txtName, txtSpec, txtEmail, txtPhone;
    private Button btnBookings;

    @SuppressLint({"MissingInflatedId", "WrongViewCast"})
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_doctor_dashboard);

        // UI references
        txtWelcome = findViewById(R.id.txtWelcome);
        txtName = findViewById(R.id.txtDoctorName);
        txtSpec = findViewById(R.id.txtDoctorSpec);
        txtEmail = findViewById(R.id.txtDoctorEmail);
        txtPhone = findViewById(R.id.txtDoctorPhone);
        btnBookings = findViewById(R.id.btnBookings);

        // Set welcome text
        String username = new TokenManager(this).getUsername();
        txtWelcome.setText("Welcome, " + (username != null ? username : "Doctor"));

        // Retrieve doctorId from session
        Long doctorId = new TokenManager(this).getDoctorId();
        if (doctorId != null) {
            loadDoctorDetails(doctorId);
        } else {
            Toast.makeText(this, "Doctor ID not found in session", Toast.LENGTH_SHORT).show();
        }

        // Button click → open bookings screen
        btnBookings.setOnClickListener(v ->
                startActivity(new Intent(this, DoctorBookingsActivity.class))
        );
    }

    private void loadDoctorDetails(Long doctorId) {
        ApiService api = ApiClient.getClient(this).create(ApiService.class);
        Call<DoctorResponse> call = api.getDoctorById(doctorId);

        call.enqueue(new Callback<DoctorResponse>() {
            @Override
            public void onResponse(Call<DoctorResponse> call, Response<DoctorResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    DoctorResponse doctor = response.body();
                    txtName.setText(doctor.firstName + " " + doctor.lastName);
                    txtSpec.setText("Specialization: " + doctor.specialization);
                    txtEmail.setText("Email: " + doctor.email);
                    txtPhone.setText("Phone: " + doctor.phoneNumber);
                } else {
                    Toast.makeText(DoctorDashboardActivity.this, "Failed to load doctor details", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<DoctorResponse> call, Throwable t) {
                Toast.makeText(DoctorDashboardActivity.this, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}
