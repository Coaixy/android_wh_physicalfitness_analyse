package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.exoplayer2.ui.PlayerView;
import com.hjq.bar.TitleBar;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.ExpandableTextView;
import com.zjwh.android_wh_physicalfitness.view.StatusLayout;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class FragmentRecommendBinding implements ViewBinding {

    @NonNull
    public final ImageView btnPause;

    @NonNull
    public final ImageView commentAvatar;

    @NonNull
    public final TextView dynamicPublishTime;

    @NonNull
    public final ExpandableTextView expandTextView;

    @NonNull
    public final StatusLayout loadingEmptyLayout;

    @NonNull
    public final View playerClickView;

    @NonNull
    public final LinearLayout playerLayout;

    @NonNull
    public final PlayerView playerView;

    @NonNull
    public final ProgressBar progress;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final SeekBar skbPlayer;

    @NonNull
    public final TitleBar title;

    private FragmentRecommendBinding(@NonNull LinearLayout rootView, @NonNull ImageView btnPause, @NonNull ImageView commentAvatar, @NonNull TextView dynamicPublishTime, @NonNull ExpandableTextView expandTextView, @NonNull StatusLayout loadingEmptyLayout, @NonNull View playerClickView, @NonNull LinearLayout playerLayout, @NonNull PlayerView playerView, @NonNull ProgressBar progress, @NonNull SeekBar skbPlayer, @NonNull TitleBar title) {
        this.rootView = rootView;
        this.btnPause = btnPause;
        this.commentAvatar = commentAvatar;
        this.dynamicPublishTime = dynamicPublishTime;
        this.expandTextView = expandTextView;
        this.loadingEmptyLayout = loadingEmptyLayout;
        this.playerClickView = playerClickView;
        this.playerLayout = playerLayout;
        this.playerView = playerView;
        this.progress = progress;
        this.skbPlayer = skbPlayer;
        this.title = title;
    }

    @NonNull
    public static FragmentRecommendBinding bind(@NonNull View rootView) {
        View findChildViewById;
        int i = R.id.btnPause;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.comment_avatar;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, i);
            if (imageView2 != null) {
                i = R.id.dynamicPublishTime;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView != null) {
                    i = R.id.expandTextView;
                    ExpandableTextView expandableTextView = (ExpandableTextView) ViewBindings.findChildViewById(rootView, i);
                    if (expandableTextView != null) {
                        i = R.id.loadingEmptyLayout;
                        StatusLayout statusLayout = (StatusLayout) ViewBindings.findChildViewById(rootView, i);
                        if (statusLayout != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.playerClickView))) != null) {
                            i = R.id.playerLayout;
                            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                            if (linearLayout != null) {
                                i = R.id.playerView;
                                PlayerView playerView = (PlayerView) ViewBindings.findChildViewById(rootView, i);
                                if (playerView != null) {
                                    i = R.id.progress;
                                    ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(rootView, i);
                                    if (progressBar != null) {
                                        i = R.id.skbPlayer;
                                        SeekBar seekBar = (SeekBar) ViewBindings.findChildViewById(rootView, i);
                                        if (seekBar != null) {
                                            i = R.id.title;
                                            TitleBar titleBar = (TitleBar) ViewBindings.findChildViewById(rootView, i);
                                            if (titleBar != null) {
                                                return new FragmentRecommendBinding((LinearLayout) rootView, imageView, imageView2, textView, expandableTextView, statusLayout, findChildViewById, linearLayout, playerView, progressBar, seekBar, titleBar);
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
    public static FragmentRecommendBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static FragmentRecommendBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.fragment_recommend, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
