package com.example.hamburgueriaz;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.CheckBox;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.button.MaterialButton;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private TextInputEditText nameInput;
    private CheckBox baconCheckbox, cheeseCheckbox, onionCheckbox;
    private TextView quantityText, summaryText, totalText;
    private MaterialButton addButton, subtractButton, sendButton;
    private MaterialCardView cardXTudo, cardEspecial;

    private int quantity = 1;
    private double precoBase = 20.0;
    private String nomeHambuguer = "X-Burguer";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        nameInput = findViewById(R.id.name_input);
        baconCheckbox = findViewById(R.id.bacon_checkbox);
        cheeseCheckbox = findViewById(R.id.cheese_checkbox);
        onionCheckbox = findViewById(R.id.onion_checkbox);
        quantityText = findViewById(R.id.quantity_text);
        summaryText = findViewById(R.id.summary_text);
        totalText = findViewById(R.id.total_text);
        addButton = findViewById(R.id.add_button);
        subtractButton = findViewById(R.id.subtract_button);
        sendButton = findViewById(R.id.send_button);
        cardXTudo = findViewById(R.id.card_xtudo);
        cardEspecial = findViewById(R.id.card_especial);

        cardXTudo.setOnClickListener(v -> {
            precoBase = 20.0;
            nomeHambuguer = "X-Burguer";
            cardXTudo.setStrokeWidth(10);
            cardEspecial.setStrokeWidth(0);
            atualizarInterface();
        });

        cardEspecial.setOnClickListener(v -> {
            precoBase = 23.90;
            nomeHambuguer = "Especial Burger";
            cardEspecial.setStrokeWidth(10);
            cardXTudo.setStrokeWidth(0);
            atualizarInterface();
        });

        addButton.setOnClickListener(v -> { quantity++; atualizarInterface(); });
        subtractButton.setOnClickListener(v -> { if (quantity > 1) { quantity--; atualizarInterface(); } });

        baconCheckbox.setOnCheckedChangeListener((v, is) -> atualizarInterface());
        cheeseCheckbox.setOnCheckedChangeListener((v, is) -> atualizarInterface());
        onionCheckbox.setOnCheckedChangeListener((v, is) -> atualizarInterface());

        sendButton.setOnClickListener(v -> enviarPedido());

        atualizarInterface();
    }

    private void atualizarInterface() {
        double extras = 0;
        if (baconCheckbox.isChecked()) extras += 2.0;
        if (cheeseCheckbox.isChecked()) extras += 2.0;
        if (onionCheckbox.isChecked()) extras += 3.0;

        double precoFinal = (precoBase + extras) * quantity;
        quantityText.setText(String.valueOf(quantity));
        totalText.setText(String.format(Locale.getDefault(), "Total: R$ %.2f", precoFinal));

        String nomeCli = nameInput.getText().toString().trim();
        if (nomeCli.isEmpty()) nomeCli = "Cliente";

        String resumo = "Nome do cliente: " + nomeCli + "\n" +
                "Lanche: " + nomeHambuguer + "\n" +
                "Tem Bacon? " + (baconCheckbox.isChecked() ? "Sim" : "Não") + "\n" +
                "Tem Queijo? " + (cheeseCheckbox.isChecked() ? "Sim" : "Não") + "\n" +
                "Tem Onion Rings? " + (onionCheckbox.isChecked() ? "Sim" : "Não") + "\n" +
                "Quantidade: " + quantity + "\n" +
                "Preço final: R$ " + String.format(Locale.getDefault(), "%.2f", precoFinal);

        summaryText.setText(resumo);
    }

    private void enviarPedido() {
        String nomeCli = nameInput.getText().toString().trim();
        if (nomeCli.isEmpty()) nomeCli = "Cliente";

        Intent intent = new Intent(Intent.ACTION_SENDTO);
        intent.setData(Uri.parse("mailto:"));
        intent.putExtra(Intent.EXTRA_SUBJECT, "Pedido de " + nomeCli);
        intent.putExtra(Intent.EXTRA_TEXT, summaryText.getText().toString());

        try {
            startActivity(Intent.createChooser(intent, "Enviar pedido via..."));
        } catch (Exception e) {
            Toast.makeText(this, "Erro ao abrir e-mail", Toast.LENGTH_SHORT).show();
        }
    }
}