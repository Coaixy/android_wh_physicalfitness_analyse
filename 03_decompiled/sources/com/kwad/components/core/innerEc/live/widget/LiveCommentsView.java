package com.kwad.components.core.innerEc.live.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class LiveCommentsView extends e {
    private float Mi;
    private Paint Zg;
    private Matrix Zh;
    private Shader Zi;
    private int Zj;
    private int Zk;
    private boolean Zl;
    private boolean Zm;
    private int mTouchSlop;

    public LiveCommentsView(Context context) {
        this(context, null);
    }

    public static /* synthetic */ boolean a(LiveCommentsView liveCommentsView, boolean z) {
        liveCommentsView.Zl = false;
        return false;
    }

    private boolean aZ(int i) {
        return super.canScrollVertically(i);
    }

    private void c(Canvas canvas) {
        int i = this.Zj;
        int width = getWidth();
        this.Zh.setScale(1.0f, this.Zk);
        this.Zh.postTranslate(0.0f, i);
        this.Zi.setLocalMatrix(this.Zh);
        this.Zg.setShader(this.Zi);
        canvas.drawRect(0.0f, 0.0f, width, i + r2, this.Zg);
    }

    private void init() {
        this.Zg = new Paint();
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, -16777216, 0, Shader.TileMode.CLAMP);
        this.Zi = linearGradient;
        this.Zg.setShader(linearGradient);
        this.Zg.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.Zh = new Matrix();
        this.Zk = com.kwad.sdk.c.a.a.a(getContext(), 30.0f);
        tb();
        this.Zm = true;
        this.mTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        ta();
    }

    private void ta() {
        addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.kwad.components.core.innerEc.live.widget.LiveCommentsView.1
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrolled(@NonNull RecyclerView recyclerView, int i, int i2) {
                RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                if ((layoutManager instanceof LinearLayoutManager) && LiveCommentsView.this.getAdapter() != null && ((LinearLayoutManager) layoutManager).findLastCompletelyVisibleItemPosition() == LiveCommentsView.this.getAdapter().getItemCount() - 1) {
                    LiveCommentsView.a(LiveCommentsView.this, false);
                }
            }
        });
    }

    private void tb() {
        if (tc()) {
            setLayerType(2, null);
        }
    }

    private static boolean tc() {
        return true;
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i) {
        if (this.Zm && !this.Zl && i >= 0) {
            return false;
        }
        return aZ(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.Zk <= 0 || !tc()) {
            return;
        }
        c(canvas);
    }

    public int getCustomFadingEdgeTop() {
        return this.Zj;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.Zm) {
            return super.onTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.Mi = motionEvent.getY();
        } else if (action == 2 && motionEvent.getY() - this.Mi >= this.mTouchSlop) {
            this.Zl = true;
        }
        boolean onTouchEvent = super.onTouchEvent(motionEvent);
        if (!this.Zl) {
            getParent().requestDisallowInterceptTouchEvent(false);
        }
        return onTouchEvent;
    }

    public void setCustomFadingEdgeLength(int i) {
        this.Zk = i;
    }

    public void setCustomFadingEdgeTop(int i) {
        if (this.Zj == i || this.Zk <= 0) {
            return;
        }
        this.Zj = i;
        postInvalidate();
    }

    public LiveCommentsView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LiveCommentsView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.Mi = 0.0f;
        this.Zl = false;
        this.Zm = false;
        init();
    }
}
