package com.example.equiposapi.api;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.equiposapi.R;
import com.example.equiposapi.api.models.Match;

import java.util.List;

public class ResultadoAdapter extends RecyclerView.Adapter<ResultadoAdapter.VH> {

    private final List<Match> data;

    public ResultadoAdapter(List<Match> data) { this.data = data; }

    @NonNull @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_match, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int position) {
        Match m = data.get(position);
        String home = (m.getHomeTeam()!=null && m.getHomeTeam().getName()!=null) ? m.getHomeTeam().getName() : "-";
        String away = (m.getAwayTeam()!=null && m.getAwayTeam().getName()!=null) ? m.getAwayTeam().getName() : "-";
        Integer hg = (m.getScore()!=null && m.getScore().getFullTime()!=null) ? m.getScore().getFullTime().getHome() : null;
        Integer ag = (m.getScore()!=null && m.getScore().getFullTime()!=null) ? m.getScore().getFullTime().getAway() : null;

        h.homeTeam.setText(home);
        h.awayTeam.setText(away);
        h.score.setText(((hg!=null)?hg:"-") + " - " + ((ag!=null)?ag:"-"));
    }

    @Override public int getItemCount() { return data.size(); }

    static class VH extends RecyclerView.ViewHolder {
        TextView homeTeam, score, awayTeam;
        VH(@NonNull View v) {
            super(v);
            homeTeam = v.findViewById(R.id.homeTeam);
            score    = v.findViewById(R.id.score);
            awayTeam = v.findViewById(R.id.awayTeam);
        }
    }
}
