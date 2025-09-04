
package com.vaxtrack.parent;
import android.os.Bundle; import android.widget.*; import androidx.appcompat.app.AppCompatActivity; import com.vaxtrack.R; import com.vaxtrack.net.*; import com.vaxtrack.net.dto.*;
import java.util.*; import retrofit2.*;
public class ParentBookingsActivity extends AppCompatActivity {
    @Override protected void onCreate(Bundle b){ super.onCreate(b); setContentView(R.layout.activity_parent_bookings);
        ListView list=findViewById(R.id.listBookings);
        ApiService api=ApiClient.getClient(this).create(ApiService.class);
        api.getMyBookings().enqueue(new Callback<List<VaccineBookingResponse>>(){
            public void onResponse(Call<List<VaccineBookingResponse>> c, retrofit2.Response<List<VaccineBookingResponse>> r){
                if(r.isSuccessful()&&r.body()!=null){ List<String> items=new ArrayList<>();
                    for(VaccineBookingResponse x:r.body()) items.add("Booking #"+x.id+" | child:"+x.childId+" clinic:"+x.clinicId+" doctor:"+x.doctorId+" date:"+x.date+" type:"+x.vaccineType);
                   list.setAdapter(new ArrayAdapter<>(ParentBookingsActivity.this, android.R.layout.simple_list_item_1, items));
                } else Toast.makeText(ParentBookingsActivity.this,"Failed to load",Toast.LENGTH_SHORT).show();
            }
            public void onFailure(Call<List<VaccineBookingResponse>> c, Throwable t){ Toast.makeText(ParentBookingsActivity.this,"Error: "+t.getMessage(),Toast.LENGTH_SHORT).show(); }
        });
    }
}
