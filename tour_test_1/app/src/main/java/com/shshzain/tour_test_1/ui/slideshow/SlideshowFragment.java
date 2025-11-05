package com.shshzain.tour_test_1.ui.slideshow;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.shshzain.tour_test_1.databinding.FragmentSlideshowBinding;

public class SlideshowFragment extends Fragment {

    private FragmentSlideshowBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        SlideshowViewModel slideshowViewModel =
                new ViewModelProvider(this).get(SlideshowViewModel.class);

        binding = FragmentSlideshowBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        final TextView textView = binding.textSlideshow;
        slideshowViewModel.getText().observe(getViewLifecycleOwner(), textView::setText);




        //-------------------firebase code---------------------------------------

//
//        implementation 'com.pierfrancescosoffritti.androidyoutubeplayer:core:12.0.0'
//
//
// -----------------------------xml code -------------------------
//
//                <com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView
//        android:id="@+id/youtube_player_view"
//        android:layout_width="match_parent"
//        android:layout_height="wrap_content"
//        android:layout_below="@id/search_button"
//        app:videoId="utube.com/watch?v= yeh id hai(D-NUaIqDy_Y)"
//        android:layout_marginTop="16dp" />



        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}