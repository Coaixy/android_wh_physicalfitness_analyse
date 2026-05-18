package com.tianmu.c.b.d.d.a;

import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.RelativeLayout;
import com.tianmu.biz.utils.f0;
import com.tianmu.biz.utils.h1;
import com.tianmu.c.b.b.a;
import com.tianmu.c.b.b.b;
import com.tianmu.c.b.b.e;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class a<T extends com.tianmu.c.b.b.a, E extends b> extends e<T, E> {
    private final long p;
    private Rect q;
    private Handler r;
    public com.tianmu.c.k.a s;
    public View t;
    private Runnable u;

    /* renamed from: com.tianmu.c.b.d.d.a.a$a, reason: collision with other inner class name */
    public class RunnableC1070a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final a f10505a;

        public RunnableC1070a(a aVar) {
            this.f10505a = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f10505a.h()) {
                this.f10505a.i();
            } else {
                this.f10505a.l();
            }
        }
    }

    public a(T t, long j) {
        super(t);
        this.q = new Rect();
        this.r = new Handler(Looper.getMainLooper());
        this.u = new RunnableC1070a(this);
        this.p = j;
    }

    public void a(View view, com.tianmu.c.k.a aVar) {
        a(view, aVar, new RelativeLayout.LayoutParams(-1, -1));
    }

    @Override // com.tianmu.c.b.b.e
    public void f() {
        j();
        k();
        this.r = null;
    }

    @Override // com.tianmu.c.b.b.e
    public void g() {
        com.tianmu.c.k.a aVar = this.s;
        if (aVar != null) {
            aVar.a(this.t);
        }
    }

    public boolean h() {
        int i;
        int i2;
        int i3;
        String str;
        if (getVisibility() != 0) {
            str = "广告控件不可见";
        } else {
            if (hasWindowFocus()) {
                int measuredWidth = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                if (measuredWidth > 20 && measuredHeight > 20) {
                    this.q.set(0, 0, 0, 0);
                    getLocalVisibleRect(this.q);
                    Rect rect = this.q;
                    int i4 = rect.left;
                    return i4 >= 0 && (i = rect.right) <= measuredWidth && (i2 = rect.top) >= 0 && (i3 = rect.bottom) <= measuredHeight && i - i4 >= measuredWidth / 2 && i3 - i2 >= measuredHeight / 2;
                }
                f0.a("广告控件宽高小于最小宽高（最小宽度：20px，最小高度：20px），当前传入宽度：" + measuredWidth + "px，高度：" + measuredHeight + "px ");
                return false;
            }
            str = "广告控件没有WindowFocus";
        }
        f0.d(str);
        return false;
    }

    public abstract void i();

    public void j() {
        com.tianmu.c.k.a aVar = this.s;
        if (aVar != null) {
            aVar.c();
            this.s = null;
        }
    }

    public void k() {
        Handler handler = this.r;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    public void l() {
        Handler handler;
        k();
        long j = this.p;
        if (j <= 0 || (handler = this.r) == null) {
            return;
        }
        handler.postDelayed(this.u, j);
    }

    public void a(View view, com.tianmu.c.k.a aVar, RelativeLayout.LayoutParams layoutParams) {
        j();
        this.s = aVar;
        this.t = view;
        if (view != null) {
            g();
            h1.a(view);
            addView(view, 0, layoutParams);
            l();
        }
    }
}
