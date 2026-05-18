package com.byazt.ld;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.byazt.hd.ax;
import com.byazt.hd.i;
import com.google.android.exoplayer2.ExoPlayer;

@com.byazt.od.st(st = {0, 1, 879, 2001})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class TTDislikeToast extends FrameLayout {
    public TextView ix;
    public Handler st;

    public TTDislikeToast(Context context) {
        this(context, null);
    }

    public void ix() {
        try {
            st(i.st(getContext(), "tt_dislike_feedback_repeat"));
        } catch (Throwable th) {
            ax.st(th);
        }
    }

    public void l() {
        setVisibility(8);
        this.st.removeCallbacksAndMessages(null);
    }

    public TTDislikeToast(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void st(Context context) {
        TextView textView = new TextView(context);
        this.ix = textView;
        textView.setClickable(false);
        this.ix.setFocusable(false);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        int st = com.byazt.pep.st.ix().st(getContext(), 20.0f);
        int st2 = com.byazt.pep.st.ix().st(getContext(), 12.0f);
        this.ix.setPadding(st, st2, st, st2);
        this.ix.setLayoutParams(layoutParams);
        this.ix.setTextColor(-1);
        this.ix.setTextSize(16.0f);
        this.ix.setGravity(17);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(Color.parseColor("#CC000000"));
        gradientDrawable.setCornerRadius(com.byazt.pep.st.ix().st(getContext(), 6.0f));
        this.ix.setBackgroundDrawable(gradientDrawable);
        addView(this.ix);
    }

    public TTDislikeToast(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.st = new Handler(Looper.getMainLooper());
        setVisibility(8);
        setClickable(false);
        setFocusable(false);
        st(context);
    }

    public void st(final String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.st.removeCallbacksAndMessages(null);
        this.st.post(new Runnable() { // from class: com.byazt.ld.TTDislikeToast.1
            @Override // java.lang.Runnable
            public void run() {
                if (TTDislikeToast.this.ix != null) {
                    TTDislikeToast.this.ix.setText(String.valueOf(str));
                }
                TTDislikeToast.this.setVisibility(0);
            }
        });
        this.st.postDelayed(new Runnable() { // from class: com.byazt.ld.TTDislikeToast.2
            @Override // java.lang.Runnable
            public void run() {
                TTDislikeToast.this.setVisibility(8);
            }
        }, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
    }

    public void st() {
        st(i.st(getContext(), "tt_dislike_feedback_success"));
    }
}
