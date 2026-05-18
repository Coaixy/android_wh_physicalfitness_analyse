package com.tianmu.c.r.b.b;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.RawResourceDataSource;
import com.tianmu.biz.utils.f0;
import com.tianmu.c.g.j1;
import com.tianmu.c.r.b.b.a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class f<P extends com.tianmu.c.r.b.b.a> extends FrameLayout implements com.tianmu.c.r.b.a.e, a.InterfaceC1104a {
    private boolean A;

    /* renamed from: a, reason: collision with root package name */
    protected P f10813a;
    protected g<P> b;

    @Nullable
    protected com.tianmu.c.r.b.a.a c;
    protected FrameLayout d;
    protected com.tianmu.c.r.b.c.a e;
    protected com.tianmu.c.r.b.c.c f;
    protected int g;
    protected int[] h;
    protected boolean i;
    protected String j;
    protected Map<String, String> k;
    protected AssetFileDescriptor l;
    protected long m;
    protected int n;
    protected int o;
    protected boolean p;
    protected boolean q;
    protected boolean r;
    protected boolean s;

    @Nullable
    protected d t;
    protected List<a> u;

    @Nullable
    protected h v;
    protected boolean w;
    protected final int x;
    private boolean y;
    private double z;

    public interface a {
        void a(int i);

        void b(int i);
    }

    public f(@NonNull Context context) {
        this(context, null);
    }

    private boolean A() {
        return this.n == 8;
    }

    private boolean z() {
        return this.n == 5;
    }

    @Override // com.tianmu.c.r.b.b.a.InterfaceC1104a
    public void a() {
        this.d.setKeepScreenOn(false);
        this.m = 0L;
        h hVar = this.v;
        if (hVar != null) {
            hVar.a(this.j, 0L);
        }
        setPlayState(5);
    }

    @Override // com.tianmu.c.r.b.b.a.InterfaceC1104a
    public void b() {
        d dVar;
        setPlayState(2);
        if (!n() && (dVar = this.t) != null) {
            dVar.b();
        }
        long j = this.m;
        if (j > 0) {
            a(j);
        }
        this.r = true;
    }

    @Override // com.tianmu.c.r.b.a.e
    public void c() {
        ViewGroup decorView;
        if (this.p || (decorView = getDecorView()) == null) {
            return;
        }
        this.p = true;
        a(decorView);
        removeView(this.d);
        decorView.addView(this.d);
        setPlayerState(11);
    }

    @Override // com.tianmu.c.r.b.a.e
    public boolean d() {
        return l() && this.f10813a.g();
    }

    @Override // com.tianmu.c.r.b.b.a.InterfaceC1104a
    public void e() {
        this.d.setKeepScreenOn(false);
        setPlayState(-1);
    }

    @Override // com.tianmu.c.r.b.a.e
    public boolean f() {
        return this.p;
    }

    @Override // com.tianmu.c.r.b.a.e
    public void g() {
        ViewGroup decorView;
        if (this.p && (decorView = getDecorView()) != null) {
            this.p = false;
            b(decorView);
            decorView.removeView(this.d);
            addView(this.d);
            setPlayerState(10);
        }
    }

    public Activity getActivity() {
        Activity c;
        com.tianmu.c.r.b.a.a aVar = this.c;
        return (aVar == null || (c = com.tianmu.c.r.b.d.b.c(aVar.getContext())) == null) ? com.tianmu.c.r.b.d.b.c(getContext()) : c;
    }

    public int getBufferedPercentage() {
        P p = this.f10813a;
        if (p != null) {
            return p.a();
        }
        return 0;
    }

    public ViewGroup getContentView() {
        Activity activity = getActivity();
        if (activity == null) {
            return null;
        }
        return (ViewGroup) activity.findViewById(R.id.content);
    }

    public int getCurrentPlayState() {
        return this.n;
    }

    public int getCurrentPlayerState() {
        return this.o;
    }

    @Override // com.tianmu.c.r.b.a.e
    public long getCurrentPosition() {
        if (!l()) {
            return 0L;
        }
        long b = this.f10813a.b();
        this.m = b;
        return b;
    }

    public ViewGroup getDecorView() {
        Activity activity = getActivity();
        if (activity == null) {
            return null;
        }
        return (ViewGroup) activity.getWindow().getDecorView();
    }

    @Override // com.tianmu.c.r.b.a.e
    public long getDuration() {
        if (l()) {
            return this.f10813a.c();
        }
        return 0L;
    }

    @Override // com.tianmu.c.r.b.a.e
    public float getSpeed() {
        if (l()) {
            return this.f10813a.d();
        }
        return 1.0f;
    }

    public long getTcpSpeed() {
        P p = this.f10813a;
        if (p != null) {
            return p.e();
        }
        return 0L;
    }

    public int[] getVideoSize() {
        return this.h;
    }

    public void h() {
        com.tianmu.c.r.b.c.a aVar = this.e;
        if (aVar != null) {
            this.d.removeView(aVar.getView());
            this.e.release();
        }
        com.tianmu.c.r.b.c.a a2 = this.f.a(getContext());
        this.e = a2;
        a2.a(this.f10813a);
        this.d.addView(this.e.getView(), 0, new FrameLayout.LayoutParams(-1, -1, 17));
    }

    public void i() {
        P a2 = this.b.a(getContext());
        this.f10813a = a2;
        a2.a(this);
        u();
        this.f10813a.f();
        v();
    }

    public void j() {
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.d = frameLayout;
        frameLayout.setBackgroundColor(0);
        addView(this.d, new FrameLayout.LayoutParams(-1, -1));
    }

    public boolean k() {
        return this.n == 0;
    }

    public boolean l() {
        int i;
        return (this.f10813a == null || (i = this.n) == -1 || i == 0 || i == 1 || i == 8 || i == 5) ? false : true;
    }

    public boolean m() {
        if (this.l != null) {
            return true;
        }
        if (!TextUtils.isEmpty(this.j)) {
            Uri parse = Uri.parse(this.j);
            if ("android.resource".equals(parse.getScheme()) || "file".equals(parse.getScheme()) || RawResourceDataSource.RAW_RESOURCE_SCHEME.equals(parse.getScheme())) {
                return true;
            }
        }
        return false;
    }

    public boolean n() {
        return this.i;
    }

    public boolean o() {
        return this.q;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        com.tianmu.c.r.b.d.c.a("onSaveInstanceState: " + this.m);
        t();
        return super.onSaveInstanceState();
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z && this.p) {
            a(getDecorView());
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (i == 8) {
            p();
        }
    }

    public void p() {
        if (l() && this.f10813a.g()) {
            this.f10813a.h();
            setPlayState(4);
            if (this.t != null && !n()) {
                this.t.a();
            }
            this.d.setKeepScreenOn(false);
        }
    }

    public boolean q() {
        AssetFileDescriptor assetFileDescriptor = this.l;
        if (assetFileDescriptor != null) {
            this.f10813a.a(assetFileDescriptor);
        } else {
            if (TextUtils.isEmpty(this.j)) {
                return false;
            }
            this.f10813a.a(this.j, this.k);
        }
        return true;
    }

    public void r() {
        if (k()) {
            return;
        }
        P p = this.f10813a;
        if (p != null) {
            if (p.g()) {
                this.f10813a.m();
            }
            this.f10813a.k();
            this.f10813a.j();
            this.f10813a = null;
        }
        com.tianmu.c.r.b.c.a aVar = this.e;
        if (aVar != null) {
            this.d.removeView(aVar.getView());
            this.e.release();
            this.e = null;
        }
        AssetFileDescriptor assetFileDescriptor = this.l;
        if (assetFileDescriptor != null) {
            try {
                assetFileDescriptor.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        d dVar = this.t;
        if (dVar != null) {
            dVar.a();
            this.t = null;
        }
        this.d.setKeepScreenOn(false);
        t();
        this.m = 0L;
        setPlayState(0);
    }

    public void s() {
        if (!l() || this.f10813a.g()) {
            return;
        }
        this.f10813a.l();
        setPlayState(3);
        if (this.t != null && !n()) {
            this.t.b();
        }
        this.d.setKeepScreenOn(true);
    }

    public void setAssetFileDescriptor(AssetFileDescriptor assetFileDescriptor) {
        this.j = null;
        this.l = assetFileDescriptor;
    }

    public void setEnableAudioFocus(boolean z) {
        this.s = z;
    }

    public void setLooping(boolean z) {
        this.w = z;
        P p = this.f10813a;
        if (p != null) {
            p.a(z);
        }
    }

    public void setMirrorRotation(boolean z) {
        com.tianmu.c.r.b.c.a aVar = this.e;
        if (aVar != null) {
            aVar.getView().setScaleX(z ? -1.0f : 1.0f);
        }
    }

    public void setMute(boolean z) {
        this.i = z;
        P p = this.f10813a;
        if (p != null) {
            float f = z ? 0.0f : 1.0f;
            p.a(f, f);
        }
    }

    public void setOnStateChangeListener(@NonNull a aVar) {
        List<a> list = this.u;
        if (list == null) {
            this.u = new ArrayList();
        } else {
            list.clear();
        }
        this.u.add(aVar);
    }

    public void setPlayState(int i) {
        this.n = i;
        com.tianmu.c.r.b.a.a aVar = this.c;
        if (aVar != null) {
            aVar.setPlayState(i);
        }
        List<a> list = this.u;
        if (list != null) {
            for (a aVar2 : com.tianmu.c.r.b.d.b.a(list)) {
                if (aVar2 != null) {
                    aVar2.a(i);
                }
            }
        }
    }

    public void setPlayerBackgroundColor(int i) {
        this.d.setBackgroundColor(i);
    }

    public void setPlayerFactory(g gVar) {
        if (gVar == null) {
            throw new IllegalArgumentException("PlayerFactory can not be null!");
        }
        this.b = gVar;
    }

    public void setPlayerState(int i) {
        this.o = i;
        com.tianmu.c.r.b.a.a aVar = this.c;
        if (aVar != null) {
            aVar.setPlayerState(i);
        }
        List<a> list = this.u;
        if (list != null) {
            for (a aVar2 : com.tianmu.c.r.b.d.b.a(list)) {
                if (aVar2 != null) {
                    aVar2.b(i);
                }
            }
        }
    }

    public void setProgressManager(@Nullable h hVar) {
        this.v = hVar;
    }

    public void setRenderViewFactory(com.tianmu.c.r.b.c.c cVar) {
        if (cVar == null) {
            throw new IllegalArgumentException("RenderViewFactory can not be null!");
        }
        this.f = cVar;
    }

    @Override // android.view.View
    public void setRotation(float f) {
        com.tianmu.c.r.b.c.a aVar = this.e;
        if (aVar != null) {
            aVar.setVideoRotation((int) f);
        }
    }

    public void setScreenScaleType(int i) {
        this.g = i;
        com.tianmu.c.r.b.c.a aVar = this.e;
        if (aVar != null) {
            aVar.setScaleType(i);
        }
    }

    public void setSpeed(float f) {
        if (l()) {
            this.f10813a.a(f);
        }
    }

    public void setTinyScreenSize(int[] iArr) {
    }

    public void setUrl(String str) {
        a(str, (Map<String, String>) null);
    }

    public void setVideoController(@Nullable com.tianmu.c.r.b.a.a aVar) {
        this.d.removeView(this.c);
        this.c = aVar;
        if (aVar != null) {
            aVar.setMediaPlayer(this);
            this.d.addView(this.c, new FrameLayout.LayoutParams(-1, -1));
        }
    }

    public void setWeightGreaterThan(double d) {
        this.y = true;
        this.z = d;
    }

    @Override // com.tianmu.c.r.b.a.e
    public void start() {
        if (k() || A() || z()) {
            y();
        } else if (l()) {
            x();
        }
    }

    public void t() {
        if (this.v == null || this.m <= 0) {
            return;
        }
        com.tianmu.c.r.b.d.c.a("saveProgress: " + this.m);
        this.v.a(this.j, this.m);
    }

    public void u() {
    }

    public void v() {
        this.f10813a.a(this.w);
        float f = this.i ? 0.0f : 1.0f;
        this.f10813a.a(f, f);
    }

    public boolean w() {
        com.tianmu.c.r.b.a.a aVar;
        return (m() || (aVar = this.c) == null || !aVar.g()) ? false : true;
    }

    public void x() {
        this.f10813a.l();
        setPlayState(3);
        if (this.t != null && !n()) {
            this.t.b();
        }
        this.d.setKeepScreenOn(true);
    }

    public boolean y() {
        if (w()) {
            setPlayState(8);
            return false;
        }
        if (this.s) {
            this.t = new d(this);
        }
        h hVar = this.v;
        if (hVar != null) {
            this.m = hVar.a(this.j);
        }
        i();
        h();
        b(false);
        return true;
    }

    public f(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void a(float f, float f2) {
        P p = this.f10813a;
        if (p != null) {
            p.a(f, f2);
        }
    }

    public void b(int i, int i2) {
        if (this.A) {
            return;
        }
        this.A = true;
        int[] iArr = this.h;
        iArr[0] = i;
        iArr[1] = i2;
        if (this.e != null) {
            if (this.y) {
                f0.a("videoWidth : " + i + ", videoHeight : " + i2);
                if (i2 / i > this.z) {
                    this.g = 5;
                }
            }
            this.e.setScaleType(this.g);
            this.e.a(i, i2);
        }
    }

    public f(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.h = new int[]{0, 0};
        this.n = 0;
        this.o = 10;
        j b = k.b();
        this.s = b.c;
        this.v = b.e;
        this.b = b.f;
        this.g = b.g;
        this.f = b.h;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j1.a.f10597a);
        this.s = obtainStyledAttributes.getBoolean(j1.a.b, this.s);
        this.w = obtainStyledAttributes.getBoolean(j1.a.c, false);
        this.g = obtainStyledAttributes.getInt(j1.a.d, this.g);
        this.x = obtainStyledAttributes.getColor(j1.a.e, -16777216);
        obtainStyledAttributes.recycle();
        j();
    }

    private void b(ViewGroup viewGroup) {
        viewGroup.setSystemUiVisibility(viewGroup.getSystemUiVisibility() & (-4099));
        getActivity().getWindow().clearFlags(1024);
    }

    @Override // com.tianmu.c.r.b.b.a.InterfaceC1104a
    public void a(int i, int i2) {
        int i3;
        if (i == 3) {
            setPlayState(3);
            this.d.setKeepScreenOn(true);
            return;
        }
        if (i == 10001) {
            com.tianmu.c.r.b.c.a aVar = this.e;
            if (aVar != null) {
                aVar.setVideoRotation(i2);
                return;
            }
            return;
        }
        if (i == 701) {
            i3 = 6;
        } else if (i != 702) {
            return;
        } else {
            i3 = 7;
        }
        setPlayState(i3);
    }

    public void a(long j) {
        if (l()) {
            this.f10813a.a(j);
        }
    }

    public void b(boolean z) {
        if (z) {
            this.f10813a.k();
            v();
        }
        if (q()) {
            this.f10813a.i();
            setPlayState(1);
            setPlayerState(f() ? 11 : o() ? 12 : 10);
        }
    }

    private void a(ViewGroup viewGroup) {
        viewGroup.setSystemUiVisibility(viewGroup.getSystemUiVisibility() | 4098);
        getActivity().getWindow().setFlags(1024, 1024);
    }

    public void a(String str, Map<String, String> map) {
        this.l = null;
        this.j = str;
        this.k = map;
    }

    @Override // com.tianmu.c.r.b.a.e
    public void a(boolean z) {
        if (z) {
            this.m = 0L;
        }
        h();
        b(true);
    }
}
