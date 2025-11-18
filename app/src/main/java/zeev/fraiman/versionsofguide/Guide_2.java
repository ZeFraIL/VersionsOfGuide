package zeev.fraiman.versionsofguide;

import android.os.Bundle;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;

public class Guide_2 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_guide2);

        ViewPager2 guideViewPager = findViewById(R.id.guide_view_pager);
        guideViewPager.setOrientation(ViewPager2.ORIENTATION_VERTICAL);

        Guide2PageAdapter adapter = new Guide2PageAdapter(this);
        guideViewPager.setAdapter(adapter);

        guideViewPager.setPageTransformer(new ViewPager2.PageTransformer() {
            @Override
            public void transformPage(@NonNull View page, float position) {
                float alpha = 0;
                if (position >= -1 && position <= 1) {
                    alpha = 1 - Math.abs(position);
                }
                page.setAlpha(alpha);
                page.setTranslationX(page.getWidth() * -position);
                float yPosition = position * page.getHeight();
                page.setTranslationY(yPosition);
            }
        });
    }
}
