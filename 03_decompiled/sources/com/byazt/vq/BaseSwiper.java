package com.byazt.vq;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.Scroller;
import com.baidu.mobads.sdk.api.PrerollVideoResponse;
import com.byazt.an.k;
import com.byazt.an.l;
import com.byazt.ew.ViewPager;
import com.byazt.hd.ax;
import com.byazt.qng.BaseIndicator;
import com.byazt.qng.DotIndicator;
import com.byazt.qng.RectangleIndicator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@com.byazt.od.st(st = {0, 1, 722, 929})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class BaseSwiper<T> extends FrameLayout implements ViewPager.k {
    public static boolean qj = true;
    public static final Interpolator z = new Interpolator() { // from class: com.byazt.vq.BaseSwiper.1
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    };
    public final Runnable ab;
    public boolean ax;
    public st c;
    public int dm;
    public com.byazt.vq.st dw;
    public boolean e;
    public int eb;
    public boolean ek;
    public boolean f;
    public int g;
    public Scroller gi;
    public int i;
    public ViewPager ix;
    public boolean iy;
    public int jf;
    public int k;
    public Context l;
    public int lg;
    public int m;
    public int mi;
    public FrameLayout p;
    public int q;
    public int re;
    public float sl;
    public List<T> st;
    public boolean t;
    public String v;
    public final Runnable wy;
    public BaseIndicator x;

    @com.byazt.od.st(st = {0, 1, 722, 1693})
    public class SwiperViewPager extends ViewPager {
        public SwiperViewPager(Context context) {
            super(context);
        }

        private MotionEvent st(MotionEvent motionEvent) {
            float width = getWidth();
            float height = getHeight();
            motionEvent.setLocation((motionEvent.getY() / height) * width, (motionEvent.getX() / width) * height);
            return motionEvent;
        }

        @Override // com.byazt.ew.ViewPager, android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (!BaseSwiper.this.e) {
                return false;
            }
            try {
                if (BaseSwiper.this.i != 1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                boolean onInterceptTouchEvent = super.onInterceptTouchEvent(st(motionEvent));
                st(motionEvent);
                return onInterceptTouchEvent;
            } catch (IllegalArgumentException e) {
                ax.st(e);
                return false;
            }
        }

        @Override // com.byazt.ew.ViewPager, android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            if (!BaseSwiper.this.e) {
                return false;
            }
            try {
                return BaseSwiper.this.i == 1 ? super.onTouchEvent(st(motionEvent)) : super.onTouchEvent(motionEvent);
            } catch (IllegalArgumentException e) {
                ax.st(e);
                return false;
            }
        }
    }

    @com.byazt.od.st(st = {0, 1, 722, 781})
    public class ix extends Scroller {
        public ix(Context context, Interpolator interpolator) {
            super(context, interpolator);
        }

        @Override // android.widget.Scroller
        public void startScroll(int i, int i2, int i3, int i4, int i5) {
            super.startScroll(i, i2, i3, i4, BaseSwiper.this.mi);
        }

        @Override // android.widget.Scroller
        public void startScroll(int i, int i2, int i3, int i4) {
            super.startScroll(i, i2, i3, i4, BaseSwiper.this.mi);
        }
    }

    @com.byazt.od.st(st = {0, 1, 722, 723})
    public class st extends com.byazt.ew.ix {
        public st() {
        }

        @Override // com.byazt.ew.ix
        public int st(Object obj) {
            return -2;
        }

        @Override // com.byazt.ew.ix
        public boolean st(View view, Object obj) {
            return view == obj;
        }

        @Override // com.byazt.ew.ix
        public int st() {
            if (BaseSwiper.this.ek) {
                return 1024;
            }
            return BaseSwiper.this.st.size();
        }

        @Override // com.byazt.ew.ix
        public Object st(ViewGroup viewGroup, int i) {
            View st = BaseSwiper.this.st(i, com.byazt.vq.ix.st(BaseSwiper.this.ek, i, BaseSwiper.this.st.size()));
            viewGroup.addView(st);
            return st;
        }

        @Override // com.byazt.ew.ix
        public void st(ViewGroup viewGroup, int i, Object obj) {
            viewGroup.removeView((View) obj);
        }

        @Override // com.byazt.ew.ix
        public float st(int i) {
            if (BaseSwiper.this.sl <= 0.0f) {
                return 1.0f;
            }
            return 1.0f / BaseSwiper.this.sl;
        }
    }

    public BaseSwiper(Context context) {
        super(context);
        this.st = new CopyOnWriteArrayList();
        this.k = -1;
        this.eb = 2000;
        this.re = 500;
        this.mi = 500;
        this.dm = 0;
        this.lg = -1;
        this.m = -1;
        this.v = PrerollVideoResponse.NORMAL;
        this.sl = 1.0f;
        this.t = true;
        this.ax = true;
        this.ek = true;
        this.e = true;
        this.q = 0;
        this.g = 0;
        this.jf = 0;
        this.i = 0;
        this.ab = new Runnable() { // from class: com.byazt.vq.BaseSwiper.2
            @Override // java.lang.Runnable
            public void run() {
                int currentItem = BaseSwiper.this.ix.getCurrentItem() + 1;
                if (BaseSwiper.this.ek) {
                    if (currentItem >= 1024) {
                        BaseSwiper.this.ix.st(512, false);
                        return;
                    } else {
                        BaseSwiper.this.ix.st(currentItem, true);
                        return;
                    }
                }
                com.byazt.ew.ix adapter = BaseSwiper.this.ix.getAdapter();
                if (adapter != null) {
                    if (currentItem >= adapter.st()) {
                        BaseSwiper.this.ix.st(0, false);
                    } else {
                        BaseSwiper.this.ix.st(currentItem, true);
                    }
                }
            }
        };
        this.wy = new Runnable() { // from class: com.byazt.vq.BaseSwiper.3
            @Override // java.lang.Runnable
            public void run() {
                if (BaseSwiper.this.ax) {
                    boolean unused = BaseSwiper.qj = false;
                    int currentItem = BaseSwiper.this.ix.getCurrentItem() + 1;
                    if (BaseSwiper.this.ek) {
                        if (currentItem >= 1024) {
                            BaseSwiper.this.ix.st(512, false);
                        } else {
                            BaseSwiper.this.ix.st(currentItem, true);
                        }
                        BaseSwiper baseSwiper = BaseSwiper.this;
                        baseSwiper.postDelayed(baseSwiper.wy, BaseSwiper.this.eb);
                        return;
                    }
                    com.byazt.ew.ix adapter = BaseSwiper.this.ix.getAdapter();
                    if (adapter != null) {
                        if (currentItem >= adapter.st()) {
                            BaseSwiper.this.ix.st(0, false);
                            BaseSwiper baseSwiper2 = BaseSwiper.this;
                            baseSwiper2.postDelayed(baseSwiper2.wy, BaseSwiper.this.eb);
                        } else {
                            BaseSwiper.this.ix.st(currentItem, true);
                            BaseSwiper baseSwiper3 = BaseSwiper.this;
                            baseSwiper3.postDelayed(baseSwiper3.wy, BaseSwiper.this.eb);
                        }
                    }
                }
            }
        };
        this.l = context;
        this.p = new FrameLayout(context);
        this.ix = st();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        this.p.addView(this.ix, layoutParams);
        addView(this.p);
    }

    public void ax(int i) {
        st(this.v, this.dm, this.lg, this.m, true);
        if (this.c == null) {
            this.c = new st();
            this.ix.st((ViewPager.k) this);
            this.ix.setAdapter(this.c);
        }
        if (this.ek) {
            if (i >= 1024) {
                this.ix.st(512, false);
                return;
            } else {
                this.ix.st(i, true);
                return;
            }
        }
        if (i < 0 || i >= this.st.size()) {
            return;
        }
        this.ix.st(i, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.ax) {
            int action = motionEvent.getAction();
            if (action == 1 || action == 3 || action == 4) {
                if (!this.iy) {
                    k();
                }
            } else if (action == 0) {
                eb();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void ek(int i) {
        removeCallbacks(this.ab);
        postDelayed(this.ab, i);
    }

    public com.byazt.ew.ix getAdapter() {
        return this.ix.getAdapter();
    }

    public int getCurrentItem() {
        return this.ix.getCurrentItem();
    }

    public ViewPager getViewPager() {
        return this.ix;
    }

    public BaseSwiper<T> lg(int i) {
        this.lg = i;
        st(this.v, this.dm, i, this.m, true);
        return this;
    }

    public BaseSwiper m(int i) {
        this.m = i;
        st(this.v, this.dm, this.lg, i, true);
        return this;
    }

    public void setOnPageChangeListener(com.byazt.vq.st stVar) {
        this.dw = stVar;
    }

    public void setTwoItems(boolean z2) {
        this.f = z2;
    }

    public void sl(int i) {
        if (this.dw != null) {
            int st2 = com.byazt.vq.ix.st(this.ek, i, this.st.size());
            this.dw.st(this.ek, st2, i, st2 == 0, st2 == this.st.size() - 1);
        }
        if (this.t) {
            this.x.st(i);
        }
    }

    public void t(int i) {
        if (i == 1 && this.iy) {
            eb();
        }
        com.byazt.vq.st stVar = this.dw;
        if (stVar != null) {
            stVar.st(this.ek, i);
        }
    }

    public abstract View v(int i);

    public BaseSwiper dm(int i) {
        this.dm = i;
        st(this.v, i, this.lg, this.m, true);
        return this;
    }

    public BaseSwiper eb(int i) {
        if (i < 0) {
            i = this.eb;
        }
        this.k = i;
        k();
        return this;
    }

    public BaseSwiper ix(float f) {
        this.x.setIndicatorHeight((int) f);
        return this;
    }

    public BaseSwiper k(float f) {
        this.x.setIndicatorY(f);
        return this;
    }

    public BaseSwiper l(float f) {
        this.x.setIndicatorX(f);
        return this;
    }

    public BaseSwiper mi(int i) {
        this.x.setUnSelectedColor(i);
        return this;
    }

    public ViewPager st() {
        return new SwiperViewPager(getContext());
    }

    public BaseSwiper ix() {
        this.x.st();
        return this;
    }

    public BaseSwiper k(int i) {
        this.eb = i;
        k();
        return this;
    }

    public BaseSwiper l(int i) {
        this.mi = i;
        if (this.gi == null) {
            this.gi = new ix(this.l, z);
        }
        this.ix.setScroller(this.gi);
        return this;
    }

    public void mi() {
        removeCallbacks(this.ab);
    }

    public BaseSwiper re(int i) {
        this.x.setSelectedColor(i);
        return this;
    }

    public BaseSwiper st(String str) {
        if (TextUtils.equals(str, "rectangle")) {
            this.x = new RectangleIndicator(this.l);
        } else {
            this.x = new DotIndicator(this.l);
        }
        addView(this.x, new FrameLayout.LayoutParams(-2, -2));
        return this;
    }

    private boolean dm() {
        return this.st.size() <= 2 && this.ek;
    }

    public BaseSwiper ix(String str) {
        this.x.setIndicatorDirection(str);
        return this;
    }

    public void re() {
        int i;
        st(this.v, this.dm, this.lg, this.m, true);
        if (this.c == null) {
            this.c = new st();
            this.ix.st((ViewPager.k) this);
            this.ix.setAdapter(this.c);
        }
        int i2 = this.q;
        if (i2 < 0 || i2 >= this.st.size()) {
            this.q = 0;
        }
        if (this.ek) {
            i = this.q + 512;
        } else {
            i = this.q;
        }
        this.ix.st(i, true);
    }

    public BaseSwiper eb(float f) {
        this.sl = f;
        return this;
    }

    public BaseSwiper ix(int i) {
        this.re = i;
        return this;
    }

    public BaseSwiper k(boolean z2) {
        this.x.setLoop(z2);
        if (this.ek != z2) {
            int st2 = com.byazt.vq.ix.st(z2, this.ix.getCurrentItem(), this.st.size());
            this.ek = z2;
            st stVar = this.c;
            if (stVar != null) {
                stVar.l();
                this.ix.setCurrentItem(st2);
            }
        }
        return this;
    }

    public BaseSwiper eb(boolean z2) {
        this.iy = z2;
        return this;
    }

    public BaseSwiper ix(boolean z2) {
        this.e = z2;
        return this;
    }

    public void eb() {
        removeCallbacks(this.wy);
    }

    public BaseSwiper l(boolean z2) {
        this.t = z2;
        return this;
    }

    public BaseSwiper st(float f) {
        this.x.setIndicatorWidth((int) f);
        return this;
    }

    public BaseSwiper l(String str) {
        this.v = str;
        st(str, this.dm, this.lg, this.m, true);
        return this;
    }

    public BaseSwiper st(int i) {
        this.i = i;
        return this;
    }

    public BaseSwiper st(boolean z2) {
        this.ax = z2;
        k();
        return this;
    }

    public void l() {
        int i;
        st(this.v, this.dm, this.lg, this.m, true);
        if (this.c == null) {
            this.c = new st();
            this.ix.st((ViewPager.k) this);
            this.ix.setAdapter(this.c);
        }
        int i2 = this.q;
        if (i2 < 0 || i2 >= this.st.size()) {
            this.q = 0;
        }
        if (this.ek) {
            i = this.q + 512;
        } else {
            i = this.q;
        }
        this.ix.st(i, true);
        if (!this.ek) {
            sl(i);
        }
        if (this.ax) {
            k();
        }
    }

    public void st(String str, int i, int i2, int i3, boolean z2) {
        st stVar = this.c;
        if (stVar != null) {
            stVar.l();
        }
        this.ix.setPageMargin(i);
        if (i2 > 0 || i3 > 0) {
            if (this.i == 1) {
                this.ix.setPadding(0, i2 + i, 0, i3 + i);
            } else {
                this.ix.setPadding(i2 + i, 0, i3 + i, 0);
            }
            this.p.setClipChildren(false);
            this.ix.setClipChildren(false);
            this.ix.setClipToPadding(false);
        }
        if (this.i == 1) {
            k kVar = new k();
            kVar.st(str);
            this.ix.st(true, (ViewPager.eb) kVar);
            this.ix.setOverScrollMode(2);
        } else if (TextUtils.equals(str, "linear")) {
            this.ix.st(false, (ViewPager.eb) new l());
        } else if (TextUtils.equals(str, "cube")) {
            this.ix.st(false, (ViewPager.eb) new com.byazt.an.st());
        } else if (TextUtils.equals(str, "fade")) {
            this.ix.st(false, (ViewPager.eb) new com.byazt.an.ix());
        } else {
            this.ix.st(false, (ViewPager.eb) null);
        }
        this.ix.setOffscreenPageLimit((int) this.sl);
    }

    public void k() {
        int i;
        removeCallbacks(this.wy);
        int i2 = this.eb;
        if (qj && (i = this.k) < 0) {
            i2 = i;
        }
        postDelayed(this.wy, i2);
    }

    public View st(int i, int i2) {
        if (this.st.size() == 0) {
            return new View(getContext());
        }
        View v = v(i2);
        FrameLayout frameLayout = new FrameLayout(getContext());
        if (v instanceof ViewGroup) {
            frameLayout.setClipChildren(true);
        }
        if (dm()) {
            v.setTag("two_items_tag");
        }
        if (v.getParent() instanceof ViewGroup) {
            ((ViewGroup) v.getParent()).removeView(v);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        frameLayout.addView(v, layoutParams);
        frameLayout.addView(new View(getContext()), new FrameLayout.LayoutParams(-1, -1));
        if (dm()) {
            frameLayout.setTag(Integer.valueOf(i));
        }
        return frameLayout;
    }

    public BaseSwiper<T> st(T t) {
        if (t != null) {
            this.st.add(t);
            if (this.t) {
                this.x.ix();
            }
        }
        st stVar = this.c;
        if (stVar != null) {
            stVar.l();
            this.x.st(this.q, this.ix.getCurrentItem());
        }
        return this;
    }

    @Override // com.byazt.ew.ViewPager.k
    public void st(int i, float f, int i2) {
        com.byazt.vq.st stVar = this.dw;
        if (stVar != null) {
            boolean z2 = this.ek;
            stVar.st(z2, com.byazt.vq.ix.st(z2, i, this.st.size()), f, i2);
        }
        if (dm()) {
            st(i, findViewWithTag(Integer.valueOf(i)));
            if (f > 0.0f) {
                int i3 = i + 1;
                st(i3, findViewWithTag(Integer.valueOf(i3)));
            }
        }
    }

    private void st(int i, View view) {
        View findViewWithTag;
        if ((view instanceof ViewGroup) && (findViewWithTag = view.findViewWithTag("two_items_tag")) == null) {
            T t = this.st.get(com.byazt.vq.ix.st(true, i, this.st.size()));
            if (t == null) {
                return;
            }
            if (t instanceof com.byazt.lr.l) {
                findViewWithTag = ((com.byazt.lr.l) t).lg();
            } else if (t instanceof View) {
                findViewWithTag = (View) t;
            }
            if (findViewWithTag == null) {
                return;
            }
            if (findViewWithTag.getParent() instanceof ViewGroup) {
                ((ViewGroup) findViewWithTag.getParent()).removeView(findViewWithTag);
            }
            ((ViewGroup) view).addView(findViewWithTag);
        }
    }
}
