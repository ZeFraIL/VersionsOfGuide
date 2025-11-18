package zeev.fraiman.versionsofguide;

import android.animation.ValueAnimator;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.ProgressBar;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class Guide_10 extends AppCompatActivity {

    private RecyclerView chatRecyclerView;
    private ChatAdapter chatAdapter;
    private List<ChatMessage> chatMessages;
    private List<String> allGuideParts;
    private int currentMessageIndex = 0;
    private Handler handler = new Handler(Looper.getMainLooper());
    private ProgressBar timerProgressBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_guide10);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        chatRecyclerView = findViewById(R.id.chat_recycler_view);
        timerProgressBar = findViewById(R.id.timer_progress_bar);
        chatMessages = new ArrayList<>();
        chatAdapter = new ChatAdapter(chatMessages);

        timerProgressBar.setMax(100);

        LinearLayoutManager layoutManager = new LinearLayoutManager(this);
        chatRecyclerView.setLayoutManager(layoutManager);
        chatRecyclerView.setAdapter(chatAdapter);

        loadGuideParts();
        startChatSimulation();
    }

    private void loadGuideParts() {
        allGuideParts = new ArrayList<>();
        for (int i = 1; i <= 5; i++) {
            try {
                InputStream inputStream = getResources().openRawResource(
                        getResources().getIdentifier("guide_part_" + i, "raw", getPackageName()));
                BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
                StringBuilder stringBuilder = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    stringBuilder.append(line).append('\n');
                }
                allGuideParts.add(stringBuilder.toString().trim());
                reader.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    private void startChatSimulation() {
        if (currentMessageIndex < allGuideParts.size()) {
            timerProgressBar.setVisibility(View.VISIBLE);
            timerProgressBar.setProgress(0);

            ValueAnimator animator = ValueAnimator.ofInt(0, 100);
            animator.setDuration(6000);
            animator.setInterpolator(new LinearInterpolator());
            animator.addUpdateListener(animation -> {
                int progress = (int) animation.getAnimatedValue();
                timerProgressBar.setProgress(progress);
            });
            animator.start();

            handler.postDelayed(() -> {
                timerProgressBar.setVisibility(View.GONE);
                chatMessages.add(new ChatMessage(allGuideParts.get(currentMessageIndex)));
                chatAdapter.notifyItemInserted(chatMessages.size() - 1);
                chatRecyclerView.scrollToPosition(chatMessages.size() - 1);
                currentMessageIndex++;
                handler.postDelayed(this::startChatSimulation, 3000);
            }, 6000);
        } else {
            timerProgressBar.setVisibility(View.GONE);
        }
    }
}
