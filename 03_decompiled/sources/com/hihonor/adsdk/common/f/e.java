package com.hihonor.adsdk.common.f;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.view.TouchDelegate;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class e {
    private static final String hnadsa = "e";
    private static Method hnadsb;

    public class a implements Runnable {
        final /* synthetic */ View hnadsd;
        final /* synthetic */ int hnadse;
        final /* synthetic */ int hnadsf;
        final /* synthetic */ int hnadsg;
        final /* synthetic */ int hnadsh;
        final /* synthetic */ View hnadsi;

        public a(View view, int i, int i2, int i3, int i4, View view2) {
            this.hnadsd = view;
            this.hnadse = i;
            this.hnadsf = i2;
            this.hnadsg = i3;
            this.hnadsh = i4;
            this.hnadsi = view2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Rect rect = new Rect();
            this.hnadsd.getHitRect(rect);
            rect.left -= this.hnadse;
            rect.top -= this.hnadsf;
            rect.right += this.hnadsg;
            rect.bottom += this.hnadsh;
            this.hnadsi.setTouchDelegate(new TouchDelegate(rect, this.hnadsd));
        }
    }

    public static class b implements View.OnClickListener {
        private View.OnClickListener hnadsa;

        public void hnadsa(View.OnClickListener onClickListener) {
            this.hnadsa = onClickListener;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            com.hihonor.adsdk.common.b.b.hnadsc(e.hnadsa, "ProxyClickListener#call proxy onClick method", new Object[0]);
            View.OnClickListener onClickListener = this.hnadsa;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }

        public View.OnClickListener hnadsa() {
            return this.hnadsa;
        }
    }

    private static Object hnadsb(@NonNull View view) throws InvocationTargetException, IllegalAccessException, NoSuchMethodException {
        Method method = hnadsb;
        if (method == null) {
            method = View.class.getDeclaredMethod("getListenerInfo", null);
            hnadsb = method;
        }
        method.setAccessible(true);
        return method.invoke(view, null);
    }

    public static boolean hnadsc(View view) {
        return hnadsa(view) instanceof b;
    }

    private static Object hnadsa(@NonNull Object obj) throws NoSuchFieldException, IllegalAccessException {
        Field declaredField = obj.getClass().getDeclaredField("mOnClickListener");
        declaredField.setAccessible(true);
        return declaredField.get(obj);
    }

    @SuppressLint({"DiscouragedPrivateApi", "PrivateApi"})
    public static void hnadsa(View view, @NonNull b bVar) {
        if (view == null) {
            com.hihonor.adsdk.common.b.b.hnadse(hnadsa, "setOnClickListener target is null", new Object[0]);
            return;
        }
        try {
            Object hnadsb2 = hnadsb(view);
            if (hnadsb2 == null) {
                com.hihonor.adsdk.common.b.b.hnadse(hnadsa, "setOnClickListener Proxy click listener ex! listenerInfo get value is null", new Object[0]);
                return;
            }
            Object hnadsa2 = hnadsa(hnadsb2);
            if (hnadsa2 == null) {
                view.setOnClickListener(bVar);
                com.hihonor.adsdk.common.b.b.hnadse(hnadsa, "Get target view click listener is null. Will set proxy click listener in target.", new Object[0]);
            } else {
                bVar.hnadsa((View.OnClickListener) hnadsa2);
                view.setOnClickListener(bVar);
            }
        } catch (Exception e) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, "setOnClickListener, Proxy click listener ex!, Exception: " + e.getMessage(), new Object[0]);
        }
    }

    @Nullable
    @SuppressLint({"PrivateApi"})
    public static View.OnClickListener hnadsa(View view) {
        if (view == null) {
            com.hihonor.adsdk.common.b.b.hnadse(hnadsa, "getClickListener target is null", new Object[0]);
            return null;
        }
        try {
            Object hnadsb2 = hnadsb(view);
            if (hnadsb2 == null) {
                com.hihonor.adsdk.common.b.b.hnadse(hnadsa, "getClickListener Proxy click listener ex! listenerInfo get value is null", new Object[0]);
                return null;
            }
            Object hnadsa2 = hnadsa(hnadsb2);
            if (hnadsa2 instanceof View.OnClickListener) {
                return (View.OnClickListener) hnadsa2;
            }
            return null;
        } catch (Exception e) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, "getClickListener, Proxy click listener ex!, Exception: " + e.getMessage(), new Object[0]);
            return null;
        }
    }

    public static void hnadsa(View view, int i) {
        hnadsa(view, i, i, i, i);
    }

    public static void hnadsa(View view, int i, int i2, int i3, int i4) {
        if (view == null) {
            return;
        }
        Object parent = view.getParent();
        if (parent instanceof View) {
            View view2 = (View) parent;
            view2.post(new a(view, i, i2, i3, i4, view2));
        }
    }
}
