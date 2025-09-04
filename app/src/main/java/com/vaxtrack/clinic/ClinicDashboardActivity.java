
package com.vaxtrack.clinic;
import android.content.*; import android.os.Bundle; import android.widget.*; import androidx.appcompat.app.AppCompatActivity; import com.vaxtrack.R; import com.vaxtrack.net.TokenManager;
public class ClinicDashboardActivity extends AppCompatActivity {
    @Override protected void onCreate(Bundle b){ super.onCreate(b); setContentView(R.layout.activity_clinic_dashboard);
        TextView w=findViewById(R.id.txtWelcome); Button add=findViewById(R.id.btnAddDoctor), assign=findViewById(R.id.btnAssignBooking);
        String user=new TokenManager(this).getUsername(); w.setText("Clinic: "+(user!=null?user:""));
        add.setOnClickListener(v->startActivity(new Intent(this, AddDoctorActivity.class)));
        assign.setOnClickListener(v->startActivity(new Intent(this, AssignBookingActivity.class)));
    }
}
