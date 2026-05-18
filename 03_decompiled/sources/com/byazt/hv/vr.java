package com.byazt.hv;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import com.byazt.iv.tp;

@com.byazt.od.st(st = {0, 1, 26, 188})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class vr {
    private static boolean ix(View view, int i) {
        return view.getWidth() >= l(view, i) && view.getHeight() >= k(view, i);
    }

    private static int k(View view, int i) {
        if (i == 3) {
            return tp.eb(view.getContext().getApplicationContext()) / 2;
        }
        return 20;
    }

    private static boolean l(View view) {
        return view != null && view.isShown();
    }

    public static String st(int i) {
        switch (i) {
            case 1:
                return "view不可见";
            case 2:
            case 5:
            default:
                return "";
            case 3:
                return "view可见区域比例不够";
            case 4:
                return "屏幕关闭";
            case 6:
                return "view可见宽高不够";
            case 7:
                return "show检测发生崩溃";
            case 8:
                return "设置为了不需要检测";
            case 9:
                return "没有在检测";
            case 10:
                return "没有在检测，已show";
        }
    }

    private static int l(View view, int i) {
        if (i == 3) {
            return (int) (tp.k(view.getContext().getApplicationContext()) * 0.7d);
        }
        return 20;
    }

    public static boolean ix(View view, int i, int i2) {
        return st(view, i, i2) == 0;
    }

    public static float ix(View view) {
        if (view != null) {
            try {
                if (view.getVisibility() == 0 && view.getParent() != null) {
                    if (!view.getGlobalVisibleRect(new Rect()) && (!jf.ix().oj() || !st(view, new Rect(), (Point) null))) {
                        return -1.0f;
                    }
                    long height = r1.height() * r1.width();
                    long height2 = view.getHeight() * view.getWidth();
                    if (height2 <= 0) {
                        return -1.0f;
                    }
                    return height / height2;
                }
            } catch (Throwable unused) {
            }
        }
        return -1.0f;
    }

    private static boolean st(View view, int i) {
        float ix = ix(view);
        return ix > 0.0f && ix >= ((float) i) / 100.0f;
    }

    public static boolean st(View view, Rect rect, Point point) {
        if (view == null) {
            return false;
        }
        int right = view.getRight() - view.getLeft();
        int bottom = view.getBottom() - view.getTop();
        if (right <= 0 || bottom <= 0) {
            return false;
        }
        rect.set(0, 0, right, bottom);
        if (point != null) {
            point.set(-view.getScrollX(), -view.getScrollY());
        }
        return view.getParent() == null || view.getParent().getChildVisibleRect(view, rect, point);
    }

    public static int st(View view, int i, int i2) throws Throwable {
        if (!com.byazt.iv.sl.st()) {
            return 4;
        }
        if (!l(view)) {
            return 1;
        }
        if (ix(view, i2)) {
            return !st(view, i) ? 3 : 0;
        }
        return 6;
    }

    public static boolean st(View view) {
        if (view != null && view.getVisibility() == 0 && view.getParent() != null && view.isShown() && view.getGlobalVisibleRect(new Rect())) {
            return st(view, 20);
        }
        return false;
    }
}
