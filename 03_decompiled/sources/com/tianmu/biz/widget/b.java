package com.tianmu.biz.widget;

import android.content.Context;
import android.os.CountDownTimer;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.tianmu.TianmuSDK;
import com.tianmu.biz.utils.h1;
import java.util.Random;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class b extends RelativeLayout {

    /* renamed from: a, reason: collision with root package name */
    private View f10419a;
    private ImageView b;
    private TextView c;
    private TextView d;
    private d e;
    private e f;
    private CountDownTimer g;
    private int h;
    private boolean i;
    private boolean j;
    private int k;
    private int l;
    private boolean m;
    private boolean n;

    public class a extends com.tianmu.biz.listener.a {
        final b d;

        public a(b bVar) {
            this.d = bVar;
        }

        @Override // com.tianmu.biz.listener.a
        public void onSingleClick(View view) {
            if (this.d.m) {
                this.d.a(view);
            }
        }
    }

    /* renamed from: com.tianmu.biz.widget.b$b, reason: collision with other inner class name */
    public class C1050b extends com.tianmu.biz.listener.a {
        final b d;

        public C1050b(b bVar) {
            this.d = bVar;
        }

        @Override // com.tianmu.biz.listener.a
        public void onSingleClick(View view) {
            this.d.d();
        }
    }

    public class c extends CountDownTimer {

        /* renamed from: a, reason: collision with root package name */
        final b f10420a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(b bVar, long j, long j2) {
            super(j, j2);
            this.f10420a = bVar;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            b bVar = this.f10420a;
            bVar.b(bVar.f10419a);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            this.f10420a.g();
            b.d(this.f10420a);
        }
    }

    public interface d {
        void onAutoClick(View view, int i, int i2);
    }

    public interface e {
        void close();
    }

    public b(@NonNull Context context) {
        super(context);
        this.h = 4;
        this.j = false;
        this.n = false;
        e();
    }

    private float a(int i, int i2, int i3, int i4) {
        return new Random().nextInt(2) == 0 ? r0.nextInt((i2 - i) + 1) + i : r0.nextInt((i4 - i3) + 1) + i3;
    }

    public static /* synthetic */ int d(b bVar) {
        int i = bVar.h;
        bVar.h = i - 1;
        return i;
    }

    private void f() {
        CountDownTimer countDownTimer = this.g;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.g = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        TextView textView = this.c;
        if (textView != null) {
            textView.setText(this.h + "S后打开查看");
        }
    }

    private void h() {
        f();
        g();
        c cVar = new c(this, this.h * 1000, 1000L);
        this.g = cVar;
        cVar.start();
        this.i = true;
    }

    public void b() {
        h1.a(this);
        CountDownTimer countDownTimer = this.g;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.g = null;
        }
    }

    public void c() {
        this.j = true;
        if (this.n) {
            h();
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        boolean z = i == 0;
        this.n = z;
        boolean z2 = this.i;
        if (z2 || !this.j) {
            if (!z2) {
                return;
            }
            if (i == 8) {
                f();
                return;
            } else if (i != 0) {
                return;
            }
        } else if (!z) {
            return;
        }
        h();
    }

    public void setAutoClickListener(d dVar) {
        this.e = dVar;
    }

    public void setCloseListener(e eVar) {
        this.f = eVar;
    }

    public void setCountdownTime(int i) {
        this.h = i;
    }

    public void setImage(String str) {
        if (TextUtils.isEmpty(str) || this.b == null) {
            return;
        }
        TianmuSDK.getInstance().getImageLoader().loadRoundImage(getContext(), 5, str, this.b);
        this.b.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(View view) {
        float x = view.getX();
        float y = view.getY();
        float x2 = this.d.getX();
        float y2 = this.d.getY();
        float width = this.d.getWidth();
        float height = this.d.getHeight();
        float a2 = a(0, (int) x2, (int) (width + x2), view.getWidth());
        float a3 = a(0, (int) y2, (int) (y2 + height), view.getHeight());
        this.k = (int) (x + a2);
        this.l = (int) (y + a3);
        long uptimeMillis = SystemClock.uptimeMillis();
        long uptimeMillis2 = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis2 + 100, 0, a2, a3, 0);
        MotionEvent obtain2 = MotionEvent.obtain(uptimeMillis, uptimeMillis2 + 200, 1, a2, a3, 0);
        this.m = true;
        view.onTouchEvent(obtain);
        view.onTouchEvent(obtain2);
        obtain.recycle();
        obtain2.recycle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        e eVar = this.f;
        if (eVar != null) {
            eVar.close();
        }
        b();
    }

    private void e() {
        View inflate = ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(com.tianmu.c.g.g.f10585a, (ViewGroup) this, true);
        this.f10419a = inflate;
        this.b = (ImageView) inflate.findViewById(com.tianmu.c.g.g.b);
        this.c = (TextView) this.f10419a.findViewById(com.tianmu.c.g.g.c);
        this.d = (TextView) this.f10419a.findViewById(com.tianmu.c.g.g.e);
        this.f10419a.setOnClickListener(new a(this));
        this.d.setOnClickListener(new C1050b(this));
    }

    public void a() {
        b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(View view) {
        d dVar = this.e;
        if (dVar != null) {
            dVar.onAutoClick(view, this.k, this.l);
        }
        b();
    }
}
