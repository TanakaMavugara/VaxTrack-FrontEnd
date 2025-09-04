
package com.vaxtrack.auth;
import android.content.*; import android.os.Bundle; import android.widget.*; import androidx.appcompat.app.AppCompatActivity;
import com.vaxtrack.R; import com.vaxtrack.common.ActionResultActivity; import com.vaxtrack.net.*; import com.vaxtrack.net.dto.*;
import retrofit2.*;
public class ClinicSignupActivity extends AppCompatActivity {
    @Override protected void onCreate(Bundle b){ super.onCreate(b); setContentView(R.layout.activity_clinic_signup);
        EditText name=findViewById(R.id.etName), address=findViewById(R.id.etAddress), location=findViewById(R.id.etLocation), phone=findViewById(R.id.etPhone),
                username=findViewById(R.id.etUsername), password=findViewById(R.id.etPassword);
        Button btn=findViewById(R.id.btnRegister);
        btn.setOnClickListener(v->{
            ClinicDto dto=new ClinicDto(); dto.name=name.getText().toString().trim(); dto.address=address.getText().toString().trim();
            dto.location=location.getText().toString().trim(); dto.phoneNumber=phone.getText().toString().trim();
            dto.username=username.getText().toString().trim(); dto.password=password.getText().toString().trim();
            ApiService api=ApiClient.getClient(this).create(ApiService.class);
            api.registerClinic(dto).enqueue(new Callback<ClinicRegistrationResponse>(){
                public void onResponse(Call<ClinicRegistrationResponse> c, Response<ClinicRegistrationResponse> r){
                    String msg = r.isSuccessful() && r.body()!=null ? r.body().message : "Registration failed";
                    Intent i=new Intent(ClinicSignupActivity.this, ActionResultActivity.class); i.putExtra("message", msg); startActivity(i); finish();
                }
                public void onFailure(Call<ClinicRegistrationResponse> c, Throwable t){ Toast.makeText(ClinicSignupActivity.this, "Error: "+t.getMessage(), Toast.LENGTH_SHORT).show(); }
            });
        });
    }
}
