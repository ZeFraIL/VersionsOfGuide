package zeev.fraiman.versionsofguide;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class IntroSliderAdapter extends RecyclerView.Adapter<IntroSliderAdapter.IntroSlideViewHolder> {

    private final List<IntroSlide> introSlides;

    public IntroSliderAdapter(List<IntroSlide> introSlides) {
        this.introSlides = introSlides;
    }

    @NonNull
    @Override
    public IntroSlideViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new IntroSlideViewHolder(
                LayoutInflater.from(parent.getContext()).inflate(
                        R.layout.intro_slide_item, parent, false
                )
        );
    }

    @Override
    public void onBindViewHolder(@NonNull IntroSlideViewHolder holder, int position) {
        holder.bind(introSlides.get(position));
    }

    @Override
    public int getItemCount() {
        return introSlides.size();
    }

    static class IntroSlideViewHolder extends RecyclerView.ViewHolder {
        private final TextView textTitle;
        private final TextView textDescription;
        private final ImageView imageIcon;

        IntroSlideViewHolder(@NonNull View itemView) {
            super(itemView);
            textTitle = itemView.findViewById(R.id.intro_title);
            textDescription = itemView.findViewById(R.id.intro_text);
            imageIcon = itemView.findViewById(R.id.intro_image);
        }

        void bind(IntroSlide introSlide) {
            textTitle.setText(introSlide.getTitle());
            textDescription.setText(introSlide.getText());
            imageIcon.setImageResource(introSlide.getImage());
        }
    }
}
