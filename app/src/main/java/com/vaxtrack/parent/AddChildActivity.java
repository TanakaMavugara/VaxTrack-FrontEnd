
package com.vaxtrack.parent;
import android.content.*; import android.os.Bundle; import android.widget.*; import androidx.appcompat.app.AppCompatActivity; import com.vaxtrack.R; import com.vaxtrack.common.ActionResultActivity;
import com.vaxtrack.net.*; import com.vaxtrack.net.dto.*; import retrofit2.*;
public class AddChildActivity extends AppCompatActivity {
    @Override protected void onCreate(Bundle b){ super.onCreate(b); setContentView(R.layout.activity_add_child);
        EditText first=findViewById(R.id.etFirstName), last=findViewById(R.id.etLastName), dob=findViewById(R.id.etDob), gender=findViewById(R.id.etGender);
        Button btn=findViewById(R.id.btnSave);
        btn.setOnClickListener(v->{ ChildDto dto=new ChildDto(); dto.firstName=first.getText().toString().trim(); dto.lastName=last.getText().toString().trim();
            dto.dateOfBirth=dob.getText().toString().trim(); dto.gender=gender.getText().toString().trim();
            ApiService api=ApiClient.getClient(this).create(ApiService.class);
            api.addChild(dto).enqueue(new Callback<ChildResponse>(){
                public void onResponse(Call<ChildResponse> c, retrofit2.Response<ChildResponse> r){
                    String msg=r.isSuccessful()&&r.body()!=null?r.body().message:"Failed to add child";
                    Intent i=new Intent(AddChildActivity.this, ActionResultActivity.class); i.putExtra("message", msg); startActivity(i); finish();
                }
                public void onFailure(Call<ChildResponse> c, Throwable t){ Toast.makeText(AddChildActivity.this, "Error: "+t.getMessage(), Toast.LENGTH_SHORT).show(); }
            }); });
    }
}
