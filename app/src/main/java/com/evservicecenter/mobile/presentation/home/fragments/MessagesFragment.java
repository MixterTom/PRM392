package com.evservicecenter.mobile.presentation.home.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
// import androidx.recyclerview.widget.LinearLayoutManager;
// import androidx.recyclerview.widget.RecyclerView;
import com.evservicecenter.mobile.R;

/**
 * Messages Fragment - Display messages/notifications
 * Clean Architecture - Presentation Layer
 */
public class MessagesFragment extends Fragment {
    
    // private RecyclerView recyclerViewMessages;
    private TextView tvNoMessages;
    private LinearLayout layoutMessages;
    
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                           @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_messages, container, false);
    }
    
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        
        try {
            initViews(view);
            setupUI();
            loadMessages();
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(getContext(), "Lỗi khởi tạo Messages: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
    
    /**
     * Initialize UI components
     */
    private void initViews(View view) {
        // recyclerViewMessages = view.findViewById(R.id.recycler_view_messages);
        tvNoMessages = view.findViewById(R.id.tv_no_messages);
        layoutMessages = view.findViewById(R.id.layout_messages);
    }
    
    /**
     * Setup UI components
     */
    private void setupUI() {
        // Setup RecyclerView - Tạm thời comment
        // if (recyclerViewMessages != null) {
        //     recyclerViewMessages.setLayoutManager(new LinearLayoutManager(getContext()));
        //     recyclerViewMessages.setAdapter(new MessagesAdapter());
        // }
    }
    
    /**
     * Load messages
     */
    private void loadMessages() {
        // TODO: Load messages from API
        Toast.makeText(getContext(), "Đã tải tin nhắn!", Toast.LENGTH_SHORT).show();
    }
    
    /**
     * Messages Adapter - Tạm thời comment
     */
    /*
    private class MessagesAdapter extends RecyclerView.Adapter<MessagesAdapter.MessageViewHolder> {
        
        @Override
        public MessageViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_message, parent, false);
            return new MessageViewHolder(view);
        }
        
        @Override
        public void onBindViewHolder(MessageViewHolder holder, int position) {
            // TODO: Bind message data
            holder.bindMessage("Tin nhắn " + (position + 1), "Nội dung tin nhắn...", "10:30");
        }
        
        @Override
        public int getItemCount() {
            return 5; // Mock data
        }
        
        class MessageViewHolder extends RecyclerView.ViewHolder {
            private TextView tvMessageTitle, tvMessageContent, tvMessageTime;
            
            public MessageViewHolder(View itemView) {
                super(itemView);
                tvMessageTitle = itemView.findViewById(R.id.tv_message_title);
                tvMessageContent = itemView.findViewById(R.id.tv_message_content);
                tvMessageTime = itemView.findViewById(R.id.tv_message_time);
            }
            
            public void bindMessage(String title, String content, String time) {
                if (tvMessageTitle != null) {
                    tvMessageTitle.setText(title);
                }
                if (tvMessageContent != null) {
                    tvMessageContent.setText(content);
                }
                if (tvMessageTime != null) {
                    tvMessageTime.setText(time);
                }
            }
        }
    }
    */
}
