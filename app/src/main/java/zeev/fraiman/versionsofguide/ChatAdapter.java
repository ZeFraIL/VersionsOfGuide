package zeev.fraiman.versionsofguide;

import android.animation.ValueAnimator;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ChatAdapter extends RecyclerView.Adapter<ChatAdapter.ChatMessageViewHolder> {

    private final List<ChatMessage> chatMessages;

    public ChatAdapter(List<ChatMessage> chatMessages) {
        this.chatMessages = chatMessages;
    }

    @NonNull
    @Override
    public ChatMessageViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new ChatMessageViewHolder(
                LayoutInflater.from(parent.getContext()).inflate(
                        R.layout.chat_message_item, parent, false
                )
        );
    }

    @Override
    public void onBindViewHolder(@NonNull ChatMessageViewHolder holder, int position) {
        holder.bind(chatMessages.get(position), position == getItemCount() - 1);
    }

    @Override
    public int getItemCount() {
        return chatMessages.size();
    }

    static class ChatMessageViewHolder extends RecyclerView.ViewHolder {
        private final TextView messageText;

        ChatMessageViewHolder(@NonNull View itemView) {
            super(itemView);
            messageText = itemView.findViewById(R.id.chat_message_text);
        }

        void bind(ChatMessage chatMessage, boolean isLastMessage) {
            if (isLastMessage) {
                messageText.setText("");
                animateText(chatMessage.getText());
            } else {
                messageText.setText(chatMessage.getText());
            }
        }

        private void animateText(CharSequence text) {
            ValueAnimator animator = ValueAnimator.ofInt(0, text.length());
            animator.setDuration(3000); // SLOWED DOWN from 1500ms to 3000ms
            animator.addUpdateListener(animation -> {
                int animatedValue = (int) animation.getAnimatedValue();
                messageText.setText(text.subSequence(0, animatedValue));
            });
            animator.start();
        }
    }
}
