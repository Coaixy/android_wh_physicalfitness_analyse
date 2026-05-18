package com.zjwh.android_wh_physicalfitness.utils;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Typeface;
import android.os.Build;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import androidx.interpolator.view.animation.FastOutLinearInInterpolator;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import org.xutils.common.util.DensityUtil;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class ViewUtils {
    private static final int ANIM_STATE_HIDING = 1;
    private static final int ANIM_STATE_NONE = 0;
    private static final int ANIM_STATE_SHOWING = 2;
    private static final int SHOW_HIDE_ANIM_DURATION = 200;
    private static int mAnimState;

    public static int dip2Px(float dip, Context context) {
        return (int) ((dip * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static void fixTopOffset(Context context, View view) {
        ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) view.getLayoutParams())).topMargin += StatusBarUtil.getStatusBarHeight(context);
    }

    public static void floatHide(final View view) {
        if (isOrWillBeHidden(view)) {
            return;
        }
        view.animate().cancel();
        if (!shouldAnimateVisibilityChange(view)) {
            view.setVisibility(8);
        } else {
            mAnimState = 1;
            view.animate().scaleX(0.0f).scaleY(0.0f).alpha(0.0f).setDuration(200L).setInterpolator(new FastOutLinearInInterpolator()).setListener(new AnimatorListenerAdapter() { // from class: com.zjwh.android_wh_physicalfitness.utils.ViewUtils.1
                private boolean mCancelled;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animation) {
                    this.mCancelled = true;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animation) {
                    ViewUtils.mAnimState = 0;
                    if (this.mCancelled) {
                        return;
                    }
                    view.setVisibility(8);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animation) {
                    view.setVisibility(0);
                    this.mCancelled = false;
                }
            });
        }
    }

    public static void floatShow(final View view) {
        if (isOrWillBeShown(view)) {
            return;
        }
        view.animate().cancel();
        if (!shouldAnimateVisibilityChange(view)) {
            view.setVisibility(0);
            view.setAlpha(1.0f);
            view.setScaleY(1.0f);
            view.setScaleX(1.0f);
            return;
        }
        mAnimState = 2;
        if (view.getVisibility() != 0) {
            view.setAlpha(0.0f);
            view.setScaleY(0.0f);
            view.setScaleX(0.0f);
        }
        view.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(200L).setInterpolator(new FastOutSlowInInterpolator()).setListener(new AnimatorListenerAdapter() { // from class: com.zjwh.android_wh_physicalfitness.utils.ViewUtils.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                ViewUtils.mAnimState = 0;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
                view.setVisibility(0);
            }
        });
    }

    public static int getNavigationBarHeight(Resources resources) {
        return resources.getDimensionPixelSize(resources.getIdentifier("navigation_bar_height", "dimen", "android"));
    }

    public static void hapticFeedback(View view) {
        view.performHapticFeedback(0, 2);
    }

    public static boolean isNavigationBarShow(Activity activity) {
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        Point point = new Point();
        Point point2 = new Point();
        defaultDisplay.getSize(point);
        defaultDisplay.getRealSize(point2);
        return Build.MANUFACTURER.startsWith("Xiaomi") ? (point2.y == point.y || Utils.isMiUiFullMode(activity)) ? false : true : point2.y != point.y;
    }

    private static boolean isOrWillBeHidden(View view) {
        return view.getVisibility() == 0 ? mAnimState == 1 : mAnimState != 2;
    }

    private static boolean isOrWillBeShown(View view) {
        return view.getVisibility() != 0 ? mAnimState == 2 : mAnimState != 1;
    }

    public static void popWindowShow(PopupWindow window, View parent) {
        if (!SdkVersionUtil.greaterOrEqualN()) {
            window.showAsDropDown(parent);
            return;
        }
        int[] iArr = new int[2];
        parent.getLocationOnScreen(iArr);
        int height = iArr[1] + parent.getHeight();
        window.setHeight((DensityUtil.getScreenHeight() - height) + (!isNavigationBarShow(Utils.scanForActivity(parent.getContext())) ? getNavigationBarHeight(parent.getResources()) : 0));
        window.showAtLocation(parent, 0, 0, height);
    }

    public static void setDinConBold(TextView textView) {
        if (textView != null) {
            textView.setTypeface(Typeface.createFromAsset(textView.getContext().getAssets(), "fonts/DinConBold.ttf"));
        }
    }

    public static void setDinConBoldText(String text, TextView textView) {
        if (textView != null) {
            setDinConBold(textView);
            textView.setText(text);
        }
    }

    private static boolean shouldAnimateVisibilityChange(View view) {
        return ViewCompat.isLaidOut(view) && !view.isInEditMode();
    }
}
