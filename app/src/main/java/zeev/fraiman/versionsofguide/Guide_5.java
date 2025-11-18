package zeev.fraiman.versionsofguide;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class Guide_5 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_guide5);

        RecyclerView guideRecyclerView = findViewById(R.id.guide_recycler_view);
        guideRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        Guide5Adapter adapter = new Guide5Adapter(this);
        guideRecyclerView.setAdapter(adapter);
    }
}
