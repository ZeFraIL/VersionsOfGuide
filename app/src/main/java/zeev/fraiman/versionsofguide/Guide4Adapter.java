package zeev.fraiman.versionsofguide;

import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseExpandableListAdapter;
import android.widget.SeekBar;
import android.widget.TextView;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class Guide4Adapter extends BaseExpandableListAdapter {

    private final Context context;
    private final List<String> guideTitles;
    private final List<String> guideContents;

    public Guide4Adapter(Context context) {
        this.context = context;
        this.guideTitles = new ArrayList<>();
        this.guideContents = new ArrayList<>();
        loadGuideParts();
    }

    private void loadGuideParts() {
        for (int i = 1; i <= 5; i++) {
            guideTitles.add("Step " + i);
            try {
                InputStream inputStream = context.getResources().openRawResource(
                        context.getResources().getIdentifier("guide_part_" + i, "raw", context.getPackageName()));
                BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
                StringBuilder stringBuilder = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    stringBuilder.append(line).append('\n');
                }
                guideContents.add(stringBuilder.toString());
                reader.close();
            } catch (IOException e) {
                e.printStackTrace();
                guideContents.add("Error loading content.");
            }
        }
    }

    @Override
    public int getGroupCount() {
        return guideTitles.size();
    }

    @Override
    public int getChildrenCount(int groupPosition) {
        return 1;
    }

    @Override
    public Object getGroup(int groupPosition) {
        return guideTitles.get(groupPosition);
    }

    @Override
    public Object getChild(int groupPosition, int childPosition) {
        return guideContents.get(groupPosition);
    }

    @Override
    public long getGroupId(int groupPosition) {
        return groupPosition;
    }

    @Override
    public long getChildId(int groupPosition, int childPosition) {
        return childPosition;
    }

    @Override
    public boolean hasStableIds() {
        return false;
    }

    @Override
    public View getGroupView(int groupPosition, boolean isExpanded, View convertView, ViewGroup parent) {
        if (convertView == null) {
            LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            convertView = inflater.inflate(R.layout.guide4_group_item, null);
        }

        TextView title = convertView.findViewById(R.id.guide_group_title);
        title.setText((String) getGroup(groupPosition));
        return convertView;
    }

    @Override
    public View getChildView(int groupPosition, int childPosition, boolean isLastChild, View convertView, ViewGroup parent) {
        if (convertView == null) {
            LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            convertView = inflater.inflate(R.layout.guide4_child_item, null);
        }

        TextView content = convertView.findViewById(R.id.guide_child_text);
        content.setText((String) getChild(groupPosition, childPosition));

        SeekBar fontSizeSeekbar = convertView.findViewById(R.id.font_size_seekbar);
        fontSizeSeekbar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                float initialFontSize = 16f;
                float newSize = initialFontSize + (initialFontSize * 3 * (progress / (float) seekBar.getMax()));
                content.setTextSize(TypedValue.COMPLEX_UNIT_SP, newSize);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) { }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) { }
        });

        return convertView;
    }

    @Override
    public boolean isChildSelectable(int groupPosition, int childPosition) {
        return true;
    }
}
