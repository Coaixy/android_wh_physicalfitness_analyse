package com.miui.zeus.mimo.sdk.view.component;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.miui.zeus.mimo.sdk.click.ClickAreaType;
import com.miui.zeus.mimo.sdk.i6;
import com.miui.zeus.mimo.sdk.y7;
import com.miui.zeus.mimo.sdk.z7;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class RootICP extends FrameLayout implements y7 {
    private z7 mClickAreaListener;
    private long mInitTime;
    private float mLastX;
    private float mLastY;
    private boolean mNeedUniversalSlide;
    private int mScaledTouchSlop;
    private double mTotalDistance;
    private float mTouchMoveSlop;
    private double mUSDistance;
    public i6 mViewEventInfo;
    private boolean needSwipeUp;

    public class a implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ z7 f6962a;

        public a(z7 z7Var) {
            this.f6962a = z7Var;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            z7 z7Var = this.f6962a;
            if (z7Var != null) {
                z7Var.onClick(view, RootICP.this.getClickAreaType());
            }
        }
    }

    public RootICP(@NonNull Context context) {
        this(context, null);
    }

    public ClickAreaType getClickAreaType() {
        return ClickAreaType.TYPE_OTHER;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        z7 z7Var;
        z7 z7Var2;
        if (motionEvent == null) {
            return false;
        }
        if (this.mScaledTouchSlop < 0) {
            this.mScaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getAction() == 0) {
            this.mInitTime = System.currentTimeMillis();
            i6 i6Var = new i6();
            this.mViewEventInfo = i6Var;
            i6Var.f6741a = (int) motionEvent.getX();
            this.mViewEventInfo.b = (int) motionEvent.getY();
            this.mLastX = motionEvent.getX();
            this.mLastY = motionEvent.getY();
            this.mTotalDistance = 0.0d;
        } else if (motionEvent.getAction() == 1) {
            this.mViewEventInfo.c = (int) motionEvent.getX();
            this.mViewEventInfo.d = (int) motionEvent.getY();
            this.mViewEventInfo.e = getWidth();
            this.mViewEventInfo.f = getHeight();
            i6 i6Var2 = this.mViewEventInfo;
            float abs = Math.abs(i6Var2.c - i6Var2.f6741a);
            i6 i6Var3 = this.mViewEventInfo;
            float abs2 = Math.abs(i6Var3.d - i6Var3.b);
            float abs3 = Math.abs(System.currentTimeMillis() - this.mInitTime);
            float f = this.mScaledTouchSlop;
            if (abs < f && abs2 < f && abs3 < 200.0f) {
                int[] iArr = new int[2];
                getLocationOnScreen(iArr);
                i6 i6Var4 = this.mViewEventInfo;
                i6Var4.g = iArr[0];
                i6Var4.h = iArr[1];
            }
            if (this.needSwipeUp && abs2 > getHeight() * this.mTouchMoveSlop && (z7Var2 = this.mClickAreaListener) != null) {
                z7Var2.onClick(this, ClickAreaType.TYPE_SWIPEUP);
            }
            if (this.mNeedUniversalSlide && this.mTotalDistance > this.mUSDistance && (z7Var = this.mClickAreaListener) != null) {
                z7Var.onClick(this, ClickAreaType.TYPE_UNIVERSAL_SLIDE);
            }
        } else if (motionEvent.getAction() == 2 && this.mNeedUniversalSlide) {
            float x = motionEvent.getX() - this.mLastX;
            float y = motionEvent.getY() - this.mLastY;
            this.mLastX = motionEvent.getX();
            this.mLastY = motionEvent.getY();
            this.mTotalDistance += Math.sqrt((x * x) + (y * y));
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    public void setCLickAreaListener(z7 z7Var) {
        this.mClickAreaListener = z7Var;
        setOnClickListener(new a(z7Var));
    }

    public void setTouchMoveSlop(boolean z, float f) {
        this.needSwipeUp = z;
        this.mTouchMoveSlop = f;
    }

    public void setUniversalSlideSlop(boolean z, double d) {
        this.mNeedUniversalSlide = z;
        this.mUSDistance = d;
    }

    public RootICP(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RootICP(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mScaledTouchSlop = -1;
        this.mViewEventInfo = new i6();
        this.needSwipeUp = false;
        this.mTouchMoveSlop = 0.12f;
        this.mNeedUniversalSlide = false;
    }
}
