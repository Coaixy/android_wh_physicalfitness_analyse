package com.kwad.components.core.innerEc.live.widget;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.kwad.components.core.innerEc.live.widget.g;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class f extends LinearLayoutManager {

    @NonNull
    private final RecyclerView Ym;
    private boolean Yn;
    private int Yo;
    private int Yp;
    private g Yq;
    private boolean Yr;

    @NonNull
    private final Context mContext;
    private int maxHeight;

    public static class a {
        private boolean Yn = true;
        private int Yv = 250;
        private int Yw = 200;

        public a(boolean z, int i, int i2) {
        }
    }

    public class b extends LinearSmoothScroller {
        private final Interpolator Yx;

        public b(Context context) {
            super(context);
            this.Yx = new a(this, (byte) 0);
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0036, code lost:
        
            if (r3 > 10.0f) goto L15;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private int aT(int r3) {
            /*
                r2 = this;
                com.kwad.components.core.innerEc.live.widget.f r0 = com.kwad.components.core.innerEc.live.widget.f.this
                com.kwad.components.core.innerEc.live.widget.g r0 = com.kwad.components.core.innerEc.live.widget.f.b(r0)
                boolean r0 = r0 instanceof com.kwad.components.core.innerEc.live.widget.g.e
                if (r0 == 0) goto Lf
                int r3 = super.calculateTimeForScrolling(r3)
                return r3
            Lf:
                if (r3 != 0) goto L13
                r3 = 0
                return r3
            L13:
                r0 = 10000(0x2710, float:1.4013E-41)
                if (r3 != r0) goto L1a
                r3 = 4000(0xfa0, float:5.605E-42)
                return r3
            L1a:
                com.kwad.components.core.innerEc.live.widget.f r0 = com.kwad.components.core.innerEc.live.widget.f.this
                android.content.Context r0 = com.kwad.components.core.innerEc.live.widget.f.d(r0)
                float r3 = (float) r3
                int r3 = com.kwad.sdk.c.a.a.px2dip(r0, r3)
                float r3 = (float) r3
                r0 = 1104150528(0x41d00000, float:26.0)
                float r3 = r3 / r0
                r0 = 1079613850(0x4059999a, float:3.4)
                int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
                if (r1 >= 0) goto L32
            L30:
                r3 = r0
                goto L39
            L32:
                r0 = 1092616192(0x41200000, float:10.0)
                int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
                if (r1 <= 0) goto L39
                goto L30
            L39:
                r0 = 1106247680(0x41f00000, float:30.0)
                float r3 = r3 * r0
                int r3 = (int) r3
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kwad.components.core.innerEc.live.widget.f.b.aT(int):int");
        }

        private int aU(int i) {
            int aY;
            g gVar = f.this.Yq;
            return (c(gVar) && (aY = ((g.d) gVar).aY(i)) != 0) ? aY : aX(i);
        }

        private int aV(int i) {
            if (i == 0) {
                com.kwad.sdk.core.d.c.i("LiveCommentLinearLayoutManager", "updateComments, calculateTimeForScrollingForNewStrategy, dx == 0");
                return 0;
            }
            int a2 = f.this.Yq instanceof g.b ? (i * 1000) / com.kwad.sdk.c.a.a.a(f.this.mContext, 1000.0f) : f.this.Yq instanceof g.e ? f.this.Yp == 0 ? super.calculateTimeForScrolling(i) : (i * 1000) / f.this.Yp : f.this.Yq instanceof g.c ? f.this.Yo == 0 ? super.calculateTimeForScrolling(i) : (i * 1000) / f.this.Yo : aX(i);
            int max = Math.max(a2, 10);
            com.kwad.sdk.core.d.c.i("LiveCommentLinearLayoutManager", "updateComments, calculateTimeForScrollingForNewStrategydx" + i + "adjustTime" + max + CrashHianalyticsData.TIME + a2);
            return max;
        }

        private int aW(int i) {
            if (i == 0) {
                com.kwad.sdk.core.d.c.i("LiveCommentLinearLayoutManager", "updateComments, calculateTimeForScrollingForOptimalStrategy, dx == 0");
                return 0;
            }
            int sV = f.this.Yq instanceof g.f ? ((g.f) f.this.Yq).sV() : 0;
            int aX = sV == 0 ? aX(i) : (i * 1000) / sV;
            int max = Math.max(aX, 10);
            com.kwad.sdk.core.d.c.i("LiveCommentLinearLayoutManager", "updateComments, calculateTimeForScrollingForNewStrategydx" + i + "adjustTime" + max + CrashHianalyticsData.TIME + aX);
            return max;
        }

        private int aX(int i) {
            return Math.max(super.calculateTimeForScrolling(i), 10);
        }

        private static boolean c(g gVar) {
            return gVar instanceof g.d;
        }

        @Override // androidx.recyclerview.widget.LinearSmoothScroller
        public final float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
            return f.this.Yq instanceof g.e ? 8.0f / displayMetrics.density : super.calculateSpeedPerPixel(displayMetrics);
        }

        @Override // androidx.recyclerview.widget.LinearSmoothScroller
        public final int calculateTimeForDeceleration(int i) {
            if (f.this.Yq instanceof g.a) {
                return 0;
            }
            return f.this.Yq instanceof g.d ? aU(i) : f.this.Yq instanceof g.f ? aW(i) : f.this.Yn ? aV(i) : super.calculateTimeForDeceleration(i);
        }

        @Override // androidx.recyclerview.widget.LinearSmoothScroller
        public final int calculateTimeForScrolling(int i) {
            return f.this.Yq instanceof g.a ? ((g.a) f.this.Yq).sT() : f.this.Yq instanceof g.d ? aU(i) : f.this.Yq instanceof g.f ? aW(i) : f.this.Yn ? aV(i) : aT(i);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller
        @Nullable
        public final PointF computeScrollVectorForPosition(int i) {
            return f.this.computeScrollVectorForPosition(i);
        }

        @Override // androidx.recyclerview.widget.LinearSmoothScroller, androidx.recyclerview.widget.RecyclerView.SmoothScroller
        public final void onTargetFound(View view, RecyclerView.State state, RecyclerView.SmoothScroller.Action action) {
            int calculateDxToMakeVisible = calculateDxToMakeVisible(view, getHorizontalSnapPreference());
            int calculateDyToMakeVisible = calculateDyToMakeVisible(view, getVerticalSnapPreference());
            if (f.this.Yq instanceof g.a) {
                int sT = ((g.a) f.this.Yq).sT();
                if (sT <= 1) {
                    sT = 300;
                }
                action.update(-calculateDxToMakeVisible, -calculateDyToMakeVisible, sT, new com.kwad.components.core.innerEc.live.widget.b(0.42f, 0.0f, 0.58f, 1.0f));
                return;
            }
            int calculateTimeForDeceleration = calculateTimeForDeceleration((int) Math.sqrt((calculateDxToMakeVisible * calculateDxToMakeVisible) + (calculateDyToMakeVisible * calculateDyToMakeVisible)));
            if (calculateTimeForDeceleration > 0) {
                action.update(-calculateDxToMakeVisible, -calculateDyToMakeVisible, calculateTimeForDeceleration, c(f.this.Yq) ? this.Yx : this.mDecelerateInterpolator);
            }
        }

        public class a implements Interpolator {
            private final Interpolator Yy;

            private a() {
                this.Yy = new DecelerateInterpolator();
            }

            private float a(float f, List<k> list) {
                k kVar;
                Iterator<k> it = list.iterator();
                float f2 = 0.0f;
                float f3 = 0.0f;
                while (true) {
                    if (!it.hasNext()) {
                        kVar = null;
                        break;
                    }
                    kVar = it.next();
                    if (f - f2 <= kVar.tf()) {
                        break;
                    }
                    f2 += kVar.tf();
                    f3 += kVar.tg();
                }
                if (kVar == null) {
                    return f;
                }
                return f3 + (this.Yy.getInterpolation((f - f2) / kVar.tf()) * kVar.tg());
            }

            private float f(float f) {
                return ((LinearSmoothScroller) b.this).mDecelerateInterpolator.getInterpolation(f);
            }

            @Override // android.animation.TimeInterpolator
            public final float getInterpolation(float f) {
                g gVar = f.this.Yq;
                if (!(gVar instanceof g.d)) {
                    return f(f);
                }
                List<k> sU = ((g.d) gVar).sU();
                if (!g.n(sU)) {
                    return f(f);
                }
                try {
                    return a(f, sU);
                } catch (Exception e) {
                    com.kwad.sdk.core.d.c.i("LiveCommentLinearLayoutManager", "calculateSegmentInterpolation error" + e);
                    return f(f);
                }
            }

            public /* synthetic */ a(b bVar, byte b) {
                this();
            }
        }
    }

    public f(@NonNull RecyclerView recyclerView) {
        super(recyclerView.getContext(), 1, false);
        this.Yq = g.c.YA;
        this.maxHeight = 0;
        this.Yr = false;
        this.Ym = recyclerView;
        this.mContext = recyclerView.getContext();
        setStackFromEnd(true);
    }

    private void sS() {
        this.Ym.postDelayed(new Runnable() { // from class: com.kwad.components.core.innerEc.live.widget.f.1
            @Override // java.lang.Runnable
            public final void run() {
                if (f.this.Ym.isComputingLayout()) {
                    return;
                }
                final RecyclerView.ItemAnimator itemAnimator = f.this.Ym.getItemAnimator();
                f fVar = f.this;
                f.a(itemAnimator);
                f.this.Ym.setItemAnimator(null);
                f.this.requestLayout();
                f.this.Ym.postDelayed(new Runnable() { // from class: com.kwad.components.core.innerEc.live.widget.f.1.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        f.this.Ym.setItemAnimator(itemAnimator);
                    }
                }, 48L);
            }
        }, 32L);
    }

    public final void aL(boolean z) {
        this.Yr = z;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final int getExtraLayoutSpace(RecyclerView.State state) {
        if (!this.Yr) {
            return super.getExtraLayoutSpace(state);
        }
        if (this.maxHeight < getHeight()) {
            this.maxHeight = getHeight();
        }
        int i = this.maxHeight;
        return Math.max(i << 2, i);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean isAutoMeasureEnabled() {
        return false;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            super.onLayoutChildren(recycler, state);
        } catch (IllegalArgumentException e) {
            com.kwad.sdk.core.d.c.e("LiveCommentLinearLayoutManager", "onLayoutChildrenException", e);
            a(recycler);
            sS();
        }
    }

    public final g sR() {
        return this.Yq;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
        b bVar = new b(recyclerView.getContext());
        bVar.setTargetPosition(i);
        startSmoothScroll(bVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean supportsPredictiveItemAnimations() {
        return false;
    }

    public final void b(g gVar) {
        com.kwad.sdk.core.d.c.i("LiveCommentLinearLayoutManager", "setScrollStrategyscrollStrategy" + gVar);
        this.Yq = gVar;
    }

    public final void a(@Nullable a aVar) {
        this.Yn = aVar.Yn;
        this.Yo = aVar.Yv;
        this.Yp = aVar.Yw;
        com.kwad.sdk.core.d.c.i("LiveCommentLinearLayoutManager", "updateComments, setLiveCommentScrollConfigmEnableNewSpeedStrategy" + this.Yn + "mFastScrollSpeedPx" + this.Yo + "mSlowScrollSpeedPx" + this.Yp);
    }

    private void a(RecyclerView.Recycler recycler) {
        a(this.Ym.getItemAnimator());
        this.Ym.stopScroll();
        this.Ym.stopNestedScroll();
        detachAndScrapAttachedViews(recycler);
        removeAndRecycleAllViews(recycler);
        if (this.Ym.getAdapter() != null) {
            this.Ym.scrollToPosition(r2.getAdapter().getItemCount() - 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a(@Nullable RecyclerView.ItemAnimator itemAnimator) {
        if (itemAnimator != null) {
            int i = 0;
            while (i < 10 && itemAnimator.isRunning()) {
                i++;
                try {
                    itemAnimator.endAnimations();
                } catch (IllegalArgumentException e) {
                    com.kwad.sdk.core.d.c.e("LiveCommentLinearLayoutManager", "resetRecyclerState, clearCount: " + i, e);
                }
            }
        }
    }
}
