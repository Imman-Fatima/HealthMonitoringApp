package com.example.healthmonitor;
import androidx.appcompat.app.AppCompatActivity; import android.os.Bundle; import android.content.Intent; import android.widget.*;
public class MainActivity extends AppCompatActivity {
    DBHelper db; TextView count;
    protected void onCreate(Bundle b) { super.onCreate(b); setContentView(R.layout.activity_main); db=new DBHelper(this); count=findViewById(R.id.tvCount);
        findViewById(R.id.btnAdd).setOnClickListener(v->startActivity(new Intent(this,AddRecordActivity.class)));
        findViewById(R.id.btnHistory).setOnClickListener(v->startActivity(new Intent(this,HistoryActivity.class)));
    }
    protected void onResume(){super.onResume(); if(db!=null) count.setText("Saved health records: "+db.count());}
}
