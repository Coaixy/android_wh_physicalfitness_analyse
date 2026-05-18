package com.byazt.mj;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.byazt.ipt.TTBaseVideoActivity;
import com.byazt.lw.k;
import com.byazt.mj.FullSwiperItemView;
import com.byazt.tmb.y;
import com.byazt.tmb.z;
import com.byazt.tmb.zw;
import com.byazt.vq.BaseSwiper;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.umeng.socialize.bean.HandlerRequestCode;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_200, HandlerRequestCode.SINA_SHARE_REQUEST_CODE})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class FullSwiperView extends FrameLayout {
    public boolean ax;
    public List<Integer> dm;
    public float eb;
    public AtomicBoolean ek;
    public List<st> ix;
    public float k;
    public TTBaseVideoActivity l;
    public List<Integer> lg;
    public List<Long> m;
    public boolean mi;
    public String re;
    public int sl;
    public BaseSwiper<ViewGroup> st;
    public boolean t;
    public List<FullSwiperItemView> v;

    public FullSwiperView(TTBaseVideoActivity tTBaseVideoActivity) {
        super(tTBaseVideoActivity);
        this.mi = false;
        this.t = true;
        this.ax = true;
        this.ek = new AtomicBoolean(false);
        this.l = tTBaseVideoActivity;
        this.dm = new ArrayList();
        this.lg = new ArrayList();
        this.m = new ArrayList();
        this.st = new SwiperView(tTBaseVideoActivity);
        this.v = new ArrayList();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        addView(this.st, layoutParams);
    }

    public int getCurrentPosition() {
        return this.sl;
    }

    public void eb() {
        for (FullSwiperItemView fullSwiperItemView : this.v) {
            if (fullSwiperItemView != null) {
                fullSwiperItemView.f();
            }
        }
    }

    public void k() {
        re();
    }

    public void mi() {
        BaseSwiper<ViewGroup> baseSwiper = this.st;
        if (baseSwiper != null) {
            baseSwiper.ax(this.sl + 1);
        }
    }

    public void re() {
        BaseSwiper<ViewGroup> baseSwiper = this.st;
        if (baseSwiper != null) {
            baseSwiper.mi();
        }
    }

    public void l() {
        FullSwiperItemView l = l(this.sl);
        if (l != null) {
            l.e();
        }
        if (this.sl == this.v.size() - 1) {
            return;
        }
        this.st.ax(this.sl);
        List<Integer> list = this.lg;
        if (list == null || this.sl >= list.size()) {
            return;
        }
        if (!this.t && (!this.ek.get() || y.ax() == 1)) {
            st(this.lg.get(this.sl).intValue());
        }
        this.t = false;
    }

    public FullSwiperView ix(float f) {
        this.eb = f;
        return this;
    }

    public FullSwiperView st(List<st> list) {
        this.ix = list;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ix(int i) {
        FullSwiperItemView l = l(i);
        if (l != null) {
            l.t();
        }
    }

    public FullSwiperView st(float f) {
        this.k = f;
        return this;
    }

    public FullSwiperView st(String str) {
        this.re = str;
        return this;
    }

    public void ix() {
        FullSwiperItemView l = l(this.sl);
        if (l != null) {
            l.ek();
        }
        List<Long> list = this.m;
        if (list != null && this.sl < list.size()) {
            this.lg.add(this.sl, Integer.valueOf(this.dm.get(this.sl).intValue() - ((int) (System.currentTimeMillis() - this.m.get(this.sl).longValue()))));
        }
        re();
    }

    public void st() {
        z ef;
        List<st> list = this.ix;
        if (list == null || list.size() <= 0) {
            return;
        }
        this.st.st(false).st(TtmlNode.TEXT_EMPHASIS_MARK_DOT).k(false).l(false).ix(false);
        this.st.setOnPageChangeListener(new com.byazt.vq.st() { // from class: com.byazt.mj.FullSwiperView.1
            @Override // com.byazt.vq.st
            public void st(boolean z, int i) {
            }

            @Override // com.byazt.vq.st
            public void st(boolean z, int i, float f, int i2) {
            }

            @Override // com.byazt.vq.st
            public void st(boolean z, int i, int i2, boolean z2, boolean z3) {
                if (FullSwiperView.this.ax && i == 1) {
                    return;
                }
                FullSwiperView.this.ax = false;
                FullSwiperView.this.sl = i;
                FullSwiperItemView l = FullSwiperView.this.l(i);
                if (l != null && FullSwiperView.this.sl != 0) {
                    l.ix(false);
                }
                FullSwiperItemView l2 = FullSwiperView.this.l(i - 1);
                if (l2 != null) {
                    l2.ek();
                    l2.iy();
                }
                FullSwiperView.this.ix(i + 1);
                if (!FullSwiperView.this.mi && i > 0) {
                    FullSwiperView.this.mi = true;
                    k.ix(FullSwiperView.this.re);
                }
                int intValue = ((Integer) FullSwiperView.this.dm.get(i)).intValue();
                if (intValue > 0 && i != FullSwiperView.this.v.size() - 1) {
                    FullSwiperView.this.m.add(i, Long.valueOf(System.currentTimeMillis()));
                    int i3 = intValue / 1000;
                    int min = Math.min(y.ix(false), i3);
                    int max = Math.max(i3 - y.ix(false), 0);
                    if (min > 0) {
                        FullSwiperView.this.ek.set(false);
                        FullSwiperView.this.l.st(-1, min, max);
                    } else if (y.ax() == 1) {
                        FullSwiperView.this.st(intValue);
                    } else {
                        if (FullSwiperView.this.ek.get()) {
                            return;
                        }
                        FullSwiperView.this.st(intValue);
                    }
                }
            }
        });
        for (st stVar : this.ix) {
            zw st = stVar.st();
            if (st != null && (ef = st.ef()) != null) {
                this.dm.add(Integer.valueOf((int) ef.ix()));
                this.lg.add(0);
                this.m.add(Long.valueOf(System.currentTimeMillis()));
                FullSwiperItemView fullSwiperItemView = new FullSwiperItemView(this.l, stVar, this.k, this.eb);
                fullSwiperItemView.setOnSwiperItemInteractListener(new FullSwiperItemView.st() { // from class: com.byazt.mj.FullSwiperView.2
                    @Override // com.byazt.mj.FullSwiperItemView.st
                    public void st() {
                        if (y.ax() == 0) {
                            FullSwiperView.this.re();
                            FullSwiperView.this.l.ds();
                        }
                        FullSwiperView.this.ek.set(true);
                    }
                });
                this.st.st((BaseSwiper<ViewGroup>) fullSwiperItemView);
                this.v.add(fullSwiperItemView);
            }
        }
        final FullSwiperItemView fullSwiperItemView2 = this.v.get(0);
        fullSwiperItemView2.setOnSwiperItemRenderResultListener(new FullSwiperItemView.ix() { // from class: com.byazt.mj.FullSwiperView.3
            @Override // com.byazt.mj.FullSwiperItemView.ix
            public void st(View view, float f, float f2) {
                int intValue = ((Integer) FullSwiperView.this.dm.get(0)).intValue();
                if (intValue <= 0) {
                    FullSwiperView.this.st.re();
                } else {
                    FullSwiperView.this.m.add(0, Long.valueOf(System.currentTimeMillis()));
                    FullSwiperView.this.st.re();
                    if (FullSwiperView.this.v.size() > 1) {
                        int i = intValue / 1000;
                        int min = Math.min(y.ix(false), i);
                        int max = Math.max(i - y.ix(false), 0);
                        if (min > 0) {
                            FullSwiperView.this.l.st(-1, min, max);
                        } else {
                            FullSwiperView.this.st(intValue);
                        }
                    }
                }
                fullSwiperItemView2.ix(true);
                FullSwiperView.this.ix(1);
            }
        });
        fullSwiperItemView2.t();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public FullSwiperItemView l(int i) {
        List<FullSwiperItemView> list = this.v;
        if (list == null || i < 0 || i >= list.size()) {
            return null;
        }
        return this.v.get(i);
    }

    public void st(int i) {
        BaseSwiper<ViewGroup> baseSwiper;
        if (Math.min(y.ix(false), i / 1000) <= 0 && (baseSwiper = this.st) != null) {
            baseSwiper.ek(i);
        }
    }
}
