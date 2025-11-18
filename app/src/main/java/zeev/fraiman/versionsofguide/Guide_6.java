package zeev.fraiman.versionsofguide;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class Guide_6 extends AppCompatActivity {

    private List<String> guideParts;
    private int currentStep = 0;

    private TextView guideText;
    private TextView stepCounter;
    private Button nextButton;
    private Button prevButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_guide6);

        guideText = findViewById(R.id.guide_text);
        stepCounter = findViewById(R.id.guide_step_counter);
        nextButton = findViewById(R.id.next_button);
        prevButton = findViewById(R.id.prev_button);

        loadGuideParts();
        updateGuideContent();

        nextButton.setOnClickListener(v -> {
            if (currentStep < guideParts.size() - 1) {
                currentStep++;
                updateGuideContent();
            } else {
                // Finish the guide
                finish();
            }
        });

        prevButton.setOnClickListener(v -> {
            if (currentStep > 0) {
                currentStep--;
                updateGuideContent();
            }
        });
    }

    private void loadGuideParts() {
        guideParts = new ArrayList<>();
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
                guideParts.add(stringBuilder.toString());
                reader.close();
            } catch (IOException e) {
                e.printStackTrace();
                guideParts.add("Error loading content.");
            }
        }
    }

    private void updateGuideContent() {
        guideText.setText(guideParts.get(currentStep));
        stepCounter.setText("Step " + (currentStep + 1) + " of " + guideParts.size());

        prevButton.setVisibility(currentStep > 0 ? View.VISIBLE : View.INVISIBLE);

        if (currentStep == guideParts.size() - 1) {
            nextButton.setText("Finish");
        } else {
            nextButton.setText("Next");
        }
    }
}
