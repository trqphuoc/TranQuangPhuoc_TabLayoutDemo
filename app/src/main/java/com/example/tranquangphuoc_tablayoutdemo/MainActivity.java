package com.example.tranquangphuoc_tablayoutdemo; // Đảm bảo đúng tên package

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

// 1. Import ViewBinding cho Activity
import com.example.tranquangphuoc_tablayoutdemo.databinding.ActivityMainBinding;

// 2. Import thư viện để kết nối TabLayout và ViewPager2
import com.google.android.material.tabs.TabLayoutMediator;

public class MainActivity extends AppCompatActivity {

    // 3. Khai báo biến ViewBinding
    private ActivityMainBinding binding;

    // 4. Khai báo Adapter
    private ViewPagerAdapter viewPagerAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // 5. Khởi tạo và gán layout dùng ViewBinding
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // 6. Khởi tạo Adapter
        viewPagerAdapter = new ViewPagerAdapter(this);

        // 7. Gán Adapter cho ViewPager
        binding.viewPager.setAdapter(viewPagerAdapter);

        // 8. Kết nối TabLayout với ViewPager
        // Đây là phần "ảo thuật"
        new TabLayoutMediator(binding.tabLayout, binding.viewPager, (tab, position) -> {
            // 'position' là vị trí của tab (0, 1, 2)
            // Chúng ta sẽ gán tiêu đề cho từng tab
            switch (position) {
                case 0:
                    tab.setText("Dọc (Linear)");
                    break;
                case 1:
                    tab.setText("Lưới (Grid)");
                    break;
                case 2:
                    tab.setText("So Le (Staggered)");
                    break;
            }
        }).attach(); // Rất quan trọng, phải gọi attach()

    }
}