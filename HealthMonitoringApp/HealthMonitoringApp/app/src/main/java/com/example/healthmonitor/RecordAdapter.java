package com.example.healthmonitor;
import android.view.*; import android.widget.*; import androidx.recyclerview.widget.RecyclerView; import java.util.*;
public class RecordAdapter extends RecyclerView.Adapter<RecordAdapter.Holder> {
    ArrayList<HealthRecord> data; RecordAdapter(ArrayList<HealthRecord> d){data=d;}
    public Holder onCreateViewHolder(ViewGroup p,int v){return new Holder(LayoutInflater.from(p.getContext()).inflate(R.layout.item_record,p,false));}
    public void onBindViewHolder(Holder h,int i){HealthRecord r=data.get(i); h.date.setText(r.date); h.details.setText("Water: "+r.water+" glasses  |  Steps: "+r.steps+"\nSleep: "+r.sleep+" hours\nMood/Notes: "+(r.mood.isEmpty()?"—":r.mood));}
    public int getItemCount(){return data.size();}
    static class Holder extends RecyclerView.ViewHolder {TextView date,details; Holder(View v){super(v);date=v.findViewById(R.id.tvDate);details=v.findViewById(R.id.tvDetails);}}
}
