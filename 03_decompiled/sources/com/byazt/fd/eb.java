package com.byazt.fd;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.BounceInterpolator;
import android.view.animation.LinearInterpolator;
import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 258, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class eb extends k {
    public eb(View view, com.byazt.ft.st stVar) {
        super(view, stVar);
    }

    private void ix(List<ObjectAnimator> list) {
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.l, "translationY", 0.0f, -com.byazt.qh.dm.st(com.byazt.xf.k.getContext(), this.ix.g())).setDuration((int) (this.ix.m() * 1000.0d));
        duration.setInterpolator(new BounceInterpolator());
        duration.addListener(new Animator.AnimatorListener() { // from class: com.byazt.fd.eb.1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                eb.this.l.setTranslationY(0.0f);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
        list.add(st(duration));
    }

    private void k(List<ObjectAnimator> list) {
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.l, "translationY", 0.0f, -com.byazt.qh.dm.st(com.byazt.xf.k.getContext(), this.ix.g())).setDuration((int) (this.ix.m() * 1000.0d));
        duration.setInterpolator(new BounceInterpolator());
        list.add(st(duration));
    }

    private void l(List<ObjectAnimator> list) {
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.l, "translationY", 0.0f, -com.byazt.qh.dm.st(com.byazt.xf.k.getContext(), this.ix.g())).setDuration((int) (this.ix.m() * 1000.0d));
        duration.setInterpolator(new BounceInterpolator());
        duration.addListener(new Animator.AnimatorListener() { // from class: com.byazt.fd.eb.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                eb.this.l.setTranslationY(0.0f);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
        list.add(st(duration));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.byazt.fd.k
    public List<ObjectAnimator> st() {
        char c;
        ArrayList arrayList = new ArrayList();
        String jf = this.ix.jf();
        switch (jf.hashCode()) {
            case 3029889:
                if (jf.equals("both")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 3387192:
                if (jf.equals("none")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 483313230:
                if (jf.equals("forwards")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 1356771568:
                if (jf.equals("backwards")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        if (c == 0) {
            st(arrayList);
        } else if (c == 1) {
            k(arrayList);
        } else if (c != 2) {
            l(arrayList);
        } else {
            ix(arrayList);
        }
        return arrayList;
    }

    private void st(List<ObjectAnimator> list) {
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.l, "translationY", 0.0f, -com.byazt.qh.dm.st(com.byazt.xf.k.getContext(), this.ix.g())).setDuration(((int) (this.ix.m() * 1000.0d)) / 2);
        duration.setInterpolator(new LinearInterpolator());
        duration.setRepeatMode(2);
        com.byazt.ft.st stVar = this.ix;
        stVar.re(stVar.ek() * 2);
        list.add(st(duration));
    }
}
