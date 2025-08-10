package com.example.superappfinal.ui;
import android.view.ViewGroup; import android.view.LayoutInflater; import android.view.View; import androidx.recyclerview.widget.RecyclerView; import java.util.List; import com.example.superappfinal.db.Restaurant; import com.example.superappfinal.R; import android.widget.TextView;
public class RestaurantAdapter extends RecyclerView.Adapter<RestaurantAdapter.VH> {
  public interface OnClick{ void onClick(Restaurant r); } List<Restaurant> list; OnClick onClick; public RestaurantAdapter(List<Restaurant> l, OnClick oc){ list=l; onClick=oc; }
  @Override public VH onCreateViewHolder(ViewGroup p, int v){ View view = LayoutInflater.from(p.getContext()).inflate(R.layout.item_restaurant, p, false); return new VH(view); }
  @Override public void onBindViewHolder(VH h, int pos){ Restaurant r = list.get(pos); h.tvName.setText(r.name); h.tvAddress.setText(r.address); h.itemView.setOnClickListener(v->onClick.onClick(r)); }
  @Override public int getItemCount(){ return list==null?0:list.size(); } static class VH extends RecyclerView.ViewHolder{ TextView tvName, tvAddress; public VH(View v){ super(v); tvName=v.findViewById(R.id.tvName); tvAddress=v.findViewById(R.id.tvAddress); } }
}
