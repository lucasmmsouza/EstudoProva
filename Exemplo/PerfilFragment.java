package com.example.meudiariodeviagem;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.example.meudiariodeviagem.databinding.FragmentPerfilBinding;
import com.example.meudiariodeviagem.viewmodel.PerfilViewModel;

/**
 * Fragmento para exibir o perfil do usuário.
 * Esta é a camada de "View" no padrão MVVM.
 */
public class PerfilFragment extends Fragment {

    private FragmentPerfilBinding binding;
    private PerfilViewModel viewModel;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        // Usa o ViewBinding para inflar o layout e obter referências seguras às views.
        binding = FragmentPerfilBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // 1. Obtém uma instância do PerfilViewModel.
        // O ViewModelProvider garante que o mesmo ViewModel seja retornado em caso de recriação do fragmento.
        viewModel = new ViewModelProvider(this).get(PerfilViewModel.class);

        // 2. "Observa" o LiveData do ViewModel.
        // O código dentro de 'onChanged' será executado sempre que os dados do usuário mudarem.
        viewModel.usuario.observe(getViewLifecycleOwner(), usuario -> {
            if (usuario != null) {
                // 3. Atualiza a UI com os novos dados.
                binding.textViewNome.setText(usuario.getNome());
                binding.textViewStatus.setText(usuario.getStatus());
            }
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        // Libera a referência ao binding para evitar vazamentos de memória.
        binding = null;
    }
}
