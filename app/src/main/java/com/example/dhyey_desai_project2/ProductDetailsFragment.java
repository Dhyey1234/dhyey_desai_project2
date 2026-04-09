package com.example.dhyey_desai_project2;

import android.app.Dialog;
import android.os.Bundle;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.fragment.app.DialogFragment;
import com.bumptech.glide.Glide;

public class ProductDetailsFragment extends DialogFragment {
    private Product product;
    private int quantity = 1;

    public ProductDetailsFragment(Product product) {
        this.product = product;
    }

    @NonNull
    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialog = new Dialog(getActivity());
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.productfragment_activity);

        // Set dialog width to match parent and height to wrap content
        Window window = dialog.getWindow();
        if (window != null) {
            window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        }

        ImageView productImage = dialog.findViewById(R.id.productDetailImage);
        TextView productName = dialog.findViewById(R.id.productDetailName);
        TextView productPrice = dialog.findViewById(R.id.productDetailPrice);
        TextView productLongDesc = dialog.findViewById(R.id.productDetailLongDesc);
        EditText productQuantity = dialog.findViewById(R.id.productQuantity);
        Button increaseQuantity = dialog.findViewById(R.id.increaseQuantity);
        Button decreaseQuantity = dialog.findViewById(R.id.decreaseQuantity);
        Button confirmAddToCart = dialog.findViewById(R.id.confirmAddToCart);

        // Set product details
        Glide.with(getActivity()).load(product.getImageUrl()).into(productImage);
        productName.setText(product.getName());
        productPrice.setText("$" + product.getPrice());
        productLongDesc.setText(product.getLongdesc());
        productQuantity.setText(String.valueOf(quantity));

        // Increase quantity
        increaseQuantity.setOnClickListener(v -> {
            quantity++;
            productQuantity.setText(String.valueOf(quantity));
        });

        // Decrease quantity (but not below 1)
        decreaseQuantity.setOnClickListener(v -> {
            if (quantity > 1) {
                quantity--;
                productQuantity.setText(String.valueOf(quantity));
            }
        });

        // Confirm and add to cart
        confirmAddToCart.setOnClickListener(v -> {
            Product cartProduct = new Product(
                    product.getName(),
                    product.getShortdesc(),
                    product.getPrice(),
                    product.getLongdesc(),
                    product.getImageUrl(),
                    quantity
            );

            CartManager.getInstance().addProduct(cartProduct);
            Toast.makeText(getActivity(), "Product is Added to Cart", Toast.LENGTH_SHORT).show();
            dismiss();
        });

        return dialog;
    }
}
