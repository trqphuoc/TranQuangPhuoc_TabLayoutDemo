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
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

// 1. Thư viện ViewBinding cho Fragment
import com.example.tranquangphuoc_tablayoutdemo.databinding.FragmentTab1Binding;

// 2. Thư viện ViewBinding cho Item
import com.example.tranquangphuoc_tablayoutdemo.databinding.ListItemLayoutBinding;

import java.util.ArrayList;
import java.util.List;

public class Tab1Fragment extends Fragment {

    // 3. Khai báo biến ViewBinding cho Fragment
    private FragmentTab1Binding binding;
    private MyAdapter adapter;
    private List<String> dataList;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        // 4. Inflate (khởi tạo) layout dùng ViewBinding
        binding = FragmentTab1Binding.inflate(inflater, container, false);
        View view = binding.getRoot();
        return view;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // 5. Chuẩn bị dữ liệu mẫu
        dataList = new ArrayList<>();
        for (int i = 1; i <= 20; i++) {
            dataList.add("Item Dọc " + i);
        }

        // 6. Khởi tạo Adapter
        adapter = new MyAdapter(dataList);

        // 7. Cấu hình RecyclerView (Dùng ViewBinding để truy cập)
        // Đây là kiểu LayoutManager đầu tiên: Danh sách dọc
        binding.recyclerViewTab1.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.recyclerViewTab1.setAdapter(adapter);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null; // Tránh rò rỉ bộ nhớ
    }

    // -----------------------------------------------------------------
    // LỚP ADAPTER NẰM BÊN TRONG FRAGMENT
    // -----------------------------------------------------------------
    private class MyAdapter extends RecyclerView.Adapter<MyAdapter.MyViewHolder> {

        private List<String> items;

        public MyAdapter(List<String> items) {
            this.items = items;
        }

        @NonNull
        @Override
        public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            // 8. Khởi tạo layout item dùng ViewBinding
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

        // -----------------------------------------------------------------
        // LỚP VIEWHOLDER NẰM BÊN TRONG ADAPTER
        // -----------------------------------------------------------------
        protected class MyViewHolder extends RecyclerView.ViewHolder {

            // 9. Khai báo biến ViewBinding cho Item
            private ListItemLayoutBinding itemBinding;

            public MyViewHolder(ListItemLayoutBinding binding) {
                super(binding.getRoot());
                this.itemBinding = binding; // Lưu lại binding
            }

            public void bind(String text) {
                // 10. Gán dữ liệu dùng ViewBinding
                itemBinding.itemText.setText(text);

                // Gán hình ảnh mẫu (ở đây tôi dùng ảnh mặc định của Android)
                // Bạn có thể thay bằng thư viện Glide/Picasso nếu muốn tải ảnh từ mạng
                itemBinding.itemImage.setImageResource(R.mipmap.ic_launcher_round);
            }
        }
    }
}