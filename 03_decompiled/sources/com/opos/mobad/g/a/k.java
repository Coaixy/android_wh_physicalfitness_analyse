package com.opos.mobad.g.a;

import android.content.Context;
import android.view.View;
import android.widget.ViewSwitcher;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class k extends ViewSwitcher {

    /* renamed from: a, reason: collision with root package name */
    private volatile a f8324a;
    private final b b;

    public interface a {
        void a(int i, int i2);
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public final int f8325a;
        public final int b;
        public final int c;
        public final int d;
        public final float e;

        public b(int i, int i2, float f) {
            f = f <= 0.0f ? 6.315f : f;
            this.e = f;
            int i3 = i > 0 ? i : 171;
            this.b = i3;
            this.f8325a = (int) (i3 / f);
            if (i2 <= i3 && i2 > 0) {
                i = i2;
            }
            this.d = i;
            this.c = (int) (i / f);
        }

        public int a(int i) {
            int i2 = this.d;
            if (i <= i2) {
                return i2;
            }
            int i3 = this.b;
            return i >= i3 ? i3 : i;
        }

        public int b(int i) {
            int i2 = this.c;
            if (i <= i2) {
                return i2;
            }
            int i3 = this.f8325a;
            return i >= i3 ? i3 : i;
        }

        public String toString() {
            return "maxH = " + this.f8325a + ",maxW = " + this.b + ",minH = " + this.c + ",minW = " + this.d;
        }
    }

    public k(Context context, b bVar) {
        super(context);
        this.b = bVar;
    }

    public void a(int i, int i2, int i3, int i4) {
        if (i == i3 && i2 == i4) {
            return;
        }
        if (this.f8324a != null) {
            this.f8324a.a(i, i2);
        }
        com.opos.cmn.an.f.a.b("switcher", "w = " + i + ",h = " + i2 + ",oldw = " + i3 + ",oldh = " + i4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int makeMeasureSpec;
        int makeMeasureSpec2;
        int mode = View.MeasureSpec.getMode(i2);
        int mode2 = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i);
        int b2 = this.b.b(size);
        int a2 = this.b.a(size2);
        float f = this.b.e;
        int i3 = (int) (a2 / f);
        int i4 = (int) (b2 * f);
        if (mode2 != 1073741824 && mode == 1073741824) {
            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i4, 1073741824);
            makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(b2, 1073741824);
        } else {
            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(a2, 1073741824);
            makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
        }
        super.onMeasure(makeMeasureSpec, makeMeasureSpec2);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        com.opos.cmn.an.f.a.b("switcher", "onSizeChanged w = " + i + ",h = " + i2 + ",oldw = " + i3 + ",oldh = " + i4);
        a(i, i2, i3, i4);
    }

    public void a(a aVar) {
        this.f8324a = aVar;
    }
}
