package com.miui.zeus.mimo.sdk;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.annotation.NonNull;
import com.miui.zeus.mimo.sdk.ad.nativead.NativeAdUIController;
import com.miui.zeus.mimo.sdk.common.ViewEventHelper;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class l1 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ NativeAdUIController f6783a;

    public class a extends TouchDelegate {
        public a(Rect rect, View view) {
            super(rect, view);
        }

        @Override // android.view.TouchDelegate
        public boolean onTouchEvent(@NonNull MotionEvent motionEvent) {
            NativeAdUIController nativeAdUIController = l1.this.f6783a;
            ViewEventHelper viewEventHelper = nativeAdUIController.l;
            if (viewEventHelper != null) {
                View view = nativeAdUIController.f6565a;
                if (viewEventHelper.b < 0) {
                    viewEventHelper.b = ViewConfiguration.get(viewEventHelper.d).getScaledTouchSlop();
                }
                if (motionEvent.getAction() == 0) {
                    viewEventHelper.c = System.currentTimeMillis();
                    viewEventHelper.f6667a.f6741a = (int) motionEvent.getX();
                    viewEventHelper.f6667a.b = (int) motionEvent.getY();
                } else if (motionEvent.getAction() == 1) {
                    viewEventHelper.f6667a.c = (int) motionEvent.getX();
                    viewEventHelper.f6667a.d = (int) motionEvent.getY();
                    viewEventHelper.f6667a.e = view.getWidth();
                    viewEventHelper.f6667a.f = view.getHeight();
                    i6 i6Var = viewEventHelper.f6667a;
                    float abs = Math.abs(i6Var.c - i6Var.f6741a);
                    i6 i6Var2 = viewEventHelper.f6667a;
                    float abs2 = Math.abs(i6Var2.d - i6Var2.b);
                    float abs3 = Math.abs(System.currentTimeMillis() - viewEventHelper.c);
                    float f = viewEventHelper.b;
                    if (abs < f && abs2 < f && abs3 < 200.0f) {
                        int[] iArr = new int[2];
                        view.getLocationOnScreen(iArr);
                        i6 i6Var3 = viewEventHelper.f6667a;
                        i6Var3.g = iArr[0];
                        i6Var3.h = iArr[1];
                    }
                }
            }
            return false;
        }
    }

    public l1(NativeAdUIController nativeAdUIController) {
        this.f6783a = nativeAdUIController;
    }

    @Override // java.lang.Runnable
    public void run() {
        Rect rect = new Rect();
        rect.setEmpty();
        if (this.f6783a.f6565a == null) {
            return;
        }
        this.f6783a.f6565a.setTouchDelegate(new a(rect, this.f6783a.f6565a));
    }
}
