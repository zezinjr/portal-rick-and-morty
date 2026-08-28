# Rick and Morty Portal RM

Este é um aplicativo Android desenvolvido para a avaliação técnica, focado em consumir a API Rick and Morty e fornecer uma experiência offline-first, com sincronização em segundo plano e serviços de localização.

## 🚀 Como Rodar o Projeto

1.  **Clone o repositório** ou abra a pasta no **Android Studio**.
2.  Certifique-se de estar usando o **Android Studio Ladybug (ou superior)**.
3.  Sincronize o projeto com o **Gradle**.
4.  Conecte um dispositivo físico ou inicie um emulador (recomendado API 34+).
5.  Clique em **Run 'app'**.

> [!IMPORTANT]
> O aplicativo requer conexão com a internet no primeiro acesso para realizar a carga inicial de dados via sincronização.

## 🔐 Credenciais de Login

Para acessar o portal, utilize as seguintes credenciais validadas localmente:

*   **Usuário:** `admin`
*   **Senha:** `admin123`

## 🛠 Bibliotecas Utilizadas

O projeto utiliza as tecnologias mais modernas do ecossistema Android:

*   **UI:** [Jetpack Compose](https://developer.android.com/compose) com Material 3.
*   **Navegação:** [Compose Navigation](https://developer.android.com/jetpack/compose/navigation).
*   **Rede:** [Retrofit](https://square.github.io/retrofit/) + [Gson](https://github.com/google/gson) para consumo da API REST.
*   **Banco de Dados:** [Room](https://developer.android.com/training/data-storage/room) para persistência local e suporte offline.
*   **Imagens:** [Coil](https://coil-kt.github.io/coil/) para carregamento assíncrono de fotos dos personagens.
*   **Localização:** [FusedLocationProviderClient](https://developer.android.com/training/location) para capturar coordenadas do dispositivo.
*   **Background:** 
    *   [WorkManager](https://developer.android.com/topic/libraries/architecture/workmanager) para sincronização periódica (15 min).
    *   [Foreground Service](https://developer.android.com/guide/components/foreground-services) para sincronização manual com notificação persistente.

## 🏗 Resumo do Desenvolvimento

### Arquitetura
O projeto segue o padrão **MVVM (Model-View-ViewModel)**, garantindo separação de responsabilidades e facilitando a manutenção.

### Sincronização e Dados
*   **Offline-First:** O banco de dados local (Room) é a "única fonte da verdade". As telas observam os dados do banco, e a camada de rede apenas popula o banco.
*   **Sync Automático:** O `WorkManager` garante que os dados sejam atualizados a cada 15 minutos, mesmo com o app fechado, desde que haja rede.
*   **Sync Manual:** Na tela "Meu Portal", o usuário pode forçar uma atualização que inicia um `Foreground Service`, mantendo uma notificação visível enquanto o processo ocorre.

### Localização
O app solicita permissões em tempo de execução para acessar a localização. Se concedida, exibe as coordenadas e as salva no banco. Caso contrário, explica ao usuário a necessidade da permissão sem interromper o uso das outras funcionalidades.

### Estilização
O design foi customizado para refletir a estética da animação, com uma paleta de cores vibrantes (Verde Portal, Azul Rick) e um fundo de gradiente radial que simula o portal do Rick Sanchez.
