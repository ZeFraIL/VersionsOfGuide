package zeev.fraiman.versionsofguide;

import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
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

public class Guide5Adapter extends RecyclerView.Adapter<Guide5Adapter.Guide5ViewHolder> {

    private final Context context;
    private final List<GuideItem> guideItems;

    public Guide5Adapter(Context context) {
        this.context = context;
        this.guideItems = loadGuideItems();
    }

    private List<GuideItem> loadGuideItems() {
        List<GuideItem> items = new ArrayList<>();
        for (int i = 1; i <= 5; i++) {
            String title = "Step " + i;
            String content = "";
            try {
                InputStream inputStream = context.getResources().openRawResource(
                        context.getResources().getIdentifier("guide_part_" + i, "raw", context.getPackageName()));
                BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
                StringBuilder stringBuilder = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    stringBuilder.append(line).append('\n');
                }
                content = stringBuilder.toString();
                reader.close();
            } catch (IOException e) {
                e.printStackTrace();
                content = "Error loading content.";
            }
            items.add(new GuideItem(title, content));
        }
        return items;
    }

    @NonNull
    @Override
    public Guide5ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.guide5_item, parent, false);
        return new Guide5ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull Guide5ViewHolder holder, int position) {
        GuideItem item = guideItems.get(position);
        holder.title.setText(item.getTitle());
        holder.text.setText(item.getContent());

        boolean isExpanded = item.isExpanded();
        holder.expandableLayout.setVisibility(isExpanded ? View.VISIBLE : View.GONE);

        holder.titleLayout.setOnClickListener(v -> {
            item.setExpanded(!item.isExpanded());
            notifyItemChanged(position);
        });

        holder.fontSizeSeekbar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                float initialFontSize = 16f;
                float newSize = initialFontSize + (initialFontSize * 3 * (progress / (float) seekBar.getMax()));
                holder.text.setTextSize(TypedValue.COMPLEX_UNIT_SP, newSize);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) { }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) { }
        });
    }

    @Override
    public int getItemCount() {
        return guideItems.size();
    }

    public static class Guide5ViewHolder extends RecyclerView.ViewHolder {
        LinearLayout titleLayout, expandableLayout;
        TextView title, text;
        SeekBar fontSizeSeekbar;

        public Guide5ViewHolder(@NonNull View itemView) {
            super(itemView);
            titleLayout = itemView.findViewById(R.id.guide_title_layout);
            expandableLayout = itemView.findViewById(R.id.guide_expandable_layout);
            title = itemView.findViewById(R.id.guide_title);
            text = itemView.findViewById(R.id.guide_text);
            fontSizeSeekbar = itemView.findViewById(R.id.font_size_seekbar);
        }
    }
}
