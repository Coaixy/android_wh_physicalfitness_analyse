package com.opos.mobad.d.c;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class e {
    private static int a(View view, ViewGroup viewGroup) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            if (viewGroup.getChildAt(i) == view) {
                return i;
            }
        }
        return 0;
    }

    public static int b(View view) {
        int i;
        try {
            i = (int) e(view);
        } catch (Exception e) {
            com.opos.cmn.an.f.a.d("ViewUtils", "getViewCoveredRatio()", e);
            i = -1;
        }
        com.opos.cmn.an.f.a.b("ViewUtils", "getViewCoveredRatio()=" + i);
        return i;
    }

    public static int c(View view) {
        if (view != null && view.getVisibility() == 0 && view.isShown()) {
            return f(view) ? 2 : 1;
        }
        return 0;
    }

    public static float d(View view) {
        float f;
        long currentTimeMillis = System.currentTimeMillis();
        int i = 0;
        if (view != null) {
            f = view.getAlpha();
            while ((view.getParent() instanceof ViewGroup) && i < 15) {
                view = (ViewGroup) view.getParent();
                float alpha = view.getAlpha();
                if (alpha < f) {
                    f = alpha;
                }
                i++;
            }
        } else {
            f = -1.0f;
        }
        com.opos.cmn.an.f.a.b("ViewUtils", "getViewAlpha,alpha=" + f + ",level=" + i + ",cost time=" + (System.currentTimeMillis() - currentTimeMillis));
        return f;
    }

    private static float e(View view) {
        float f = 0.0f;
        if (view != null && view.getVisibility() == 0) {
            View view2 = view;
            int i = 0;
            while ((view2.getParent() instanceof ViewGroup) && i < 15) {
                ViewGroup viewGroup = (ViewGroup) view2.getParent();
                if (viewGroup.getVisibility() != 0) {
                    return f;
                }
                for (int a2 = a(view2, viewGroup) + 1; a2 < viewGroup.getChildCount(); a2++) {
                    View childAt = viewGroup.getChildAt(a2);
                    if (!(childAt instanceof com.opos.mobad.d.e.a) && childAt.getVisibility() == 0) {
                        int[] iArr = new int[2];
                        childAt.getLocationInWindow(iArr);
                        int i2 = iArr[0];
                        Rect rect = new Rect(i2, iArr[1], childAt.getWidth() + i2, iArr[1] + childAt.getHeight());
                        int[] iArr2 = new int[2];
                        view.getLocationInWindow(iArr2);
                        int i3 = iArr2[0];
                        if (rect.intersect(new Rect(i3, iArr2[1], view.getWidth() + i3, iArr2[1] + view.getHeight()))) {
                            long abs = Math.abs(rect.bottom - rect.top) * Math.abs(rect.left - rect.right);
                            long abs2 = Math.abs(r7.bottom - r7.top) * Math.abs(r7.left - r7.right);
                            if (abs2 > 0 && abs > 0) {
                                f = Math.max(f, ((abs * 1.0f) / abs2) * 100.0f);
                            }
                            com.opos.cmn.an.f.a.b("ViewUtils", "getViewCoveredRatio() intersectArea=" + abs + ", totalArea=" + abs2 + ", ratio=" + f);
                        }
                    }
                }
                i++;
                view2 = viewGroup;
            }
        }
        return f;
    }

    private static boolean f(View view) {
        Rect rect = new Rect();
        boolean globalVisibleRect = view.getGlobalVisibleRect(rect);
        boolean z = rect.bottom - rect.top >= view.getMeasuredHeight();
        boolean z2 = rect.right - rect.left >= view.getMeasuredWidth();
        if (!globalVisibleRect || !z || !z2) {
            return true;
        }
        View view2 = view;
        while (view2.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view2.getParent();
            if (viewGroup.getVisibility() != 0) {
                return true;
            }
            for (int a2 = a(view2, viewGroup) + 1; a2 < viewGroup.getChildCount(); a2++) {
                Rect rect2 = new Rect();
                view.getGlobalVisibleRect(rect2);
                View childAt = viewGroup.getChildAt(a2);
                Rect rect3 = new Rect();
                childAt.getGlobalVisibleRect(rect3);
                if (Rect.intersects(rect2, rect3)) {
                    return true;
                }
            }
            view2 = viewGroup;
        }
        return false;
    }

    public static void a(View view, Drawable drawable) {
        if (view == null || drawable == null) {
            return;
        }
        view.setBackground(drawable);
    }

    public static boolean a(Context context, View view) {
        if (view != null) {
            return a(view);
        }
        if (context == null) {
            return false;
        }
        return com.opos.cmn.an.h.a.a.b(context);
    }

    public static boolean a(View view) {
        return view != null && view.getWindowVisibility() == 0;
    }
}
