package com.miui.zeus.mimo.sdk;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class l8 extends FrameLayout implements DialogInterface {
    public static final String h = "l8";

    /* renamed from: a, reason: collision with root package name */
    public PopupWindow f6792a;
    public Context b;
    public View c;
    public c d;
    public int e;
    public int f;
    public int g;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                PopupWindow popupWindow = l8.this.f6792a;
                if (popupWindow == null || !popupWindow.isShowing()) {
                    return;
                }
                l8.this.f6792a.dismiss();
            } catch (Exception e) {
                m.b(l8.h, ijiami_1011.s.s.s.d(new byte[]{5, 12, 71, 93, 90, Ascii.ETB, Ascii.DC2, 69, 87, 16, 13, 70}, "ae403d"), e);
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                l8.this.dismiss();
                l8.this.removeAllViews();
            } catch (Exception unused) {
            }
        }
    }

    public interface c {
    }

    public l8(Context context) {
        super(context);
        a(context);
    }

    public final void a(Context context) {
        int identifier;
        this.b = context;
        if (w8.c <= 0) {
            synchronized (w8.class) {
                try {
                    if (w8.c == 0 && (identifier = context.getResources().getIdentifier(ijiami_1011.s.s.s.d(new byte[]{SignedBytes.MAX_POWER_OF_TWO, 69, 4, 68, 71, 71, 62, 7, 83, 66, 104, 14, 86, 88, 2, 88, 70}, "31e024"), ijiami_1011.s.s.s.d(new byte[]{0, 12, 11, 7, 86}, "defb8c"), ijiami_1011.s.s.s.d(new byte[]{3, 91, 0, 67, 86, 12, 5}, "b5d19e"))) > 0) {
                        w8.c = context.getResources().getDimensionPixelSize(identifier);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.e = w8.c;
        this.f = w8.b(context);
        int c2 = w8.c(context);
        this.g = c2;
        Context context2 = this.b;
        int i = c2 + this.e + this.f;
        PopupWindow popupWindow = this.c != null ? new PopupWindow(this.c, -1, i) : new PopupWindow(context2);
        popupWindow.setHeight(i);
        popupWindow.setWidth(-1);
        popupWindow.setTouchable(true);
        popupWindow.setOutsideTouchable(true);
        popupWindow.setContentView(this);
        popupWindow.setClippingEnabled(false);
        popupWindow.setFocusable(true);
        popupWindow.getBackground().getPadding(new Rect());
        popupWindow.setBackgroundDrawable(new ColorDrawable(0));
        try {
            Class.forName(PopupWindow.class.getName()).getDeclaredMethod(ijiami_1011.s.s.s.d(new byte[]{67, 87, 65, 103, 12, 11, 5, 10, 69, 124, 86, Ascii.US, 95, 71, 65, 100, Ascii.FS, Ascii.NAK, 4}, "0250ee"), Integer.TYPE).invoke(popupWindow, 1999);
        } catch (Exception e) {
            m.b(h, ijiami_1011.s.s.s.d(new byte[]{67, 93, Ascii.DC2, 111, 15, 86, 5, 10, 69, 100, 78, Ascii.SYN, 85, Ascii.CAN, 3, Ascii.CAN, 92, Ascii.CAN}, "08f8f8"), e);
        }
        this.f6792a = popupWindow;
    }

    @Override // android.content.DialogInterface
    public void cancel() {
        o8.d(new b());
    }

    @Override // android.content.DialogInterface
    public void dismiss() {
        o8.d(new a());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        try {
            c cVar = this.d;
            if (cVar != null) {
                ((f0) cVar).f6694a.onAdShow();
            }
        } catch (Exception e) {
            m.b(h, ijiami_1011.s.s.s.d(new byte[]{91, 13, 36, Ascii.DC2, 17, 89, 2, 13, 87, 84, 99, 9, 99, 10, 11, 2, 10, 79, 65, 0, Ascii.DC2, 10, Ascii.ETB}, "4cefe8"), e);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        d0 d0Var;
        super.onDetachedFromWindow();
        try {
            c cVar = this.d;
            if (cVar == null || (d0Var = ((f0) cVar).f6694a.c) == null) {
                return;
            }
            d0Var.onAdClosed();
        } catch (Exception e) {
            m.b(h, ijiami_1011.s.s.s.d(new byte[]{89, 92, 114, 1, 68, 3, 2, 13, 87, 84, 113, Ascii.DC4, 89, 95, 97, 13, 94, 6, 14, Ascii.DC2, Ascii.DC2, 85, Ascii.ETB, 92, Ascii.SYN}, "626d0b"), e);
        }
    }

    @Override // android.view.View
    public void setFocusable(boolean z) {
        View view = this.c;
        if (view != null) {
            view.setFocusable(z);
        }
    }

    public void setHeight(int i) {
        try {
            this.f6792a.setHeight(i);
        } catch (Exception e) {
            m.b(h, ijiami_1011.s.s.s.d(new byte[]{SignedBytes.MAX_POWER_OF_TWO, 4, 17, 44, 1, 92, 6, 13, 70, 16, 82, 70, 9, 65}, "3aedd5"), e);
        }
    }

    public void setOnWindowListener(c cVar) {
        this.d = cVar;
    }

    public void setOutsideDismiss(boolean z) {
        this.f6792a.setOutsideTouchable(z);
    }

    public void setWidth(int i) {
        try {
            this.f6792a.setWidth(i);
        } catch (Exception e) {
            m.b(h, ijiami_1011.s.s.s.d(new byte[]{Ascii.ETB, 81, 16, 53, 11, 87, Ascii.NAK, 13, Ascii.DC2, 85, Ascii.ETB, 92, 68}, "d4dbb3"), e);
        }
    }
}
