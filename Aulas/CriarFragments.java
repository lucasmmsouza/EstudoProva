Passo a Passo: Criando um Fragment com MVVM
        Vamos criar um exemplo simples: um fragmento que exibe o nome de um usuário e permite atualizá-lo com um clique de botão.
        Passo 1: Configurar as Dependências
        No seu arquivo build.gradle (do módulo :app), adicione as dependências do Lifecycle para usar ViewModel e LiveData. Adicione também o ViewBinding para acessar as views do XML de forma segura.
        Groovy
        android {
        ...
        buildFeatures {
        viewBinding true
        }
        }

        dependencies {
        // ViewModel
        implementation "androidx.lifecycle:lifecycle-viewmodel:2.7.0"
        // LiveData
        implementation "androidx.lifecycle:lifecycle-livedata:2.7.0"
        // Annotation processor
        // implementation "androidx.lifecycle:lifecycle-compiler:2.7.0" // Não é mais necessário com as versões mais recentes.

        // Fragment
        implementation "androidx.fragment:fragment:1.6.2"
        }

        Sincronize o Gradle após adicionar as dependências.
        Passo 2: Criar o Layout do Fragmento (A View)
        Crie um novo arquivo de layout em res/layout/, chamado fragment_profile.xml.
        XML
        <?xml version="1.0" encoding="utf-8"?>
        <LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
        xmlns:tools="http://schemas.android.com/tools"
        android:layout_width="match_parent"
        android:layout_height="match_parent"
        android:orientation="vertical"
        android:gravity="center"
        android:padding="16dp"
        tools:context=".ProfileFragment">

        <TextView
        android:id="@+id/nameTextView"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textSize="24sp"
        tools:text="Nome do Usuário" />

        <Button
        android:id="@+id/updateNameButton"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:layout_marginTop="20dp"
        android:text="Atualizar Nome" />

        </LinearLayout>

        Passo 3: Criar o ViewModel
        Crie uma nova classe Java chamada ProfileViewModel.java.
        Ela deve estender ViewModel.
        Usaremos MutableLiveData para os dados que podem ser alterados internamente e exporemos um LiveData imutável para a View. Isso é uma boa prática para garantir que a View não possa modificar os dados diretamente.
        Java
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class ProfileViewModel extends ViewModel {

    // MutableLiveData: Apenas o ViewModel pode alterar seu valor.
    private final MutableLiveData<String> userName = new MutableLiveData<>();

    // LiveData: A View pode apenas observar este dado, não pode alterá-lo.
    public LiveData<String> getUserName() {
        return userName;
    }

    // Método inicial para carregar os dados (simulação)
    public void loadInitialData() {
        // Em um app real, você chamaria o Repository aqui para buscar dados da rede ou DB.
        userName.setValue("Usuário Padrão");
    }

    // Ação que a View pode chamar
    public void onUpdateNameClicked() {
        // Simula a busca de um novo nome.
        String newName = "Novo Nome Atualizado!";
        userName.setValue(newName);
    }
}

Passo 4: Criar o Fragment (A View)
Agora, crie a classe do fragmento ProfileFragment.java.
        Instanciação do ViewModel: O ViewModel é instanciado usando ViewModelProvider. Isso garante que o ViewModel correto, ligado ao ciclo de vida do fragmento, seja retornado. Se a tela for rotacionada, o mesmo ViewModel será entregue, preservando os dados.
        Observação do LiveData: Em onViewCreated, nós "observamos" o LiveData do ViewModel. O método observe recebe dois parâmetros:
getViewLifecycleOwner(): Isso é crucial. Garante que o observador só estará ativo quando a view do fragmento estiver viva (entre onCreateView e onDestroyView), evitando memory leaks.
Um Observer: Uma lambda que será executada toda vez que o valor do LiveData mudar.
Java
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

// Importe a classe de binding gerada automaticamente
import com.example.yourapp.databinding.FragmentProfileBinding;

public class ProfileFragment extends Fragment {

    // Variável para o ViewBinding
    private FragmentProfileBinding binding;
    // Variável para o ViewModel
    private ProfileViewModel viewModel;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        // Infla o layout usando ViewBinding
        binding = FragmentProfileBinding.inflate(inflater, container, false);
        // Retorna a view raiz do layout
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // 1. Instanciar o ViewModel
        // O provider garante que você receba o mesmo ViewModel após a rotação da tela.
        viewModel = new ViewModelProvider(this).get(ProfileViewModel.class);

        // 2. Configurar os observadores do LiveData
        // O observador irá atualizar a UI sempre que os dados no ViewModel mudarem.
        final Observer<String> nameObserver = new Observer<String>() {
            @Override
            public void onChanged(String newName) {
                // Atualiza a UI
                binding.nameTextView.setText(newName);
            }
        };

        // Usa getViewLifecycleOwner() para garantir que a observação seja segura
        viewModel.getUserName().observe(getViewLifecycleOwner(), nameObserver);

        // 3. Configurar os listeners de UI para notificar o ViewModel
        binding.updateNameButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // A View NUNCA faz a lógica. Ela apenas informa o ViewModel da ação.
                viewModel.onUpdateNameClicked();
            }
        });

        // 4. Carregar os dados iniciais (se necessário)
        // Isso pode ser feito se o LiveData não tiver um valor inicial.
        if (savedInstanceState == null) { // Evita recarregar dados em mudanças de config
            viewModel.loadInitialData();
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        // Limpa a referência ao binding para evitar memory leaks
        binding = null;
    }
}

Resumo do Fluxo no Exemplo:
ProfileFragment é criado.
        Em onViewCreated, ele obtém uma instância de ProfileViewModel.
Ele começa a observar viewModel.getUserName().
Ele chama viewModel.loadInitialData(), que define o valor do LiveData para "Usuário Padrão".
O Observer no fragmento é acionado, e o TextView é atualizado para "Usuário Padrão".
O usuário clica no botão.
O onClickListener chama viewModel.onUpdateNameClicked().
O ViewModel atualiza o LiveData para "Novo Nome Atualizado!".
O Observer no fragmento é acionado novamente, e o TextView é atualizado com o novo nome.

