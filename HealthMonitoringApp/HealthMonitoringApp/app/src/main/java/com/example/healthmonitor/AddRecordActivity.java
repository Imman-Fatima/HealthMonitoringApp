package com.example.healthmonitor;
import androidx.appcompat.app.AppCompatActivity; import android.os.Bundle; import android.widget.*; import java.text.SimpleDateFormat; import java.util.*;
public class AddRecordActivity extends AppCompatActivity {
    protected void onCreate(Bundle b){ super.onCreate(b); setContentView(R.layout.activity_add_record);
        EditText date=findViewById(R.id.etDate), water=findViewById(R.id.etWater), steps=findViewById(R.id.etSteps), sleep=findViewById(R.id.etSleep), mood=findViewById(R.id.etMood);
        date.setText(new SimpleDateFormat("yyyy-MM-dd",Locale.getDefault()).format(new Date()));
        findViewById(R.id.btnSave).setOnClickListener(v->{
            try {
                String d=date.getText().toString().trim(), m=mood.getText().toString().trim();
                if(d.isEmpty()||water.getText().toString().isEmpty()||steps.getText().toString().isEmpty()||sleep.getText().toString().isEmpty()){ Toast.makeText(this,"Please fill date, water, steps and sleep",Toast.LENGTH_LONG).show(); return; }
                int w=Integer.parseInt(water.getText().toString()), st=Integer.parseInt(steps.getText().toString()); double sl=Double.parseDouble(sleep.getText().toString());
                if(w<0||st<0||sl<0||sl>24){Toast.makeText(this,"Enter valid non-negative values; sleep must be 0-24",Toast.LENGTH_LONG).show();return;}
                boolean ok=new DBHelper(this).addRecord(d,w,st,sl,m);
                Toast.makeText(this,ok?"Record saved":"Could not save record",Toast.LENGTH_SHORT).show(); if(ok) finish();
            } catch(Exception e){Toast.makeText(this,"Please enter valid numbers",Toast.LENGTH_SHORT).show();}
        });
    }
}
