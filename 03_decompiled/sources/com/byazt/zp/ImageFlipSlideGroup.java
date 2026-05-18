package com.byazt.zp;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Point;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.byazt.hd.i;
import com.byazt.hd.wy;
import com.byazt.jw.DynamicImageFlipSlide;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.List;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED, 1189})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ImageFlipSlideGroup extends FrameLayout {
    public ImageFlipSlide dm;
    public ObjectAnimator eb;
    public BookPageView ix;
    public float k;
    public ImageView l;
    public String lg;
    public String m;
    public boolean mi;
    public boolean re;
    public String sl;
    public FrameLayout st;
    public List<String> t;
    public String v;

    public ImageFlipSlideGroup(Context context, boolean z) {
        super(context);
        this.k = 0.0f;
        this.mi = z;
        k();
        setVisibility(4);
        post(new Runnable() { // from class: com.byazt.zp.ImageFlipSlideGroup.1
            @Override // java.lang.Runnable
            public void run() {
                ImageFlipSlideGroup.this.setVisibility(0);
            }
        });
    }

    private void k() {
        ImageFlipSlide imageFlipSlide = new ImageFlipSlide(getContext(), this.mi);
        this.dm = imageFlipSlide;
        addView(imageFlipSlide);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.st = frameLayout;
        addView(frameLayout);
        if (!this.mi) {
            BookPageView bookPageView = new BookPageView(getContext());
            this.ix = bookPageView;
            this.st.addView(bookPageView);
            return;
        }
        View view = new View(getContext());
        view.setBackgroundColor(-1);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(wy.st(getContext(), 2.0f), -1);
        layoutParams.gravity = 17;
        this.st.addView(view, layoutParams);
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(i.eb(getContext(), "tt_im_fs_handle"));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(wy.st(getContext(), 44.0f), wy.st(getContext(), 44.0f));
        layoutParams2.gravity = 17;
        this.st.addView(imageView, layoutParams2);
        ImageView imageView2 = new ImageView(getContext());
        this.l = imageView2;
        imageView2.setImageResource(i.eb(getContext(), "tt_im_fs_tip"));
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(wy.st(getContext(), 196.0f), wy.st(getContext(), 300.0f));
        layoutParams3.gravity = 17;
        layoutParams3.topMargin = wy.st(getContext(), 6.0f);
        this.st.addView(this.l, layoutParams3);
    }

    public float getRatio() {
        return this.k;
    }

    public void ix() {
        ObjectAnimator objectAnimator = this.eb;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    public void l() {
        if (TextUtils.isEmpty(this.m)) {
            this.dm.st(this.lg, this.v, this.t);
        } else {
            this.dm.st(this.m, this.sl, (List<String>) null);
        }
    }

    public void setFilterColors(List<String> list) {
        this.t = list;
    }

    public void setRatio(float f) {
        this.k = f;
        post(new Runnable() { // from class: com.byazt.zp.ImageFlipSlideGroup.2
            @Override // java.lang.Runnable
            public void run() {
                ImageFlipSlideGroup imageFlipSlideGroup = ImageFlipSlideGroup.this;
                if (imageFlipSlideGroup.mi) {
                    imageFlipSlideGroup.dm.st(ImageFlipSlideGroup.this.k);
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ImageFlipSlideGroup.this.st.getLayoutParams();
                    layoutParams.leftMargin = (int) (((1.0f - ImageFlipSlideGroup.this.k) - 0.5f) * r1.getWidth() * 2);
                    layoutParams.width = -1;
                    layoutParams.height = -1;
                    ImageFlipSlideGroup.this.st.setLayoutParams(layoutParams);
                    return;
                }
                Point point = new Point();
                float width = ImageFlipSlideGroup.this.getWidth();
                float width2 = ImageFlipSlideGroup.this.getWidth();
                ImageFlipSlideGroup imageFlipSlideGroup2 = ImageFlipSlideGroup.this;
                point.x = ((int) (width - (width2 * imageFlipSlideGroup2.k))) - 100;
                float height = imageFlipSlideGroup2.getHeight();
                float width3 = ImageFlipSlideGroup.this.getWidth();
                ImageFlipSlideGroup imageFlipSlideGroup3 = ImageFlipSlideGroup.this;
                float f2 = imageFlipSlideGroup3.k;
                point.y = ((int) (height - (width3 * f2))) - 100;
                if (f2 > 0.3f) {
                    double d = point.x;
                    double width4 = imageFlipSlideGroup3.getWidth() * 2;
                    ImageFlipSlideGroup imageFlipSlideGroup4 = ImageFlipSlideGroup.this;
                    point.x = (int) (d - (width4 * (imageFlipSlideGroup4.k - 0.3d)));
                    point.y = (int) (point.y + ((imageFlipSlideGroup4.getHeight() / 2) * (ImageFlipSlideGroup.this.k - 0.3d)));
                }
                ImageFlipSlideGroup.this.ix.st(point);
                ImageFlipSlideGroup imageFlipSlideGroup5 = ImageFlipSlideGroup.this;
                imageFlipSlideGroup5.ix.setAlpha(1.0f - (imageFlipSlideGroup5.k - 0.3f));
                ImageFlipSlideGroup.this.dm.st(ImageFlipSlideGroup.this.ix.getFilterAreaPath());
            }
        });
    }

    public void st(final DynamicImageFlipSlide.st stVar) {
        if (this.re) {
            if (stVar != null) {
                stVar.st();
                return;
            }
            return;
        }
        this.re = true;
        this.eb.cancel();
        if (this.l != null) {
            AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
            alphaAnimation.setDuration(300L);
            alphaAnimation.setFillAfter(true);
            this.l.setAnimation(alphaAnimation);
            alphaAnimation.start();
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "ratio", this.k, this.mi ? 1.1f : 1.3f);
        ofFloat.setDuration(500L);
        ofFloat.addListener(new Animator.AnimatorListener() { // from class: com.byazt.zp.ImageFlipSlideGroup.3
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                ImageFlipSlideGroup.this.st.setVisibility(8);
                DynamicImageFlipSlide.st stVar2 = stVar;
                if (stVar2 != null) {
                    stVar2.st();
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
        ofFloat.start();
    }

    public void ix(String str, String str2) {
        this.m = str;
        this.sl = str2;
    }

    public void st() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "ratio", 0.15f, 0.25f);
        this.eb = ofFloat;
        ofFloat.setDuration(700L);
        this.eb.setInterpolator(new LinearInterpolator());
        this.eb.setRepeatCount(-1);
        this.eb.setRepeatMode(2);
        this.eb.start();
    }

    public void st(String str, String str2) {
        this.lg = str;
        this.v = str2;
    }
}
