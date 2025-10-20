package com.example.mvvm29092025.ui.periodo;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.mvvm29092025.model.Disciplina;
import com.example.mvvm29092025.R;
import java.util.List;

public class DisciplinaAdapter extends RecyclerView.Adapter<DisciplinaAdapter.DisciplinaViewHolder> {

    private List<Disciplina> disciplinas;

    public DisciplinaAdapter(List<Disciplina> disciplinas) {
        this.disciplinas = disciplinas;
    }

    @NonNull
    @Override
    public DisciplinaViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_disciplina, parent, false);
        return new DisciplinaViewHolder(view);
    }

    @Override
    public void onBindViewHolder(DisciplinaViewHolder holder, int position) {
        Disciplina disciplina = disciplinas.get(position);
        holder.textViewNome.setText(disciplina.getNome());
        holder.textViewComponente.setText("Componente: " + disciplina.getComponente());
        holder.textViewCargaHoraria.setText("Carga Horária: " + disciplina.getCargaHoraria());

        switch (disciplina.getDificuldade()) {
            case FACIL:
                holder.imageViewDificuldade.setImageResource(R.drawable.facil);
                break;
            case MEDIO:
                holder.imageViewDificuldade.setImageResource(R.drawable.medio);
                break;
            case DIFICIL:
                holder.imageViewDificuldade.setImageResource(R.drawable.dificil);
                break;
        }
    }

    @Override
    public int getItemCount() {
        return disciplinas != null ? disciplinas.size() : 0;
    }

    static class DisciplinaViewHolder extends RecyclerView.ViewHolder {
        TextView textViewNome;
        TextView textViewComponente;
        TextView textViewCargaHoraria;
        ImageView imageViewDificuldade;

        public DisciplinaViewHolder(View itemView) {
            super(itemView);
            textViewNome = itemView.findViewById(R.id.textViewNome);
            textViewComponente = itemView.findViewById(R.id.textViewComponente);
            textViewCargaHoraria = itemView.findViewById(R.id.textViewCargaHoraria);
            imageViewDificuldade = itemView.findViewById(R.id.imageViewDificuldade);
        }
    }
}