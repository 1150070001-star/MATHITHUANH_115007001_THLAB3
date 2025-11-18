package com.example.thuanhlab6;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;

public class CurrencyAdapter extends BaseAdapter {

    private Context context;
    private ArrayList<CurrencyItem> list;

    public CurrencyAdapter(Context context, ArrayList<CurrencyItem> list) {
        this.context = context;
        this.list = list;
    }

    @Override
    public int getCount() {
        return list.size();
    }

    @Override
    public Object getItem(int position) {
        return list.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View row = convertView;
        if (row == null) {
            row = LayoutInflater.from(context).inflate(R.layout.item_currency, parent, false);
        }

        ImageView img = row.findViewById(R.id.imgFlag);
        TextView tvCode = row.findViewById(R.id.tvCode);
        TextView tvResult = row.findViewById(R.id.tvResult);

        CurrencyItem item = list.get(position);

        img.setImageResource(item.flag);
        tvCode.setText(item.code);
        tvResult.setText(String.format("%,.5f", item.value));

        return row;
    }
}
