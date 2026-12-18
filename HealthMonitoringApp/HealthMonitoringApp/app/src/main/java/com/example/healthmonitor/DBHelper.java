package com.example.healthmonitor;
import android.content.*; import android.database.*; import android.database.sqlite.*; import java.util.*;
public class DBHelper extends SQLiteOpenHelper {
    public DBHelper(Context c) { super(c,"health_monitor.db",null,1); }
    public void onCreate(SQLiteDatabase db) { db.execSQL("CREATE TABLE records(id INTEGER PRIMARY KEY AUTOINCREMENT,date TEXT,water INTEGER,steps INTEGER,sleep REAL,mood TEXT)"); }
    public void onUpgrade(SQLiteDatabase db,int oldV,int newV) { db.execSQL("DROP TABLE IF EXISTS records"); onCreate(db); }
    public boolean addRecord(String date,int water,int steps,double sleep,String mood) {
        ContentValues v=new ContentValues(); v.put("date",date); v.put("water",water); v.put("steps",steps); v.put("sleep",sleep); v.put("mood",mood);
        return getWritableDatabase().insert("records",null,v)!=-1;
    }
    public ArrayList<HealthRecord> getRecords() {
        ArrayList<HealthRecord> a=new ArrayList<>(); Cursor c=getReadableDatabase().rawQuery("SELECT * FROM records ORDER BY id DESC",null);
        while(c.moveToNext()) a.add(new HealthRecord(c.getInt(0),c.getString(1),c.getInt(2),c.getInt(3),c.getDouble(4),c.getString(5)));
        c.close(); return a;
    }
    public int count() { Cursor c=getReadableDatabase().rawQuery("SELECT COUNT(*) FROM records",null); c.moveToFirst(); int n=c.getInt(0); c.close(); return n; }
}
