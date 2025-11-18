package zeev.fraiman.versionsofguide;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Button guide_1, guide_2, guide_3, guide_4, guide_5, guide_6, guide_7, guide_8, guide_9, guide_10;
    Context context;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        context=this;

        guide_1=findViewById(R.id.guide_1);
        guide_1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent go=new Intent(context, Guide_1.class);
                startActivity(go);

            }
        });

        guide_2=findViewById(R.id.guide_2);
        guide_2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent go=new Intent(context, Guide_2.class);
                startActivity(go);
            }
        });

        guide_3=findViewById(R.id.guide_3);
        guide_3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent go=new Intent(context, Guide_3.class);
                startActivity(go);
            }
        });

        guide_4=findViewById(R.id.guide_4);
        guide_4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent go=new Intent(context, Guide_4.class);
                startActivity(go);
            }
        });

        guide_5=findViewById(R.id.guide_5);
        guide_5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent go=new Intent(context, Guide_5.class);
                startActivity(go);
            }
        });

        guide_6=findViewById(R.id.guide_6);
        guide_6.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent go=new Intent(context, Guide_6.class);
                startActivity(go);
            }
        });

        guide_7=findViewById(R.id.guide_7);
        guide_7.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent go=new Intent(context, Guide_7.class);
                startActivity(go);
            }
        });

        guide_8=findViewById(R.id.guide_8);
        guide_8.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent go=new Intent(context, Guide_8.class);
                startActivity(go);
            }
        });

        guide_9=findViewById(R.id.guide_9);
        guide_9.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent go=new Intent(context, Guide_9.class);
                startActivity(go);
            }
        });

        guide_10=findViewById(R.id.guide_10);
        guide_10.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent go=new Intent(context, Guide_10.class);
                startActivity(go);
            }
        });
    }
}