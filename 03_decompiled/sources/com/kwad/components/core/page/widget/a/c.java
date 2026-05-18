package com.kwad.components.core.page.widget.a;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.core.math.MathUtils;
import androidx.core.view.ViewCompat;
import androidx.customview.view.AbsSavedState;
import com.kwad.components.core.page.widget.a.i;
import com.kwad.sdk.lib.ad.desigin.KSCoordinatorLayout;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c<V extends View> extends KSCoordinatorLayout.Behavior<V> {
    private a agA;
    protected int agB;
    private boolean agC;
    private Map<View, Integer> agD;
    protected boolean agI;
    private c<V>.RunnableC0732c agJ;
    private float agh;
    private int agi;
    private boolean agj;
    private int agk;
    protected int agl;
    private int agm;
    private int agn;
    protected int ago;
    private float agp;
    private boolean agq;
    private boolean agr;
    protected i ags;
    private boolean agt;
    private boolean agu;
    private int agv;
    private boolean agw;
    private int agx;
    private WeakReference<V> agy;
    protected WeakReference<View> agz;
    private int mActivePointerId;
    private VelocityTracker mVelocityTracker;
    private boolean agg = true;
    private int mState = 4;
    protected float agE = 1.0f;
    protected float agF = 1.0f;
    protected float agG = 0.5f;
    protected float agH = 0.5f;
    private final i.a agK = new i.a() { // from class: com.kwad.components.core.page.widget.a.c.2
        @Override // com.kwad.components.core.page.widget.a.i.a
        public final int F(@NonNull View view) {
            return view.getLeft();
        }

        @Override // com.kwad.components.core.page.widget.a.i.a
        public final void bx(int i) {
            c.this.bw(i);
        }

        @Override // com.kwad.components.core.page.widget.a.i.a
        public final int by(int i) {
            return MathUtils.clamp(i, c.this.vk(), c.this.agq ? c.this.agx : c.this.ago);
        }

        @Override // com.kwad.components.core.page.widget.a.i.a
        public final void onViewDragStateChanged(int i) {
            if (i == 1) {
                c.this.bu(1);
            }
        }

        @Override // com.kwad.components.core.page.widget.a.i.a
        public final void onViewReleased(@NonNull View view, float f, float f2) {
            int i = 0;
            int i2 = 6;
            if (f2 < 0.0f) {
                if (c.this.agg) {
                    if (c.this.e(view, f2)) {
                        i = c.this.agm;
                    } else {
                        i = c.this.ago;
                        i2 = 4;
                    }
                } else if (view.getTop() > c.this.agn) {
                    i = c.this.agn;
                }
                i2 = 3;
            } else if (c.this.agq && c.this.d(view, f2) && (view.getTop() > c.this.ago || Math.abs(f) < Math.abs(f2))) {
                i = c.this.agx;
                i2 = 5;
            } else if (f2 == 0.0f || Math.abs(f) > Math.abs(f2)) {
                int top2 = view.getTop();
                if (c.this.agg) {
                    if (c.this.e(view, f2)) {
                        i = c.this.agm;
                        i2 = 3;
                    } else {
                        i = c.this.ago;
                        i2 = 4;
                    }
                } else if (top2 < c.this.agn) {
                    if (top2 >= Math.abs(top2 - c.this.ago)) {
                        i = c.this.agn;
                    }
                    i2 = 3;
                } else if (Math.abs(top2 - c.this.agn) < Math.abs(top2 - c.this.ago)) {
                    i = c.this.agn;
                } else {
                    i = c.this.ago;
                    i2 = 4;
                }
            } else if (c.this.e(view, f2)) {
                i = c.this.vk();
                i2 = 3;
            } else {
                i = c.this.ago;
                i2 = 4;
            }
            if (!c.this.ags.settleCapturedViewAt(view.getLeft(), i)) {
                c.this.bu(i2);
                return;
            }
            c.this.bu(2);
            c cVar = c.this;
            cVar.agJ = new RunnableC0732c(view, i2);
            ViewCompat.postOnAnimation(view, c.this.agJ);
        }

        @Override // com.kwad.components.core.page.widget.a.i.a
        public final boolean tryCaptureView(@NonNull View view, int i) {
            View view2;
            if (c.this.mState == 1 || c.this.agC) {
                return false;
            }
            return ((c.this.mState == 3 && c.this.mActivePointerId == i && (view2 = c.this.agz.get()) != null && view2.canScrollVertically(-1)) || c.this.agy == null || c.this.agy.get() != view) ? false : true;
        }

        @Override // com.kwad.components.core.page.widget.a.i.a
        public final int vl() {
            return c.this.agq ? c.this.agx : c.this.ago;
        }
    };

    public interface a {
        void bq(int i);

        void i(float f);
    }

    /* renamed from: com.kwad.components.core.page.widget.a.c$c, reason: collision with other inner class name */
    public class RunnableC0732c implements Runnable {
        private final int agO;
        private final View mView;

        public RunnableC0732c(View view, int i) {
            this.mView = view;
            this.agO = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            i iVar = c.this.ags;
            if (iVar != null && iVar.continueSettling(true)) {
                ViewCompat.postOnAnimation(this.mView, this);
                return;
            }
            c.this.bu(this.agO);
            if (c.this.agJ == this) {
                c.this.agJ = null;
            }
        }
    }

    @VisibleForTesting
    private View E(View view) {
        if (ViewCompat.isNestedScrollingEnabled(view)) {
            if (view.getVisibility() == 0) {
                return view;
            }
            return null;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View E = E(viewGroup.getChildAt(i));
                if (E != null) {
                    return E;
                }
            }
        }
        return null;
    }

    @SuppressLint({"ObsoleteSdkInt"})
    private void aX(boolean z) {
        WeakReference<V> weakReference = this.agy;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = weakReference.get().getParent();
        if (parent instanceof KSCoordinatorLayout) {
            KSCoordinatorLayout kSCoordinatorLayout = (KSCoordinatorLayout) parent;
            int childCount = kSCoordinatorLayout.getChildCount();
            if (z) {
                if (this.agD != null) {
                    return;
                } else {
                    this.agD = new HashMap(childCount);
                }
            }
            for (int i = 0; i < childCount; i++) {
                View childAt = kSCoordinatorLayout.getChildAt(i);
                if (childAt != this.agy.get()) {
                    if (z) {
                        this.agD.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                        ViewCompat.setImportantForAccessibility(childAt, 4);
                    } else {
                        Map<View, Integer> map = this.agD;
                        if (map != null && map.containsKey(childAt)) {
                            ViewCompat.setImportantForAccessibility(childAt, this.agD.get(childAt).intValue());
                        }
                    }
                }
            }
            if (z) {
                return;
            }
            this.agD = null;
        }
    }

    private void bv(int i) {
        if (i == 3) {
            this.agI = true;
        } else if (i == 4 || i == 5 || i == 6) {
            this.agI = false;
        }
    }

    private float getYVelocity() {
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker == null) {
            return 0.0f;
        }
        velocityTracker.computeCurrentVelocity(1000, this.agh);
        return this.mVelocityTracker.getYVelocity(this.mActivePointerId);
    }

    private void reset() {
        this.mActivePointerId = -1;
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.mVelocityTracker = null;
        }
    }

    private void vj() {
        if (this.agg) {
            this.ago = Math.max(this.agx - this.agl, this.agm);
        } else {
            this.ago = this.agx - this.agl;
        }
    }

    public final void aW(boolean z) {
        this.agq = true;
    }

    public final void bt(int i) {
        WeakReference<V> weakReference;
        V v;
        if (i == -1) {
            if (this.agj) {
                return;
            } else {
                this.agj = true;
            }
        } else {
            if (!this.agj && this.agi == i) {
                return;
            }
            this.agj = false;
            this.agi = Math.max(0, i);
            this.ago = this.agx - i;
        }
        if (this.mState != 4 || (weakReference = this.agy) == null || (v = weakReference.get()) == null) {
            return;
        }
        v.requestLayout();
    }

    public final void bu(int i) {
        a aVar;
        if (this.mState == i) {
            return;
        }
        this.mState = i;
        bv(i);
        if (i == 6 || i == 3) {
            aX(true);
        } else if (i == 5 || i == 4) {
            aX(false);
        }
        if (this.agy.get() == null || (aVar = this.agA) == null) {
            return;
        }
        aVar.bq(i);
    }

    public final void bw(int i) {
        if (this.agy.get() == null || this.agA == null) {
            return;
        }
        int i2 = this.ago;
        int vk = i > i2 ? this.agx - i2 : i2 - vk();
        if (vk != 0) {
            this.agp = (this.ago - i) / vk;
        }
        this.agA.i(this.agp);
    }

    public final void k(@FloatRange(from = 0.0d, fromInclusive = false, to = 1.0d, toInclusive = false) float f) {
        this.agH = 0.8f;
    }

    public final void l(View view, int i) {
        int i2;
        int i3;
        if (i == 4) {
            i2 = this.ago;
        } else if (i == 6) {
            i2 = this.agn;
            if (this.agg && i2 <= (i3 = this.agm)) {
                i = 3;
                i2 = i3;
            }
        } else if (i == 3) {
            i2 = vk();
        } else {
            if (!this.agq || i != 5) {
                throw new IllegalArgumentException("Illegal mState argument: " + i);
            }
            i2 = this.agx;
        }
        if (!this.ags.smoothSlideViewTo(view, view.getLeft(), i2)) {
            bu(i);
        } else {
            bu(2);
            ViewCompat.postOnAnimation(view, new RunnableC0732c(view, i));
        }
    }

    @Override // com.kwad.sdk.lib.ad.desigin.KSCoordinatorLayout.Behavior
    public final boolean onInterceptTouchEvent(KSCoordinatorLayout kSCoordinatorLayout, V v, MotionEvent motionEvent) {
        i iVar;
        if (!v.isShown()) {
            this.agt = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            reset();
        }
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        this.mVelocityTracker.addMovement(motionEvent);
        if (actionMasked == 0) {
            int x = (int) motionEvent.getX();
            this.agB = (int) motionEvent.getY();
            WeakReference<View> weakReference = this.agz;
            View view = weakReference != null ? weakReference.get() : null;
            if (view != null && kSCoordinatorLayout.isPointInChildBounds(view, x, this.agB)) {
                this.mActivePointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
                this.agC = true;
            }
            this.agt = (this.agu || this.mActivePointerId != -1 || kSCoordinatorLayout.isPointInChildBounds(v, x, this.agB)) ? false : true;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.agC = false;
            this.mActivePointerId = -1;
            if (this.agt) {
                this.agt = false;
                return false;
            }
        }
        if (!this.agt && (iVar = this.ags) != null && iVar.shouldInterceptTouchEvent(motionEvent)) {
            return true;
        }
        WeakReference<View> weakReference2 = this.agz;
        View view2 = weakReference2 != null ? weakReference2.get() : null;
        return (actionMasked != 2 || view2 == null || this.agt || this.mState == 1 || kSCoordinatorLayout.isPointInChildBounds(view2, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.ags == null || Math.abs(((float) this.agB) - motionEvent.getY()) <= ((float) this.ags.getTouchSlop())) ? false : true;
    }

    @Override // com.kwad.sdk.lib.ad.desigin.KSCoordinatorLayout.Behavior
    public final boolean onLayoutChild(KSCoordinatorLayout kSCoordinatorLayout, V v, int i) {
        if (ViewCompat.getFitsSystemWindows(kSCoordinatorLayout) && !ViewCompat.getFitsSystemWindows(v)) {
            v.setFitsSystemWindows(true);
        }
        int top2 = v.getTop();
        kSCoordinatorLayout.onLayoutChild(v, i);
        int height = kSCoordinatorLayout.getHeight();
        this.agx = height;
        if (this.agj) {
            if (this.agk == 0) {
                this.agk = 64;
            }
            this.agl = Math.max(this.agk, height - ((kSCoordinatorLayout.getWidth() * 9) / 16));
        } else {
            this.agl = this.agi;
        }
        this.agm = Math.max(0, this.agx - v.getHeight());
        this.agn = this.agx / 2;
        vj();
        v.getTop();
        int i2 = this.mState;
        if (i2 == 3) {
            ViewCompat.offsetTopAndBottom(v, vk());
        } else if (i2 == 6) {
            ViewCompat.offsetTopAndBottom(v, this.agn);
        } else if (this.agq && i2 == 5) {
            ViewCompat.offsetTopAndBottom(v, this.agx);
        } else if (i2 == 4) {
            ViewCompat.offsetTopAndBottom(v, this.ago);
        } else if (i2 == 1 || i2 == 2) {
            ViewCompat.offsetTopAndBottom(v, top2 - v.getTop());
        }
        if (this.ags == null) {
            this.ags = i.a(kSCoordinatorLayout, this.agK);
        }
        this.agy = new WeakReference<>(v);
        this.agz = new WeakReference<>(E(v));
        return true;
    }

    @Override // com.kwad.sdk.lib.ad.desigin.KSCoordinatorLayout.Behavior
    public final boolean onNestedPreFling(@NonNull KSCoordinatorLayout kSCoordinatorLayout, @NonNull V v, @NonNull View view, float f, float f2) {
        if (view == this.agz.get()) {
            return this.mState != 3 || super.onNestedPreFling(kSCoordinatorLayout, v, view, f, f2);
        }
        return false;
    }

    @Override // com.kwad.sdk.lib.ad.desigin.KSCoordinatorLayout.Behavior
    public final void onNestedPreScroll(@NonNull KSCoordinatorLayout kSCoordinatorLayout, @NonNull V v, @NonNull View view, int i, int i2, @NonNull int[] iArr, int i3) {
        if (i3 != 1 && view == this.agz.get()) {
            int top2 = v.getTop();
            int i4 = top2 - i2;
            if (i2 > 0) {
                if (i4 < vk()) {
                    int vk = top2 - vk();
                    iArr[1] = vk;
                    ViewCompat.offsetTopAndBottom(v, -vk);
                    bu(3);
                } else {
                    iArr[1] = i2;
                    ViewCompat.offsetTopAndBottom(v, -i2);
                    bu(1);
                }
            } else if (i2 < 0 && !view.canScrollVertically(-1)) {
                int i5 = this.ago;
                if (i4 <= i5 || this.agq) {
                    iArr[1] = i2;
                    ViewCompat.offsetTopAndBottom(v, -i2);
                    bu(1);
                } else {
                    int i6 = top2 - i5;
                    iArr[1] = i6;
                    ViewCompat.offsetTopAndBottom(v, -i6);
                    bu(4);
                }
            }
            bw(v.getTop());
            this.agv = i2;
            this.agw = true;
        }
    }

    @Override // com.kwad.sdk.lib.ad.desigin.KSCoordinatorLayout.Behavior
    public final void onRestoreInstanceState(@NonNull KSCoordinatorLayout kSCoordinatorLayout, @NonNull V v, @NonNull Parcelable parcelable) {
        b bVar = (b) parcelable;
        super.onRestoreInstanceState(kSCoordinatorLayout, v, bVar.getSuperState());
        int i = bVar.mState;
        if (i == 1 || i == 2) {
            this.mState = 4;
        } else {
            this.mState = i;
        }
        bv(this.mState);
    }

    @Override // com.kwad.sdk.lib.ad.desigin.KSCoordinatorLayout.Behavior
    public final Parcelable onSaveInstanceState(KSCoordinatorLayout kSCoordinatorLayout, V v) {
        return new b(super.onSaveInstanceState(kSCoordinatorLayout, v), this.mState);
    }

    @Override // com.kwad.sdk.lib.ad.desigin.KSCoordinatorLayout.Behavior
    public final boolean onStartNestedScroll(@NonNull KSCoordinatorLayout kSCoordinatorLayout, @NonNull V v, @NonNull View view, @NonNull View view2, int i, int i2) {
        this.agv = 0;
        this.agw = false;
        return (i & 2) != 0;
    }

    @Override // com.kwad.sdk.lib.ad.desigin.KSCoordinatorLayout.Behavior
    public final void onStopNestedScroll(@NonNull KSCoordinatorLayout kSCoordinatorLayout, @NonNull V v, @NonNull View view, int i) {
        int i2;
        int i3 = 3;
        if (v.getTop() == vk()) {
            bu(3);
            return;
        }
        if (this.agA != null) {
            this.agz.get();
        }
        if (view == this.agz.get() && this.agw) {
            if (this.agv > 0) {
                if (e(v, getYVelocity())) {
                    i2 = vk();
                } else {
                    i2 = this.ago;
                    i3 = 4;
                }
            } else if (this.agq && d(v, getYVelocity())) {
                i2 = this.agx;
                i3 = 5;
            } else if (this.agv == 0) {
                int top2 = v.getTop();
                if (!this.agg) {
                    int i4 = this.agn;
                    if (top2 < i4) {
                        if (top2 < Math.abs(top2 - this.ago)) {
                            i2 = 0;
                        } else {
                            i2 = this.agn;
                        }
                    } else if (Math.abs(top2 - i4) < Math.abs(top2 - this.ago)) {
                        i2 = this.agn;
                    } else {
                        i2 = this.ago;
                        i3 = 4;
                    }
                    i3 = 6;
                } else if (e(v, getYVelocity())) {
                    i2 = this.agm;
                } else {
                    i2 = this.ago;
                    i3 = 4;
                }
            } else if (e(v, getYVelocity())) {
                i2 = vk();
            } else {
                i2 = this.ago;
                i3 = 4;
            }
            if (this.ags.smoothSlideViewTo(v, v.getLeft(), i2)) {
                bu(2);
                ViewCompat.postOnAnimation(v, new RunnableC0732c(v, i3));
            } else {
                bu(i3);
            }
            this.agw = false;
        }
    }

    @Override // com.kwad.sdk.lib.ad.desigin.KSCoordinatorLayout.Behavior
    public final boolean onTouchEvent(@NonNull KSCoordinatorLayout kSCoordinatorLayout, V v, @NonNull MotionEvent motionEvent) {
        if (!v.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.mState == 1 && actionMasked == 0) {
            return true;
        }
        i iVar = this.ags;
        if (iVar != null) {
            iVar.processTouchEvent(motionEvent);
        }
        if (actionMasked == 0) {
            reset();
        }
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        this.mVelocityTracker.addMovement(motionEvent);
        if (actionMasked == 2 && !this.agt && this.ags != null && Math.abs(this.agB - motionEvent.getY()) > this.ags.getTouchSlop()) {
            this.ags.captureChildView(v, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.agt;
    }

    public final void setState(final int i) {
        if (i == this.mState) {
            return;
        }
        WeakReference<V> weakReference = this.agy;
        if (weakReference == null) {
            if (i == 4 || i == 3 || i == 6 || (this.agq && i == 5)) {
                this.mState = i;
                bv(i);
                return;
            }
            return;
        }
        final V v = weakReference.get();
        if (v == null) {
            return;
        }
        ViewParent parent = v.getParent();
        if (parent != null && parent.isLayoutRequested() && ViewCompat.isAttachedToWindow(v)) {
            v.post(new Runnable() { // from class: com.kwad.components.core.page.widget.a.c.1
                @Override // java.lang.Runnable
                public final void run() {
                    c.this.l(v, i);
                }
            });
        } else {
            l(v, i);
        }
    }

    public final int vk() {
        if (this.agg) {
            return this.agm;
        }
        return 0;
    }

    public static class b extends AbsSavedState {
        public static final Parcelable.Creator<b> CREATOR = new Parcelable.ClassLoaderCreator<b>() { // from class: com.kwad.components.core.page.widget.a.c.b.1
            private static b a(Parcel parcel, ClassLoader classLoader) {
                return new b(parcel, classLoader);
            }

            private static b[] bz(int i) {
                return new b[i];
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ Object createFromParcel(Parcel parcel) {
                return a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ Object[] newArray(int i) {
                return bz(i);
            }

            private static b a(Parcel parcel) {
                return new b(parcel, (ClassLoader) null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final /* synthetic */ b createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return a(parcel, classLoader);
            }
        };
        final int mState;

        public b(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.mState = parcel.readInt();
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.mState);
        }

        public b(Parcelable parcelable, int i) {
            super(parcelable);
            this.mState = i;
        }
    }

    public final boolean d(View view, float f) {
        if (this.agr) {
            return true;
        }
        return view.getTop() >= this.ago && Math.abs((((float) view.getTop()) + (f * 0.1f)) - ((float) this.ago)) / ((float) this.agi) > this.agH;
    }

    public final boolean e(View view, float f) {
        if (view.getTop() > this.ago) {
            return false;
        }
        int vk = vk();
        float f2 = vk;
        float max = Math.max(f2, view.getTop() + (f * (this.agI ? this.agF : this.agE)));
        if (max == f2) {
            return true;
        }
        int i = this.ago;
        int i2 = i - vk;
        if (!this.agI) {
            f2 = i;
        }
        float abs = Math.abs(max - f2) / i2;
        return this.agI ? abs <= this.agH : abs >= this.agG;
    }

    public final void a(a aVar) {
        this.agA = aVar;
    }
}
