package com.zjwh.android_wh_physicalfitness.view.nifty;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.zjwh.android_wh_physicalfitness.view.nifty.Configuration;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class NiftyNotificationView {
    private static final int IMAGE_ID = 16908294;
    private static final String NULL_PARAMETERS_ARE_NOT_ACCEPTED = "Null parameters are not accepted";
    private static final int TEXT_ID = 16908299;
    private Activity activity;
    private Configuration configuration;
    private final Effects effects;
    private Drawable iconDrawable;
    private int iconRes;
    private boolean isDefault;
    private FrameLayout notifyView;
    private View.OnClickListener onClickListener;
    private final CharSequence text;
    private ViewGroup viewGroup;

    private NiftyNotificationView(Activity activity, CharSequence text, Effects effects, ViewGroup viewGroup) {
        this.configuration = null;
        if (activity == null || text == null) {
            throw new IllegalArgumentException(NULL_PARAMETERS_ARE_NOT_ACCEPTED);
        }
        this.isDefault = true;
        this.activity = activity;
        this.text = text;
        this.effects = effects;
        this.viewGroup = viewGroup;
        this.configuration = new Configuration.Builder().build();
        init(effects);
    }

    public static NiftyNotificationView build(Activity activity, CharSequence text, Effects effects, int viewGroupResId) {
        return new NiftyNotificationView(activity, text, effects, (ViewGroup) activity.findViewById(viewGroupResId));
    }

    private void init(Effects effects) {
        this.iconDrawable = null;
        this.iconRes = 0;
    }

    private RelativeLayout initializeContentView() {
        ImageView initializeImageView;
        RelativeLayout relativeLayout = new RelativeLayout(this.activity);
        relativeLayout.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        if (this.iconDrawable == null && this.iconRes == 0) {
            initializeImageView = null;
        } else {
            initializeImageView = initializeImageView();
            relativeLayout.addView(initializeImageView, initializeImageView.getLayoutParams());
        }
        TextView initializeTextView = initializeTextView();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        if (initializeImageView != null) {
            layoutParams.addRule(1, initializeImageView.getId());
        }
        layoutParams.addRule(13);
        relativeLayout.addView(initializeTextView, layoutParams);
        return relativeLayout;
    }

    private FrameLayout initializeCroutonViewGroup() {
        FrameLayout frameLayout = new FrameLayout(this.activity);
        View.OnClickListener onClickListener = this.onClickListener;
        if (onClickListener != null) {
            frameLayout.setOnClickListener(onClickListener);
        }
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        return frameLayout;
    }

    private ImageView initializeImageView() {
        int px2dip = px2dip(this.configuration.viewHeight);
        ImageView imageView = new ImageView(this.activity);
        imageView.setMinimumHeight(px2dip);
        imageView.setMinimumWidth(px2dip);
        imageView.setMaxWidth(px2dip);
        imageView.setMaxHeight(px2dip);
        imageView.setId(16908294);
        imageView.setBackgroundColor(Color.parseColor(this.configuration.iconBackgroundColor));
        imageView.setAdjustViewBounds(true);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        Drawable drawable = this.iconDrawable;
        if (drawable != null) {
            imageView.setImageDrawable(drawable);
        }
        int i = this.iconRes;
        if (i != 0) {
            imageView.setImageResource(i);
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(9, -1);
        layoutParams.addRule(15, -1);
        imageView.setLayoutParams(layoutParams);
        return imageView;
    }

    private void initializeNotifyView() {
        if (this.activity != null) {
            this.notifyView = initializeCroutonViewGroup();
            this.notifyView.addView(initializeContentView());
        }
    }

    private TextView initializeTextView() {
        int px2dip = px2dip(this.configuration.textPadding);
        int px2dip2 = px2dip(this.configuration.viewHeight);
        TextView textView = new TextView(this.activity);
        textView.setMaxHeight(px2dip2);
        textView.setMaxHeight(px2dip2);
        textView.setId(16908299);
        textView.setText(this.text);
        textView.setMaxLines(this.configuration.textLines);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        int i = px2dip * 2;
        textView.setPadding(i, px2dip, i, px2dip);
        textView.setTextColor(Color.parseColor(this.configuration.textColor));
        textView.setBackgroundColor(Color.parseColor(this.configuration.backgroundColor));
        if (this.iconDrawable == null && this.iconRes == 0) {
            textView.setGravity(this.isDefault ? 17 : this.configuration.textGravity);
        } else {
            textView.setMinHeight(px2dip2);
            textView.setGravity(this.isDefault ? 16 : this.configuration.textGravity);
        }
        return textView;
    }

    private boolean isNotifyViewNotNull() {
        FrameLayout frameLayout = this.notifyView;
        return (frameLayout == null || frameLayout.getParent() == null) ? false : true;
    }

    public void detachActivity() {
        this.activity = null;
    }

    public void detachViewGroup() {
        this.viewGroup = null;
    }

    public Activity getActivity() {
        return this.activity;
    }

    public Configuration getConfiguration() {
        return this.configuration;
    }

    public long getDispalyDuration() {
        return this.configuration.dispalyDuration;
    }

    public Effects getEffects() {
        return this.effects;
    }

    public long getInDuration() {
        return this.effects.getAnimator().getDuration();
    }

    public long getOutDuration() {
        return this.effects.getAnimator().getDuration();
    }

    public View getView() {
        if (this.notifyView == null) {
            initializeNotifyView();
        }
        return this.notifyView;
    }

    public ViewGroup getViewGroup() {
        return this.viewGroup;
    }

    public void hide() {
        Manager.getInstance().removeNotify(this);
    }

    public boolean isShowing() {
        return this.activity != null && isNotifyViewNotNull();
    }

    public int px2dip(float pxValue) {
        return (int) ((pxValue * this.activity.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void removeSticky() {
        Manager.getInstance().removeSticky();
    }

    public NiftyNotificationView setIcon(Drawable iconDrawable) {
        this.iconDrawable = iconDrawable;
        return this;
    }

    public NiftyNotificationView setOnClickListener(View.OnClickListener onClickListener) {
        this.onClickListener = onClickListener;
        return this;
    }

    public void show() {
        show(true);
    }

    public void showSticky() {
        Manager.getInstance().addSticky(this);
    }

    public static NiftyNotificationView build(Activity activity, CharSequence text, Effects effects, int viewGroupResId, Configuration configuration) {
        return new NiftyNotificationView(activity, text, effects, (ViewGroup) activity.findViewById(viewGroupResId), configuration);
    }

    public NiftyNotificationView setIcon(int iconRes) {
        this.iconRes = iconRes;
        return this;
    }

    public void show(boolean repeat) {
        Manager.getInstance().add(this, repeat);
    }

    private NiftyNotificationView(Activity activity, CharSequence text, Effects effects, ViewGroup viewGroup, Configuration configuration) {
        this.configuration = null;
        if (activity != null && text != null && configuration != null) {
            this.isDefault = false;
            this.activity = activity;
            this.text = text;
            this.effects = effects;
            this.viewGroup = viewGroup;
            this.configuration = configuration;
            init(effects);
            return;
        }
        throw new IllegalArgumentException(NULL_PARAMETERS_ARE_NOT_ACCEPTED);
    }
}
