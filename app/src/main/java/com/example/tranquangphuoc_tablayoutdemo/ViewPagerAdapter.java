package com.example.tranquangphuoc_tablayoutdemo; // Đảm bảo đây là tên package của bạn

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

public class ViewPagerAdapter extends FragmentStateAdapter {

    public ViewPagerAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        // position là vị trí của tab (bắt đầu từ 0)
        switch (position) {
            case 0:
                // ⭐ THAY ĐỔI: Trả về Tab1Fragment
                return new Tab1Fragment();
            case 1:
                // ⭐ THAY ĐỔI: Trả về Tab2Fragment
                return new Tab2Fragment();
            case 2:
                // ⭐ THAY ĐỔI: Trả về Tab3Fragment
                return new Tab3Fragment();
            default:
                // Mặc định trả về Tab1
                return new Tab1Fragment();
        }
    }

    @Override
    public int getItemCount() {
        // Chúng ta sẽ có 3 tab
        return 3;
    }
}