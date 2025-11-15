package com.example.tranquangphuoc_tablayoutdemo; // Đảm bảo đúng tên package

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager; // ⭐ THAY ĐỔI 1: Import

// 1. Thư viện ViewBinding cho Fragment
import com.example.tranquangphuoc_tablayoutdemo.databinding.FragmentTab3Binding; // ⭐ THAY ĐỔI 2: Tên file

// 2. Thư viện ViewBinding cho Item (Dùng chung)
import com.example.tranquangphuoc_tablayoutdemo.databinding.ListItemLayoutBinding;

import java.util.ArrayList;
import java.util.List;

public class Tab3Fragment extends Fragment {

    // 3. Khai báo biến ViewBinding cho Fragment
    private FragmentTab3Binding binding; // ⭐ THAY ĐỔI 3: Tên class
    private MyAdapter adapter;
    private List<String> dataList;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        // 4. Inflate (khởi tạo) layout dùng ViewBinding
        binding = FragmentTab3Binding.inflate(inflater, container, false); // ⭐ THAY ĐỔI 4: Tên class
        View view = binding.getRoot();
        return view;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // 5. Chuẩn bị dữ liệu mẫu
        dataList = new ArrayList<>();
        for (int i = 1; i <= 20; i++) {
            dataList.add("Item So Le " + i); // (Thay đổi text)
        }

        // 6. Khởi tạo Adapter
        adapter = new MyAdapter(dataList);

        // 7. Cấu hình RecyclerView (Dùng ViewBinding để truy cập)
        // Đây là kiểu LayoutManager thứ ba: Lưới so le (Staggered Grid)
        // (spanCount: 2 là 2 cột, orientation là cuộn dọc)
        binding.recyclerViewTab3.setLayoutManager(new StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL)); // ⭐ THAY ĐỔI 5: LayoutManager
        binding.recyclerViewTab3.setAdapter(adapter);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null; // Tránh rò rỉ bộ nhớ
    }

    // -----------------------------------------------------------------
    // LỚP ADAPTER VÀ VIEWHOLDER (KHÔNG THAY ĐỔI)
    // (Copy y hệt từ Tab1Fragment)
    // -----------------------------------------------------------------
    private class MyAdapter extends RecyclerView.Adapter<MyAdapter.MyViewHolder> {

        private List<String> items;

        public MyAdapter(List<String> items) {
            this.items = items;
        }

        @NonNull
        @Override
        public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            LayoutInflater inflater = LayoutInflater.from(parent.getContext());
            ListItemLayoutBinding itemBinding = ListItemLayoutBinding.inflate(inflater, parent, false);
            return new MyViewHolder(itemBinding);
        }

        @Override
        public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
            String itemText = items.get(position);
            holder.bind(itemText);
        }

        @Override
        public int getItemCount() {
            return items.size();
        }

        protected class MyViewHolder extends RecyclerView.ViewHolder {

            private ListItemLayoutBinding itemBinding;

            public MyViewHolder(ListItemLayoutBinding binding) {
                super(binding.getRoot());
                this.itemBinding = binding;
            }

            public void bind(String text) {
                itemBinding.itemText.setText(text);
                itemBinding.itemImage.setImageResource(R.mipmap.ic_launcher_round);
            }
        }
    }
}