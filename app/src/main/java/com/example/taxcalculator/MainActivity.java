package main.java.com.example.taxcalculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText incomeInput;
    private Button calculateBtn;
    private TextView result;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        incomeInput = findViewById(R.id.incomeInput);
        calculateBtn = findViewById(R.id.calculateBtn);
        result = findViewById(R.id.result);

        calculateBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String value = incomeInput.getText().toString().trim();
                if (value.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Enter income first", Toast.LENGTH_SHORT).show();
                    return;
                }

                double income = Double.parseDouble(value);
                double tax = calculateTax(income);
                result.setText("Tax: KES " + tax);
            }
        });
    }

    private double calculateTax(double income) {
        double tax;

        if (income <= 10000) {
            tax = 0;
        } else if (income <= 30000) {
            tax = (income - 10000) * 0.10;
        } else if (income <= 70000) {
            tax = (20000 * 0.10) +
                  (income - 30000) * 0.20;
        } else {
            tax = (20000 * 0.10) +
                  (40000 * 0.20) +
                  (income - 70000) * 0.30;
        }

        return tax;
    }
}
