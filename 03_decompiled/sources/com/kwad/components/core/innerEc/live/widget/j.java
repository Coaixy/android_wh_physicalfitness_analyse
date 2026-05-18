package com.kwad.components.core.innerEc.live.widget;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.utils.by;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class j implements View.OnTouchListener {
    private GestureDetector Ml;

    @NonNull
    private final LiveCommentsView YR;

    @NonNull
    private final i YS;
    private float YU;
    private boolean YV;

    @Nullable
    private a YY;
    private final Activity mActivity;

    @NonNull
    private final Set<Object> YT = new HashSet();
    private boolean YW = true;
    private boolean YX = true;
    private Runnable YZ = new Runnable() { // from class: com.kwad.components.core.innerEc.live.widget.j.1
        @Override // java.lang.Runnable
        public final void run() {
            j.this.YX = true;
        }
    };

    @NonNull
    private final int[] Za = new int[2];
    private int Zb = 0;
    private float Zc = 0.0f;
    private float Zd = 0.0f;
    private final Runnable Ze = new Runnable() { // from class: com.kwad.components.core.innerEc.live.widget.j.2
        @Override // java.lang.Runnable
        public final void run() {
            j.b(j.this, false);
        }
    };

    public static final class a {
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public j(@NonNull i iVar, @NonNull LiveCommentsView liveCommentsView, @NonNull Activity activity) {
        this.YS = iVar;
        this.mActivity = activity;
        this.YR = liveCommentsView;
        liveCommentsView.setOnTouchListener(this);
        this.Ml = new GestureDetector(activity, new GestureDetector.SimpleOnGestureListener() { // from class: com.kwad.components.core.innerEc.live.widget.j.3
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public final boolean onDoubleTap(MotionEvent motionEvent) {
                if (motionEvent == null) {
                    return true;
                }
                Iterator it = j.this.YT.iterator();
                while (it.hasNext()) {
                    it.next();
                }
                j.this.YX = false;
                by.c(j.this.YZ);
                by.a(j.this.YZ, j.this, 1000L);
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final void onLongPress(MotionEvent motionEvent) {
                super.onLongPress(motionEvent);
                if (!j.this.Ml.isLongpressEnabled() || motionEvent.getY() <= j.this.YR.getCustomFadingEdgeTop()) {
                    return;
                }
                j.this.sW();
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                j.a(j.this, f2);
                return super.onScroll(motionEvent, motionEvent2, f, f2);
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                if (j.this.YW && !j.this.mActivity.isFinishing() && motionEvent.getY() > j.this.YR.getCustomFadingEdgeTop()) {
                    j.this.sX();
                }
                return true;
            }
        });
    }

    public static /* synthetic */ int a(j jVar, float f) {
        int i = (int) (jVar.Zb + f);
        jVar.Zb = i;
        return i;
    }

    private void aM(boolean z) {
        this.Ml.setIsLongpressEnabled(z);
    }

    private void aN(boolean z) {
        if (!z) {
            by.runOnUiThreadDelay(this.Ze, 1000L);
        } else {
            by.c(this.Ze);
            this.YV = true;
        }
    }

    private void sZ() {
        float scaledTouchSlop = ViewConfiguration.get(this.mActivity) != null ? r0.getScaledTouchSlop() : 0.0f;
        if (this.Zb == 0 || Math.abs(r1) <= scaledTouchSlop) {
            return;
        }
        if (this.Zb > 0) {
            int[] iArr = this.Za;
            iArr[0] = iArr[0] + 1;
        } else {
            int[] iArr2 = this.Za;
            iArr2[1] = iArr2[1] + 1;
        }
        this.Zb = 0;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.YU = motionEvent.getRawY();
            aN(true);
            aM(true);
            Iterator<Object> it = this.YT.iterator();
            while (it.hasNext()) {
                it.next();
            }
            this.Zc = motionEvent.getY();
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            aN(false);
            ViewConfiguration.getLongPressTimeout();
            aM(false);
            Iterator<Object> it2 = this.YT.iterator();
            while (it2.hasNext()) {
                it2.next();
            }
            if (motionEvent.getAction() == 1) {
                sZ();
            }
            f(motionEvent);
        } else if (motionEvent.getAction() == 2) {
            if (Math.abs(motionEvent.getRawY() - this.YU) > 10.0f) {
                aM(false);
            }
            this.Zd = motionEvent.getY() - this.Zc;
        }
        return this.Ml.onTouchEvent(motionEvent);
    }

    public final void sW() {
        if (this.YY != null) {
            Iterator<Object> it = this.YT.iterator();
            while (it.hasNext()) {
                it.next();
            }
            this.YY = null;
        }
    }

    public final void sX() {
        if (!this.YX || this.YY == null) {
            return;
        }
        Iterator<Object> it = this.YT.iterator();
        while (it.hasNext()) {
            it.next();
        }
        this.YY = null;
    }

    public final boolean sY() {
        return this.YV;
    }

    public static /* synthetic */ boolean b(j jVar, boolean z) {
        jVar.YV = false;
        return false;
    }

    private void f(@NonNull MotionEvent motionEvent) {
        if (!this.YS.YN || motionEvent.getAction() == 1) {
            float f = this.Zd;
            if (f == 0.0f) {
                return;
            }
            if (f < 0.0f) {
                Iterator<Object> it = this.YT.iterator();
                while (it.hasNext()) {
                    it.next();
                }
            } else {
                Iterator<Object> it2 = this.YT.iterator();
                while (it2.hasNext()) {
                    it2.next();
                }
            }
        }
    }
}
