package com.kwad.components.core.innerEc.live.b.c;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import com.kwad.components.core.innerEc.live.like.LikeResponse;
import com.kwad.components.core.innerEc.live.like.b;
import com.kwad.components.core.innerEc.live.widget.PhotoSpeedControlFrameLayout;
import com.kwad.sdk.R;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class h extends com.kwad.components.core.innerEc.live.b.a.a implements com.kwad.components.core.k.a {
    private RelativeLayout Wg;
    private PhotoSpeedControlFrameLayout Wh;
    private com.kwad.components.core.innerEc.live.widget.d Wi;
    private GestureDetector.SimpleOnGestureListener Wj;
    private long Wk;
    private boolean Wl;
    private com.kwad.components.core.innerEc.live.like.b Wm;
    private Runnable Wq;
    private final List<Integer> Wf = new ArrayList();
    private long Wn = 1000;
    private int Wo = 0;
    private final Handler Wp = new Handler(Looper.getMainLooper());
    private volatile boolean Wr = false;
    private final Object Ws = new Object();
    private final Runnable Wt = new Runnable() { // from class: com.kwad.components.core.innerEc.live.b.c.h.1
        @Override // java.lang.Runnable
        public final void run() {
            h.this.Wi.G(com.kwad.components.core.innerEc.live.widget.d.XP);
        }
    };
    private final com.kwad.components.core.k.a Wu = new com.kwad.components.core.k.a() { // from class: com.kwad.components.core.innerEc.live.b.c.h.2
    };
    private final b.a Wv = new b.a() { // from class: com.kwad.components.core.innerEc.live.b.c.h.5
        @Override // com.kwad.components.core.innerEc.live.like.b.a
        public final void a(LikeResponse likeResponse) {
            h.this.Wn = likeResponse.likeIntervalMs;
            synchronized (h.this.Ws) {
                try {
                    h.a(h.this, false);
                    if (h.this.Wo > 0) {
                        h.this.su();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.kwad.components.core.innerEc.live.like.b.a
        public final void sy() {
            synchronized (h.this.Ws) {
                h.a(h.this, false);
            }
        }
    };

    private void f(float f, float f2) {
        com.kwad.sdk.core.d.c.d("LiveLikePresenter", "playLikeImageViewAnimator: " + f + ", " + f2);
        com.kwad.components.core.innerEc.live.base.a aVar = this.TC.Uc;
        if (aVar != null) {
            aVar.c(f, f2);
        }
        com.kwad.components.core.innerEc.live.a.e eVar = this.TC.Uu;
        if (eVar != null) {
            eVar.a(new com.kwad.sdk.core.b() { // from class: com.kwad.components.core.innerEc.live.b.c.h.7
                @Override // com.kwad.sdk.core.b
                public final void parseJson(@Nullable JSONObject jSONObject) {
                }

                @Override // com.kwad.sdk.core.b
                public final JSONObject toJson() {
                    return new JSONObject();
                }
            });
        }
    }

    private void so() {
        this.TC.Ud.add(this.Wu);
    }

    private void sp() {
        this.Wg.removeCallbacks(this.Wt);
        this.Wi.G(com.kwad.components.core.innerEc.live.widget.d.XP);
        this.TC.Ud.remove(this.Wu);
        RelativeLayout relativeLayout = this.Wg;
        if (relativeLayout != null) {
            relativeLayout.removeAllViews();
        }
    }

    private void sq() {
        if (this.Wj == null) {
            this.Wj = new GestureDetector.SimpleOnGestureListener() { // from class: com.kwad.components.core.innerEc.live.b.c.h.3
                @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
                public final boolean onDoubleTap(MotionEvent motionEvent) {
                    return h.this.onDoubleTap(motionEvent);
                }

                @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
                public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                    return super.onSingleTapConfirmed(motionEvent);
                }

                @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
                public final boolean onSingleTapUp(MotionEvent motionEvent) {
                    h.this.onSingleTapUp(motionEvent);
                    return super.onSingleTapUp(motionEvent);
                }
            };
        }
    }

    private void sr() {
        this.Wq = new Runnable() { // from class: com.kwad.components.core.innerEc.live.b.c.h.4
            @Override // java.lang.Runnable
            public final void run() {
                h.this.sv();
            }
        };
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void ss() {
        if (this.Wi == null) {
            if (this.Wj == null) {
                sq();
            }
            this.Wi = new com.kwad.components.core.innerEc.live.widget.d(getContext(), this.Wj) { // from class: com.kwad.components.core.innerEc.live.b.c.h.6
                @Override // com.kwad.components.core.innerEc.live.widget.d, android.view.GestureDetector
                public final boolean onTouchEvent(MotionEvent motionEvent) {
                    return motionEvent.getActionMasked() == 6 ? h.this.e(motionEvent) : super.onTouchEvent(motionEvent);
                }
            };
        }
    }

    private void st() {
        synchronized (this.Ws) {
            try {
                this.Wo++;
                if (!this.Wr) {
                    su();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void su() {
        this.Wp.removeCallbacks(this.Wq);
        this.Wp.postDelayed(this.Wq, this.Wn);
        this.Wr = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sv() {
        synchronized (this.Ws) {
            try {
                int i = this.Wo;
                if (i <= 0) {
                    this.Wr = false;
                } else {
                    this.Wo = 0;
                    this.Wm.aP(i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void sw() {
        Runnable runnable = this.Wq;
        if (runnable != null) {
            this.Wp.removeCallbacks(runnable);
        }
        synchronized (this.Ws) {
            try {
                if (this.Wo > 0) {
                    sv();
                }
                this.Wr = false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private boolean sx() {
        return SystemClock.elapsedRealtime() - this.Wk < ((long) ViewConfiguration.getJumpTapTimeout());
    }

    @Override // com.kwad.components.core.innerEc.live.b.a.a, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        this.Wh.a(this.Wi);
        this.Wg.setVisibility(0);
        com.kwad.components.core.innerEc.live.like.b bVar = new com.kwad.components.core.innerEc.live.like.b(this.TC.mAdTemplate);
        this.Wm = bVar;
        bVar.a(this.Wv);
        so();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.Wg = (RelativeLayout) findViewById(R.id.ksad_slide_play_like_image);
        this.Wh = (PhotoSpeedControlFrameLayout) findViewById(R.id.ksad_video_container);
        sq();
        for (int i = -15; i < 15; i++) {
            this.Wf.add(Integer.valueOf(i));
        }
        this.Wh.setClickable(true);
        ss();
        sr();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onDestroy() {
        super.onDestroy();
        RelativeLayout relativeLayout = this.Wg;
        if (relativeLayout != null) {
            relativeLayout.removeCallbacks(this.Wt);
        }
        sw();
    }

    public final boolean onDoubleTap(MotionEvent motionEvent) {
        this.Wk = SystemClock.elapsedRealtime();
        if (this.Wl) {
            return true;
        }
        d(motionEvent.getX(), motionEvent.getY());
        return true;
    }

    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        if (sx()) {
            return e(motionEvent.getX(), motionEvent.getY());
        }
        this.Wl = false;
        return false;
    }

    @Override // com.kwad.sdk.mvp.Presenter
    @SuppressLint({"ClickableViewAccessibility"})
    public final void onUnbind() {
        super.onUnbind();
        getRootView().setOnTouchListener(null);
        this.Wg.setOnTouchListener(null);
        this.Wh.b(this.Wi);
        this.TC.Ud.remove(this.Wu);
        this.Wm.b(this.Wv);
        sw();
        sp();
    }

    private boolean d(float f, float f2) {
        this.Wi.G(500L);
        this.Wg.removeCallbacks(this.Wt);
        this.Wg.postDelayed(this.Wt, 500L);
        com.kwad.components.core.innerEc.live.b.a.b bVar = this.TC;
        if (bVar.Uv) {
            f(f, f2);
            st();
        } else {
            bVar.Uv = true;
        }
        return true;
    }

    private boolean e(float f, float f2) {
        this.Wk = SystemClock.elapsedRealtime();
        this.Wl = true;
        return d(f, f2);
    }

    public static /* synthetic */ boolean a(h hVar, boolean z) {
        hVar.Wr = false;
        return false;
    }

    public final boolean e(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (sx()) {
            return e(motionEvent.getX(actionIndex), motionEvent.getY(actionIndex));
        }
        return false;
    }
}
