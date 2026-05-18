package com.byazt.fd;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.byazt.jw.DynamicBaseWidget;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.huawei.hms.ads.jsb.constant.Constant;
import java.util.ArrayList;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 258, 104})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class m extends k {
    public float eb;
    public st k;
    public float re;

    @com.byazt.od.st(st = {0, 1, 258, MediaPlayer.MEDIA_PLAYER_OPTION_COLOR_SPACE})
    public class st {
        public View ix;

        public st(View view) {
            this.ix = view;
        }

        public void st(int i) {
            if (!Constant.MAP_KEY_TOP.equals(m.this.ix.st())) {
                ViewGroup.LayoutParams layoutParams = this.ix.getLayoutParams();
                layoutParams.height = i;
                this.ix.setLayoutParams(layoutParams);
                this.ix.requestLayout();
                return;
            }
            if (m.this.l instanceof ViewGroup) {
                for (int i2 = 0; i2 < ((ViewGroup) m.this.l).getChildCount(); i2++) {
                    ((ViewGroup) m.this.l).getChildAt(i2).setTranslationY(i - m.this.eb);
                }
            }
            m mVar = m.this;
            mVar.l.setTranslationY(mVar.eb - i);
        }
    }

    public m(View view, com.byazt.ft.st stVar) {
        super(view, stVar);
    }

    @Override // com.byazt.fd.k
    public List<ObjectAnimator> st() {
        int i;
        String str;
        View view = this.l;
        if ((view instanceof ImageView) && (view.getParent() instanceof DynamicBaseWidget)) {
            this.l = (View) this.l.getParent();
        }
        this.l.setAlpha(0.0f);
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.l, "alpha", 0.0f, 1.0f).setDuration((int) (this.ix.m() * 1000.0d));
        this.k = new st(this.l);
        final int i2 = this.l.getLayoutParams().height;
        this.eb = i2;
        this.re = this.l.getLayoutParams().width;
        if (TtmlNode.LEFT.equals(this.ix.st()) || "right".equals(this.ix.st())) {
            i = (int) this.re;
            str = "width";
        } else {
            str = "height";
            i = i2;
        }
        ObjectAnimator duration2 = ObjectAnimator.ofInt(this.k, str, 0, i).setDuration((int) (this.ix.m() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(st(duration));
        arrayList.add(st(duration2));
        ((ObjectAnimator) arrayList.get(0)).addListener(new Animator.AnimatorListener() { // from class: com.byazt.fd.m.1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator, boolean z) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                m.this.k.st(i2);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator, boolean z) {
            }
        });
        return arrayList;
    }
}
