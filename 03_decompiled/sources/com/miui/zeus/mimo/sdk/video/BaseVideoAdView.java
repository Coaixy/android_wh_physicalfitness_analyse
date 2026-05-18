package com.miui.zeus.mimo.sdk.video;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.miui.zeus.comp.videoplayer.PlayState;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.f6;
import com.miui.zeus.mimo.sdk.i;
import com.miui.zeus.mimo.sdk.i6;
import com.miui.zeus.mimo.sdk.m;
import com.miui.zeus.mimo.sdk.n3;
import com.miui.zeus.mimo.sdk.track.info.AdEvent;
import com.miui.zeus.mimo.sdk.video.TextureVideoView;
import com.miui.zeus.mimo.sdk.view.component.ImageICP;
import com.miui.zeus.mimo.sdk.y6;
import ijiami_1011.s.s.s;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.io.encoding.Base64;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class BaseVideoAdView extends FrameLayout {
    public static final String u = "BaseVideoAdView";

    /* renamed from: a, reason: collision with root package name */
    public boolean f6911a;
    public TextureVideoView b;
    public ImageICP c;
    public final List<y6> d;
    public boolean e;
    public boolean f;
    public int g;
    public int h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;
    public boolean m;
    public MimoAdInfo n;
    public File o;
    public boolean p;
    public final TextureVideoView.c q;
    public final TextureVideoView.e r;
    public final TextureVideoView.f s;
    public final Runnable t;

    public class a implements TextureVideoView.c {
        public a() {
        }
    }

    public class b implements TextureVideoView.e {
        public b() {
        }
    }

    public class c implements TextureVideoView.f {
        public c() {
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TextureVideoView textureVideoView;
            int currentPosition;
            BaseVideoAdView baseVideoAdView;
            int i;
            BaseVideoAdView baseVideoAdView2 = BaseVideoAdView.this;
            if (baseVideoAdView2.f && baseVideoAdView2.h <= baseVideoAdView2.g && baseVideoAdView2.p) {
                try {
                    try {
                        for (y6 y6Var : baseVideoAdView2.d) {
                            BaseVideoAdView baseVideoAdView3 = BaseVideoAdView.this;
                            y6Var.onVideoProgressUpdate(baseVideoAdView3.h, baseVideoAdView3.g);
                        }
                        baseVideoAdView = BaseVideoAdView.this;
                        i = baseVideoAdView.h + 1000;
                        baseVideoAdView.h = i;
                    } catch (Exception e) {
                        m.b(BaseVideoAdView.u, s.d(new byte[]{48, 19, 93, 71, 78, Ascii.EM, 17, 10, 65, 89, 67, 15, 14, 8, Ascii.CAN, 80, 79, 90, 4, Ascii.NAK, 70, 89, 88, 8}, "af8579"), e);
                        baseVideoAdView = BaseVideoAdView.this;
                        if (baseVideoAdView.h > baseVideoAdView.g) {
                            Iterator<y6> it = baseVideoAdView.d.iterator();
                            while (it.hasNext()) {
                                it.next().onPicEnd();
                            }
                        }
                    }
                    if (i > baseVideoAdView.g) {
                        Iterator<y6> it2 = baseVideoAdView.d.iterator();
                        while (it2.hasNext()) {
                            it2.next().onPicEnd();
                        }
                        BaseVideoAdView.this.a(AdEvent.PIC_FINISH);
                        return;
                    }
                    baseVideoAdView.postDelayed(baseVideoAdView.t, 1000L);
                    return;
                } finally {
                    BaseVideoAdView baseVideoAdView4 = BaseVideoAdView.this;
                    if (baseVideoAdView4.h > baseVideoAdView4.g) {
                        Iterator<y6> it3 = baseVideoAdView4.d.iterator();
                        while (it3.hasNext()) {
                            it3.next().onPicEnd();
                        }
                        BaseVideoAdView.this.a(AdEvent.PIC_FINISH);
                    } else {
                        baseVideoAdView4.postDelayed(baseVideoAdView4.t, 1000L);
                    }
                }
            }
            if (!baseVideoAdView2.f6911a || (textureVideoView = baseVideoAdView2.b) == null) {
                return;
            }
            try {
                try {
                    if (textureVideoView.isPlaying() && (currentPosition = BaseVideoAdView.this.b.getCurrentPosition()) >= 0) {
                        int duration = BaseVideoAdView.this.b.getDuration();
                        if (duration < 0 || currentPosition > duration) {
                            TextureVideoView textureVideoView2 = BaseVideoAdView.this.b;
                            if (textureVideoView2.s) {
                                textureVideoView2.seekTo(0);
                            } else {
                                textureVideoView2.pause();
                                BaseVideoAdView.a(BaseVideoAdView.this);
                            }
                        } else {
                            int i2 = (int) ((currentPosition * 100.0f) / duration);
                            m.d(BaseVideoAdView.u, s.d(new byte[]{117, 19, SignedBytes.MAX_POWER_OF_TWO, Ascii.SYN, 0, 94, Ascii.NAK, 69, 66, 95, 68, 15, 66, 15, 93, 10, 95, 16}, "6f2de0") + i2 + s.d(new byte[]{65}, "d1ce2f"));
                            ImageICP imageICP = BaseVideoAdView.this.c;
                            if (imageICP != null) {
                                imageICP.setVisibility(8);
                            }
                            BaseVideoAdView.a(BaseVideoAdView.this, i2);
                            Iterator<y6> it4 = BaseVideoAdView.this.d.iterator();
                            while (it4.hasNext()) {
                                it4.next().onVideoProgressUpdate(currentPosition, duration);
                            }
                        }
                    }
                } catch (Exception e2) {
                    m.b(BaseVideoAdView.u, s.d(new byte[]{101, 68, 80, 68, 77, Ascii.DC4, 17, 10, 65, 89, 67, 15, 91, 95, Ascii.NAK, 83, 76, 87, 4, Ascii.NAK, 70, 89, 88, 8}, "415644"), e2);
                }
                BaseVideoAdView baseVideoAdView5 = BaseVideoAdView.this;
                baseVideoAdView5.postDelayed(baseVideoAdView5.t, 500L);
            } finally {
                BaseVideoAdView baseVideoAdView6 = BaseVideoAdView.this;
                baseVideoAdView6.postDelayed(baseVideoAdView6.t, 500L);
            }
        }
    }

    public BaseVideoAdView(Context context) {
        this(context, null);
    }

    public void a() {
        TextureVideoView textureVideoView = this.b;
        if (textureVideoView != null && textureVideoView.isPlaying()) {
            this.b.pause();
            Iterator<y6> it = this.d.iterator();
            while (it.hasNext()) {
                it.next().onVideoPause();
            }
            if (this.l) {
                a(AdEvent.VIDEO_PAUSE);
            }
        }
        removeCallbacks(this.t);
    }

    public void b() {
        try {
            this.b.e();
            removeCallbacks(this.t);
            this.d.clear();
            this.b.setOnCompletionListener(null);
            this.b.setOnPreparedListener(null);
            this.b.setOnRenderListener(null);
        } catch (Exception unused) {
        }
    }

    public abstract void b(Context context);

    public void c() {
        TextureVideoView textureVideoView = this.b;
        if (textureVideoView == null || textureVideoView.isPlaying()) {
            return;
        }
        TextureVideoView textureVideoView2 = this.b;
        i iVar = textureVideoView2.e;
        if (iVar != null && iVar.getPlayState() != PlayState.PLAYING) {
            textureVideoView2.e.start();
        }
        Iterator<y6> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().onVideoResume();
        }
        if (this.l) {
            a(AdEvent.VIDEO_RESUME);
        }
        removeCallbacks(this.t);
        post(this.t);
    }

    public MimoAdInfo getAdInfo() {
        return this.n;
    }

    public abstract ImageICP getBackgroundImageView();

    public abstract TextureVideoView getTextureVideoView();

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public void setLooping(boolean z) {
        TextureVideoView textureVideoView = this.b;
        if (textureVideoView != null) {
            textureVideoView.setLooping(z);
        }
    }

    public void setMute(boolean z) {
        if (this.e == z) {
            return;
        }
        this.e = z;
        this.b.setMute(z);
        boolean z2 = this.e;
        Iterator<y6> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().onVolumeChanged(z2);
        }
    }

    public void setOnVideoAdListener(y6 y6Var) {
        if (this.d.contains(y6Var)) {
            return;
        }
        this.d.add(y6Var);
    }

    public void setPicStartCountDown(boolean z) {
        this.p = z;
    }

    public BaseVideoAdView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BaseVideoAdView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.d = new ArrayList();
        this.e = true;
        this.f = false;
        this.p = true;
        this.q = new a();
        this.r = new b();
        this.s = new c();
        this.t = new d();
        a(context);
    }

    public static void a(BaseVideoAdView baseVideoAdView) {
        baseVideoAdView.f6911a = false;
        Iterator<y6> it = baseVideoAdView.d.iterator();
        while (it.hasNext()) {
            it.next().onVideoEnd();
        }
        if (baseVideoAdView.m) {
            return;
        }
        baseVideoAdView.m = true;
        baseVideoAdView.a(AdEvent.VIDEO_FINISH);
    }

    public static void a(BaseVideoAdView baseVideoAdView, int i) {
        AdEvent adEvent;
        baseVideoAdView.getClass();
        if (i >= 25 && !baseVideoAdView.i) {
            baseVideoAdView.i = true;
            adEvent = AdEvent.VIDEO_Q1;
        } else if (i >= 50 && !baseVideoAdView.j) {
            baseVideoAdView.j = true;
            adEvent = AdEvent.VIDEO_Q2;
        } else if (i >= 75 && !baseVideoAdView.k) {
            baseVideoAdView.k = true;
            adEvent = AdEvent.VIDEO_Q3;
        } else {
            if (i < 95 || baseVideoAdView.m) {
                return;
            }
            baseVideoAdView.m = true;
            adEvent = AdEvent.VIDEO_FINISH;
        }
        baseVideoAdView.a(adEvent);
    }

    public static void a(BaseVideoAdView baseVideoAdView, boolean z, String str, String str2) {
        String str3;
        n3 n3Var;
        String d2;
        String d3;
        MimoAdInfo mimoAdInfo = baseVideoAdView.n;
        if (mimoAdInfo == null) {
            return;
        }
        if (mimoAdInfo.p()) {
            MimoAdInfo mimoAdInfo2 = baseVideoAdView.n;
            str3 = mimoAdInfo2.u;
            n3Var = mimoAdInfo2.e0;
            d2 = s.d(new byte[]{53, 45, 116, 113, 41, 62, 45, 42, 115, 116}, "cd04fa");
            d3 = z ? s.d(new byte[]{68, 88, 83, 80, 14, 58, 14, 11, 94, 89, 89, 3, 109, 87, 86, 92, 13, 58, 13, 10, 83, 84}, "2175ae") : s.d(new byte[]{68, 12, 81, 84, 95, 62, 14, 11, 94, 89, 89, 3, 109, Ascii.SYN, SignedBytes.MAX_POWER_OF_TWO, 82, 83, 4, Ascii.DC2, Ascii.SYN, 109, 92, 88, 7, 86}, "2e510a");
        } else {
            File file = baseVideoAdView.o;
            if (file == null || !file.exists()) {
                return;
            }
            MimoAdInfo mimoAdInfo3 = baseVideoAdView.n;
            str3 = mimoAdInfo3.u;
            n3Var = mimoAdInfo3.e0;
            d2 = s.d(new byte[]{50, 113, 118, 118, 45, 109, 45, 42, 115, 116}, "d823b2");
            d3 = z ? s.d(new byte[]{79, 95, 86, 83, 86, Base64.padSymbol, 2, 4, 81, 88, 82, 57, 95, 87, 91, 90, 102, 14, 14, 4, 86}, "96269b") : s.d(new byte[]{Ascii.DC2, 91, 87, 86, 94, 57, 2, 4, 81, 88, 82, 57, Ascii.ETB, 71, 80, 80, 84, Ascii.NAK, Ascii.DC2, 58, 94, 95, 86, 2}, "d2331f");
        }
        com.miui.zeus.mimo.sdk.b.a(str3, n3Var, d2, d3, System.currentTimeMillis(), str, str2);
    }

    public final void a(Context context) {
        b(context);
        this.b = getTextureVideoView();
        this.c = getBackgroundImageView();
        this.b.setOnCompletionListener(this.q);
        this.b.setOnPreparedListener(this.r);
        this.b.setOnRenderListener(this.s);
        boolean z = this.e;
        Iterator<y6> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().onVolumeChanged(z);
        }
    }

    public final void a(AdEvent adEvent) {
        MimoAdInfo mimoAdInfo;
        f6 f6Var;
        if (this.n.p()) {
            mimoAdInfo = this.n;
            String valueOf = String.valueOf(true);
            f6Var = new f6();
            f6Var.c = valueOf;
        } else {
            mimoAdInfo = this.n;
            String valueOf2 = String.valueOf(false);
            f6Var = new f6();
            f6Var.c = valueOf2;
        }
        com.miui.zeus.mimo.sdk.b.a(adEvent, mimoAdInfo, (i6) null, f6Var);
    }
}
