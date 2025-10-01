package com.example.myelearningapp;


import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ComponentAdapter extends RecyclerView.Adapter<ComponentAdapter.ComponentViewHolder> {

    private Context context;
    private List<Component> componentList;

    public ComponentAdapter(Context context, List<Component> componentList) {
        this.context = context;
        this.componentList = componentList;
    }

    @NonNull
    @Override
    public ComponentViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_component, parent, false);
        return new ComponentViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ComponentViewHolder holder, int position) {
        Component component = componentList.get(position);
        holder.tvName.setText(component.getName());
        holder.tvDescription.setText(component.getShortDescription());

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, ComponentDetailActivity.class);
            intent.putExtra("COMPONENT_NAME", component.getName()); // ส่งชื่ออุปกรณ์ไป
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return componentList.size();
    }

    public static class ComponentViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvDescription;

        public ComponentViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tv_component_name);
            tvDescription = itemView.findViewById(R.id.tv_component_description);
        }
    }
}