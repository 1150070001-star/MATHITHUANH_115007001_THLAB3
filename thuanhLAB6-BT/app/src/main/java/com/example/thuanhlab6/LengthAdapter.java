package com.example.thuanhlab6;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.ArrayList;

public class LengthAdapter extends BaseAdapter {

    Context context;
    ArrayList<LengthItem> list;

    public LengthAdapter(Context context, ArrayList<LengthItem> list) {
        this.context = context;
        this.list = list;
    }

    @Override
    public int getCount() { return list.size(); }

    @Override
    public Object getItem(int position) { return list.get(position); }

    @Override
    public long getItemId(int position) { return position; }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View row = convertView;
        if (row == null) {
            row = LayoutInflater.from(context)
                    .inflate(R.layout.item_length, parent, false);
        }

        TextView tvResult = row.findViewById(R.id.tvResult);
        TextView tvUnitName = row.findViewById(R.id.tvUnitName);

        LengthItem item = list.get(position);

        tvResult.setText(String.valueOf(item.value));
        tvUnitName.setText(item.name);

        return row;
    }


}