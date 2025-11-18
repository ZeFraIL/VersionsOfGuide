package zeev.fraiman.versionsofguide;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ScrollView;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class MindMapView extends View {

    private Paint linePaint;
    private Paint circlePaint;
    private Paint textPaint;

    private List<String> guideTitles;
    private List<String> guideContents;
    private List<PointF> nodePositions;
    private PointF centerNodePosition;

    private static final float NODE_RADIUS = 100f;
    private static final float CENTER_NODE_RADIUS = 150f;

    public MindMapView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    private void init() {
        linePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        linePaint.setColor(Color.BLACK);
        linePaint.setStrokeWidth(5f);

        circlePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        circlePaint.setColor(Color.CYAN);

        textPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        textPaint.setColor(Color.BLACK);
        textPaint.setTextSize(40f);
        textPaint.setTextAlign(Paint.Align.CENTER);

        loadGuideParts();
        calculateNodePositions();
    }

    private void loadGuideParts() {
        guideTitles = new ArrayList<>();
        guideContents = new ArrayList<>();
        for (int i = 1; i <= 5; i++) {
            try {
                InputStream inputStream = getResources().openRawResource(
                        getResources().getIdentifier("guide_part_" + i, "raw", getContext().getPackageName()));
                BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));

                String firstLine = reader.readLine();
                guideTitles.add(firstLine);

                StringBuilder stringBuilder = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    stringBuilder.append(line).append('\n');
                }
                guideContents.add(stringBuilder.toString());

                reader.close();
            } catch (IOException e) {
                e.printStackTrace();
                guideTitles.add("Error");
                guideContents.add("Error loading content.");
            }
        }
    }

    private void calculateNodePositions() {
        nodePositions = new ArrayList<>();
        nodePositions.add(new PointF(0.5f, 0.2f)); // Center top
        nodePositions.add(new PointF(0.2f, 0.4f)); // Mid left
        nodePositions.add(new PointF(0.8f, 0.4f)); // Mid right
        nodePositions.add(new PointF(0.3f, 0.7f)); // Bottom left
        nodePositions.add(new PointF(0.7f, 0.7f)); // Bottom right
    }

    @Override
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        centerNodePosition = new PointF(w / 2f, h / 2f);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (centerNodePosition == null) return;

        float width = getWidth();
        float height = getHeight();

        // Draw center node
        canvas.drawCircle(centerNodePosition.x, centerNodePosition.y, CENTER_NODE_RADIUS, circlePaint);
        canvas.drawText("Guide", centerNodePosition.x, centerNodePosition.y + (textPaint.descent() - textPaint.ascent()) / 2 - textPaint.descent(), textPaint);

        for (int i = 0; i < guideTitles.size(); i++) {
            PointF nodePos = new PointF(width * nodePositions.get(i).x, height * nodePositions.get(i).y);
            canvas.drawLine(centerNodePosition.x, centerNodePosition.y, nodePos.x, nodePos.y, linePaint);
            canvas.drawCircle(nodePos.x, nodePos.y, NODE_RADIUS, circlePaint);
            String title = guideTitles.get(i);
            if (title != null) {
                canvas.drawText(title, nodePos.x, nodePos.y + (textPaint.descent() - textPaint.ascent()) / 2 - textPaint.descent(), textPaint);
            }
        }
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        if (event.getAction() == MotionEvent.ACTION_DOWN) {
            float x = event.getX();
            float y = event.getY();
            float width = getWidth();
            float height = getHeight();

            // Check child nodes
            for (int i = 0; i < nodePositions.size(); i++) {
                PointF nodePos = new PointF(width * nodePositions.get(i).x, height * nodePositions.get(i).y);
                float distance = (float) Math.sqrt(Math.pow(x - nodePos.x, 2) + Math.pow(y - nodePos.y, 2));
                if (distance < NODE_RADIUS) {
                    showGuideDialog(guideTitles.get(i), guideContents.get(i));
                    return true; // Event handled
                }
            }

            // Check center node
            if (centerNodePosition != null) {
                float distanceToCenter = (float) Math.sqrt(Math.pow(x - centerNodePosition.x, 2) + Math.pow(y - centerNodePosition.y, 2));
                if (distanceToCenter < CENTER_NODE_RADIUS) {
                    showGuideDialog("Main Guide", "This is the main guide map.");
                    return true; // Event handled
                }
            }
        }
        return super.onTouchEvent(event);
    }

    private void showGuideDialog(String title, String content) {
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        builder.setTitle(title);

        // Create a ScrollView to hold the text
        ScrollView scrollView = new ScrollView(getContext());
        TextView textView = new TextView(getContext());
        textView.setText(content);
        int padding = (int) (16 * getResources().getDisplayMetrics().density);
        textView.setPadding(padding, padding, padding, padding);
        textView.setTextSize(16f);
        scrollView.addView(textView);

        builder.setView(scrollView);
        builder.setPositiveButton("OK", (dialog, which) -> dialog.dismiss());
        builder.create().show();
    }
}
