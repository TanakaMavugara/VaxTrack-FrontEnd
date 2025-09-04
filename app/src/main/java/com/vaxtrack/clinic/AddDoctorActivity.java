
package com.vaxtrack.clinic;
import android.content.*; import android.os.Bundle; import android.widget.*; import androidx.appcompat.app.AppCompatActivity; import com.vaxtrack.R; import com.vaxtrack.common.ActionResultActivity;
import com.vaxtrack.net.*; import com.vaxtrack.net.dto.*; import retrofit2.*;
public class AddDoctorActivity extends AppCompatActivity {
    @Override protected void onCreate(Bundle b){ super.onCreate(b); setContentView(R.layout.activity_add_doctor);
        EditText f=findViewById(R.id.etFirstName), l=findViewById(R.id.etLastName), s=findViewById(R.id.etSpecialization), e=findViewById(R.id.etEmail), p=findViewById(R.id.etPhone), u=findViewById(R.id.etUsername), pw=findViewById(R.id.etPassword);
        Button btn=findViewById(R.id.btnSave);
        btn.setOnClickListener(v->{ DoctorDto dto=new DoctorDto(); dto.firstName=f.getText().toString().trim(); dto.lastName=l.getText().toString().trim();
            dto.specialization=s.getText().toString().trim(); dto.email=e.getText().toString().trim(); dto.phoneNumber=p.getText().toString().trim();
            dto.username=u.getText().toString().trim(); dto.password=pw.getText().toString().trim();
            ApiService api=ApiClient.getClient(this).create(ApiService.class);
            api.addDoctor(dto).enqueue(new Callback<DoctorResponse>(){
                public void onResponse(Call<DoctorResponse> c, retrofit2.Response<DoctorResponse> r){
                    String msg=r.isSuccessful()&&r.body()!=null?r.body().message:"Failed to add doctor";
                    Intent i=new Intent(AddDoctorActivity.this, ActionResultActivity.class); i.putExtra("message", msg); startActivity(i); finish();
                }
                public void onFailure(Call<DoctorResponse> c, Throwable t){ Toast.makeText(AddDoctorActivity.this,"Error: "+t.getMessage(),Toast.LENGTH_SHORT).show(); }
            }); });
    }
}
