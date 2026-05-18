package com.kwad.sdk.widget.swipe;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.core.d.c;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class HorizontalSwipeLayout extends FrameLayout {
    private int ahh;
    private com.kwad.sdk.widget.swipe.a bsF;
    private List<a> bsG;
    private float hC;
    private float hD;
    private int mTouchSlop;

    public interface a {
        void sg();

        void sh();
    }

    public HorizontalSwipeLayout(@NonNull Context context) {
        super(context);
        this.ahh = 0;
        this.bsG = new CopyOnWriteArrayList();
        init(context);
    }

    private synchronized void XD() {
        Iterator<a> it = this.bsG.iterator();
        while (it.hasNext()) {
            it.next().sh();
        }
    }

    private synchronized void XE() {
        Iterator<a> it = this.bsG.iterator();
        while (it.hasNext()) {
            it.next().sg();
        }
    }

    private boolean i(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.hC = motionEvent.getX();
            this.hD = motionEvent.getY();
            this.ahh = 0;
            c.d("HorizontalSwipeLayout", "onInterceptTouchEvent ACTION_DOWN mInitialMotionX=" + this.hC);
        } else if (action == 1) {
            this.ahh = 0;
            c.d("HorizontalSwipeLayout", "onInterceptTouchEvent ACTION_UP");
        } else if (action == 2) {
            float x = motionEvent.getX() - this.hC;
            float abs = Math.abs(x);
            float abs2 = Math.abs(motionEvent.getY() - this.hD);
            if (abs > this.mTouchSlop && abs > abs2) {
                if (x > 0.0f) {
                    this.ahh = 1;
                } else {
                    this.ahh = 2;
                }
            }
            c.d("HorizontalSwipeLayout", "onInterceptTouchEvent ACTION_MOVE mDragState=" + this.ahh + "--dx=" + x);
        } else if (action == 3) {
            this.ahh = 0;
        }
        return this.ahh != 0;
    }

    private void init(Context context) {
        this.mTouchSlop = ViewConfiguration.get(context).getScaledPagingTouchSlop();
    }

    private boolean j(MotionEvent motionEvent) {
        int i;
        int action = motionEvent.getAction();
        if (action == 0) {
            c.d("HorizontalSwipeLayout", "onTouchEvent ACTION_DOWN mInitialMotionX=" + this.hC);
        } else if (action == 1) {
            c.d("HorizontalSwipeLayout", "onTouchEvent ACTION_UP mDragState=" + this.ahh);
            List<a> list = this.bsG;
            if (list != null && !list.isEmpty() && (i = this.ahh) != 0) {
                if (i == 1) {
                    XE();
                } else if (i == 2) {
                    XD();
                }
            }
            this.ahh = 0;
        } else if (action == 2) {
            float x = motionEvent.getX() - this.hC;
            float abs = Math.abs(x);
            float abs2 = Math.abs(motionEvent.getY() - this.hD);
            if (this.ahh == 0 && abs > this.mTouchSlop && abs > abs2) {
                if (x > 0.0f) {
                    this.ahh = 1;
                } else {
                    this.ahh = 2;
                }
            }
            c.d("HorizontalSwipeLayout", "onTouchEvent ACTION_MOVE mDragState=" + this.ahh + "--dx=" + x);
        } else if (action == 3) {
            this.ahh = 0;
        }
        return this.ahh != 0;
    }

    public final synchronized void a(@NonNull a aVar) {
        this.bsG.add(aVar);
    }

    public final synchronized void b(a aVar) {
        this.bsG.remove(aVar);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        List<a> list = this.bsG;
        if (list != null && !list.isEmpty()) {
            int action = motionEvent.getAction();
            if (action == 0) {
                getParent().requestDisallowInterceptTouchEvent(true);
            } else if (action == 1 || action == 3) {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public synchronized List<a> getOnSwipedListeners() {
        return this.bsG;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        com.kwad.sdk.widget.swipe.a aVar = this.bsF;
        if (aVar != null && aVar.b(this, motionEvent)) {
            c.d("HorizontalSwipeLayout", "onInterceptTouchEvent true");
            return true;
        }
        List<a> list = this.bsG;
        if (list == null || list.isEmpty() || !i(motionEvent)) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        com.kwad.sdk.widget.swipe.a aVar = this.bsF;
        if (aVar != null && aVar.c(this, motionEvent)) {
            c.d("HorizontalSwipeLayout", "handlerTouchEvent true");
            return true;
        }
        List<a> list = this.bsG;
        if (list == null || list.isEmpty() || !j(motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    public void setTouchDetector(com.kwad.sdk.widget.swipe.a aVar) {
        this.bsF = aVar;
    }

    public HorizontalSwipeLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.ahh = 0;
        this.bsG = new CopyOnWriteArrayList();
        init(context);
    }

    public HorizontalSwipeLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.ahh = 0;
        this.bsG = new CopyOnWriteArrayList();
        init(context);
    }
}
