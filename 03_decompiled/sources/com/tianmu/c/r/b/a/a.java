package com.tianmu.c.r.b.a;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import androidx.annotation.AttrRes;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tianmu.c.r.b.a.f;
import com.tianmu.c.r.b.b.k;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class a extends FrameLayout implements d, f.a {

    /* renamed from: a, reason: collision with root package name */
    protected com.tianmu.c.r.b.a.b f10803a;

    @Nullable
    protected Activity b;
    protected boolean c;
    protected boolean d;
    private boolean e;
    protected f f;
    private boolean g;
    private Boolean h;
    private int i;
    private boolean j;
    protected LinkedHashMap<com.tianmu.c.r.b.a.c, Boolean> k;
    private Animation l;
    private Animation m;
    protected final Runnable n;
    protected Runnable o;
    private int p;

    /* renamed from: com.tianmu.c.r.b.a.a$a, reason: collision with other inner class name */
    public class RunnableC1103a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final a f10804a;

        public RunnableC1103a(a aVar) {
            this.f10804a = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f10804a.c();
        }
    }

    public class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final a f10805a;

        public b(a aVar) {
            this.f10805a = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            int j = this.f10805a.j();
            if (!this.f10805a.f10803a.d()) {
                this.f10805a.j = false;
            } else {
                a aVar = this.f10805a;
                aVar.postDelayed(this, (long) ((1000 - (j % 1000)) / aVar.f10803a.getSpeed()));
            }
        }
    }

    public class c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final a f10806a;

        public c(a aVar) {
            this.f10806a = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f10806a.f.enable();
        }
    }

    public a(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i) {
        super(context, attributeSet, i);
        this.k = new LinkedHashMap<>();
        this.n = new RunnableC1103a(this);
        this.o = new b(this);
        this.p = 0;
        d();
    }

    private void i() {
        if (this.g) {
            Activity activity = this.b;
            if (activity != null && this.h == null) {
                Boolean valueOf = Boolean.valueOf(com.tianmu.c.r.b.d.a.a(activity));
                this.h = valueOf;
                if (valueOf.booleanValue()) {
                    this.i = (int) com.tianmu.c.r.b.d.b.b(this.b);
                }
            }
            com.tianmu.c.r.b.d.c.a("hasCutout: " + this.h + " cutout height: " + this.i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int j() {
        int currentPosition = (int) this.f10803a.getCurrentPosition();
        b((int) this.f10803a.getDuration(), currentPosition);
        return currentPosition;
    }

    @Override // com.tianmu.c.r.b.a.d
    public void b() {
        if (this.j) {
            return;
        }
        post(this.o);
        this.j = true;
    }

    public void c() {
        if (this.c) {
            h();
            b(false, this.m);
            this.c = false;
        }
    }

    public void d() {
        if (getLayoutId() != 0) {
            LayoutInflater.from(getContext()).inflate(getLayoutId(), (ViewGroup) this, true);
        }
        this.f = new f(getContext().getApplicationContext());
        this.e = k.b().b;
        this.g = k.b().i;
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        this.l = alphaAnimation;
        alphaAnimation.setDuration(300L);
        AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.0f);
        this.m = alphaAnimation2;
        alphaAnimation2.setDuration(300L);
        this.b = com.tianmu.c.r.b.d.b.c(getContext());
    }

    @Override // com.tianmu.c.r.b.a.d
    public void e() {
        if (this.j) {
            removeCallbacks(this.o);
            this.j = false;
        }
    }

    public void f() {
        Iterator<Map.Entry<com.tianmu.c.r.b.a.c, Boolean>> it = this.k.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getValue().booleanValue()) {
                it.remove();
            }
        }
    }

    public boolean g() {
        return com.tianmu.c.r.b.d.b.a(getContext()) == 4 && !k.c().a();
    }

    public int getCutoutHeight() {
        return this.i;
    }

    public abstract int getLayoutId();

    public void h() {
        removeCallbacks(this.n);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        i();
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (this.f10803a.d()) {
            if (this.e || this.f10803a.f()) {
                if (z) {
                    postDelayed(new c(this), 800L);
                } else {
                    this.f.disable();
                }
            }
        }
    }

    public void setAdaptCutout(boolean z) {
        this.g = z;
    }

    public void setDismissTimeout(int i) {
    }

    public void setEnableOrientation(boolean z) {
        this.e = z;
    }

    public void setLocked(boolean z) {
        this.d = z;
        b(z);
    }

    @CallSuper
    public void setMediaPlayer(e eVar) {
        this.f10803a = new com.tianmu.c.r.b.a.b(eVar, this);
        Iterator<Map.Entry<com.tianmu.c.r.b.a.c, Boolean>> it = this.k.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getKey().a(this.f10803a);
        }
        this.f.a(this);
    }

    @CallSuper
    public void setPlayState(int i) {
        d(i);
    }

    @CallSuper
    public void setPlayerState(int i) {
        e(i);
    }

    private void d(int i) {
        Iterator<Map.Entry<com.tianmu.c.r.b.a.c, Boolean>> it = this.k.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getKey().a(i);
        }
        b(i);
    }

    private void e(int i) {
        Iterator<Map.Entry<com.tianmu.c.r.b.a.c, Boolean>> it = this.k.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getKey().b(i);
        }
        c(i);
    }

    @Override // com.tianmu.c.r.b.a.f.a
    @CallSuper
    public void a(int i) {
        Activity activity = this.b;
        if (activity == null || activity.isFinishing()) {
            return;
        }
        int i2 = this.p;
        if (i == -1) {
            this.p = -1;
            return;
        }
        if (i > 350 || i < 10) {
            if ((this.b.getRequestedOrientation() == 0 && i2 == 0) || this.p == 0) {
                return;
            }
            this.p = 0;
            b(this.b);
            return;
        }
        if (i > 80 && i < 100) {
            if ((this.b.getRequestedOrientation() == 1 && i2 == 90) || this.p == 90) {
                return;
            }
            this.p = 90;
            c(this.b);
            return;
        }
        if (i <= 260 || i >= 280) {
            return;
        }
        if ((this.b.getRequestedOrientation() == 1 && i2 == 270) || this.p == 270) {
            return;
        }
        this.p = 270;
        a(this.b);
    }

    @CallSuper
    public void b(int i) {
        if (i != -1) {
            if (i == 0) {
                this.f.disable();
                this.p = 0;
                this.d = false;
                this.c = false;
                f();
                return;
            }
            if (i != 5) {
                return;
            } else {
                this.d = false;
            }
        }
        this.c = false;
    }

    @CallSuper
    public void c(int i) {
        Context context;
        boolean z;
        switch (i) {
            case 10:
                if (this.e) {
                    this.f.enable();
                } else {
                    this.f.disable();
                }
                if (a()) {
                    context = getContext();
                    z = false;
                    break;
                } else {
                    return;
                }
            case 11:
                this.f.enable();
                if (a()) {
                    context = getContext();
                    z = true;
                    break;
                } else {
                    return;
                }
            case 12:
                this.f.disable();
                return;
            default:
                return;
        }
        com.tianmu.c.r.b.d.a.a(context, z);
    }

    private void b(int i, int i2) {
        Iterator<Map.Entry<com.tianmu.c.r.b.a.c, Boolean>> it = this.k.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getKey().a(i, i2);
        }
        a(i, i2);
    }

    public void a(int i, int i2) {
    }

    public void c(Activity activity) {
        activity.setRequestedOrientation(8);
        if (this.f10803a.f()) {
            e(11);
        } else {
            this.f10803a.c();
        }
    }

    public void a(Activity activity) {
        activity.setRequestedOrientation(0);
        if (this.f10803a.f()) {
            e(11);
        } else {
            this.f10803a.c();
        }
    }

    public void b(Activity activity) {
        if (!this.d && this.e) {
            activity.setRequestedOrientation(1);
            this.f10803a.g();
        }
    }

    private void b(boolean z) {
        Iterator<Map.Entry<com.tianmu.c.r.b.a.c, Boolean>> it = this.k.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getKey().a(z);
        }
        a(z);
    }

    public void a(com.tianmu.c.r.b.a.c cVar, boolean z) {
        this.k.put(cVar, Boolean.valueOf(z));
        com.tianmu.c.r.b.a.b bVar = this.f10803a;
        if (bVar != null) {
            cVar.a(bVar);
        }
        View view = cVar.getView();
        if (view == null || z) {
            return;
        }
        addView(view, 0);
    }

    private void b(boolean z, Animation animation) {
        if (!this.d) {
            Iterator<Map.Entry<com.tianmu.c.r.b.a.c, Boolean>> it = this.k.entrySet().iterator();
            while (it.hasNext()) {
                it.next().getKey().a(z, animation);
            }
        }
        a(z, animation);
    }

    public void a(boolean z) {
    }

    public void a(boolean z, Animation animation) {
    }

    public void a(com.tianmu.c.r.b.a.c... cVarArr) {
        for (com.tianmu.c.r.b.a.c cVar : cVarArr) {
            a(cVar, false);
        }
    }

    @Override // com.tianmu.c.r.b.a.d
    public boolean a() {
        Boolean bool = this.h;
        return bool != null && bool.booleanValue();
    }
}
