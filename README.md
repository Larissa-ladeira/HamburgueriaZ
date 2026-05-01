
# 🍔 Hamburgueria Z

O **Hamburgueria Z** é um aplicativo Android nativo desenvolvido para facilitar a gestão e personalização de pedidos em uma lanchonete. O projeto foca em uma experiência de usuário (UX) fluida, com atualizações de preço em tempo real e integração com serviços de comunicação do sistema.

## 🛠️ Tecnologias Utilizadas

*   **Linguagem:** Java.
*   **Interface (UI):** XML com componentes do **Material Design 3**.
*   **IDE:** Android Studio.
*   **Conceitos:** Android Intents, Event Listeners, Gestão de Estado de UI e Manipulação de Recursos (Strings/Colors).

## 📋 Como o Projeto foi Desenvolvido

### 1. Estrutura de Interface (Layout)
A interface foi construída utilizando um `LinearLayout` vertical com fundo personalizado (`#FFF3E0`). Os principais destaques incluem:
*   **Destaques do Dia:** Uso de `HorizontalScrollView` para permitir que o usuário deslize lateralmente entre as opções de lanches (X-Burguer e Especial Burger).
*   **Cards Interativos:** Implementação de `MaterialCardView` com bordas arredondadas e indicadores visuais (stroke) para destacar o lanche selecionado.
*   **Componentes de Entrada:** Uso de `TextInputLayout` e `TextInputEditText` para capturar o nome do cliente de forma elegante.
*   **Scroll Sustentável:** Todo o conteúdo está dentro de um `ScrollView`, garantindo que o app funcione bem em diferentes tamanhos de tela.

### 2. Lógica de Negócio (Java)
A classe `MainActivity.java` gerencia toda a interatividade do aplicativo:
*   **Cálculo Dinâmico:** Ao selecionar um lanche ou marcar um adicional (Bacon, Queijo ou Onion Rings), o método `atualizarInterface()` é disparado para recalcular o valor total instantaneamente.
*   **Gestão de Quantidade:** Botões de incremento (`+`) e decremento (`-`) com validação para impedir quantidades menores que 1.
*   **Resumo Automático:** O sistema gera uma string detalhada contendo todas as especificações do pedido para conferência do usuário antes do envio.

### 3. Integração e Envio
Para o fechamento do pedido, utilizei **Android Intents**:
*   O app utiliza o protocolo `ACTION_SENDTO` com o esquema `mailto:`, permitindo que o pedido seja enviado formalmente por e-mail.
*   O assunto do e-mail e o corpo da mensagem são preenchidos automaticamente com os dados do cliente e o resumo do lanche.

## 🎨 Personalização de Recursos
O projeto utiliza um arquivo `colors.xml` e `styles.xml` dedicado para manter a consistência visual, definindo estilos específicos para textos e imagens arredondadas, além de cores que remetem à identidade visual de uma hamburgueria, como o laranja e tons terrosos.

## 🚀 Como Executar
1. Clone este repositório.
2. Abra o projeto no **Android Studio**.
3. Certifique-se de ter as dependências do `Material Components` configuradas no seu `build.gradle`.
4. Execute no emulador ou em um dispositivo físico com Android 5.0+.

---

### Exemplo de Uso
Ao abrir o app, o usuário:
1. Digita seu nome.
2. Escolhe o lanche (Ex: X-Burguer a R$ 20,00).
3. Adiciona extras (Ex: Bacon + R$ 2,00).
4. Ajusta a quantidade.
5. Clica em **ENVIAR PEDIDO** para concluir via e-mail.
