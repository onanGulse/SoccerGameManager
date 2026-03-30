package com.example.soccergamemanager;
import android.view.*;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class SoccerAdapter extends RecyclerView.Adapter<SoccerAdapter.VH> {
    private List<SoccerEntity> list;
    public SoccerAdapter(List<SoccerEntity> l) {
        this.list = l; }
    public void update(List<SoccerEntity> newList) {
        this.list = newList; notifyDataSetChanged(); }

    @Override public VH onCreateViewHolder(ViewGroup p, int t) {
        View v = LayoutInflater.from(p.getContext()).inflate(R.layout.item_inventory, p, false);
        return new VH(v);
    }
    @Override public void onBindViewHolder(VH h, int p) {
        SoccerEntity item = list.get(p);
        h.n.setText(item.getName());
        h.c.setText(item.getCategory());
        h.d.setText(item.getDetails());
    }
    @Override public int getItemCount() { return list.size(); }
    class VH extends RecyclerView.ViewHolder {
        TextView n, c, d;
        VH(View v) {
            super(v); n=v.findViewById(R.id.tv_item_name); c=v.findViewById(R.id.tv_item_category); d=v.findViewById(R.id.tv_item_details); }
    }
}