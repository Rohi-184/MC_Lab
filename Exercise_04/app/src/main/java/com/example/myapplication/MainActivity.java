package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Calendar;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {
    EditText month, year;
    Button btn;
    TextView result;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        month = findViewById(R.id.month);
        year = findViewById(R.id.year);
        btn = findViewById(R.id.btn);
        result = findViewById(R.id.result);

        btn.setOnClickListener(v -> showCalendar());
    }

    private void showCalendar() {
        String m = month.getText().toString().trim();
        String y = year.getText().toString().trim();

        if (m.isEmpty() || y.isEmpty()) {
            result.setText("Enter month and year");
            return;
        }

        try {
            int mm = Integer.parseInt(m);
            int yy = Integer.parseInt(y);

            if (mm < 1 || mm > 12 || yy < 1) {
                result.setText("Enter valid month and year");
                return;
            }

            Calendar calendar = Calendar.getInstance();
            calendar.set(yy, mm - 1, 1);

            int days = calendar.getActualMaximum(Calendar.DAY_OF_MONTH);
            int start = calendar.get(Calendar.DAY_OF_WEEK);

            StringBuilder s = new StringBuilder();
            s.append("Sun Mon Tue Wed Thu Fri Sat\n");

            for (int i = 1; i < start; i++) {
                s.append("    ");
            }

            for (int i = 1; i <= days; i++) {
                s.append(String.format(Locale.US, "%3d ", i));
                if ((i + start - 1) % 7 == 0) {
                    s.append("\n");
                }
            }

            result.setText(s.toString());
        } catch (NumberFormatException e) {
            result.setText("Enter valid month and year");
        }
    }
}
