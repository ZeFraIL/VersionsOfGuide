package zeev.fraiman.versionsofguide;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class Guide_1 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_guide1);

        RecyclerView guideRecyclerView = findViewById(R.id.guide_recycler_view);
        guideRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        Guide1Adapter adapter = new Guide1Adapter(this);
        guideRecyclerView.setAdapter(adapter);
    }
}
