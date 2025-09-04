
package com.vaxtrack.parent;
import android.os.Bundle; import android.widget.*; import androidx.appcompat.app.AppCompatActivity; import com.vaxtrack.R; import com.vaxtrack.net.*; import com.vaxtrack.net.dto.*;
import java.util.*; import retrofit2.*;
public class ChildrenListActivity extends AppCompatActivity {
    @Override protected void onCreate(Bundle b){ super.onCreate(b); setContentView(R.layout.activity_children_list);
        ListView list=findViewById(R.id.listChildren); ApiService api=ApiClient.getClient(this).create(ApiService.class);
        api.getChildren().enqueue(new Callback<List<ChildResponse>>(){
            public void onResponse(Call<List<ChildResponse>> c, retrofit2.Response<List<ChildResponse>> r){
                if(r.isSuccessful() && r.body()!=null){ List<String> items=new ArrayList<>();
                    for(ChildResponse x: r.body()) items.add("#"+x.id+" "+x.firstName+" "+x.lastName+" ("+x.gender+")");
                    list.setAdapter(new ArrayAdapter<>(ChildrenListActivity.this, android.R.layout.simple_list_item_1, items));
                } else Toast.makeText(ChildrenListActivity.this,"Failed to load",Toast.LENGTH_SHORT).show();
            }
            public void onFailure(Call<List<ChildResponse>> c, Throwable t){ Toast.makeText(ChildrenListActivity.this,"Error: "+t.getMessage(),Toast.LENGTH_SHORT).show(); }
        });
    }
}
