package com.ecloud.pulltozoomview;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class PullToZoomScrollViewEx extends PullToZoomBase<ScrollView> {
    private static final String TAG = "PullToZoomScrollViewEx";
    private static final Interpolator sInterpolator = new Interpolator() { // from class: com.ecloud.pulltozoomview.PullToZoomScrollViewEx.1
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    };
    private boolean isCustomHeaderHeight;
    private View mContentView;
    private FrameLayout mHeaderContainer;
    private int mHeaderHeight;
    private LinearLayout mRootContainer;
    private ScalingRunnable mScalingRunnable;

    public class InternalScrollView extends ScrollView {
        private OnScrollViewChangedListener onScrollViewChangedListener;

        public InternalScrollView(PullToZoomScrollViewEx pullToZoomScrollViewEx, Context context) {
            this(context, null);
        }

        @Override // android.view.View
        public void onScrollChanged(int i, int i2, int i3, int i4) {
            super.onScrollChanged(i, i2, i3, i4);
            OnScrollViewChangedListener onScrollViewChangedListener = this.onScrollViewChangedListener;
            if (onScrollViewChangedListener != null) {
                onScrollViewChangedListener.onInternalScrollChanged(i, i2, i3, i4);
            }
        }

        public void setOnScrollViewChangedListener(OnScrollViewChangedListener onScrollViewChangedListener) {
            this.onScrollViewChangedListener = onScrollViewChangedListener;
        }

        public InternalScrollView(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    public interface OnScrollViewChangedListener {
        void onInternalScrollChanged(int i, int i2, int i3, int i4);
    }

    public class ScalingRunnable implements Runnable {
        protected long mDuration;
        protected boolean mIsFinished = true;
        protected float mScale;
        protected long mStartTime;

        public ScalingRunnable() {
        }

        public void abortAnimation() {
            this.mIsFinished = true;
        }

        public boolean isFinished() {
            return this.mIsFinished;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (PullToZoomScrollViewEx.this.mZoomView == null || this.mIsFinished || this.mScale <= 1.0d) {
                return;
            }
            float f = this.mScale;
            float interpolation = f - ((f - 1.0f) * PullToZoomScrollViewEx.sInterpolator.getInterpolation((SystemClock.currentThreadTimeMillis() - this.mStartTime) / this.mDuration));
            ViewGroup.LayoutParams layoutParams = PullToZoomScrollViewEx.this.mHeaderContainer.getLayoutParams();
            String unused = PullToZoomScrollViewEx.TAG;
            StringBuilder sb = new StringBuilder();
            sb.append("ScalingRunnable --> f2 = ");
            sb.append(interpolation);
            if (interpolation <= 1.0f) {
                this.mIsFinished = true;
                return;
            }
            layoutParams.height = (int) (PullToZoomScrollViewEx.this.mHeaderHeight * interpolation);
            PullToZoomScrollViewEx.this.mHeaderContainer.setLayoutParams(layoutParams);
            if (PullToZoomScrollViewEx.this.isCustomHeaderHeight) {
                ViewGroup.LayoutParams layoutParams2 = PullToZoomScrollViewEx.this.mZoomView.getLayoutParams();
                layoutParams2.height = (int) (interpolation * PullToZoomScrollViewEx.this.mHeaderHeight);
                PullToZoomScrollViewEx.this.mZoomView.setLayoutParams(layoutParams2);
            }
            PullToZoomScrollViewEx.this.post(this);
        }

        public void startAnimation(long j) {
            if (PullToZoomScrollViewEx.this.mZoomView != null) {
                this.mStartTime = SystemClock.currentThreadTimeMillis();
                this.mDuration = j;
                this.mScale = PullToZoomScrollViewEx.this.mHeaderContainer.getBottom() / PullToZoomScrollViewEx.this.mHeaderHeight;
                this.mIsFinished = false;
                PullToZoomScrollViewEx.this.post(this);
            }
        }
    }

    public PullToZoomScrollViewEx(Context context) {
        this(context, null);
    }

    private void updateHeaderView() {
        FrameLayout frameLayout = this.mHeaderContainer;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
            View view = this.mZoomView;
            if (view != null) {
                this.mHeaderContainer.addView(view);
            }
            View view2 = this.mHeaderView;
            if (view2 != null) {
                this.mHeaderContainer.addView(view2);
            }
        }
    }

    @Override // com.ecloud.pulltozoomview.IPullToZoom
    public void handleStyledAttributes(TypedArray typedArray) {
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.mRootContainer = linearLayout;
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.mHeaderContainer = frameLayout;
        View view = this.mZoomView;
        if (view != null) {
            frameLayout.addView(view);
        }
        View view2 = this.mHeaderView;
        if (view2 != null) {
            this.mHeaderContainer.addView(view2);
        }
        int resourceId = typedArray.getResourceId(R.styleable.PullToZoomView_contentView, 0);
        if (resourceId > 0) {
            this.mContentView = LayoutInflater.from(getContext()).inflate(resourceId, (ViewGroup) null, false);
        }
        this.mRootContainer.addView(this.mHeaderContainer);
        View view3 = this.mContentView;
        if (view3 != null) {
            this.mRootContainer.addView(view3);
        }
        this.mRootContainer.setClipChildren(false);
        this.mHeaderContainer.setClipChildren(false);
        ((ScrollView) this.mRootView).addView(this.mRootContainer);
    }

    @Override // com.ecloud.pulltozoomview.PullToZoomBase
    public boolean isReadyForPullStart() {
        return ((ScrollView) this.mRootView).getScrollY() == 0;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.mHeaderHeight != 0 || this.mZoomView == null) {
            return;
        }
        this.mHeaderHeight = this.mHeaderContainer.getHeight();
    }

    @Override // com.ecloud.pulltozoomview.PullToZoomBase
    public void pullHeaderToZoom(int i) {
        StringBuilder sb = new StringBuilder();
        sb.append("pullHeaderToZoom --> newScrollValue = ");
        sb.append(i);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("pullHeaderToZoom --> mHeaderHeight = ");
        sb2.append(this.mHeaderHeight);
        ScalingRunnable scalingRunnable = this.mScalingRunnable;
        if (scalingRunnable != null && !scalingRunnable.isFinished()) {
            this.mScalingRunnable.abortAnimation();
        }
        ViewGroup.LayoutParams layoutParams = this.mHeaderContainer.getLayoutParams();
        layoutParams.height = Math.abs(i) + this.mHeaderHeight;
        this.mHeaderContainer.setLayoutParams(layoutParams);
        if (this.isCustomHeaderHeight) {
            ViewGroup.LayoutParams layoutParams2 = this.mZoomView.getLayoutParams();
            layoutParams2.height = Math.abs(i) + this.mHeaderHeight;
            this.mZoomView.setLayoutParams(layoutParams2);
        }
    }

    public void setHeaderLayoutParams(LinearLayout.LayoutParams layoutParams) {
        FrameLayout frameLayout = this.mHeaderContainer;
        if (frameLayout != null) {
            frameLayout.setLayoutParams(layoutParams);
            this.mHeaderHeight = layoutParams.height;
            this.isCustomHeaderHeight = true;
        }
    }

    @Override // com.ecloud.pulltozoomview.PullToZoomBase
    public void setHeaderView(View view) {
        if (view != null) {
            this.mHeaderView = view;
            updateHeaderView();
        }
    }

    public void setHeaderViewSize(int i, int i2) {
        FrameLayout frameLayout = this.mHeaderContainer;
        if (frameLayout != null) {
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new ViewGroup.LayoutParams(i, i2);
            }
            layoutParams.width = i;
            layoutParams.height = i2;
            this.mHeaderContainer.setLayoutParams(layoutParams);
            this.mHeaderHeight = i2;
            this.isCustomHeaderHeight = true;
        }
    }

    @Override // com.ecloud.pulltozoomview.PullToZoomBase
    public void setHideHeader(boolean z) {
        if (z == isHideHeader() || this.mHeaderContainer == null) {
            return;
        }
        super.setHideHeader(z);
        if (z) {
            this.mHeaderContainer.setVisibility(8);
        } else {
            this.mHeaderContainer.setVisibility(0);
        }
    }

    public void setScrollContentView(View view) {
        if (view != null) {
            View view2 = this.mContentView;
            if (view2 != null) {
                this.mRootContainer.removeView(view2);
            }
            this.mContentView = view;
            this.mRootContainer.addView(view);
        }
    }

    @Override // com.ecloud.pulltozoomview.PullToZoomBase
    public void setZoomView(View view) {
        if (view != null) {
            this.mZoomView = view;
            updateHeaderView();
        }
    }

    @Override // com.ecloud.pulltozoomview.PullToZoomBase
    public void smoothScrollToTop() {
        this.mScalingRunnable.startAnimation(200L);
    }

    public PullToZoomScrollViewEx(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.isCustomHeaderHeight = false;
        this.mScalingRunnable = new ScalingRunnable();
        ((InternalScrollView) this.mRootView).setOnScrollViewChangedListener(new OnScrollViewChangedListener() { // from class: com.ecloud.pulltozoomview.PullToZoomScrollViewEx.2
            @Override // com.ecloud.pulltozoomview.PullToZoomScrollViewEx.OnScrollViewChangedListener
            public void onInternalScrollChanged(int i, int i2, int i3, int i4) {
                if (PullToZoomScrollViewEx.this.isPullToZoomEnabled() && PullToZoomScrollViewEx.this.isParallax()) {
                    String unused = PullToZoomScrollViewEx.TAG;
                    StringBuilder sb = new StringBuilder();
                    sb.append("onScrollChanged --> getScrollY() = ");
                    sb.append(((ScrollView) PullToZoomScrollViewEx.this.mRootView).getScrollY());
                    float bottom = (PullToZoomScrollViewEx.this.mHeaderHeight - PullToZoomScrollViewEx.this.mHeaderContainer.getBottom()) + ((ScrollView) PullToZoomScrollViewEx.this.mRootView).getScrollY();
                    String unused2 = PullToZoomScrollViewEx.TAG;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("onScrollChanged --> f = ");
                    sb2.append(bottom);
                    if (bottom > 0.0f && bottom < PullToZoomScrollViewEx.this.mHeaderHeight) {
                        PullToZoomScrollViewEx.this.mHeaderContainer.scrollTo(0, -((int) (bottom * 0.65d)));
                    } else if (PullToZoomScrollViewEx.this.mHeaderContainer.getScrollY() != 0) {
                        PullToZoomScrollViewEx.this.mHeaderContainer.scrollTo(0, 0);
                    }
                }
            }
        });
    }

    @Override // com.ecloud.pulltozoomview.PullToZoomBase
    public ScrollView createRootView(Context context, AttributeSet attributeSet) {
        InternalScrollView internalScrollView = new InternalScrollView(context, attributeSet);
        internalScrollView.setId(R.id.scrollview);
        return internalScrollView;
    }
}
