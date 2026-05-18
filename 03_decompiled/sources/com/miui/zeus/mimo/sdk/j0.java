package com.miui.zeus.mimo.sdk;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.click.ClickAreaType;
import com.miui.zeus.mimo.sdk.click.ClickEventType;
import com.miui.zeus.mimo.sdk.video.MimoMediaView;
import com.miui.zeus.mimo.sdk.view.IBindDataView;
import com.miui.zeus.mimo.sdk.view.MimoUniversalSlideView;
import com.miui.zeus.mimo.sdk.view.component.CloseICP;
import com.miui.zeus.mimo.sdk.view.component.RootICP;
import com.miui.zeus.mimo.sdk.view.component.SixElementsView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class j0 extends RootICP implements IBindDataView, y6, SixElementsView.e {

    /* renamed from: a, reason: collision with root package name */
    public ImageView f6755a;
    public MimoMediaView b;
    public SixElementsView c;
    public MimoAdInfo d;
    public long e;
    public long f;
    public boolean g;
    public CloseICP h;
    public r3 i;
    public z7 j;
    public Activity k;
    public b8 l;
    public g6 m;
    public View n;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            j0.this.setMute(!r2.b.e);
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MimoMediaView mimoMediaView = j0.this.b;
            if (mimoMediaView != null) {
                mimoMediaView.b();
            }
            z7 z7Var = j0.this.j;
            if (z7Var != null) {
                z7Var.onClick(view, ClickAreaType.TYPE_CLOSE);
            }
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            z7 z7Var = j0.this.j;
            if (z7Var != null) {
                z7Var.onClick(view, ClickAreaType.TYPE_OTHER);
            }
        }
    }

    public j0(@NonNull Context context) {
        this(context, null);
    }

    public void a(View view) {
        this.f6755a = (ImageView) view.findViewById(a0.B4);
        this.b = (MimoMediaView) view.findViewById(a0.J0);
        this.c = (SixElementsView) view.findViewById(a0.P);
        this.h = (CloseICP) view.findViewById(a0.I3);
        this.f6755a.setOnClickListener(new a());
        CloseICP closeICP = this.h;
        if (closeICP != null) {
            closeICP.setOnClickListener(new b());
        }
    }

    public void destroy() {
        MimoMediaView mimoMediaView = this.b;
        if (mimoMediaView != null) {
            mimoMediaView.b();
            this.b = null;
        }
    }

    public CloseICP getCloseICP() {
        return this.h;
    }

    public g6 getExtShakeInfo() {
        return this.m;
    }

    public abstract int getLayoutId();

    @ColorInt
    public int getSixElementsTextColor() {
        return Color.parseColor(ijiami_1011.s.s.s.d(new byte[]{70, 39, 114, Byte.MAX_VALUE, 112, 117, 39, 35, 116}, "ea4963"));
    }

    public abstract ClickAreaType getVideoCLickAreaType();

    @Override // com.miui.zeus.mimo.sdk.view.IBindDataView
    public boolean onBackPressed() {
        return true;
    }

    @Override // com.miui.zeus.mimo.sdk.y6
    public void onCreateViewSuccess(i iVar) {
    }

    public void onPicEnd() {
    }

    @Override // com.miui.zeus.mimo.sdk.y6
    public void onPicMode() {
        ImageView imageView = this.f6755a;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }

    public void onVideoEnd() {
        this.e = 100L;
        MimoMediaView mimoMediaView = this.b;
        if (mimoMediaView != null) {
            mimoMediaView.setProgress(100);
        }
    }

    @Override // com.miui.zeus.mimo.sdk.y6
    public void onVideoError() {
    }

    @Override // com.miui.zeus.mimo.sdk.y6
    public void onVideoPause() {
        r3 r3Var = this.i;
        if (r3Var != null) {
            r3Var.onVideoPause();
        }
    }

    public void onVideoProgressUpdate(int i, int i2) {
        this.e = i;
        this.f = i2;
        MimoMediaView mimoMediaView = this.b;
        if (mimoMediaView != null) {
            mimoMediaView.setProgress((i * 100) / i2);
        }
    }

    @Override // com.miui.zeus.mimo.sdk.y6
    public void onVideoResume() {
        r3 r3Var = this.i;
        if (r3Var != null) {
            r3Var.onVideoResume();
        }
    }

    @Override // com.miui.zeus.mimo.sdk.y6
    public void onVideoStart() {
        this.e = 0L;
        r3 r3Var = this.i;
        if (r3Var != null) {
            r3Var.onVideoStart();
        }
    }

    @Override // com.miui.zeus.mimo.sdk.y6
    public void onVolumeChanged(boolean z) {
        ImageView imageView = this.f6755a;
        if (imageView != null) {
            imageView.setSelected(!z);
        }
    }

    public void pause() {
        MimoMediaView mimoMediaView = this.b;
        if (mimoMediaView != null) {
            mimoMediaView.a();
        }
        b8 b8Var = this.l;
        if (b8Var != null) {
            b8Var.a();
        }
    }

    public void removeShakeView() {
        b8 b8Var = this.l;
        if (b8Var != null) {
            b8Var.a();
            removeView(this.l);
            this.l = null;
        }
    }

    public void resume() {
        MimoMediaView mimoMediaView = this.b;
        if (mimoMediaView != null) {
            mimoMediaView.c();
        }
        b8 b8Var = this.l;
        if (b8Var != null) {
            b8Var.c();
        }
    }

    public void setAdInfo(Activity activity, MimoAdInfo mimoAdInfo, r3 r3Var) {
        Context context;
        float f;
        MimoAdInfo mimoAdInfo2;
        boolean z;
        this.d = mimoAdInfo;
        this.i = r3Var;
        this.k = activity;
        View findViewById = findViewById(a0.N4);
        if (findViewById != null) {
            findViewById.setOnClickListener(new c());
        }
        removeAllViews();
        View inflate = LayoutInflater.from(getContext()).inflate(getLayoutId(), (ViewGroup) this, true);
        a(inflate);
        a(mimoAdInfo);
        this.b.setOnVideoAdListener(this);
        this.b.setProgress(0);
        this.b.setMute(r3Var.isMuted());
        this.b.setProgressViewVisibility(this.d.y() ? 0 : 4);
        if (getVideoCLickAreaType() != null) {
            this.b.setViewClickAreaType(getVideoCLickAreaType());
        }
        this.b.setPicStartCountDown(this.g);
        this.b.a(this.d, r3Var, this.j);
        this.f6755a.setVisibility(this.d.y() ? 0 : 4);
        if (this.c != null) {
            View findViewById2 = inflate.findViewById(a0.h0);
            this.n = findViewById2;
            if (findViewById2 != null) {
                findViewById2.setVisibility(this.d.x() ? 0 : 4);
                z = this.d.x();
            } else {
                z = false;
            }
            this.c.setTextColor(getSixElementsTextColor());
            SixElementsView sixElementsView = this.c;
            MimoAdInfo mimoAdInfo3 = this.d;
            String str = mimoAdInfo3.i;
            String str2 = mimoAdInfo3.k;
            String e = mimoAdInfo3.e();
            MimoAdInfo mimoAdInfo4 = this.d;
            sixElementsView.a(str, str2, e, mimoAdInfo4.m, mimoAdInfo4.l, mimoAdInfo4.n, z);
            this.c.setVisibility(this.d.x() ? 0 : 4);
            this.c.setOnItemClickListener(this);
        }
        MimoAdInfo mimoAdInfo5 = this.d;
        if (mimoAdInfo5.a1) {
            ClickAreaType clickAreaType = ClickAreaType.TYPE_NATIVE_SHAKE;
            ClickEventType a2 = mimoAdInfo5.a(clickAreaType);
            ClickEventType clickEventType = ClickEventType.CLICK_DISABLE;
            if (a2 != clickEventType && (mimoAdInfo2 = this.d) != null && mimoAdInfo2.a1 && mimoAdInfo2.a(clickAreaType) != clickEventType) {
                removeShakeView();
                this.l = new b8(getContext(), null);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                layoutParams.gravity = 17;
                addView(this.l, layoutParams);
                this.l.a(this.d, new k0(this));
                this.l.c();
            }
        }
        MimoAdInfo mimoAdInfo6 = this.d;
        if (mimoAdInfo6 == null || mimoAdInfo6.a(ClickAreaType.TYPE_UNIVERSAL_SLIDE) == ClickEventType.CLICK_DISABLE) {
            return;
        }
        MimoUniversalSlideView mimoUniversalSlideView = new MimoUniversalSlideView(getContext(), null);
        mimoUniversalSlideView.a(this.d, this);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        if (this.d.p0.trim().startsWith(ijiami_1011.s.s.s.d(new byte[]{16, 85, 19, 0, 0, 13, 55, 0, SignedBytes.MAX_POWER_OF_TWO, 68, 94, 5, 2, 90, 34}, "c6aeec")) || this.d.p0.trim().startsWith(ijiami_1011.s.s.s.d(new byte[]{Ascii.DC2, 86, 66, 93, 1, 87, 41, 10, SignedBytes.MAX_POWER_OF_TWO, 89, 77, 9, 15, 65, 81, 84, 39}, "a508d9")) || this.d.p0.trim().toLowerCase().contains(ijiami_1011.s.s.s.d(new byte[]{81, 95, 93, 10, 15, 7, 19, 14}, "302abf"))) {
            layoutParams2.gravity = 81;
            if (getContext().getResources().getConfiguration().orientation == 1) {
                context = getContext();
                f = 260.0f;
            } else {
                context = getContext();
                f = 121.0f;
            }
            layoutParams2.bottomMargin = w8.a(context, f);
        } else {
            layoutParams2.gravity = 17;
        }
        addView(mimoUniversalSlideView, layoutParams2);
    }

    public void setIClickAreaListener(z7 z7Var) {
        this.j = z7Var;
        setCLickAreaListener(z7Var);
    }

    public void setMute(boolean z) {
        MimoMediaView mimoMediaView = this.b;
        if (mimoMediaView != null) {
            mimoMediaView.setMute(z);
        }
    }

    public j0(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, null, 0);
    }

    @Override // com.miui.zeus.mimo.sdk.view.component.SixElementsView.e
    public void a(String str) {
        r3 r3Var = this.i;
        if (r3Var != null) {
            r3Var.onJumpWebView(str);
        }
    }

    public j0(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.g = true;
    }

    public void a(MimoAdInfo mimoAdInfo) {
        boolean z = !mimoAdInfo.o() || mimoAdInfo.p0.trim().endsWith(ijiami_1011.s.s.s.d(new byte[]{4}, "218714")) || mimoAdInfo.p0.trim().endsWith(ijiami_1011.s.s.s.d(new byte[]{82, 104, 10, 78, 6}, "d79644"));
        int a2 = w8.a(getContext(), z ? 29.1f : 21.8f);
        int a3 = w8.a(getContext(), z ? 334.5f : 349.0f);
        if (this.k.getResources().getConfiguration().orientation == 1) {
            a3 = w8.d(getContext()) - (a2 * 2);
        }
        if (!z) {
            setPadding(w8.a(getContext(), 7.3f), w8.a(getContext(), 7.3f), w8.a(getContext(), 7.3f), 0);
            a3 -= w8.a(getContext(), 7.3f) * 2;
        }
        this.b.setLayoutParams(new RelativeLayout.LayoutParams(a3, mimoAdInfo.p0.trim().endsWith(ijiami_1011.s.s.s.d(new byte[]{109, 0, 76, 1}, "234313")) ? (a3 * 2) / 3 : (a3 * 9) / 16));
    }
}
