
package com.vaxtrack.auth;
import android.content.*; import android.os.Bundle; import android.widget.*; import androidx.appcompat.app.AppCompatActivity;
import com.vaxtrack.R; import com.vaxtrack.common.ActionResultActivity; import com.vaxtrack.net.*; import com.vaxtrack.net.dto.*;
import retrofit2.*;
public class ParentSignupActivity extends AppCompatActivity {
    @Override protected void onCreate(Bundle b){ super.onCreate(b); setContentView(R.layout.activity_parent_signup);
        EditText first=findViewById(R.id.etFirstName), last=findViewById(R.id.etLastName), email=findViewById(R.id.etEmail), phone=findViewById(R.id.etPhone),
                username=findViewById(R.id.etUsername), password=findViewById(R.id.etPassword);
        Button btn=findViewById(R.id.btnRegister);
        btn.setOnClickListener(v->{
            ParentDto dto=new ParentDto(); dto.firstName=first.getText().toString().trim(); dto.lastName=last.getText().toString().trim();
            dto.email=email.getText().toString().trim(); dto.phoneNumber=phone.getText().toString().trim();
            dto.username=username.getText().toString().trim(); dto.password=password.getText().toString().trim();
            ApiService api=ApiClient.getClient(this).create(ApiService.class);
            api.registerParent(dto).enqueue(new Callback<RegistrationResponse>(){
                public void onResponse(Call<RegistrationResponse> c, Response<RegistrationResponse> r){
                    String msg = r.isSuccessful() && r.body()!=null ? r.body().message : "Registration failed";
                    Intent i=new Intent(ParentSignupActivity.this, ActionResultActivity.class); i.putExtra("message", msg); startActivity(i); finish();
                }
                public void onFailure(Call<RegistrationResponse> c, Throwable t){ Toast.makeText(ParentSignupActivity.this, "Error: "+t.getMessage(), Toast.LENGTH_SHORT).show(); }
            });
        });
    }
}
