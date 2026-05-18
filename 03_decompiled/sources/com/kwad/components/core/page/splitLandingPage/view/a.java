package com.kwad.components.core.page.splitLandingPage.view;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.t.x;
import com.kwad.components.core.video.a;
import com.kwad.components.core.video.e;
import com.kwad.components.core.video.g;
import com.kwad.sdk.R;
import com.kwad.sdk.api.KsAdVideoPlayConfig;
import com.kwad.sdk.contentalliance.a.a.b;
import com.kwad.sdk.core.d.c;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.b.h;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.video.videoview.AdVideoPlayerViewCache;
import com.kwad.sdk.core.video.videoview.a;
import com.kwad.sdk.wrapper.m;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a {
    private ViewGroup CZ;
    private ImageView Ok;

    @Nullable
    private WindowManager aeY;
    private com.kwad.components.core.page.splitLandingPage.a.a aeZ;
    private FrameLayout afa;
    private FrameLayout afb;
    private e afc;
    private final WindowManager.LayoutParams afd = new WindowManager.LayoutParams();
    private InterfaceC0729a afe;
    private a.InterfaceC0796a cG;
    private com.kwad.sdk.core.video.videoview.a cx;
    private ImageView hU;
    private Context mContext;

    /* renamed from: com.kwad.components.core.page.splitLandingPage.view.a$a, reason: collision with other inner class name */
    public interface InterfaceC0729a {
        boolean uP();
    }

    @SuppressLint({"ClickableViewAccessibility", "InflateParams"})
    public a(Context context, com.kwad.components.core.page.splitLandingPage.a.a aVar) {
        if (context == null) {
            return;
        }
        Context wrapContextIfNeed = m.wrapContextIfNeed(context);
        this.mContext = wrapContextIfNeed;
        this.aeZ = aVar;
        WindowManager windowManager = (WindowManager) wrapContextIfNeed.getSystemService("window");
        this.aeY = windowManager;
        if (windowManager == null) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(this.mContext).inflate(R.layout.ksad_split_mini_video, (ViewGroup) null);
        this.CZ = viewGroup;
        this.afa = (FrameLayout) viewGroup.findViewById(R.id.ksad_split_texture);
        this.afb = (FrameLayout) this.CZ.findViewById(R.id.ksad_video_container);
        this.hU = (ImageView) this.CZ.findViewById(R.id.ksad_video_first_frame_container);
        this.Ok = (ImageView) this.CZ.findViewById(R.id.ksad_split_mini_close_btn);
        this.afa.setOnTouchListener(new View.OnTouchListener() { // from class: com.kwad.components.core.page.splitLandingPage.view.a.1
            float aff = 0.0f;
            float afg = 0.0f;

            /* renamed from: top, reason: collision with root package name */
            float f6469top = 0.0f;
            float left = 0.0f;
            long afh = 0;

            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (a.this.afd == null) {
                    return false;
                }
                if (motionEvent.getActionMasked() == 0) {
                    this.aff = motionEvent.getRawX();
                    this.afg = motionEvent.getRawY();
                    this.left = a.this.afd.x;
                    this.f6469top = a.this.afd.y;
                    this.afh = SystemClock.elapsedRealtime();
                    System.out.println(" actionDownX " + this.aff + " actionDownX " + this.aff);
                } else {
                    if (motionEvent.getActionMasked() == 2) {
                        float rawX = motionEvent.getRawX() - this.aff;
                        float rawY = motionEvent.getRawY() - this.afg;
                        if (Math.sqrt((rawX * rawX) + (rawY * rawY)) > 15.0d) {
                            a.this.afd.x = (int) (this.left + rawX);
                            a.this.afd.y = (int) (this.f6469top + rawY);
                            if (a.this.aeY != null) {
                                try {
                                    a.this.aeY.updateViewLayout(a.this.CZ, a.this.afd);
                                } catch (Exception e) {
                                    com.kwad.components.core.d.a.reportSdkCaughtException(e);
                                    c.printStackTraceOnly(e);
                                }
                            }
                        }
                        return true;
                    }
                    if (motionEvent.getActionMasked() == 1) {
                        float rawX2 = motionEvent.getRawX() - this.aff;
                        float rawY2 = motionEvent.getRawY() - this.afg;
                        float elapsedRealtime = SystemClock.elapsedRealtime() - this.afh;
                        if (Math.sqrt((rawX2 * rawX2) + (rawY2 * rawY2)) < 15.0d && elapsedRealtime > 30.0f && elapsedRealtime < 300.0f && a.this.afe != null && a.this.aeZ != null && com.kwad.sdk.core.response.b.a.aJ(com.kwad.sdk.core.response.b.e.eM(a.this.aeZ.getAdTemplate()))) {
                            a.this.afe.uP();
                        }
                    }
                }
                return true;
            }
        });
    }

    public final Animator aV(boolean z) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(x.h(this.CZ, z), x.h(this.hU, z));
        return animatorSet;
    }

    public final boolean isVisible() {
        return this.CZ.getAlpha() > 0.0f;
    }

    public final void uO() {
        this.afc.ad();
    }

    public final boolean uR() {
        if (this.aeZ == null || this.aeY == null) {
            return false;
        }
        c(new KsAdVideoPlayConfig.Builder().videoSoundEnable(this.aeZ.getAdTemplate().mIsAudioEnable).build());
        AdInfo eM = com.kwad.sdk.core.response.b.e.eM(this.aeZ.getAdTemplate());
        int T = com.kwad.sdk.core.response.b.a.T(eM);
        int S = com.kwad.sdk.core.response.b.a.S(eM);
        Rect rect = new Rect();
        DisplayMetrics displayMetrics = this.mContext.getResources().getDisplayMetrics();
        if (T > S) {
            int i = displayMetrics.widthPixels;
            rect.right = i;
            rect.left = i - com.kwad.sdk.c.a.a.a(this.mContext, 86.0f);
            int a2 = displayMetrics.heightPixels - com.kwad.sdk.c.a.a.a(this.mContext, 252.0f);
            rect.bottom = a2;
            rect.top = a2 - com.kwad.sdk.c.a.a.a(this.mContext, 154.0f);
        } else {
            int i2 = displayMetrics.widthPixels;
            rect.right = i2;
            rect.left = i2 - com.kwad.sdk.c.a.a.a(this.mContext, 154.0f);
            int a3 = displayMetrics.heightPixels - com.kwad.sdk.c.a.a.a(this.mContext, 252.0f);
            rect.bottom = a3;
            rect.top = a3 - com.kwad.sdk.c.a.a.a(this.mContext, 86.0f);
        }
        rect.left -= com.kwad.sdk.c.a.a.a(this.mContext, 12.0f);
        int a4 = rect.right - com.kwad.sdk.c.a.a.a(this.mContext, 12.0f);
        rect.right = a4;
        WindowManager.LayoutParams layoutParams = this.afd;
        layoutParams.type = 1003;
        layoutParams.flags = 8;
        layoutParams.gravity = 51;
        layoutParams.format = 1;
        layoutParams.width = displayMetrics.widthPixels;
        layoutParams.height = displayMetrics.heightPixels;
        int i3 = rect.left;
        layoutParams.x = i3;
        layoutParams.y = rect.top;
        layoutParams.width = (a4 - i3) + com.kwad.sdk.c.a.a.a(this.mContext, 12.0f);
        this.afd.height = (rect.bottom - rect.top) + com.kwad.sdk.c.a.a.a(this.mContext, 12.0f);
        float f = (rect.left * displayMetrics.widthPixels) / ((r0 + r4) - rect.right);
        float f2 = (rect.top * displayMetrics.heightPixels) / ((r0 + r3) - rect.bottom);
        this.CZ.setPivotX(f);
        this.CZ.setPivotY(f2);
        this.CZ.setAlpha(0.0f);
        if (this.aeY != null) {
            try {
                if (this.CZ.getWindowToken() == null) {
                    this.aeY.addView(this.CZ, this.afd);
                }
            } catch (Exception e) {
                com.kwad.components.core.d.a.reportSdkCaughtException(e);
                c.printStackTraceOnly(e);
            }
        }
        this.Ok.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.core.page.splitLandingPage.view.a.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                a.this.uO();
                a.this.aV(false).start();
            }
        });
        return true;
    }

    public final void uS() {
        com.kwad.sdk.core.video.videoview.a aVar = this.cx;
        if (aVar == null || aVar.isPlaying()) {
            return;
        }
        this.afc.xF();
    }

    private void c(@NonNull KsAdVideoPlayConfig ksAdVideoPlayConfig) {
        final AdTemplate adTemplate = this.aeZ.getAdTemplate();
        AdInfo eM = com.kwad.sdk.core.response.b.e.eM(adTemplate);
        String url = com.kwad.sdk.core.response.b.a.by(eM).getUrl();
        if (TextUtils.isEmpty(url)) {
            this.hU.setVisibility(8);
        } else {
            this.hU.setImageDrawable(null);
            KSImageLoader.loadImage(this.hU, url, adTemplate);
            this.hU.setVisibility(0);
        }
        String M = com.kwad.sdk.core.response.b.a.M(eM);
        if (TextUtils.isEmpty(M)) {
            return;
        }
        com.kwad.sdk.core.video.videoview.a fr = AdVideoPlayerViewCache.getInstance().fr(M);
        this.cx = fr;
        if (fr == null) {
            this.cx = new com.kwad.sdk.core.video.videoview.a(this.mContext);
            com.kwad.sdk.core.response.b.a.ae(eM);
            this.cx.a(new b.a(adTemplate).a(adTemplate.mVideoPlayerStatus).dO(com.kwad.sdk.core.response.b.e.eO(adTemplate)).dP(h.b(com.kwad.sdk.core.response.b.e.eN(adTemplate))).b(new com.kwad.sdk.contentalliance.a.a.a(adTemplate, System.currentTimeMillis())).IC(), null);
            a.InterfaceC0796a interfaceC0796a = new a.InterfaceC0796a() { // from class: com.kwad.components.core.page.splitLandingPage.view.a.3
                @Override // com.kwad.sdk.core.video.videoview.a.InterfaceC0796a
                public final com.kwad.sdk.core.video.a.c a(b bVar) {
                    if (!((Boolean) com.kwad.sdk.core.config.e.b(com.kwad.sdk.core.config.c.aPD)).booleanValue() || !((Boolean) com.kwad.sdk.core.config.e.b(com.kwad.sdk.core.config.c.aPE)).booleanValue()) {
                        return null;
                    }
                    g gVar = new g(bVar, adTemplate);
                    if (g.isWaynePlayerReady()) {
                        return gVar;
                    }
                    return null;
                }
            };
            this.cG = interfaceC0796a;
            this.cx.setExternalPlayerListener(interfaceC0796a);
            this.cx.setVideoSoundEnable(ksAdVideoPlayConfig.isVideoSoundEnable());
            e eVar = new e(this.mContext, adTemplate, this.cx, ksAdVideoPlayConfig);
            this.afc = eVar;
            eVar.setDataFlowAutoStart(ksAdVideoPlayConfig.isDataFlowAutoStart());
            this.cx.setController(this.afc);
            this.afc.setAutoRelease(false);
        } else {
            e eVar2 = (e) fr.getController();
            this.afc = eVar2;
            eVar2.setAutoRelease(false);
            this.afc.getAdTemplate().mAdWebVideoPageShowing = true;
        }
        this.cx.setVideoSoundEnable(ksAdVideoPlayConfig.isVideoSoundEnable());
        if (this.cx.getParent() != null) {
            ((ViewGroup) this.cx.getParent()).removeView(this.cx);
        }
        if (this.afb.getTag() != null) {
            FrameLayout frameLayout = this.afb;
            frameLayout.removeView((View) frameLayout.getTag());
            this.afb.setTag(null);
        }
        this.afb.addView(this.cx);
        this.afb.setTag(this.cx);
        this.afc.setAlpha(0.01f);
        this.afc.setVideoPlayCallback(new a.c() { // from class: com.kwad.components.core.page.splitLandingPage.view.a.4
            @Override // com.kwad.components.core.video.a.c
            public final void aq() {
            }

            @Override // com.kwad.components.core.video.a.c
            public final void ar() {
                a.this.uO();
                a.this.aV(false).start();
            }

            @Override // com.kwad.components.core.video.a.c
            public final void d(long j) {
            }

            @Override // com.kwad.components.core.video.a.c
            public final void onVideoPlayStart() {
            }
        });
    }

    public final void a(InterfaceC0729a interfaceC0729a) {
        this.afe = interfaceC0729a;
    }
}
