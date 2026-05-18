package com.miui.zeus.mimo.sdk;

import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.annotation.RequiresApi;

@RequiresApi(api = 21)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class o6 extends ViewOutlineProvider {

    /* renamed from: a, reason: collision with root package name */
    public final float f6823a;
    public int b;

    public o6(float f) {
        this.f6823a = f;
    }

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        int width = view.getWidth();
        int height = view.getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        int i = this.b;
        if (i == 1) {
            float width2 = view.getWidth();
            float height2 = view.getHeight();
            float min = Math.min(this.f6823a, Math.min(width2 / 2.0f, height2 / 2.0f));
            Path path = new Path();
            path.moveTo(0.0f, min);
            float f = 2.0f * min;
            path.arcTo(0.0f, 0.0f, f, f, 180.0f, 90.0f, false);
            path.lineTo(width2 - min, 0.0f);
            path.arcTo(width2 - f, 0.0f, width2, f, 270.0f, 90.0f, false);
            path.lineTo(width2, height2);
            path.lineTo(0.0f, height2);
            path.close();
            outline.setConvexPath(path);
            return;
        }
        if (i != 2) {
            outline.setRoundRect(new Rect(0, 0, view.getWidth(), view.getHeight()), this.f6823a);
            return;
        }
        float width3 = view.getWidth();
        float height3 = view.getHeight();
        float min2 = Math.min(this.f6823a, Math.min(width3 / 2.0f, height3 / 2.0f));
        Path path2 = new Path();
        path2.moveTo(0.0f, 0.0f);
        path2.lineTo(width3, 0.0f);
        path2.lineTo(width3, height3 - min2);
        float f2 = min2 * 2.0f;
        float f3 = height3 - f2;
        path2.arcTo(width3 - f2, f3, width3, height3, 0.0f, 90.0f, false);
        path2.lineTo(min2, height3);
        path2.arcTo(0.0f, f3, f2, height3, 90.0f, 90.0f, false);
        path2.close();
        outline.setConvexPath(path2);
    }

    public o6(float f, int i) {
        this.f6823a = f;
        this.b = i;
    }
}
