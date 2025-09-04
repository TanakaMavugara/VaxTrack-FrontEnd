
package com.vaxtrack.clinic;
import android.content.*; import android.os.Bundle; import android.widget.*; import androidx.appcompat.app.AppCompatActivity; import com.vaxtrack.R; import com.vaxtrack.common.ActionResultActivity;
import com.vaxtrack.net.*; import com.vaxtrack.net.dto.*; import retrofit2.*;
public class AssignBookingActivity extends AppCompatActivity {
    @Override protected void onCreate(Bundle b){ super.onCreate(b); setContentView(R.layout.activity_assign_booking);
        EditText bId=findViewById(R.id.etBookingId), dId=findViewById(R.id.etDoctorId); Button btn=findViewById(R.id.btnAssign);
        btn.setOnClickListener(v->{ AssignDoctorRequest req=new AssignDoctorRequest();
            req.bookingId=Long.parseLong(bId.getText().toString().trim()); req.doctorId=Long.parseLong(dId.getText().toString().trim());
            ApiService api=ApiClient.getClient(this).create(ApiService.class);
            api.assignBooking(req).enqueue(new Callback<SimpleMessage>(){
                public void onResponse(Call<SimpleMessage> c, retrofit2.Response<SimpleMessage> r){
                    String msg=r.isSuccessful()&&r.body()!=null?r.body().message:"Assign failed";
                    Intent i=new Intent(AssignBookingActivity.this, ActionResultActivity.class); i.putExtra("message", msg); startActivity(i); finish();
                }
                public void onFailure(Call<SimpleMessage> c, Throwable t){ Toast.makeText(AssignBookingActivity.this,"Error: "+t.getMessage(),Toast.LENGTH_SHORT).show(); }
            }); });
    }
}
