
package com.vaxtrack.auth;
import android.content.Intent; import android.os.Bundle; import android.widget.*; import androidx.appcompat.app.AppCompatActivity;
import com.vaxtrack.R; import com.vaxtrack.net.*; import com.vaxtrack.net.dto.*; import com.vaxtrack.parent.ParentDashboardActivity;
import com.vaxtrack.clinic.ClinicDashboardActivity; import com.vaxtrack.doctor.DoctorDashboardActivity;
import retrofit2.*;
public class LoginActivity extends AppCompatActivity {
    EditText etUsername, etPassword; Button btnLogin, btnSignup;
    @Override protected void onCreate(Bundle b){ super.onCreate(b); setContentView(R.layout.activity_login);
        etUsername=findViewById(R.id.etUsername); etPassword=findViewById(R.id.etPassword);
        btnLogin=findViewById(R.id.btnLogin);
        TextView btnSignup=findViewById(R.id.btnSignup);
        btnLogin.setOnClickListener(v->doLogin()); btnSignup.setOnClickListener(v->startActivity(new Intent(this, ChooseSignupActivity.class))); }
    void doLogin(){ String u=etUsername.getText().toString().trim(); String p=etPassword.getText().toString().trim();
        if(u.isEmpty()||p.isEmpty()){ Toast.makeText(this,"Enter credentials",Toast.LENGTH_SHORT).show(); return; }
        ApiService api=ApiClient.getClient(this).create(ApiService.class);
        api.login(new LoginRequest(u,p)).enqueue(new Callback<LoginResponse>(){
            public void onResponse(Call<LoginResponse> c, Response<LoginResponse> r){
                if(r.isSuccessful() && r.body()!=null && r.body().token!=null){
                    new TokenManager(LoginActivity.this).saveAuth(r.body().token, r.body().role, u);
                    Intent i; switch(r.body().role){ case "PARENT": i=new Intent(LoginActivity.this, ParentDashboardActivity.class); break;
                        case "CLINIC": i=new Intent(LoginActivity.this, ClinicDashboardActivity.class); break;
                        case "DOCTOR": i=new Intent(LoginActivity.this, DoctorDashboardActivity.class); break;
                        default: Toast.makeText(LoginActivity.this,"Unknown role",Toast.LENGTH_SHORT).show(); return; }
                    startActivity(i); finish();
                } else Toast.makeText(LoginActivity.this,"Login failed",Toast.LENGTH_SHORT).show();
            }
            public void onFailure(Call<LoginResponse> c, Throwable t){ Toast.makeText(LoginActivity.this,"Error: "+t.getMessage(),Toast.LENGTH_SHORT).show(); }
        });
    }
}
