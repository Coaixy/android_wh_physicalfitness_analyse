package com.zjwh.android_wh_physicalfitness.view.swapeback;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.ActivityOptions;
import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import androidx.annotation.NonNull;
import com.zjwh.android_wh_physicalfitness.view.swapeback.SwipeBackHelper;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class SwipeBackHelper {
    protected final int DIRECTION_HORIZONTAL;
    protected final int DIRECTION_NONE;
    protected final int DIRECTION_VERTICAL;
    private boolean isSwipeBackEnabled;
    private boolean isTranslucentCompleted;
    private final Activity mActivity;
    private Animator.AnimatorListener mAnimatorListener;
    private ValueAnimator.AnimatorUpdateListener mAnimatorUpdateListener;
    private int mCurTouchPointerId;
    private ViewGroup mDecorView;
    private int mDragDirection;
    protected final int mOrientation;
    private View mShadowView;
    protected float mStartX;
    protected float mStartY;
    private DecelerateAnimator mSwipeBackAnimator;
    private float mSwipeBackEnableDistance;
    private ViewGroup mSwipeBackView;
    protected final int mTouchSlop;
    private Object mTranslucentConversionListener;
    private Class mTranslucentConversionListenerClass;
    private VelocityTracker mVelocityTracker;

    public SwipeBackHelper(@NonNull Activity activity) {
        this(activity, activity);
    }

    private Animator.AnimatorListener getAnimatorListener() {
        if (this.mAnimatorListener == null) {
            this.mAnimatorListener = new AnimatorListenerAdapter() { // from class: com.zjwh.android_wh_physicalfitness.view.swapeback.SwipeBackHelper.1
                private boolean isAnimationCancel;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animation) {
                    this.isAnimationCancel = true;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animation) {
                    if (this.isAnimationCancel) {
                        return;
                    }
                    if (SwipeBackHelper.this.getSwipeBackView().getTranslationX() * 2.0f < SwipeBackHelper.this.getDecorView().getWidth()) {
                        SwipeBackHelper.this.onSwipeBackEvent(0);
                        SwipeBackHelper.this.convertFromTranslucent();
                    } else {
                        SwipeBackHelper.this.getShadowView().setVisibility(8);
                        SwipeBackHelper.this.getActivity().finish();
                        SwipeBackHelper.this.getActivity().overridePendingTransition(-1, -1);
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animation) {
                    this.isAnimationCancel = false;
                }
            };
        }
        return this.mAnimatorListener;
    }

    private ValueAnimator.AnimatorUpdateListener getAnimatorUpdateListener() {
        if (this.mAnimatorUpdateListener == null) {
            this.mAnimatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: yw0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    SwipeBackHelper.this.lambda$getAnimatorUpdateListener$1(valueAnimator);
                }
            };
        }
        return this.mAnimatorUpdateListener;
    }

    private Object getTranslucentConversionListener(Class translucentConversionListenerClass) {
        if (this.mTranslucentConversionListener == null && translucentConversionListenerClass != null) {
            this.mTranslucentConversionListener = Proxy.newProxyInstance(translucentConversionListenerClass.getClassLoader(), new Class[]{translucentConversionListenerClass}, new InvocationHandler() { // from class: zw0
                @Override // java.lang.reflect.InvocationHandler
                public final Object invoke(Object obj, Method method, Object[] objArr) {
                    Object lambda$getTranslucentConversionListener$0;
                    lambda$getTranslucentConversionListener$0 = SwipeBackHelper.this.lambda$getTranslucentConversionListener$0(obj, method, objArr);
                    return lambda$getTranslucentConversionListener$0;
                }
            });
        }
        return this.mTranslucentConversionListener;
    }

    private Class getTranslucentConversionListenerClass() {
        if (this.mTranslucentConversionListenerClass == null) {
            for (Class<?> cls : Activity.class.getDeclaredClasses()) {
                if (cls.getSimpleName().equals("TranslucentConversionListener")) {
                    this.mTranslucentConversionListenerClass = cls;
                    return cls;
                }
            }
        }
        return this.mTranslucentConversionListenerClass;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getAnimatorUpdateListener$1(ValueAnimator valueAnimator) {
        onSwipeBackEvent((int) (((Float) valueAnimator.getAnimatedValue()).floatValue() + 0.5f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$getTranslucentConversionListener$0(Object obj, Method method, Object[] objArr) throws Throwable {
        setTranslucentCompleted(true);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onSwipeBackEvent(int offsetX) {
        if (isTranslucentCompleted()) {
            int max = Math.max(0, Math.min(getDecorView().getWidth(), offsetX));
            float f = max;
            getSwipeBackView().setTranslationX(f);
            View shadowView = getShadowView();
            if (shadowView != null) {
                shadowView.setTranslationX(max - getSwipeBackView().getWidth());
                if (shadowView.getBackground() != null) {
                    shadowView.getBackground().setAlpha(Math.max(0, Math.min(255, (int) ((1.0f - ((f * 1.0f) / shadowView.getWidth())) * 255.0f))));
                }
                shadowView.setVisibility(max == 0 ? 8 : 0);
            }
        }
    }

    private void prepareSwipeViews() {
        this.mSwipeBackView = getSwipeBackView();
        this.mShadowView = getShadowView();
    }

    private void startSwipeBackAnimator(float offsetX, float velocityX) {
        float max = Math.max(0.0f, Math.min(getDecorView().getWidth(), offsetX));
        if (this.mSwipeBackAnimator == null) {
            DecelerateAnimator decelerateAnimator = new DecelerateAnimator(getActivity().getApplicationContext(), false);
            this.mSwipeBackAnimator = decelerateAnimator;
            decelerateAnimator.addListener(getAnimatorListener());
            this.mSwipeBackAnimator.addUpdateListener(getAnimatorUpdateListener());
        }
        this.mSwipeBackAnimator.setFlingFrictionRatio(9.0f);
        if (this.mOrientation == 2) {
            this.mSwipeBackAnimator.startAnimator(max, 0.0f, getDecorView().getWidth(), velocityX * 8.0f);
        } else {
            this.mSwipeBackAnimator.startAnimator(max, 0.0f, getDecorView().getWidth(), velocityX * 4.0f);
        }
    }

    public void HideInputSoft() {
        View findFocus = getDecorView().findFocus();
        if (findFocus == null) {
            findFocus = getActivity().getCurrentFocus();
        }
        if (findFocus instanceof EditText) {
            findFocus.clearFocus();
        }
        InputMethodManager inputMethodManager = (InputMethodManager) getActivity().getSystemService("input_method");
        if (inputMethodManager != null) {
            if (findFocus == null) {
                findFocus = getDecorView();
            }
            inputMethodManager.hideSoftInputFromWindow(findFocus.getWindowToken(), 0);
        }
    }

    public void convertFromTranslucent() {
        Activity activity = getActivity();
        if (activity.isTaskRoot()) {
            return;
        }
        try {
            Method declaredMethod = Activity.class.getDeclaredMethod("convertFromTranslucent", null);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(activity, null);
        } catch (Throwable unused) {
        }
    }

    public void convertToTranslucent() {
        Activity activity = getActivity();
        if (activity.isTaskRoot()) {
            return;
        }
        Class translucentConversionListenerClass = getTranslucentConversionListenerClass();
        Object translucentConversionListener = getTranslucentConversionListener(translucentConversionListenerClass);
        setTranslucentCompleted(translucentConversionListener == null);
        Object obj = null;
        try {
            try {
                Method declaredMethod = Activity.class.getDeclaredMethod("getActivityOptions", null);
                declaredMethod.setAccessible(true);
                obj = declaredMethod.invoke(activity, null);
            } catch (Throwable unused) {
                setTranslucentCompleted(true);
                return;
            }
        } catch (Exception unused2) {
        }
        Method declaredMethod2 = Activity.class.getDeclaredMethod("convertToTranslucent", translucentConversionListenerClass, ActivityOptions.class);
        declaredMethod2.setAccessible(true);
        declaredMethod2.invoke(activity, translucentConversionListener, obj);
    }

    public boolean dispatchTouchEvent(MotionEvent event) {
        if (isSwipeBackEnabled() && !getActivity().isTaskRoot()) {
            if (this.mVelocityTracker == null) {
                this.mVelocityTracker = VelocityTracker.obtain();
            }
            this.mVelocityTracker.addMovement(event);
            int actionIndex = event.getActionIndex();
            int actionMasked = event.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked == 2) {
                        int i = 0;
                        while (true) {
                            if (i >= event.getPointerCount()) {
                                break;
                            }
                            if (event.getPointerId(i) == this.mCurTouchPointerId) {
                                int i2 = this.mDragDirection;
                                if (i2 == 2) {
                                    onSwipeBackEvent((int) ((event.getX(i) - this.mStartX) + 0.5f));
                                    return true;
                                }
                                if (i2 == 0 && this.mStartX < this.mSwipeBackEnableDistance) {
                                    int resolveDragDirection = resolveDragDirection(event.getX(i), event.getY(i));
                                    this.mDragDirection = resolveDragDirection;
                                    if (resolveDragDirection == 2) {
                                        HideInputSoft();
                                        event.setAction(3);
                                    }
                                }
                            } else {
                                i++;
                            }
                        }
                    } else if (actionMasked != 3) {
                        if (actionMasked == 6 && this.mDragDirection == 2 && event.getPointerId(actionIndex) == this.mCurTouchPointerId) {
                            this.mVelocityTracker.clear();
                            int i3 = 0;
                            while (true) {
                                if (i3 >= event.getPointerCount()) {
                                    break;
                                }
                                int pointerId = event.getPointerId(i3);
                                if (pointerId != this.mCurTouchPointerId) {
                                    this.mStartX = event.getX(i3) - getSwipeBackView().getTranslationX();
                                    this.mStartY = event.getY(i3);
                                    this.mCurTouchPointerId = pointerId;
                                    break;
                                }
                                i3++;
                            }
                        }
                    }
                }
                if (this.mDragDirection == 2) {
                    this.mVelocityTracker.computeCurrentVelocity(1000);
                    startSwipeBackAnimator(event.getX(actionIndex) - this.mStartX, this.mVelocityTracker.getXVelocity());
                } else {
                    convertFromTranslucent();
                }
                VelocityTracker velocityTracker = this.mVelocityTracker;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.mVelocityTracker = null;
                }
            } else {
                this.mDragDirection = 0;
                this.mStartX = event.getX(actionIndex);
                this.mStartY = event.getY(actionIndex);
                this.mCurTouchPointerId = event.getPointerId(actionIndex);
                DecelerateAnimator decelerateAnimator = this.mSwipeBackAnimator;
                if (decelerateAnimator != null && decelerateAnimator.isStarted()) {
                    this.mSwipeBackAnimator.cancel();
                    this.mDragDirection = 2;
                    this.mStartX -= getSwipeBackView().getTranslationX();
                    return true;
                }
                if (this.mStartX < this.mSwipeBackEnableDistance) {
                    prepareSwipeViews();
                    convertToTranslucent();
                }
            }
        }
        return false;
    }

    public Activity getActivity() {
        return this.mActivity;
    }

    public ViewGroup getDecorView() {
        if (this.mDecorView == null) {
            this.mDecorView = (ViewGroup) getActivity().getWindow().getDecorView();
        }
        return this.mDecorView;
    }

    public View getShadowView() {
        if (this.mShadowView == null) {
            ShadowView shadowView = new ShadowView(getDecorView().getContext());
            this.mShadowView = shadowView;
            shadowView.setTranslationX(-getSwipeBackView().getWidth());
            ((ViewGroup) getSwipeBackView().getParent()).addView(this.mShadowView, new ViewGroup.LayoutParams(-1, -1));
        }
        return this.mShadowView;
    }

    public ViewGroup getSwipeBackView() {
        if (this.mSwipeBackView == null) {
            ViewParent viewParent = (ViewParent) getDecorView().findViewById(R.id.content);
            while (viewParent.getParent() != getDecorView()) {
                viewParent = viewParent.getParent();
            }
            ViewGroup viewGroup = (ViewGroup) viewParent;
            this.mSwipeBackView = viewGroup;
            viewGroup.setBackground(getDecorView().getBackground());
            getActivity().getWindow().setBackgroundDrawableResource(R.color.transparent);
        }
        return this.mSwipeBackView;
    }

    public boolean isSwipeBackEnabled() {
        return this.isSwipeBackEnabled;
    }

    public boolean isTranslucentCompleted() {
        return this.isTranslucentCompleted;
    }

    public void onTouchEvent(MotionEvent event) {
        if (!isSwipeBackEnabled() || getActivity().isTaskRoot() || this.mDragDirection != 0 || this.mStartX < this.mSwipeBackEnableDistance) {
            return;
        }
        int actionMasked = event.getActionMasked();
        if (actionMasked == 0) {
            prepareSwipeViews();
            convertToTranslucent();
        } else if (actionMasked != 2) {
            return;
        }
        for (int i = 0; i < event.getPointerCount(); i++) {
            if (event.getPointerId(i) == this.mCurTouchPointerId) {
                int resolveDragDirection = resolveDragDirection(event.getX(i), event.getY(i));
                this.mDragDirection = resolveDragDirection;
                if (resolveDragDirection == 2) {
                    HideInputSoft();
                    return;
                }
                return;
            }
        }
    }

    public int resolveDragDirection(float eventX, float eventY) {
        float abs = Math.abs(eventX - this.mStartX);
        float abs2 = Math.abs(eventY - this.mStartY);
        int i = this.mTouchSlop;
        if (abs < i && abs2 < i) {
            return 0;
        }
        if (abs <= abs2) {
            return 1;
        }
        this.mStartX = eventX;
        this.mStartY = eventY;
        return 2;
    }

    public void setSwipeBackEnableDistance(float distance) {
        this.mSwipeBackEnableDistance = distance;
    }

    public void setSwipeBackEnabled(boolean enabled) {
        this.isSwipeBackEnabled = enabled;
        if (enabled) {
            return;
        }
        onSwipeBackEvent(0);
    }

    public void setTranslucentCompleted(boolean completed) {
        this.isTranslucentCompleted = completed;
    }

    public SwipeBackHelper(@NonNull Context context, Activity activity) {
        this.DIRECTION_NONE = 0;
        this.DIRECTION_VERTICAL = 1;
        this.DIRECTION_HORIZONTAL = 2;
        this.mTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        this.mOrientation = context.getResources().getConfiguration().orientation;
        setSwipeBackEnabled(true);
        setSwipeBackEnableDistance(context.getResources().getDisplayMetrics().density * 20.0f);
        this.mActivity = activity;
    }
}
