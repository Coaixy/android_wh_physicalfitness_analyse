package com.miui.zeus.mimo.sdk.ad.splash;

import android.view.ViewGroup;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.igexin.oppo.BuildConfig;
import com.miui.zeus.mimo.sdk.ADParams;
import com.miui.zeus.mimo.sdk.SplashAd;
import com.miui.zeus.mimo.sdk.a3;
import com.miui.zeus.mimo.sdk.base.BaseAdImpl;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.h4;
import com.miui.zeus.mimo.sdk.utils.error.MimoAdError;
import com.miui.zeus.mimo.sdk.v6;
import ijiami_1011.NCall;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class SplashAdImpl extends BaseAdImpl implements a3 {
    public static final String r = null;
    public SplashAdUIController l;
    public ViewGroup m;
    public SplashAd.SplashAdLoadListener n;
    public SplashAd.SplashAdInteractionListener o;
    public long p;
    public Runnable q = new a();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NCall.IV(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_DROP_AUDIO_PTS), this});
        }
    }

    public class b implements SplashAd.SplashAdLoadListener {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ SplashAd.SplashAdListener f6601a;
        public final /* synthetic */ ViewGroup b;

        public class a implements SplashAd.SplashAdInteractionListener {
            public a() {
            }

            @Override // com.miui.zeus.mimo.sdk.SplashAd.SplashAdInteractionListener
            public void onAdClick() {
                NCall.IV(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_SET_CHECK_SILENCE_INTERVAL), this});
            }

            @Override // com.miui.zeus.mimo.sdk.SplashAd.SplashAdInteractionListener
            public void onAdDismissed() {
                NCall.IV(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_NEED_CHECK_DROP_AUDIO), this});
            }

            @Override // com.miui.zeus.mimo.sdk.SplashAd.SplashAdInteractionListener
            public void onAdRenderFailed(int i, String str) {
                NCall.IV(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_GET_FIRST_VIDEO_POS), this, Integer.valueOf(i), str});
            }

            @Override // com.miui.zeus.mimo.sdk.SplashAd.SplashAdInteractionListener
            public void onAdShow() {
                NCall.IV(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_GET_FIRST_AUDIO_POS), this});
            }
        }

        public b(SplashAd.SplashAdListener splashAdListener, ViewGroup viewGroup) {
            this.f6601a = splashAdListener;
            this.b = viewGroup;
        }

        @Override // com.miui.zeus.mimo.sdk.SplashAd.BaseAdLoadListener
        public void onAdLoadFailed(int i, String str) {
            NCall.IV(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_NOTIFY_ALL_SEI_THRESHOLD), this, Integer.valueOf(i), str});
        }

        @Override // com.miui.zeus.mimo.sdk.SplashAd.BaseAdLoadListener
        public void onAdLoaded() {
            NCall.IV(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_LOADCONTROL_BUFFERINGTIMEOUT), this});
        }

        @Override // com.miui.zeus.mimo.sdk.SplashAd.SplashAdLoadListener
        public void onAdRequestSuccess() {
            NCall.IV(new Object[]{371, this});
        }
    }

    static {
        NCall.IV(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_DROP_AUDIO_COST_TIME)});
    }

    public SplashAdImpl() {
        this.c = true;
    }

    @Override // com.miui.zeus.mimo.sdk.base.BaseAdImpl
    public void a(long j) {
        NCall.IV(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_AV_NO_SYNC_THRESHOLD), this, Long.valueOf(j)});
    }

    @Override // com.miui.zeus.mimo.sdk.base.BaseAdImpl
    public void b() {
        NCall.IV(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_ENABLE_CERT_VERIFY), this});
    }

    @Override // com.miui.zeus.mimo.sdk.base.BaseAdImpl
    public void e() {
        NCall.IV(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_INIT_MTU), this});
    }

    @Override // com.miui.zeus.mimo.sdk.base.BaseAdImpl
    public void f() {
        NCall.IV(new Object[]{357, this});
    }

    @Override // com.miui.zeus.mimo.sdk.base.BaseAdImpl
    public void g() {
        NCall.IV(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_SPEEDX_DROP), this});
    }

    @Override // com.miui.zeus.mimo.sdk.base.BaseAdImpl
    public void h() {
        NCall.IV(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_SPEEDX_DROP_FPS_LIMIT), this});
    }

    @Override // com.miui.zeus.mimo.sdk.SplashAd.SplashAdInteractionListener
    public void onAdClick() {
        NCall.IV(new Object[]{360, this});
    }

    @Override // com.miui.zeus.mimo.sdk.SplashAd.SplashAdInteractionListener
    public void onAdDismissed() {
        NCall.IV(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DECODER_STALL), this});
    }

    @Override // com.miui.zeus.mimo.sdk.SplashAd.SplashAdInteractionListener
    public void onAdRenderFailed(int i, String str) {
        NCall.IV(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_DEMUXER_STALL_THRESHOLD), this, Integer.valueOf(i), str});
    }

    @Override // com.miui.zeus.mimo.sdk.SplashAd.SplashAdInteractionListener
    public void onAdShow() {
        NCall.IV(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_STALL_THRESHOLD), this});
    }

    public void a(ViewGroup viewGroup, ADParams aDParams, SplashAd.SplashAdListener splashAdListener) {
        NCall.IV(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_ALWAYS_DO_AV_SYNC), this, viewGroup, aDParams, splashAdListener});
    }

    @Override // com.miui.zeus.mimo.sdk.base.BaseAdImpl
    public void b(v6 v6Var) {
        NCall.IV(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_OPEN_RESULT), this, v6Var});
    }

    public void a(ViewGroup viewGroup, SplashAd.SplashAdInteractionListener splashAdInteractionListener) {
        NCall.IV(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_IS_TOO_LARGE_AV_DIFF), this, viewGroup, splashAdInteractionListener});
    }

    public void a(ADParams aDParams, SplashAd.SplashAdLoadListener splashAdLoadListener) {
        NCall.IV(new Object[]{Integer.valueOf(BuildConfig.VERSION_CODE), this, aDParams, splashAdLoadListener});
    }

    @Override // com.miui.zeus.mimo.sdk.base.BaseAdImpl
    public void a(MimoAdInfo mimoAdInfo) {
        NCall.IV(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CONFIG_CACHED), this, mimoAdInfo});
    }

    @Override // com.miui.zeus.mimo.sdk.a3
    public void a(MimoAdError mimoAdError, h4 h4Var) {
        NCall.IV(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CHLO_COUNT), this, mimoAdError, h4Var});
    }

    @Override // com.miui.zeus.mimo.sdk.base.BaseAdImpl
    public void a(boolean z) {
        NCall.IV(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS), this, Boolean.valueOf(z)});
    }
}
