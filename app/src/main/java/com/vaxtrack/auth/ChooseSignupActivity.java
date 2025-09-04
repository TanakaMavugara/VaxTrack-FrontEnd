
package com.vaxtrack.auth;
import android.content.Intent; import android.os.Bundle; import android.widget.Button; import androidx.appcompat.app.AppCompatActivity;
import com.vaxtrack.R;
public class ChooseSignupActivity extends AppCompatActivity {
    @Override protected void onCreate(Bundle b){ super.onCreate(b); setContentView(R.layout.activity_choose_signup);
        Button btnParent=findViewById(R.id.btnParent); Button btnClinic=findViewById(R.id.btnClinic);
        btnParent.setOnClickListener(v->startActivity(new Intent(this, ParentSignupActivity.class)));
        btnClinic.setOnClickListener(v->startActivity(new Intent(this, ClinicSignupActivity.class)));
    }
}
