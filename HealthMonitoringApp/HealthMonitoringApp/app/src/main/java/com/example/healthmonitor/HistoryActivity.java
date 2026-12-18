package com.example.healthmonitor;
import androidx.appcompat.app.AppCompatActivity; import android.os.Bundle; import androidx.recyclerview.widget.*; import android.widget.*;
public class HistoryActivity extends AppCompatActivity {
    protected void onCreate(Bundle b){super.onCreate(b);setContentView(R.layout.activity_history); RecyclerView rv=findViewById(R.id.rvRecords); rv.setLayoutManager(new LinearLayoutManager(this)); java.util.ArrayList<HealthRecord> records=new DBHelper(this).getRecords(); rv.setAdapter(new RecordAdapter(records)); if(records.isEmpty()) Toast.makeText(this,"No records yet. Add your first record.",Toast.LENGTH_LONG).show();}
}
