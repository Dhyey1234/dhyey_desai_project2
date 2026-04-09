package com.example.dhyey_desai_project2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class CartActivity extends AppCompatActivity implements CartAdapter.OnCartChangeListener {
    private RecyclerView recyclerView;
    private CartAdapter cartAdapter;
    private List<Product> cartList;
    private TextView totalAmountTextView;
    private Button checkoutButton;
    private ImageView homeIcon;
    private ImageView profile;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.cart_activity);

        recyclerView = findViewById(R.id.cartRecyclerView);
        totalAmountTextView = findViewById(R.id.totalAmount);
        checkoutButton = findViewById(R.id.checkoutButton);
        homeIcon = findViewById(R.id.cart_icon);
        profile = findViewById(R.id.profile_icon);

        if (homeIcon != null) {
            homeIcon.setOnClickListener(v -> {
                startActivity(new Intent(CartActivity.this, DashboardActivity.class));
                finish();
            });
        }

        checkoutButton.setOnClickListener(view -> {
            startActivity(new Intent(CartActivity.this, CheckoutActivity.class));
        });

        profile.setOnClickListener(view -> {
            startActivity(new Intent(CartActivity.this, LoginActivity.class));
        });

        cartList = CartManager.getInstance().getCartList();
        cartAdapter = new CartAdapter(cartList, this, this);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(cartAdapter);

        updateTotalAmount();
    }

    @Override
    public void onQuantityChanged() {
        updateTotalAmount();
    }

    @Override
    public void onItemRemoved() {
        updateTotalAmount();
    }

    public void updateTotalAmount() {
        double subtotal = 0;

        for (Product product : cartList) {
            String priceWithDollar = product.getPrice();
            String cleanPrice = priceWithDollar.replaceAll("[$]", "").trim();
            double price = 0;

            try {
                price = Double.parseDouble(cleanPrice);
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }

            subtotal += price * product.getQuantity();
        }

        double tax = subtotal * 0.13;
        double total = subtotal + tax;

        totalAmountTextView.setText(
                "Subtotal: $" + String.format("%.2f", subtotal) +
                        "\nHST (13%): $" + String.format("%.2f", tax) +
                        "\nTotal: $" + String.format("%.2f", total)
        );
    }
}
