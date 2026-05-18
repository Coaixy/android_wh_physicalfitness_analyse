package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.VideoView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class VideoPlayViewBinding implements ViewBinding {

    @NonNull
    public final ImageView ivClose;

    @NonNull
    public final ImageView ivLastVideo;

    @NonNull
    public final ImageView ivNextVideo;

    @NonNull
    public final ImageView ivPause;

    @NonNull
    public final LinearLayout llProgressController;

    @NonNull
    public final LinearLayout llVideoController;

    @NonNull
    public final View rootLayout;

    @NonNull
    private final RelativeLayout rootView;

    @NonNull
    public final SeekBar skbPlayer;

    @NonNull
    public final TextView tvCurDuration;

    @NonNull
    public final TextView tvTotalDuration;

    @NonNull
    public final VideoView videoView;

    private VideoPlayViewBinding(@NonNull RelativeLayout rootView, @NonNull ImageView ivClose, @NonNull ImageView ivLastVideo, @NonNull ImageView ivNextVideo, @NonNull ImageView ivPause, @NonNull LinearLayout llProgressController, @NonNull LinearLayout llVideoController, @NonNull View rootLayout, @NonNull SeekBar skbPlayer, @NonNull TextView tvCurDuration, @NonNull TextView tvTotalDuration, @NonNull VideoView videoView) {
        this.rootView = rootView;
        this.ivClose = ivClose;
        this.ivLastVideo = ivLastVideo;
        this.ivNextVideo = ivNextVideo;
        this.ivPause = ivPause;
        this.llProgressController = llProgressController;
        this.llVideoController = llVideoController;
        this.rootLayout = rootLayout;
        this.skbPlayer = skbPlayer;
        this.tvCurDuration = tvCurDuration;
        this.tvTotalDuration = tvTotalDuration;
        this.videoView = videoView;
    }

    @NonNull
    public static VideoPlayViewBinding bind(@NonNull View rootView) {
        View findChildViewById;
        int i = R.id.ivClose;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.ivLastVideo;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, i);
            if (imageView2 != null) {
                i = R.id.ivNextVideo;
                ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                if (imageView3 != null) {
                    i = R.id.ivPause;
                    ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                    if (imageView4 != null) {
                        i = R.id.llProgressController;
                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                        if (linearLayout != null) {
                            i = R.id.llVideoController;
                            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                            if (linearLayout2 != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.rootLayout))) != null) {
                                i = R.id.skbPlayer;
                                SeekBar seekBar = (SeekBar) ViewBindings.findChildViewById(rootView, i);
                                if (seekBar != null) {
                                    i = R.id.tvCurDuration;
                                    TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                                    if (textView != null) {
                                        i = R.id.tvTotalDuration;
                                        TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                        if (textView2 != null) {
                                            i = R.id.videoView;
                                            VideoView videoView = (VideoView) ViewBindings.findChildViewById(rootView, i);
                                            if (videoView != null) {
                                                return new VideoPlayViewBinding((RelativeLayout) rootView, imageView, imageView2, imageView3, imageView4, linearLayout, linearLayout2, findChildViewById, seekBar, textView, textView2, videoView);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static VideoPlayViewBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static VideoPlayViewBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.video_play_view, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
