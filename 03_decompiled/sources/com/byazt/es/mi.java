package com.byazt.es;

import android.R;
import android.content.Context;
import android.util.TypedValue;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.byazt.hd.ax;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

@com.byazt.od.st(st = {0, 1, 1395, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class mi {
    public static boolean eb;
    public static Method ix;
    public static Field k;
    public static boolean l;
    public static Field st;

    public static boolean dm(View view) {
        return view.isAttachedToWindow();
    }

    public static int eb(View view) {
        return view.getMinimumHeight();
    }

    public static float ix(ViewConfiguration viewConfiguration, Context context) {
        return viewConfiguration.getScaledVerticalScrollFactor();
    }

    public static int k(View view) {
        return view.getMinimumWidth();
    }

    private static float l(ViewConfiguration viewConfiguration, Context context) {
        if (ix != null) {
            try {
                return ((Integer) r0.invoke(viewConfiguration, null)).intValue();
            } catch (Exception unused) {
                ax.st("ViewConfigCompat", "Could not find method getScaledScrollFactor() on ViewConfiguration");
            }
        }
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
            return typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return 0.0f;
    }

    public static int lg(View view) {
        return view.getImportantForAutofill();
    }

    public static void m(View view) {
        view.stopNestedScroll();
    }

    public static Display mi(View view) {
        return view.getDisplay();
    }

    public static boolean re(View view) {
        return view.hasTransientState();
    }

    public static int st(View view) {
        return view.getLayoutDirection();
    }

    public static int ix(View view) {
        return view.getImportantForAccessibility();
    }

    public static void st(View view, Runnable runnable) {
        view.postOnAnimation(runnable);
    }

    public static void ix(View view, int i) {
        view.setImportantForAutofill(i);
    }

    public static void st(View view, Runnable runnable, long j) {
        view.postOnAnimationDelayed(runnable, j);
    }

    public static float st(ViewConfiguration viewConfiguration, Context context) {
        return viewConfiguration.getScaledHorizontalScrollFactor();
    }

    public static void st(View view, int i) {
        view.setImportantForAccessibility(i);
    }

    public static void l(View view) {
        view.postInvalidateOnAnimation();
    }

    public static boolean st(MotionEvent motionEvent, int i) {
        return (motionEvent.getSource() & i) == i;
    }
}
