package com.example.meudiariodeviagem.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.meudiariodeviagem.model.Usuario;
import com.example.meudiariodeviagem.model.UsuarioRepositorio;

/**
 * ViewModel para a tela de Perfil.
 * Ele sobrevive a mudanças de configuração e mantém o estado da UI.
 * Não tem nenhuma referência direta à Activity ou Fragment (View).
 */
public class PerfilViewModel extends ViewModel {

    // MutableLiveData: uma versão do LiveData que pode ser modificada.
    // É privada para garantir que apenas o ViewModel possa alterar seus dados.
    private final MutableLiveData<Usuario> _usuario = new MutableLiveData<>();

    // LiveData: expõe os dados para a View de forma somente leitura.
    // A View (Fragment) irá "observar" este objeto para receber atualizações.
    public final LiveData<Usuario> usuario = _usuario;

    private final UsuarioRepositorio repositorio;

    /**
     * Construtor do ViewModel. É chamado apenas uma vez quando o ViewModel é criado.
     */
    public PerfilViewModel() {
        repositorio = new UsuarioRepositorio();
        carregarDadosDoUsuario();
    }

    /**
     * Método que busca os dados do Repositório e atualiza o LiveData.
     * Ao chamar _usuario.setValue(), todos os observadores ativos serão notificados.
     */
    private void carregarDadosDoUsuario() {
        Usuario dados = repositorio.getUsuario();
        _usuario.setValue(dados);
    }
}
