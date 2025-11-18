package zeev.fraiman.versionsofguide;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class GuideStepFragment extends Fragment {

    private static final String ARG_GUIDE_TEXT = "guide_text";

    public static GuideStepFragment newInstance(String text) {
        GuideStepFragment fragment = new GuideStepFragment();
        Bundle args = new Bundle();
        args.putString(ARG_GUIDE_TEXT, text);
        fragment.setArguments(args);
        return fragment;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_guide_step, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        TextView guideText = view.findViewById(R.id.guide_text);
        if (getArguments() != null) {
            guideText.setText(getArguments().getString(ARG_GUIDE_TEXT));
        }
    }
}
