package com.example.recycleviewapplication;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class ProductActivity extends AppCompatActivity {

    private RecyclerView rvProduct;
    private ArrayList<Product> productList;
    private ProductAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product);

        rvProduct = findViewById(R.id.rvProduct);

        // Khởi tạo danh sách sản phẩm
        productList = new ArrayList<>();
        productList.add(new Product("Laptop Dell XPS", 1500.0, "High performance laptop"));
        productList.add(new Product("iPhone 15 Pro", 1200.0, "Latest Apple smartphone"));
        productList.add(new Product("Sony WH-1000XM5", 350.0, "Noise cancelling headphones"));
        productList.add(new Product("Samsung Galaxy Watch 6", 300.0, "Smartwatch with health tracking"));
        productList.add(new Product("Logitech MX Master 3S", 99.0, "Advanced wireless mouse"));

        // Tạo adapter
        adapter = new ProductAdapter(productList);

        // Thiết lập LayoutManager (chiều dọc)
        rvProduct.setLayoutManager(new LinearLayoutManager(this));

        // Gán adapter cho RecyclerView
        rvProduct.setAdapter(adapter);
    }
}
