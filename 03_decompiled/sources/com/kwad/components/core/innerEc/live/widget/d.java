package com.kwad.components.core.innerEc.live.widget;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import com.kwad.sdk.utils.az;
import com.kwad.sdk.utils.cc;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class d extends GestureDetector implements cc.a {
    private static final int XN = ViewConfiguration.getLongPressTimeout();
    private static final int XO = ViewConfiguration.getTapTimeout();
    public static final int XP = ViewConfiguration.getDoubleTapTimeout();
    private int XI;
    private int XJ;
    private int XK;
    private int XL;
    private int XM;
    private final GestureDetector.OnGestureListener XQ;
    private GestureDetector.OnDoubleTapListener XR;
    private boolean XS;
    private boolean XT;
    private boolean XU;
    private boolean XV;
    private boolean XW;
    private boolean XX;
    private boolean XY;
    private MotionEvent XZ;
    private MotionEvent Ya;
    private boolean Yb;
    private float Yc;
    private float Yd;
    private float Ye;
    private float Yf;
    private boolean Yg;
    private long Yh;
    private final Handler iS;
    private VelocityTracker mVelocityTracker;

    public d(Context context, GestureDetector.OnGestureListener onGestureListener) {
        this(context, onGestureListener, null);
    }

    private boolean a(MotionEvent motionEvent, MotionEvent motionEvent2, MotionEvent motionEvent3) {
        if (!this.XX) {
            return false;
        }
        long eventTime = motionEvent3.getEventTime() - motionEvent2.getEventTime();
        if (eventTime <= this.Yh && eventTime >= 10) {
            int x = ((int) motionEvent.getX()) - ((int) motionEvent3.getX());
            int y = ((int) motionEvent.getY()) - ((int) motionEvent3.getY());
            if ((x * x) + (y * y) < ((motionEvent.getFlags() & 8) != 0 ? 0 : this.XK)) {
                return true;
            }
        }
        return false;
    }

    private void cancel() {
        this.iS.removeMessages(1);
        this.iS.removeMessages(2);
        this.iS.removeMessages(3);
        this.mVelocityTracker.recycle();
        this.mVelocityTracker = null;
        this.Yb = false;
        this.XS = false;
        this.XW = false;
        this.XX = false;
        this.XT = false;
        this.XU = false;
        this.XV = false;
        this.XY = false;
    }

    private void init(Context context) {
        int scaledDoubleTapSlop;
        int i;
        az.checkNotNull(this.XQ);
        this.Yg = true;
        int i2 = 300;
        if (context == null) {
            i = ViewConfiguration.getTouchSlop();
            this.XL = ViewConfiguration.getMinimumFlingVelocity();
            this.XM = ViewConfiguration.getMaximumFlingVelocity();
            scaledDoubleTapSlop = 300;
            i2 = i;
        } else {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            int scaledTouchSlop = viewConfiguration.getScaledTouchSlop();
            scaledDoubleTapSlop = viewConfiguration.getScaledDoubleTapSlop();
            this.XL = viewConfiguration.getScaledMinimumFlingVelocity();
            this.XM = viewConfiguration.getScaledMaximumFlingVelocity();
            i = scaledTouchSlop;
        }
        this.XI = i * i;
        this.XJ = i2 * i2;
        this.XK = scaledDoubleTapSlop * scaledDoubleTapSlop;
    }

    private void sO() {
        this.iS.removeMessages(1);
        this.iS.removeMessages(2);
        this.iS.removeMessages(3);
        this.Yb = false;
        this.XW = false;
        this.XX = false;
        this.XT = false;
        this.XU = false;
        this.XV = false;
        this.XY = false;
    }

    private void sP() {
        this.iS.removeMessages(3);
        this.XT = false;
        this.XU = true;
        this.XQ.onLongPress(this.XZ);
    }

    public final void G(long j) {
        this.Yh = j;
    }

    @Override // android.view.GestureDetector
    public boolean isLongpressEnabled() {
        return this.Yg;
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0233  */
    @Override // android.view.GestureDetector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r14) {
        /*
            Method dump skipped, instructions count: 607
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwad.components.core.innerEc.live.widget.d.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.GestureDetector
    public void setIsLongpressEnabled(boolean z) {
        this.Yg = z;
    }

    @Override // android.view.GestureDetector
    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.XR = onDoubleTapListener;
    }

    private d(Context context, GestureDetector.OnGestureListener onGestureListener, Handler handler) {
        super(context, onGestureListener, null);
        this.Yh = XP;
        this.iS = new cc(this);
        this.XQ = onGestureListener;
        if (onGestureListener instanceof GestureDetector.OnDoubleTapListener) {
            setOnDoubleTapListener((GestureDetector.OnDoubleTapListener) onGestureListener);
        }
        init(context);
    }

    @Override // com.kwad.sdk.utils.cc.a
    public final void a(Message message) {
        GestureDetector.OnDoubleTapListener onDoubleTapListener;
        int i = message.what;
        if (i == 1) {
            this.XQ.onShowPress(this.XZ);
            return;
        }
        if (i == 2) {
            sP();
            return;
        }
        if (i == 3 && (onDoubleTapListener = this.XR) != null) {
            if (!this.XS) {
                onDoubleTapListener.onSingleTapConfirmed(this.XZ);
            } else {
                this.XT = true;
            }
        }
    }
}
