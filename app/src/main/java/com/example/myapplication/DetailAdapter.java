package com.example.myapplication;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class DetailAdapter extends RecyclerView.Adapter<DetailAdapter.ViewHolder> {
    private final Context context;
    private final List<String> details;
    public DetailAdapter(Context context, List<String> details) {
        this.context = context;
        this.details = details;
    }
    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView textDetail;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            textDetail = itemView.findViewById(android.R.id.text1);
        }
    }
    @NonNull
    @Override
    public DetailAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        TextView textView = (TextView) LayoutInflater.from(context)
                .inflate(android.R.layout.simple_list_item_1, parent, false);
        return new ViewHolder(textView);
    }
    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        holder.textDetail.setText(details.get(position));
    }
    @Override
    public int getItemCount() {
        return details.size();
    }
}
