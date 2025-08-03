package com.example.planets_app;

import android.content.Context;
import android.media.Image;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import org.w3c.dom.Text;

import java.util.ArrayList;

public class PlanetAdapter extends BaseAdapter {

    ArrayList<PlanetModel> planetArray;
    Context context;

    public PlanetAdapter(Context context, ArrayList<PlanetModel> planetArray) {
        this.context = context;
        this.planetArray = planetArray;
    }

    @Override
    public int getCount() {
        return planetArray.size();
    }

    @Override
    public Object getItem(int position) {
        return planetArray.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        ViewHolder holder;

        if (convertView == null) {

            convertView = LayoutInflater.from(context).inflate(R.layout.planets_list, parent, false);

            holder = new ViewHolder();

            holder.planet_Image = convertView.findViewById(R.id.planet_image);
            holder.planet_Name = convertView.findViewById(R.id.planet_name);
            holder.moon_Count = convertView.findViewById(R.id.moon_Count);

            convertView.setTag(holder);

        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        holder.planet_Image.setImageResource(planetArray.get(position).image);
        holder.planet_Name.setText(planetArray.get(position).planet_Name);
        holder.moon_Count.setText(planetArray.get(position).moon_Count);

        return convertView;
    }

    static class ViewHolder {

        ImageView planet_Image;
        TextView planet_Name;
        TextView moon_Count;

    }
}
