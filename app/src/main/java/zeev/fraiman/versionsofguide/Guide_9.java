package zeev.fraiman.versionsofguide;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.viewpager2.widget.ViewPager2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class Guide_9 extends AppCompatActivity {

    private IntroSliderAdapter introSliderAdapter;
    private ViewPager2 introSliderViewPager;
    private LinearLayout dotsLayout;
    private Button nextButton, skipButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_guide9);

        introSliderViewPager = findViewById(R.id.intro_slider_view_pager);
        dotsLayout = findViewById(R.id.dots_indicator);
        nextButton = findViewById(R.id.next_button);
        skipButton = findViewById(R.id.skip_button);

        setupIntroSlider();
        setupDotsIndicator();
        setCurrentDot(0);

        introSliderViewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                setCurrentDot(position);
                if (position == introSliderAdapter.getItemCount() - 1) {
                    nextButton.setText("Finish");
                    skipButton.setVisibility(View.GONE);
                } else {
                    nextButton.setText("Next");
                    skipButton.setVisibility(View.VISIBLE);
                }
            }
        });

        nextButton.setOnClickListener(v -> {
            if (introSliderViewPager.getCurrentItem() + 1 < introSliderAdapter.getItemCount()) {
                introSliderViewPager.setCurrentItem(introSliderViewPager.getCurrentItem() + 1);
            } else {
                finish();
            }
        });

        skipButton.setOnClickListener(v -> finish());
    }

    private void setupIntroSlider() {
        List<IntroSlide> introSlides = new ArrayList<>();
        for (int i = 1; i <= 5; i++) {
            try {
                InputStream inputStream = getResources().openRawResource(
                        getResources().getIdentifier("guide_part_" + i, "raw", getPackageName()));
                BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
                String title = reader.readLine();
                StringBuilder text = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    text.append(line).append('\n');
                }
                introSlides.add(new IntroSlide(title, text.toString(), R.drawable.user_guide_1));
                reader.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        introSliderAdapter = new IntroSliderAdapter(introSlides);
        introSliderViewPager.setAdapter(introSliderAdapter);
    }

    private void setupDotsIndicator() {
        ImageView[] dots = new ImageView[introSliderAdapter.getItemCount()];
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT
        );
        layoutParams.setMargins(8, 0, 8, 0);
        for (int i = 0; i < dots.length; i++) {
            dots[i] = new ImageView(getApplicationContext());
            dots[i].setImageDrawable(ContextCompat.getDrawable(
                    getApplicationContext(),
                    R.drawable.user_guide_background // Inactive dot
            ));
            dots[i].setLayoutParams(layoutParams);
            dotsLayout.addView(dots[i]);
        }
    }

    private void setCurrentDot(int index) {
        int childCount = dotsLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            ImageView imageView = (ImageView) dotsLayout.getChildAt(i);
            if (i == index) {
                imageView.setImageDrawable(
                        ContextCompat.getDrawable(getApplicationContext(), R.drawable.user_guide_1) // Active dot
                );
            } else {
                imageView.setImageDrawable(
                        ContextCompat.getDrawable(getApplicationContext(), R.drawable.user_guide_background) // Inactive dot
                );
            }
        }
    }
}
