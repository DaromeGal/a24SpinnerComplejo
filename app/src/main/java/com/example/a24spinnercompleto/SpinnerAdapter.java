package com.example.a24spinnercompleto;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;

import java.util.ArrayList;

public class SpinnerAdapter extends ArrayAdapter<Team> {

    private final ArrayList<Team> list;
    private final LayoutInflater inflater;

    // Mantengo la firma con resource por compatibilidad, aunque no lo use directamente
    public SpinnerAdapter(Context context, int resource, ArrayList<Team> teams) {
        super(context, resource, teams);
        this.list = teams;
        this.inflater = LayoutInflater.from(context);
    }

    @Override
    public @NonNull View getView(int position, View convertView, @NonNull ViewGroup parent) {
        // Vista del elemento seleccionado (compacta)
        return createItemView(position, convertView, parent);
    }

    @Override
    public @NonNull View getDropDownView(int position, View convertView, @NonNull ViewGroup parent) {
        // Vista del desplegable (completa)
        return createItemView(position, convertView, parent);
    }

    public View createItemView(int position, View convertView, ViewGroup parent) {
        View view = convertView;
        if (view == null){
            // Inflar el diseño personalizado para el elemento del Spinner
            view = inflater.inflate(R.layout.elemento, parent, false);
        }
        Team team = list.get(position);

        ((TextView) view.findViewById(R.id.name)).setText(team.getName());
        ((TextView) view.findViewById(R.id.city)).setText(team.getCity());
        ((TextView) view.findViewById(R.id.country)).setText(team.getCountry());
        ((TextView) view.findViewById(R.id.year)).setText(String.valueOf(team.getYear()));
        ((ImageView) view.findViewById(R.id.crest)).setImageResource(team.getCrest());

        return view;
    }

}
