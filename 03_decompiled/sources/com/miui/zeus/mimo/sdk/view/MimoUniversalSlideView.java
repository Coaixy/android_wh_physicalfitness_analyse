package com.miui.zeus.mimo.sdk.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.miui.zeus.mimo.sdk.a0;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.click.ClickAreaType;
import com.miui.zeus.mimo.sdk.m;
import com.miui.zeus.mimo.sdk.p8;
import com.miui.zeus.mimo.sdk.view.component.ImageICP;
import com.miui.zeus.mimo.sdk.view.component.RootICP;
import com.miui.zeus.mimo.sdk.w8;
import com.miui.zeus.mimo.sdk.y7;
import com.miui.zeus.mimo.sdk.z7;
import ijiami_1011.s.s.s;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class MimoUniversalSlideView extends LinearLayout implements y7 {
    public static final /* synthetic */ int g = 0;

    /* renamed from: a, reason: collision with root package name */
    public RootICP f6933a;
    public double b;
    public boolean c;
    public boolean d;
    public final Runnable e;
    public final Runnable f;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MimoUniversalSlideView.this.d = true;
            MimoUniversalSlideView.a(MimoUniversalSlideView.this);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MimoUniversalSlideView mimoUniversalSlideView = MimoUniversalSlideView.this;
            int i = MimoUniversalSlideView.g;
            mimoUniversalSlideView.a();
        }
    }

    public MimoUniversalSlideView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, null, 0);
    }

    public final void a() {
        m.a(s.d(new byte[]{121, 13, 14, 14, 55, 10, 8, 19, 87, 66, 68, 7, 88, 55, 15, 8, 6, 1, 55, 12, 87, 71}, "4dcabd"), s.d(new byte[]{14, 92, 6, 80}, "f5b51e"));
        setVisibility(8);
        RootICP rootICP = this.f6933a;
        if (rootICP != null) {
            rootICP.setUniversalSlideSlop(false, this.b);
        }
    }

    public ClickAreaType getClickAreaType() {
        return ClickAreaType.TYPE_UNIVERSAL_SLIDE;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Handler handler = p8.b;
        handler.removeCallbacks(this.e);
        handler.removeCallbacks(this.f);
        a();
    }

    public MimoUniversalSlideView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.b = 0.0d;
        this.c = false;
        this.d = false;
        this.e = new a();
        this.f = new b();
    }

    public static void a(MimoUniversalSlideView mimoUniversalSlideView) {
        RootICP rootICP;
        mimoUniversalSlideView.getClass();
        m.a(s.d(new byte[]{Byte.MAX_VALUE, 12, 8, 12, 98, 88, 8, 19, 87, 66, 68, 7, 94, 54, 9, 10, 83, 83, 55, 12, 87, 71}, "2eec76"), s.d(new byte[]{Ascii.DC2, 93, 94, 19, 67, 94, 51, 0, 65, 95, 66, Ascii.DC4, 2, 80, 99, 1, 2, 87, Ascii.CAN, 95, Ascii.DC2}, "a51dc3") + mimoUniversalSlideView.c + s.d(new byte[]{78, 16, 92, 49, 89, 11, Ascii.SYN, 95, Ascii.DC2}, "b01b1d") + mimoUniversalSlideView.d);
        mimoUniversalSlideView.setVisibility(0);
        if (mimoUniversalSlideView.c && mimoUniversalSlideView.d && (rootICP = mimoUniversalSlideView.f6933a) != null) {
            rootICP.setUniversalSlideSlop(true, mimoUniversalSlideView.b);
        }
    }

    public void a(final MimoAdInfo mimoAdInfo, RootICP rootICP) {
        setVisibility(8);
        this.f6933a = rootICP;
        View inflate = LayoutInflater.from(getContext()).inflate(a0.j0, (ViewGroup) this, true);
        final View findViewById = inflate.findViewById(a0.S3);
        ImageICP imageICP = (ImageICP) inflate.findViewById(a0.v3);
        imageICP.a(mimoAdInfo.m1, (z7) null, new RequestListener<Drawable>() { // from class: com.miui.zeus.mimo.sdk.view.MimoUniversalSlideView.1
            @Override // com.bumptech.glide.request.RequestListener
            public boolean onLoadFailed(@Nullable GlideException glideException, Object obj, Target<Drawable> target, boolean z) {
                m.b(s.d(new byte[]{41, 95, 93, 9, 98, 86, 8, 19, 87, 66, 68, 7, 8, 101, 92, 15, 83, 93, 55, 12, 87, 71}, "d60f78"), mimoAdInfo.m1 + s.d(new byte[]{16, 94, 11, 42, 10, 4, 5, 35, 83, 89, 91, 3, 84, 11, 69}, "01efee"), glideException);
                MimoUniversalSlideView mimoUniversalSlideView = MimoUniversalSlideView.this;
                int i = MimoUniversalSlideView.g;
                mimoUniversalSlideView.getClass();
                Handler handler = p8.b;
                handler.removeCallbacks(mimoUniversalSlideView.e);
                handler.removeCallbacks(mimoUniversalSlideView.f);
                mimoUniversalSlideView.a();
                return false;
            }

            @Override // com.bumptech.glide.request.RequestListener
            public boolean onResourceReady(Drawable drawable, Object obj, Target<Drawable> target, DataSource dataSource, boolean z) {
                m.a(s.d(new byte[]{121, 13, 84, 11, 100, 15, 8, 19, 87, 66, 68, 7, 88, 55, 85, 13, 85, 4, 55, 12, 87, 71}, "4d9d1a"), mimoAdInfo.m1 + s.d(new byte[]{66, 91, 91, 54, 93, 65, 14, 16, SignedBytes.MAX_POWER_OF_TWO, 83, 82, 52, 7, 85, 81, Ascii.GS}, "b45d82"));
                MimoUniversalSlideView.this.c = true;
                findViewById.setVisibility(0);
                MimoUniversalSlideView.a(MimoUniversalSlideView.this);
                return false;
            }
        });
        imageICP.setClickAreaType(ClickAreaType.TYPE_UNIVERSAL_SLIDE);
        m.a(s.d(new byte[]{117, 8, 88, 92, 102, 88, 8, 19, 87, 66, 68, 7, 84, 50, 89, 90, 87, 83, 55, 12, 87, 71}, "8a5336"), s.d(new byte[]{6, 94, 10, 2, 81, 86, 52, 11, 91, 70, 82, Ascii.DC4, Ascii.SYN, 80, 8, 55, 84, 88, 5, 0, 100, 89, 82, 17}, "e1dd81"));
        long j = mimoAdInfo.k1;
        long j2 = mimoAdInfo.l1;
        this.b = mimoAdInfo.c1 * w8.c(getContext());
        Handler handler = p8.b;
        handler.postDelayed(this.e, j * 1000);
        handler.postDelayed(this.f, (j + j2) * 1000);
    }
}
