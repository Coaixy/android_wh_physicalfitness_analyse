package com.zjwh.android_wh_physicalfitness.view.behavior;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.OverScroller;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.zjwh.android_wh_physicalfitness.view.behavior.FixAppBarLayoutBehavior;
import java.lang.reflect.Field;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class FixAppBarLayoutBehavior extends AppBarLayout.Behavior {
    private static final int TYPE_FLING = 1;
    private Class<?> aClass;
    private AppBarLayout appBarLayout;
    private AppBarStatusExpandListener changeListener;
    private boolean isCanPost;
    private boolean isCanScroll;
    private boolean isFlinging;
    private boolean isNeedHideAppBar;
    private boolean shouldBlockNestedScroll;
    private Timer timer;

    public interface AppBarStatusExpandListener {
        void onClose();

        void onExpand();
    }

    public FixAppBarLayoutBehavior() {
        this.isNeedHideAppBar = false;
        this.isCanScroll = true;
        this.isCanPost = true;
        this.aClass = getClass();
    }

    private Field getFlingRunnableField() throws NoSuchFieldException {
        Class<? super Object> superclass = this.aClass.getSuperclass();
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                Class<? super Object> superclass2 = superclass.getSuperclass().getSuperclass();
                if (superclass2 != null) {
                    return superclass2.getDeclaredField("flingRunnable");
                }
                return null;
            }
            Class<? super Object> superclass3 = superclass != null ? superclass.getSuperclass() : null;
            if (superclass3 != null) {
                return superclass3.getDeclaredField("mFlingRunnable");
            }
            return null;
        } catch (NoSuchFieldException e) {
            e.printStackTrace();
            return null;
        }
    }

    private Field getScrollerField() throws NoSuchFieldException {
        Class<? super Object> superclass = this.aClass.getSuperclass();
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                Class<? super Object> superclass2 = superclass.getSuperclass().getSuperclass();
                if (superclass2 != null) {
                    return superclass2.getDeclaredField("scroller");
                }
                return null;
            }
            Class<? super Object> superclass3 = superclass != null ? superclass.getSuperclass() : null;
            if (superclass3 != null) {
                return superclass3.getDeclaredField("mScroller");
            }
            return null;
        } catch (NoSuchFieldException e) {
            e.printStackTrace();
            return null;
        }
    }

    private void initAppBarListener(AppBarLayout appBarLayout) {
        if (this.appBarLayout == null && this.isNeedHideAppBar) {
            this.appBarLayout = appBarLayout;
            appBarLayout.addOnOffsetChangedListener(new AppBarLayout.OnOffsetChangedListener() { // from class: bo
                @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
                public final void onOffsetChanged(AppBarLayout appBarLayout2, int i) {
                    FixAppBarLayoutBehavior.this.lambda$initAppBarListener$0(appBarLayout2, i);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initAppBarListener$0(AppBarLayout appBarLayout, int i) {
        if (this.isCanScroll && Math.abs(i) == appBarLayout.getTotalScrollRange() && this.isCanPost) {
            this.isCanPost = false;
            this.isCanScroll = false;
            AppBarStatusExpandListener appBarStatusExpandListener = this.changeListener;
            if (appBarStatusExpandListener != null) {
                appBarStatusExpandListener.onClose();
            }
        }
    }

    private void stopAppbarLayoutFling(AppBarLayout appBarLayout) {
        try {
            Field flingRunnableField = getFlingRunnableField();
            if (flingRunnableField != null) {
                flingRunnableField.setAccessible(true);
                Runnable runnable = (Runnable) flingRunnableField.get(this);
                if (runnable != null) {
                    appBarLayout.removeCallbacks(runnable);
                    flingRunnableField.set(this, null);
                }
            }
            Field scrollerField = getScrollerField();
            if (scrollerField != null) {
                scrollerField.setAccessible(true);
                OverScroller overScroller = (OverScroller) scrollerField.get(this);
                if (overScroller == null || overScroller.isFinished()) {
                    return;
                }
                overScroller.abortAnimation();
            }
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        } catch (NoSuchFieldException e2) {
            e2.printStackTrace();
        }
    }

    public void resetScrollStatus() {
        if (!this.isNeedHideAppBar || this.isCanScroll) {
            return;
        }
        this.appBarLayout.setExpanded(true, true);
        restStatue();
        AppBarStatusExpandListener appBarStatusExpandListener = this.changeListener;
        if (appBarStatusExpandListener != null) {
            appBarStatusExpandListener.onExpand();
        }
        Timer timer = this.timer;
        if (timer != null) {
            timer.cancel();
        }
        Timer timer2 = new Timer();
        this.timer = timer2;
        timer2.schedule(new TimerTask() { // from class: com.zjwh.android_wh_physicalfitness.view.behavior.FixAppBarLayoutBehavior.1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                FixAppBarLayoutBehavior.this.isCanPost = true;
            }
        }, 500L);
    }

    public void restStatue() {
        this.isFlinging = false;
        this.shouldBlockNestedScroll = false;
        this.isCanScroll = true;
    }

    public void setAppBarStatusChangeListener(AppBarStatusExpandListener changeListener) {
        this.changeListener = changeListener;
    }

    public void setSupportClass(Class<?> supportClass) {
        this.aClass = supportClass;
    }

    @Override // com.google.android.material.appbar.AppBarLayout.Behavior, com.google.android.material.appbar.HeaderBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onInterceptTouchEvent(CoordinatorLayout parent, AppBarLayout child, MotionEvent ev) {
        initAppBarListener(child);
        this.shouldBlockNestedScroll = this.isFlinging;
        if (ev.getActionMasked() == 0) {
            stopAppbarLayoutFling(child);
        }
        return super.onInterceptTouchEvent(parent, (View) child, ev);
    }

    @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onNestedPreScroll(CoordinatorLayout coordinatorLayout, AppBarLayout child, View target, int dx, int dy, int[] consumed, int type) {
        if (type == 1) {
            this.isFlinging = true;
        }
        if (this.shouldBlockNestedScroll || !this.isCanScroll) {
            return;
        }
        super.onNestedPreScroll(coordinatorLayout, child, target, dx, dy, consumed, type);
    }

    @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onNestedScroll(CoordinatorLayout coordinatorLayout, @NonNull AppBarLayout child, View target, int dxConsumed, int dyConsumed, int dxUnconsumed, int dyUnconsumed, int type, int[] consumed) {
        if (this.shouldBlockNestedScroll || !this.isCanScroll) {
            return;
        }
        super.onNestedScroll(coordinatorLayout, child, target, dxConsumed, dyConsumed, dxUnconsumed, dyUnconsumed, type, consumed);
    }

    @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onStartNestedScroll(CoordinatorLayout parent, AppBarLayout child, View directTargetChild, View target, int nestedScrollAxes, int type) {
        initAppBarListener(child);
        stopAppbarLayoutFling(child);
        return super.onStartNestedScroll(parent, child, directTargetChild, target, nestedScrollAxes, type);
    }

    @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onStopNestedScroll(CoordinatorLayout coordinatorLayout, AppBarLayout abl, View target, int type) {
        super.onStopNestedScroll(coordinatorLayout, abl, target, type);
        this.isFlinging = false;
        this.shouldBlockNestedScroll = false;
    }

    public FixAppBarLayoutBehavior(boolean isNeedHideAppBar) {
        this.isNeedHideAppBar = false;
        this.isCanScroll = true;
        this.isCanPost = true;
        this.aClass = getClass();
        this.isNeedHideAppBar = isNeedHideAppBar;
    }

    public FixAppBarLayoutBehavior(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.isNeedHideAppBar = false;
        this.isCanScroll = true;
        this.isCanPost = true;
        this.aClass = getClass();
    }
}
