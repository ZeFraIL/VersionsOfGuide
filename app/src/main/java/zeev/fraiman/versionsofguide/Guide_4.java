package zeev.fraiman.versionsofguide;

import android.os.Bundle;
import android.widget.ExpandableListView;

import androidx.appcompat.app.AppCompatActivity;

public class Guide_4 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_guide4);

        ExpandableListView expandableListView = findViewById(R.id.guide_expandable_list_view);
        Guide4Adapter adapter = new Guide4Adapter(this);
        expandableListView.setAdapter(adapter);
    }
}
