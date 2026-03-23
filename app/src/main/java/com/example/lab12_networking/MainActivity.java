package com.example.lab12_networking;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.lab12_networking.databinding.ActivityMainBinding;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private final ExecutorService executorService = Executors.newFixedThreadPool(1);
    private final Handler mainHandler = new Handler(Looper.getMainLooper());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Handle window insets for Edge-to-Edge
        ViewCompat.setOnApplyWindowInsetsListener(binding.getRoot(), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, 0, systemBars.right, systemBars.bottom);
            return insets;
        });

        binding.refreshFab.setOnClickListener(v -> fetchData());

        fetchData();
    }

    private void fetchData() {
        // Show progress indicator and hide text view
        binding.loadingProgress.setVisibility(View.VISIBLE);
        binding.postTitleText.setVisibility(View.GONE);
        binding.refreshFab.setEnabled(false);

        executorService.execute(() -> {
            try {
                final String title = NetworkUtils.fetchFirstPostTitle();
                mainHandler.post(() -> {
                    if (title != null) {
                        binding.postTitleText.setText(title);
                        binding.postTitleText.setVisibility(View.VISIBLE);
                    } else {
                        Toast.makeText(MainActivity.this, "No posts found", Toast.LENGTH_SHORT).show();
                    }
                    binding.loadingProgress.setVisibility(View.GONE);
                    binding.refreshFab.setEnabled(true);
                });
            } catch (final Exception e) {
                mainHandler.post(() -> {
                    Toast.makeText(MainActivity.this, "Error: " + e.getMessage(), Toast.LENGTH_LONG).show();
                    binding.loadingProgress.setVisibility(View.GONE);
                    binding.refreshFab.setEnabled(true);
                });
            }
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        executorService.shutdown();
    }
}
