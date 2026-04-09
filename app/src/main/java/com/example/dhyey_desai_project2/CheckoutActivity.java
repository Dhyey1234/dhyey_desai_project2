package com.example.dhyey_desai_project2;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.*;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Arrays;
import java.util.Calendar;
import java.util.List;

public class CheckoutActivity extends AppCompatActivity {

    private EditText houseNumberInput, aptNameInput, streetNameInput, pincodeInput,
            cardNumberInput, cvvInput, expiryDateInput, phoneInput, nameInput;
    private AutoCompleteTextView cityInput;
    private RadioGroup paymentMethodGroup;
    private TextView totalAmountView;
    private Button payButton;
    private ImageView cartIcon, profileIcon;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.checkout_activity);

        // Bind views
        houseNumberInput = findViewById(R.id.etHouseNumber);
        aptNameInput = findViewById(R.id.etApartment);
        streetNameInput = findViewById(R.id.etStreet);
        cityInput = findViewById(R.id.etCity);
        pincodeInput = findViewById(R.id.etPincode);
        cardNumberInput = findViewById(R.id.etCardNumber);
        cvvInput = findViewById(R.id.etCVV);
        expiryDateInput = findViewById(R.id.etExpiryDate);
        phoneInput = findViewById(R.id.etMobile);
        nameInput = findViewById(R.id.etCardHolderName);
        totalAmountView = findViewById(R.id.tvTotalCost);
        paymentMethodGroup = findViewById(R.id.rgPaymentMethod);
        payButton = findViewById(R.id.btnPayNow);
        cartIcon = findViewById(R.id.cart_icon);
        profileIcon = findViewById(R.id.profile_icon);

        // Set up city auto-suggestion
        String[] canadianCities = {
                "Toronto", "Vancouver", "Montreal", "Calgary", "Ottawa", "Edmonton", "Winnipeg",
                "Hamilton", "Kitchener", "London", "Mississauga", "Brampton", "Surrey", "Halifax"
        };
        ArrayAdapter<String> cityAdapter = new ArrayAdapter<>(this, android.R.layout.simple_dropdown_item_1line, canadianCities);
        cityInput.setAdapter(cityAdapter);
        cityInput.setThreshold(1);

        // Navigation
        cartIcon.setOnClickListener(v -> startActivity(new Intent(this, CartActivity.class)));
        profileIcon.setOnClickListener(v -> startActivity(new Intent(this, LoginActivity.class)));

        payButton.setOnClickListener(view -> {
            if (validateInputs()) {
                startActivity(new Intent(this, ThankyouActivity.class));
                finish();
            }
        });

        calculateAndDisplayTotal();
    }

    private void calculateAndDisplayTotal() {
        List<Product> cartList = CartManager.getInstance().getCartList();
        double subtotal = 0;

        for (Product product : cartList) {
            String cleanPrice = product.getPrice().replace("$", "").trim();
            double price = Double.parseDouble(cleanPrice);
            subtotal += price * product.getQuantity();
        }

        double tax = subtotal * 0.13;
        double total = subtotal + tax;

        String formatted = "Subtotal: $" + String.format("%.2f", subtotal) +
                "\nHST (13%): $" + String.format("%.2f", tax) +
                "\nTotal: $" + String.format("%.2f", total);

        totalAmountView.setText(formatted);
    }

    private boolean validateInputs() {
        if (TextUtils.isEmpty(houseNumberInput.getText()) ||
                TextUtils.isEmpty(streetNameInput.getText()) ||
                TextUtils.isEmpty(cityInput.getText()) ||
                TextUtils.isEmpty(pincodeInput.getText()) ||
                TextUtils.isEmpty(cardNumberInput.getText()) ||
                TextUtils.isEmpty(cvvInput.getText()) ||
                TextUtils.isEmpty(expiryDateInput.getText()) ||
                TextUtils.isEmpty(phoneInput.getText()) ||
                TextUtils.isEmpty(nameInput.getText())) {
            Toast.makeText(this, "Please fill in all required fields.", Toast.LENGTH_SHORT).show();
            return false;
        }

        String phone = phoneInput.getText().toString().trim();
        String pincode = pincodeInput.getText().toString().trim();
        String card = cardNumberInput.getText().toString().trim();
        String cvv = cvvInput.getText().toString().trim();
        String expiry = expiryDateInput.getText().toString().trim();
        String name = nameInput.getText().toString().trim();

        if (!pincode.matches("[A-Za-z]\\d[A-Za-z] ?\\d[A-Za-z]\\d")) {
            Toast.makeText(this, "Invalid postal code (e.g., A1A 1A1)", Toast.LENGTH_SHORT).show();
            return false;
        }

        if (!phone.matches("[2-9]\\d{9}")) {
            Toast.makeText(this, "Please enter a valid 10-digit Canadian mobile number.", Toast.LENGTH_SHORT).show();
            return false;
        }

        if (!name.matches("^[a-zA-Z ]+$")) {
            Toast.makeText(this, "Enter a valid cardholder name", Toast.LENGTH_SHORT).show();
            return false;
        }

        if (!card.matches("\\d{13,19}")) {
            Toast.makeText(this, "Card number must be 13-19 digits.", Toast.LENGTH_SHORT).show();
            return false;
        }

        if (!cvv.matches("\\d{3}")) {
            Toast.makeText(this, "Invalid CVV.", Toast.LENGTH_SHORT).show();
            return false;
        }

        if (!expiry.matches("^(0[1-9]|1[0-2])/\\d{2}$")) {
            Toast.makeText(this, "Invalid expiry date (MM/YY)", Toast.LENGTH_SHORT).show();
            return false;
        }

        String[] parts = expiry.split("/");
        int expMonth = Integer.parseInt(parts[0]);
        int expYear = Integer.parseInt("20" + parts[1]);

        Calendar calendar = Calendar.getInstance();
        int currentMonth = calendar.get(Calendar.MONTH) + 1;
        int currentYear = calendar.get(Calendar.YEAR);

        if (expYear < currentYear || (expYear == currentYear && expMonth < currentMonth)) {
            Toast.makeText(this, "Card is expired. Enter a valid expiry date.", Toast.LENGTH_SHORT).show();
            return false;
        }

        if (paymentMethodGroup.getCheckedRadioButtonId() == -1) {
            Toast.makeText(this, "Please select a payment method.", Toast.LENGTH_SHORT).show();
            return false;
        }

        return true;
    }
}
