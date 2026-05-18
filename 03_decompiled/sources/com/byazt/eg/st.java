package com.byazt.eg;

import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import com.byakv.z.SoftDecTool;
import com.byazt.hd.ax;
import java.lang.reflect.Field;
import java.util.HashSet;
import java.util.Set;

@com.byazt.od.st(st = {0, 1, 154, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st extends View.AccessibilityDelegate {
    public static Field ix;
    public View mi;
    public View.AccessibilityDelegate re;
    public static st st = new st(null, null);
    public static int l = 0;
    public static String k = "";
    public static Set<Integer> eb = new HashSet();

    static {
        ix = null;
        if (Build.VERSION.SDK_INT < 29) {
            try {
                Field declaredField = Class.forName("android.view.View").getDeclaredField("mAccessibilityDelegate");
                declaredField.setAccessible(true);
                ix = declaredField;
            } catch (Throwable th) {
                ax.st(th);
            }
        }
    }

    public st(View.AccessibilityDelegate accessibilityDelegate, View view) {
        this.re = accessibilityDelegate;
        this.mi = view;
        SoftDecTool.h = true;
    }

    public static void st(View view) {
        View.AccessibilityDelegate accessibilityDelegate;
        if (eb.contains(Integer.valueOf(view.hashCode()))) {
            return;
        }
        boolean z = true;
        if (Build.VERSION.SDK_INT >= 29) {
            accessibilityDelegate = view.getAccessibilityDelegate();
        } else {
            try {
                Field field = ix;
                if (field != null) {
                    accessibilityDelegate = (View.AccessibilityDelegate) field.get(view);
                }
            } catch (Throwable th) {
                ax.st(th);
            }
            z = false;
            accessibilityDelegate = null;
        }
        if (!(accessibilityDelegate instanceof st) && z) {
            view.setAccessibilityDelegate(new st(accessibilityDelegate, view));
            eb.add(Integer.valueOf(view.hashCode()));
        }
    }

    @Override // android.view.View.AccessibilityDelegate
    public void addExtraDataToAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
        l = hashCode();
        k = String.valueOf(this.re);
        view.setAccessibilityDelegate(this.re);
        try {
            View.AccessibilityDelegate accessibilityDelegate = this.re;
            if (accessibilityDelegate != null) {
                accessibilityDelegate.addExtraDataToAccessibilityNodeInfo(view, accessibilityNodeInfo, str, bundle);
            } else {
                super.addExtraDataToAccessibilityNodeInfo(view, accessibilityNodeInfo, str, bundle);
            }
        } catch (Throwable th) {
            ax.st(th);
        }
        view.setAccessibilityDelegate(this);
    }

    @Override // android.view.View.AccessibilityDelegate
    public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        l = hashCode();
        k = String.valueOf(this.re);
        view.setAccessibilityDelegate(this.re);
        view.setAccessibilityDelegate(this.re);
        View.AccessibilityDelegate accessibilityDelegate = this.re;
        boolean dispatchPopulateAccessibilityEvent = accessibilityDelegate != null ? accessibilityDelegate.dispatchPopulateAccessibilityEvent(view, accessibilityEvent) : super.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
        view.setAccessibilityDelegate(this);
        return dispatchPopulateAccessibilityEvent;
    }

    @Override // android.view.View.AccessibilityDelegate
    public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        l = hashCode();
        k = String.valueOf(this.re);
        view.setAccessibilityDelegate(this.re);
        try {
            View.AccessibilityDelegate accessibilityDelegate = this.re;
            if (accessibilityDelegate != null) {
                accessibilityDelegate.onInitializeAccessibilityEvent(view, accessibilityEvent);
            } else {
                super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            }
        } catch (Throwable th) {
            ax.st(th);
        }
        view.setAccessibilityDelegate(this);
    }

    @Override // android.view.View.AccessibilityDelegate
    public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
        SoftDecTool.f = true;
        l = hashCode();
        k = String.valueOf(this.re);
        view.setAccessibilityDelegate(this.re);
        try {
            View.AccessibilityDelegate accessibilityDelegate = this.re;
            if (accessibilityDelegate != null) {
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            } else {
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            }
        } catch (Throwable th) {
            ax.st(th);
        }
        view.setAccessibilityDelegate(this);
    }

    @Override // android.view.View.AccessibilityDelegate
    public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        l = hashCode();
        k = String.valueOf(this.re);
        if (st()) {
            return;
        }
        view.setAccessibilityDelegate(this.re);
        try {
            View.AccessibilityDelegate accessibilityDelegate = this.re;
            if (accessibilityDelegate != null) {
                accessibilityDelegate.onPopulateAccessibilityEvent(view, accessibilityEvent);
            } else {
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
            }
        } catch (Throwable th) {
            ax.st(th);
        }
        view.setAccessibilityDelegate(this);
    }

    @Override // android.view.View.AccessibilityDelegate
    public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        l = hashCode();
        k = String.valueOf(this.re);
        viewGroup.setAccessibilityDelegate(this.re);
        View.AccessibilityDelegate accessibilityDelegate = this.re;
        boolean onRequestSendAccessibilityEvent = accessibilityDelegate != null ? accessibilityDelegate.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent) : super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
        viewGroup.setAccessibilityDelegate(this);
        return onRequestSendAccessibilityEvent;
    }

    @Override // android.view.View.AccessibilityDelegate
    public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        l = hashCode();
        k = String.valueOf(this.re);
        SoftDecTool.f3784a = true;
        view.setAccessibilityDelegate(this.re);
        View.AccessibilityDelegate accessibilityDelegate = this.re;
        boolean performAccessibilityAction = accessibilityDelegate != null ? accessibilityDelegate.performAccessibilityAction(view, i, bundle) : super.performAccessibilityAction(view, i, bundle);
        view.setAccessibilityDelegate(this);
        return performAccessibilityAction;
    }

    @Override // android.view.View.AccessibilityDelegate
    public void sendAccessibilityEvent(View view, int i) {
        l = hashCode();
        k = String.valueOf(this.re);
        view.setAccessibilityDelegate(this.re);
        try {
            View.AccessibilityDelegate accessibilityDelegate = this.re;
            if (accessibilityDelegate != null) {
                accessibilityDelegate.sendAccessibilityEvent(view, i);
            } else {
                super.sendAccessibilityEvent(view, i);
            }
        } catch (Throwable th) {
            ax.st(th);
        }
        view.setAccessibilityDelegate(this);
    }

    @Override // android.view.View.AccessibilityDelegate
    public void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
        l = hashCode();
        k = String.valueOf(this.re);
        view.setAccessibilityDelegate(this.re);
        try {
            View.AccessibilityDelegate accessibilityDelegate = this.re;
            if (accessibilityDelegate != null) {
                accessibilityDelegate.sendAccessibilityEventUnchecked(view, accessibilityEvent);
            } else {
                super.sendAccessibilityEventUnchecked(view, accessibilityEvent);
            }
        } catch (Throwable th) {
            ax.st(th);
        }
        view.setAccessibilityDelegate(this);
    }

    public boolean st() {
        StackTraceElement stackTraceElement;
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        if (stackTrace.length < 4 || (stackTraceElement = stackTrace[3]) == null) {
            return false;
        }
        for (int i = 4; i < stackTrace.length; i++) {
            if (stackTrace[i] != null && stackTraceElement.getMethodName().equals(stackTrace[i].getMethodName()) && stackTraceElement.getClassName().equals(stackTrace[i].getClassName())) {
                return true;
            }
        }
        return false;
    }
}
