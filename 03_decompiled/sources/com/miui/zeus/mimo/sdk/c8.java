package com.miui.zeus.mimo.sdk;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.miui.zeus.mimo.sdk.view.component.SixElementsView;
import java.util.ArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class c8 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SixElementsView f6661a;

    public c8(SixElementsView sixElementsView) {
        this.f6661a = sixElementsView;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        int a2;
        float a3;
        int width = this.f6661a.getWidth();
        int height = this.f6661a.getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        SixElementsView sixElementsView = this.f6661a;
        int i = SixElementsView.m;
        int childCount = sixElementsView.getChildCount();
        if (childCount <= 0) {
            ViewGroup.LayoutParams layoutParams = sixElementsView.getLayoutParams();
            layoutParams.width = 0;
            sixElementsView.setLayoutParams(layoutParams);
        } else {
            ArrayList arrayList = new ArrayList();
            float f = 0.0f;
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = sixElementsView.getChildAt(i2);
                if (childAt != null) {
                    if (childAt instanceof TextView) {
                        TextView textView = (TextView) childAt;
                        Object tag = textView.getTag(a0.p);
                        int intValue = !(tag instanceof Integer) ? -1 : ((Integer) tag).intValue();
                        if (intValue >= 3) {
                            a3 = sixElementsView.a(textView);
                            f += a3;
                        } else if (intValue >= 0) {
                            arrayList.add(textView);
                        }
                    } else if (childAt instanceof LinearLayout) {
                        a3 = w8.a(sixElementsView.getContext(), 8.01f);
                        f += a3;
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                float width2 = sixElementsView.getWidth() - f;
                if (width2 > 0.0f) {
                    while (true) {
                        int a4 = sixElementsView.a(arrayList);
                        if (a4 < 0) {
                            break;
                        }
                        float a5 = (!arrayList.isEmpty() && (a2 = sixElementsView.a(arrayList)) >= 0) ? sixElementsView.a((TextView) arrayList.get(a2)) : 0.0f;
                        if (a5 <= 0.0f) {
                            break;
                        }
                        if (a5 >= width2 / arrayList.size()) {
                            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                                TextView textView2 = (TextView) arrayList.get(i3);
                                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) textView2.getLayoutParams();
                                layoutParams2.weight = 1.0f;
                                layoutParams2.width = 0;
                                textView2.setLayoutParams(layoutParams2);
                            }
                            arrayList.clear();
                        } else {
                            width2 -= a5;
                            arrayList.remove(a4);
                        }
                    }
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt2 = sixElementsView.getChildAt(i4);
                        if (childAt2 != null) {
                            childAt2.setVisibility(0);
                        }
                    }
                }
            }
        }
        this.f6661a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
    }
}
