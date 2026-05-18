package com.byazt.li;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import com.byazt.li.RecyclerView;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_MASK_STREAM_OPEN_TIME, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l extends v {
    public static TimeInterpolator lg;
    public ArrayList<RecyclerView.p> m = new ArrayList<>();
    public ArrayList<RecyclerView.p> v = new ArrayList<>();
    public ArrayList<ix> sl = new ArrayList<>();
    public ArrayList<st> t = new ArrayList<>();
    public ArrayList<ArrayList<RecyclerView.p>> st = new ArrayList<>();
    public ArrayList<ArrayList<ix>> ix = new ArrayList<>();
    public ArrayList<ArrayList<st>> l = new ArrayList<>();
    public ArrayList<RecyclerView.p> k = new ArrayList<>();
    public ArrayList<RecyclerView.p> eb = new ArrayList<>();
    public ArrayList<RecyclerView.p> re = new ArrayList<>();
    public ArrayList<RecyclerView.p> mi = new ArrayList<>();

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_MASK_STREAM_OPEN_TIME, 877})
    public static class ix {
        public int eb;
        public int ix;
        public int k;
        public int l;
        public RecyclerView.p st;

        public ix(RecyclerView.p pVar, int i, int i2, int i3, int i4) {
            this.st = pVar;
            this.ix = i;
            this.l = i2;
            this.k = i3;
            this.eb = i4;
        }
    }

    private void sl(RecyclerView.p pVar) {
        if (lg == null) {
            lg = new ValueAnimator().getInterpolator();
        }
        pVar.st.animate().setInterpolator(lg);
        k(pVar);
    }

    private void v(final RecyclerView.p pVar) {
        final View view = pVar.st;
        final ViewPropertyAnimator animate = view.animate();
        this.re.add(pVar);
        animate.setDuration(mi()).alpha(0.0f).setListener(new AnimatorListenerAdapter() { // from class: com.byazt.li.l.4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                animate.setListener(null);
                view.setAlpha(1.0f);
                l.this.dm(pVar);
                l.this.re.remove(pVar);
                l.this.l();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        }).start();
    }

    @Override // com.byazt.li.v
    public boolean ix(RecyclerView.p pVar) {
        sl(pVar);
        pVar.st.setAlpha(0.0f);
        this.v.add(pVar);
        return true;
    }

    @Override // com.byazt.li.RecyclerView.re
    public void k(RecyclerView.p pVar) {
        View view = pVar.st;
        view.animate().cancel();
        int size = this.sl.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (this.sl.get(size).st == pVar) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                lg(pVar);
                this.sl.remove(size);
            }
        }
        st(this.t, pVar);
        if (this.m.remove(pVar)) {
            view.setAlpha(1.0f);
            dm(pVar);
        }
        if (this.v.remove(pVar)) {
            view.setAlpha(1.0f);
            m(pVar);
        }
        for (int size2 = this.l.size() - 1; size2 >= 0; size2--) {
            ArrayList<st> arrayList = this.l.get(size2);
            st(arrayList, pVar);
            if (arrayList.isEmpty()) {
                this.l.remove(size2);
            }
        }
        for (int size3 = this.ix.size() - 1; size3 >= 0; size3--) {
            ArrayList<ix> arrayList2 = this.ix.get(size3);
            int size4 = arrayList2.size() - 1;
            while (true) {
                if (size4 < 0) {
                    break;
                }
                if (arrayList2.get(size4).st == pVar) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    lg(pVar);
                    arrayList2.remove(size4);
                    if (arrayList2.isEmpty()) {
                        this.ix.remove(size3);
                    }
                } else {
                    size4--;
                }
            }
        }
        for (int size5 = this.st.size() - 1; size5 >= 0; size5--) {
            ArrayList<RecyclerView.p> arrayList3 = this.st.get(size5);
            if (arrayList3.remove(pVar)) {
                view.setAlpha(1.0f);
                m(pVar);
                if (arrayList3.isEmpty()) {
                    this.st.remove(size5);
                }
            }
        }
        this.re.remove(pVar);
        this.k.remove(pVar);
        this.mi.remove(pVar);
        this.eb.remove(pVar);
        l();
    }

    public void l(final RecyclerView.p pVar) {
        final View view = pVar.st;
        final ViewPropertyAnimator animate = view.animate();
        this.k.add(pVar);
        animate.alpha(1.0f).setDuration(re()).setListener(new AnimatorListenerAdapter() { // from class: com.byazt.li.l.5
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                view.setAlpha(1.0f);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                animate.setListener(null);
                l.this.m(pVar);
                l.this.k.remove(pVar);
                l.this.l();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        }).start();
    }

    @Override // com.byazt.li.RecyclerView.re
    public void st() {
        boolean z = !this.m.isEmpty();
        boolean z2 = !this.sl.isEmpty();
        boolean z3 = !this.t.isEmpty();
        boolean z4 = !this.v.isEmpty();
        if (z || z2 || z4 || z3) {
            Iterator<RecyclerView.p> it = this.m.iterator();
            while (it.hasNext()) {
                v(it.next());
            }
            this.m.clear();
            if (z2) {
                final ArrayList<ix> arrayList = new ArrayList<>();
                arrayList.addAll(this.sl);
                this.ix.add(arrayList);
                this.sl.clear();
                Runnable runnable = new Runnable() { // from class: com.byazt.li.l.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            ix ixVar = (ix) it2.next();
                            l.this.ix(ixVar.st, ixVar.ix, ixVar.l, ixVar.k, ixVar.eb);
                        }
                        arrayList.clear();
                        l.this.ix.remove(arrayList);
                    }
                };
                if (z) {
                    com.byazt.es.mi.st(arrayList.get(0).st.st, runnable, mi());
                } else {
                    runnable.run();
                }
            }
            if (z3) {
                final ArrayList<st> arrayList2 = new ArrayList<>();
                arrayList2.addAll(this.t);
                this.l.add(arrayList2);
                this.t.clear();
                Runnable runnable2 = new Runnable() { // from class: com.byazt.li.l.2
                    @Override // java.lang.Runnable
                    public void run() {
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            l.this.st((st) it2.next());
                        }
                        arrayList2.clear();
                        l.this.l.remove(arrayList2);
                    }
                };
                if (z) {
                    com.byazt.es.mi.st(arrayList2.get(0).st.st, runnable2, mi());
                } else {
                    runnable2.run();
                }
            }
            if (z4) {
                final ArrayList<RecyclerView.p> arrayList3 = new ArrayList<>();
                arrayList3.addAll(this.v);
                this.st.add(arrayList3);
                this.v.clear();
                Runnable runnable3 = new Runnable() { // from class: com.byazt.li.l.3
                    @Override // java.lang.Runnable
                    public void run() {
                        Iterator it2 = arrayList3.iterator();
                        while (it2.hasNext()) {
                            l.this.l((RecyclerView.p) it2.next());
                        }
                        arrayList3.clear();
                        l.this.st.remove(arrayList3);
                    }
                };
                if (z || z2 || z3) {
                    com.byazt.es.mi.st(arrayList3.get(0).st, runnable3, (z ? mi() : 0L) + Math.max(z2 ? eb() : 0L, z3 ? dm() : 0L));
                } else {
                    runnable3.run();
                }
            }
        }
    }

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_MASK_STREAM_OPEN_TIME, TbsListener.ErrorCode.INCR_UPDATE_FAIL})
    public static class st {
        public int eb;
        public RecyclerView.p ix;
        public int k;
        public int l;
        public int re;
        public RecyclerView.p st;

        private st(RecyclerView.p pVar, RecyclerView.p pVar2) {
            this.st = pVar;
            this.ix = pVar2;
        }

        public String toString() {
            return "ChangeInfo{oldHolder=" + this.st + ", newHolder=" + this.ix + ", fromX=" + this.l + ", fromY=" + this.k + ", toX=" + this.eb + ", toY=" + this.re + '}';
        }

        public st(RecyclerView.p pVar, RecyclerView.p pVar2, int i, int i2, int i3, int i4) {
            this(pVar, pVar2);
            this.l = i;
            this.k = i2;
            this.eb = i3;
            this.re = i4;
        }
    }

    public void ix(final RecyclerView.p pVar, int i, int i2, int i3, int i4) {
        final View view = pVar.st;
        final int i5 = i3 - i;
        final int i6 = i4 - i2;
        if (i5 != 0) {
            view.animate().translationX(0.0f);
        }
        if (i6 != 0) {
            view.animate().translationY(0.0f);
        }
        final ViewPropertyAnimator animate = view.animate();
        this.eb.add(pVar);
        animate.setDuration(eb()).setListener(new AnimatorListenerAdapter() { // from class: com.byazt.li.l.6
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                if (i5 != 0) {
                    view.setTranslationX(0.0f);
                }
                if (i6 != 0) {
                    view.setTranslationY(0.0f);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                animate.setListener(null);
                l.this.lg(pVar);
                l.this.eb.remove(pVar);
                l.this.l();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        }).start();
    }

    public void l() {
        if (ix()) {
            return;
        }
        lg();
    }

    private void ix(st stVar) {
        RecyclerView.p pVar = stVar.st;
        if (pVar != null) {
            st(stVar, pVar);
        }
        RecyclerView.p pVar2 = stVar.ix;
        if (pVar2 != null) {
            st(stVar, pVar2);
        }
    }

    @Override // com.byazt.li.RecyclerView.re
    public boolean ix() {
        return (this.v.isEmpty() && this.t.isEmpty() && this.sl.isEmpty() && this.m.isEmpty() && this.eb.isEmpty() && this.re.isEmpty() && this.k.isEmpty() && this.mi.isEmpty() && this.ix.isEmpty() && this.st.isEmpty() && this.l.isEmpty()) ? false : true;
    }

    @Override // com.byazt.li.v
    public boolean st(RecyclerView.p pVar) {
        sl(pVar);
        this.m.add(pVar);
        return true;
    }

    @Override // com.byazt.li.v
    public boolean st(RecyclerView.p pVar, int i, int i2, int i3, int i4) {
        View view = pVar.st;
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) pVar.st.getTranslationY());
        sl(pVar);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        if (i5 == 0 && i6 == 0) {
            lg(pVar);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationX(-i5);
        }
        if (i6 != 0) {
            view.setTranslationY(-i6);
        }
        this.sl.add(new ix(pVar, translationX, translationY, i3, i4));
        return true;
    }

    @Override // com.byazt.li.RecyclerView.re
    public void k() {
        int size = this.sl.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            ix ixVar = this.sl.get(size);
            View view = ixVar.st.st;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            lg(ixVar.st);
            this.sl.remove(size);
        }
        for (int size2 = this.m.size() - 1; size2 >= 0; size2--) {
            dm(this.m.get(size2));
            this.m.remove(size2);
        }
        int size3 = this.v.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            RecyclerView.p pVar = this.v.get(size3);
            pVar.st.setAlpha(1.0f);
            m(pVar);
            this.v.remove(size3);
        }
        for (int size4 = this.t.size() - 1; size4 >= 0; size4--) {
            ix(this.t.get(size4));
        }
        this.t.clear();
        if (ix()) {
            for (int size5 = this.ix.size() - 1; size5 >= 0; size5--) {
                ArrayList<ix> arrayList = this.ix.get(size5);
                for (int size6 = arrayList.size() - 1; size6 >= 0; size6--) {
                    ix ixVar2 = arrayList.get(size6);
                    View view2 = ixVar2.st.st;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    lg(ixVar2.st);
                    arrayList.remove(size6);
                    if (arrayList.isEmpty()) {
                        this.ix.remove(arrayList);
                    }
                }
            }
            for (int size7 = this.st.size() - 1; size7 >= 0; size7--) {
                ArrayList<RecyclerView.p> arrayList2 = this.st.get(size7);
                for (int size8 = arrayList2.size() - 1; size8 >= 0; size8--) {
                    RecyclerView.p pVar2 = arrayList2.get(size8);
                    pVar2.st.setAlpha(1.0f);
                    m(pVar2);
                    arrayList2.remove(size8);
                    if (arrayList2.isEmpty()) {
                        this.st.remove(arrayList2);
                    }
                }
            }
            for (int size9 = this.l.size() - 1; size9 >= 0; size9--) {
                ArrayList<st> arrayList3 = this.l.get(size9);
                for (int size10 = arrayList3.size() - 1; size10 >= 0; size10--) {
                    ix(arrayList3.get(size10));
                    if (arrayList3.isEmpty()) {
                        this.l.remove(arrayList3);
                    }
                }
            }
            st(this.re);
            st(this.eb);
            st(this.k);
            st(this.mi);
            lg();
        }
    }

    @Override // com.byazt.li.v
    public boolean st(RecyclerView.p pVar, RecyclerView.p pVar2, int i, int i2, int i3, int i4) {
        if (pVar == pVar2) {
            return st(pVar, i, i2, i3, i4);
        }
        float translationX = pVar.st.getTranslationX();
        float translationY = pVar.st.getTranslationY();
        float alpha = pVar.st.getAlpha();
        sl(pVar);
        int i5 = (int) ((i3 - i) - translationX);
        int i6 = (int) ((i4 - i2) - translationY);
        pVar.st.setTranslationX(translationX);
        pVar.st.setTranslationY(translationY);
        pVar.st.setAlpha(alpha);
        if (pVar2 != null) {
            sl(pVar2);
            pVar2.st.setTranslationX(-i5);
            pVar2.st.setTranslationY(-i6);
            pVar2.st.setAlpha(0.0f);
        }
        this.t.add(new st(pVar, pVar2, i, i2, i3, i4));
        return true;
    }

    public void st(final st stVar) {
        RecyclerView.p pVar = stVar.st;
        final View view = pVar == null ? null : pVar.st;
        RecyclerView.p pVar2 = stVar.ix;
        final View view2 = pVar2 != null ? pVar2.st : null;
        if (view != null) {
            final ViewPropertyAnimator duration = view.animate().setDuration(dm());
            this.mi.add(stVar.st);
            duration.translationX(stVar.eb - stVar.l);
            duration.translationY(stVar.re - stVar.k);
            duration.alpha(0.0f).setListener(new AnimatorListenerAdapter() { // from class: com.byazt.li.l.7
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    duration.setListener(null);
                    view.setAlpha(1.0f);
                    view.setTranslationX(0.0f);
                    view.setTranslationY(0.0f);
                    l.this.st(stVar.st, true);
                    l.this.mi.remove(stVar.st);
                    l.this.l();
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                }
            }).start();
        }
        if (view2 != null) {
            final ViewPropertyAnimator animate = view2.animate();
            this.mi.add(stVar.ix);
            animate.translationX(0.0f).translationY(0.0f).setDuration(dm()).alpha(1.0f).setListener(new AnimatorListenerAdapter() { // from class: com.byazt.li.l.8
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    animate.setListener(null);
                    view2.setAlpha(1.0f);
                    view2.setTranslationX(0.0f);
                    view2.setTranslationY(0.0f);
                    l.this.st(stVar.ix, false);
                    l.this.mi.remove(stVar.ix);
                    l.this.l();
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                }
            }).start();
        }
    }

    private void st(List<st> list, RecyclerView.p pVar) {
        for (int size = list.size() - 1; size >= 0; size--) {
            st stVar = list.get(size);
            if (st(stVar, pVar) && stVar.st == null && stVar.ix == null) {
                list.remove(stVar);
            }
        }
    }

    private boolean st(st stVar, RecyclerView.p pVar) {
        boolean z = false;
        if (stVar.ix == pVar) {
            stVar.ix = null;
        } else {
            if (stVar.st != pVar) {
                return false;
            }
            stVar.st = null;
            z = true;
        }
        pVar.st.setAlpha(1.0f);
        pVar.st.setTranslationX(0.0f);
        pVar.st.setTranslationY(0.0f);
        st(pVar, z);
        return true;
    }

    public void st(List<RecyclerView.p> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            list.get(size).st.animate().cancel();
        }
    }

    @Override // com.byazt.li.RecyclerView.re
    public boolean st(RecyclerView.p pVar, List<Object> list) {
        return !list.isEmpty() || super.st(pVar, list);
    }
}
