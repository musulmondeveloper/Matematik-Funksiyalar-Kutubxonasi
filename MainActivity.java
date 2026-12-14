package com.example.matematikfunksiyalar;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Typeface;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

public class MainActivity extends Activity {
    private EditText firstInput;
    private EditText secondInput;
    private TextView resultView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ScrollView scroll = new ScrollView(this);
        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setPadding(dp(20), dp(24), dp(20), dp(24));
        page.setBackgroundColor(0xFFF5F7FA);
        scroll.addView(page);

        TextView title = new TextView(this);
        title.setText("Matematik funksiyalar kutubxonasi");
        title.setTextSize(24);
        title.setTypeface(null, Typeface.BOLD);
        title.setTextColor(0xFF17365D);
        page.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("Faktorial • Fibonacci • EKUB • EKUK • Tub son");
        subtitle.setTextSize(14);
        subtitle.setTextColor(0xFF526477);
        LinearLayout.LayoutParams subParams = params();
        subParams.bottomMargin = dp(18);
        page.addView(subtitle, subParams);

        firstInput = new EditText(this);
        firstInput.setSingleLine(true);
        firstInput.setHint("Birinchi sonni kiriting");
        firstInput.setInputType(2);
        page.addView(firstInput, params());

        secondInput = new EditText(this);
        secondInput.setSingleLine(true);
        secondInput.setHint("Ikkinchi son (EKUB/EKUK uchun)");
        secondInput.setInputType(2);
        LinearLayout.LayoutParams secondParams = params();
        secondParams.bottomMargin = dp(12);
        page.addView(secondInput, secondParams);

        addButton(page, "Faktorial hisoblash", v -> runSingle("factorial"));
        addButton(page, "Fibonacci ketma-ketligi", v -> runSingle("fibonacci"));
        addButton(page, "Tub sonni tekshirish", v -> runSingle("prime"));
        addButton(page, "EKUB hisoblash", v -> runPair("gcd"));
        addButton(page, "EKUK hisoblash", v -> runPair("lcm"));

        resultView = new TextView(this);
        resultView.setText("Natija shu yerda ko‘rinadi.");
        resultView.setTextSize(17);
        resultView.setTextColor(0xFF17365D);
        resultView.setPadding(dp(14), dp(16), dp(14), dp(16));
        resultView.setBackgroundColor(0xFFFFFFFF);
        LinearLayout.LayoutParams resultParams = params();
        resultParams.topMargin = dp(18);
        page.addView(resultView, resultParams);

        setContentView(scroll);
    }

    // 1. Faktorial: n! = 1 * 2 * ... * n
    public static long factorial(int n) {
        if (n < 0 || n > 20) {
            throw new IllegalArgumentException("Faktorial uchun 0 dan 20 gacha son kiriting.");
        }
        long result = 1;
        for (int i = 2; i <= n; i++) result *= i;
        return result;
    }

    // 2. Fibonacci ketma-ketligining dastlabki n ta hadi
    public static String fibonacci(int n) {
        if (n < 1 || n > 50) {
            throw new IllegalArgumentException("Fibonacci uchun 1 dan 50 gacha had kiriting.");
        }
        StringBuilder result = new StringBuilder();
        long a = 0, b = 1;
        for (int i = 0; i < n; i++) {
            if (i > 0) result.append(", ");
            result.append(a);
            long next = a + b;
            a = b;
            b = next;
        }
        return result.toString();
    }

    // 3. EKUB: Evklid algoritmi
    public static long gcd(long a, long b) {
        a = Math.abs(a);
        b = Math.abs(b);
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    // 4. EKUK
    public static long lcm(long a, long b) {
        if (a == 0 || b == 0) return 0;
        return Math.abs((a / gcd(a, b)) * b);
    }

    // 5. Tub sonni tekshirish
    public static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= n / i; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    private void runSingle(String operation) {
        try {
            int n = Integer.parseInt(firstInput.getText().toString().trim());
            String output;
            switch (operation) {
                case "factorial":
                    output = n + "! = " + factorial(n);
                    break;
                case "fibonacci":
                    output = "Fibonacci (" + n + " ta had):\n" + fibonacci(n);
                    break;
                default:
                    output = n + (isPrime(n) ? " — tub son." : " — tub son emas.");
                    break;
            }
            showResult(output);
        } catch (NumberFormatException e) {
            showResult("Iltimos, birinchi maydonga butun son kiriting.");
        } catch (IllegalArgumentException e) {
            showResult(e.getMessage());
        }
    }

    private void runPair(String operation) {
        try {
            long a = Long.parseLong(firstInput.getText().toString().trim());
            long b = Long.parseLong(secondInput.getText().toString().trim());
            if (operation.equals("gcd")) {
                showResult("EKUB(" + a + ", " + b + ") = " + gcd(a, b));
            } else {
                showResult("EKUK(" + a + ", " + b + ") = " + lcm(a, b));
            }
        } catch (NumberFormatException e) {
            showResult("Iltimos, ikkala maydonga ham butun son kiriting.");
        }
    }

    private void showResult(String text) {
        resultView.setText("Natija:\n" + text);
    }

    private void addButton(LinearLayout parent, String label, View.OnClickListener listener) {
        Button button = new Button(this);
        button.setText(label);
        button.setAllCaps(false);
        button.setOnClickListener(listener);
        LinearLayout.LayoutParams p = params();
        p.bottomMargin = dp(6);
        parent.addView(button, p);
    }

    private LinearLayout.LayoutParams params() {
        return new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT);
    }

    private int dp(int value) {
        return (int) (value * getResources().getDisplayMetrics().density + 0.5f);
    }
}
