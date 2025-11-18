package zeev.fraiman.versionsofguide;

import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class Guide2PageAdapter extends RecyclerView.Adapter<Guide2PageAdapter.Guide2PageViewHolder> {

    private final Context context;
    private final List<String> guideParts;
    private final float initialFontSize = 18f;

    public Guide2PageAdapter(Context context) {
        this.context = context;
        this.guideParts = loadGuideParts();
    }

    private List<String> loadGuideParts() {
        List<String> parts = new ArrayList<>();
        for (int i = 1; i <= 5; i++) {
            try {
                InputStream inputStream = context.getResources().openRawResource(
                        context.getResources().getIdentifier("guide_part_" + i, "raw", context.getPackageName()));
                BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
                StringBuilder stringBuilder = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    stringBuilder.append(line).append('\n');
                }
                parts.add(stringBuilder.toString());
                reader.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return parts;
    }

    @NonNull
    @Override
    public Guide2PageViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.guide2_page_item, parent, false);
        return new Guide2PageViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull Guide2PageViewHolder holder, int position) {
        holder.guideNumber.setText(String.valueOf(position + 1));
        holder.guideText.setText(guideParts.get(position));
        holder.guideText.setTextSize(TypedValue.COMPLEX_UNIT_SP, initialFontSize);

        holder.fontSizeSeekbar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                float newSize = initialFontSize + (initialFontSize * 3 * (progress / (float) seekBar.getMax()));
                holder.guideText.setTextSize(TypedValue.COMPLEX_UNIT_SP, newSize);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
            }
        });
    }

    @Override
    public int getItemCount() {
        return guideParts.size();
    }

    public static class Guide2PageViewHolder extends RecyclerView.ViewHolder {
        TextView guideNumber;
        TextView guideText;
        SeekBar fontSizeSeekbar;

        public Guide2PageViewHolder(@NonNull View itemView) {
            super(itemView);
            guideNumber = itemView.findViewById(R.id.guide_number);
            guideText = itemView.findViewById(R.id.guide_text);
            fontSizeSeekbar = itemView.findViewById(R.id.font_size_seekbar);
        }
    }
}
