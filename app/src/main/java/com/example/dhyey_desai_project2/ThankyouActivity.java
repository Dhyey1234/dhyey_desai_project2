package com.example.dhyey_desai_project2;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import androidx.appcompat.app.AppCompatActivity;

public class ThankyouActivity extends AppCompatActivity {
    private static final int DELAY_MILLIS = 3000; // 5 seconds

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.thankyou_activity); // Ensure this layout exists

        // Clear the cart after the order is complete
        CartManager.getInstance().clearCart();

        // Delay before redirecting to the DashboardActivity
        new Handler().postDelayed(() -> {
            Intent intent = new Intent(ThankyouActivity.this, DashboardActivity.class);
            startActivity(intent);
            finish(); // Close the ThankyouActivity
        }, DELAY_MILLIS);
    }
}
