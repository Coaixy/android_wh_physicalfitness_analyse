package com.byazt.xj;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Shader;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.internal.view.SupportMenu;
import com.byazt.hd.i;
import com.byazt.hv.jf;
import com.byazt.iv.tp;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DECODER_OUTFPS_LIST, 1894})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class PlayableVideoContainer extends FrameLayout {
    public View.OnClickListener dm;
    public View eb;
    public float ix;
    public FrameLayout k;
    public float l;
    public long mi;
    public View re;
    public final Paint st;

    public PlayableVideoContainer(Context context) {
        super(context);
        this.st = new Paint();
        this.mi = 0L;
        ix();
    }

    private void eb() {
        View.OnClickListener onClickListener = this.dm;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    private void ix() {
        int l = tp.l(getContext(), 2.0f);
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.setPadding(l, l, l, l);
        addView(frameLayout, -1, -1);
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        this.k = frameLayout2;
        frameLayout.addView(frameLayout2);
        this.eb = l();
        frameLayout.addView(this.eb, new ViewGroup.MarginLayoutParams(-1, -1));
        this.re = k();
        frameLayout.addView(this.re, new ViewGroup.MarginLayoutParams(-1, -1));
        setOutlineProvider(new ViewOutlineProvider() { // from class: com.byazt.xj.PlayableVideoContainer.1
            @Override // android.view.ViewOutlineProvider
            public void getOutline(View view, Outline outline) {
                if (outline == null) {
                    return;
                }
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), tp.l(jf.getContext(), 12.0f));
            }
        });
        setClipToOutline(true);
    }

    private View k() {
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        relativeLayout.setBackgroundColor(Color.parseColor("#77000000"));
        TextView textView = new TextView(getContext());
        textView.setId(2114387593);
        textView.setText("视频异常\n无法播放");
        textView.setTextColor(-1);
        textView.setTextSize(2, 12.0f);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13);
        relativeLayout.addView(textView, layoutParams);
        relativeLayout.setVisibility(8);
        return relativeLayout;
    }

    private View l() {
        int l = tp.l(getContext(), 8.0f);
        int l2 = tp.l(getContext(), 7.0f);
        int l3 = tp.l(getContext(), 5.0f);
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        relativeLayout.setBackgroundColor(Color.parseColor("#77000000"));
        TextView textView = new TextView(getContext());
        textView.setId(2114387593);
        textView.setText("可以\n拖动");
        textView.setTextColor(-1);
        textView.setTextSize(2, 12.0f);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13);
        relativeLayout.addView(textView, layoutParams);
        ImageView imageView = new ImageView(getContext());
        i.st(getContext(), "tt_arrow_up", imageView);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(l2, l3);
        layoutParams2.setMargins(l, l, l, l);
        layoutParams2.addRule(14);
        layoutParams2.addRule(2, textView.getId());
        relativeLayout.addView(imageView, layoutParams2);
        ImageView imageView2 = new ImageView(getContext());
        i.st(getContext(), "tt_arrow_down", imageView2);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(l2, l3);
        layoutParams3.setMargins(l, l, l, l);
        layoutParams3.addRule(14);
        layoutParams3.addRule(3, textView.getId());
        relativeLayout.addView(imageView2, layoutParams3);
        ImageView imageView3 = new ImageView(getContext());
        i.st(getContext(), "tt_arrow_left", imageView3);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(l3, l2);
        layoutParams4.setMargins(l, l, l, l);
        layoutParams4.addRule(15);
        layoutParams4.addRule(0, textView.getId());
        relativeLayout.addView(imageView3, layoutParams4);
        ImageView imageView4 = new ImageView(getContext());
        i.st(getContext(), "tt_arrow_right", imageView4);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(l3, l2);
        layoutParams5.setMargins(l, l, l, l);
        layoutParams5.addRule(15);
        layoutParams5.addRule(1, textView.getId());
        relativeLayout.addView(imageView4, layoutParams5);
        relativeLayout.setVisibility(8);
        return relativeLayout;
    }

    private void re() {
        int height;
        final int i;
        final int i2;
        int width;
        int k = tp.k(getContext());
        int eb = tp.eb(getContext());
        final int left = getLeft();
        final int top2 = getTop();
        int left2 = getLeft();
        int right = k - getRight();
        int top3 = getTop();
        int bottom = eb - getBottom();
        int l = tp.l(getContext(), 20.0f);
        int min = Math.min(Math.min(left2, right), Math.min(top3, bottom));
        if (left2 == min) {
            getWidth();
            int top4 = getTop();
            int bottom2 = getBottom();
            if (top4 < 0) {
                bottom2 = l + getHeight();
                top4 = l;
            }
            i = bottom2 > eb ? (eb - l) - getHeight() : top4;
            i2 = l;
        } else if (right == min) {
            width = (k - l) - getWidth();
            int top5 = getTop();
            int bottom3 = getBottom();
            if (top5 < 0) {
                bottom3 = l + getHeight();
                top5 = l;
            }
            if (bottom3 > eb) {
                height = (eb - l) - getHeight();
                i2 = width;
                i = height;
            } else {
                i2 = width;
                i = top5;
            }
        } else if (top3 == min) {
            int left3 = getLeft();
            int right2 = getRight();
            getHeight();
            if (left3 < 0) {
                right2 = l + getWidth();
                left3 = l;
            }
            i2 = right2 > k ? (k - l) - getWidth() : left3;
            i = l;
        } else {
            int left4 = getLeft();
            int right3 = getRight();
            height = (eb - l) - getHeight();
            if (left4 < 0) {
                right3 = l + getWidth();
                left4 = l;
            }
            if (right3 > k) {
                width = (k - l) - getWidth();
                i2 = width;
                i = height;
            } else {
                i = height;
                i2 = left4;
            }
        }
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.byazt.xj.PlayableVideoContainer.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float animatedFraction = valueAnimator.getAnimatedFraction();
                int i3 = (int) (left + ((i2 - r0) * animatedFraction));
                int i4 = (int) (top2 + ((i - r1) * animatedFraction));
                PlayableVideoContainer.this.st(i3, i4, PlayableVideoContainer.this.getWidth() + i3, PlayableVideoContainer.this.getHeight() + i4);
            }
        });
        duration.start();
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        boolean drawChild = super.drawChild(canvas, view, j);
        this.st.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, getMeasuredHeight(), new int[]{Color.parseColor("#FFDD42"), Color.parseColor("#FFB744")}, (float[]) null, Shader.TileMode.CLAMP));
        this.st.setColor(SupportMenu.CATEGORY_MASK);
        this.st.setStyle(Paint.Style.STROKE);
        this.st.setAntiAlias(true);
        this.st.setStrokeWidth(tp.l(getContext(), 4.0f));
        canvas.drawRoundRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), tp.l(getContext(), 12.0f), tp.l(getContext(), 12.0f), this.st);
        return drawChild;
    }

    public FrameLayout getVideoContainer() {
        return this.k;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0010, code lost:
    
        if (r0 != 3) goto L25;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            super.onTouchEvent(r7)
            int r0 = r7.getAction()
            r1 = 1
            if (r0 == 0) goto L80
            if (r0 == r1) goto L47
            r2 = 2
            if (r0 == r2) goto L14
            r7 = 3
            if (r0 == r7) goto L78
            goto L92
        L14:
            float r0 = r7.getX()
            float r2 = r6.ix
            float r0 = r0 - r2
            float r7 = r7.getY()
            float r2 = r6.l
            float r7 = r7 - r2
            r2 = 0
            int r3 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r3 == 0) goto L92
            int r2 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r2 == 0) goto L92
            int r2 = r6.getLeft()
            float r2 = (float) r2
            float r2 = r2 + r0
            int r0 = (int) r2
            int r2 = r6.getWidth()
            int r2 = r2 + r0
            int r3 = r6.getTop()
            float r3 = (float) r3
            float r3 = r3 + r7
            int r7 = (int) r3
            int r3 = r6.getHeight()
            int r3 = r3 + r7
            r6.st(r0, r7, r2, r3)
            goto L92
        L47:
            float r0 = r7.getX()
            float r2 = r6.ix
            float r0 = r0 - r2
            float r0 = java.lang.Math.abs(r0)
            float r7 = r7.getY()
            float r2 = r6.l
            float r7 = r7 - r2
            float r7 = java.lang.Math.abs(r7)
            long r2 = android.os.SystemClock.elapsedRealtime()
            long r4 = r6.mi
            long r2 = r2 - r4
            r4 = 1092616192(0x41200000, float:10.0)
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 >= 0) goto L78
            int r7 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r7 >= 0) goto L78
            r4 = 200(0xc8, double:9.9E-322)
            int r7 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r7 >= 0) goto L78
            r6.eb()
            return r1
        L78:
            r6.re()
            r7 = 0
            r6.setPressed(r7)
            goto L92
        L80:
            float r0 = r7.getX()
            r6.ix = r0
            float r7 = r7.getY()
            r6.l = r7
            long r2 = android.os.SystemClock.elapsedRealtime()
            r6.mi = r2
        L92:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.xj.PlayableVideoContainer.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setCustomClickListener(View.OnClickListener onClickListener) {
        this.dm = onClickListener;
    }

    public void st() {
        post(new Runnable() { // from class: com.byazt.xj.PlayableVideoContainer.2
            @Override // java.lang.Runnable
            public void run() {
                ViewGroup.LayoutParams layoutParams = PlayableVideoContainer.this.getLayoutParams();
                layoutParams.width = tp.l(PlayableVideoContainer.this.getContext(), 94.0f);
                layoutParams.height = tp.l(PlayableVideoContainer.this.getContext(), 167.0f);
                PlayableVideoContainer.this.setLayoutParams(layoutParams);
            }
        });
    }

    public void st(boolean z) {
        if (!z) {
            tp.st(this.re, 8);
        } else {
            tp.st(this.re, 0);
            tp.st(this.eb, 8);
        }
    }

    public void st(int i, int i2, int i3, int i4) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        layoutParams.leftMargin = i;
        layoutParams.topMargin = i2;
        layoutParams.gravity = 0;
        layout(i, i2, i3, i4);
    }

    public void ix(boolean z) {
        if (z) {
            tp.st(this.eb, 0);
            tp.st(this.re, 8);
        } else {
            tp.st(this.eb, 8);
        }
    }
}
