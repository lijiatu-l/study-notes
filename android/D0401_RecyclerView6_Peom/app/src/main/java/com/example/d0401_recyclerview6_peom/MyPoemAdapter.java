package com.example.d0401_recyclerview6_peom;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

public class MyPoemAdapter extends BaseAdapter {

    private Context context;
    private String[] names;
    private int[] icons;

    // 构造函数，接收上下文、文字数组、图片数组
    public MyPoemAdapter(Context context, String[] names, int[] icons) {
        this.context = context;
        this.names = names;
        this.icons = icons;
    }

    @Override
    public int getCount() {
        return names.length;
    }

    @Override
    public Object getItem(int position) {
        return names[position];
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_poem, parent, false);
        }

        ImageView ivIcon = convertView.findViewById(R.id.iv_poem_icon);
        TextView tvName = convertView.findViewById(R.id.tv_poem_name);

        ivIcon.setImageResource(icons[position]);
        tvName.setText(names[position]);

        return convertView;
    }
}
