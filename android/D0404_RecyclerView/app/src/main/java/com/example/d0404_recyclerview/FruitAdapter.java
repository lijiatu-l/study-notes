package com.example.d0404_recyclerview;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class FruitAdapter extends RecyclerView.Adapter<FruitAdapter.ViewHolder> {

    private List<Fruit> fruits;
    private OnItemClickListener listener; // 定义监听器成员

    // 构造方法
    public FruitAdapter(List<Fruit> fruits) {
        this.fruits = fruits;
    }

    // 教材图4：定义点击事件接口
    public interface OnItemClickListener {
        void onItemClick(View view, int position);
    }

    // 教材图5：提供设置监听器的方法
    public void setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // 加载列表项布局
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_fruit, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Fruit fruit = fruits.get(position);
        holder.tvName.setText(fruit.getName());
        holder.ivFruit.setImageResource(fruit.getImageId());

        // 教材图5：在 onBindViewHolder 中设置点击事件
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (listener != null) {
                    listener.onItemClick(v, position);
                }
            }
        });
    }

    @Override
    public int getItemCount() {
        return fruits.size();
    }

    // 内部类 ViewHolder
    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvName;
        ImageView ivFruit;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tv_name);
            ivFruit = itemView.findViewById(R.id.iv_fruit);
        }
    }
}
