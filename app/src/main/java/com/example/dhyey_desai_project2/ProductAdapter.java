package com.example.dhyey_desai_project2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.List;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ProductViewHolder> {
    private List<Product> productList;
    private Context context;

    public ProductAdapter(List<Product> productList, Context context) {
        this.productList = productList;
        this.context = context;
    }

    @Override
    public ProductViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.productdetail, parent, false);
        return new ProductViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ProductViewHolder holder, int position) {
        Product product = productList.get(position);

        holder.productName.setText(product.getName());
        holder.productPrice.setText(product.getPrice());
        holder.productShortDesc.setText(product.getShortdesc());

        // Load image using Glide
        Glide.with(context).load(product.getImageUrl()).into(holder.productImage);

        // Handle "Add to Cart" button click
        holder.addToCartBtn.setOnClickListener(v -> {
            // Add product to cart
            CartManager.getInstance().addProduct(product);

            // Show toast message
//            Toast.makeText(context, "Product is Added to Cart", Toast.LENGTH_SHORT).show();

            // Optionally, you can show the product details in a bottom sheet or fragment
            ProductDetailsFragment fragment = new ProductDetailsFragment(product);
            fragment.show(((FragmentActivity) context).getSupportFragmentManager(), "productDetails");
        });
    }

    @Override
    public int getItemCount() {
        return productList.size();
    }

    public static class ProductViewHolder extends RecyclerView.ViewHolder {
        TextView productName, productPrice, productShortDesc;
        ImageView productImage;
        Button addToCartBtn;

        public ProductViewHolder(View itemView) {
            super(itemView);
            productName = itemView.findViewById(R.id.productName);
            productPrice = itemView.findViewById(R.id.productPrice);
            productShortDesc = itemView.findViewById(R.id.productShortDesc);
            productImage = itemView.findViewById(R.id.productImage);
            addToCartBtn = itemView.findViewById(R.id.addToCartBtn);
        }
    }
}
