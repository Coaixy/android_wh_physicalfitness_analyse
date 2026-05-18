package com.miui.zeus.mimo.sdk.ad.splash;

import android.view.View;
import android.view.ViewGroup;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.miui.zeus.mimo.sdk.a3;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.common.ViewMeasureHelper;
import com.miui.zeus.mimo.sdk.h4;
import com.miui.zeus.mimo.sdk.m3;
import com.miui.zeus.mimo.sdk.utils.error.MimoAdError;
import ijiami_1011.NCall;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class SplashAdUIController implements a3 {

    /* renamed from: a, reason: collision with root package name */
    public ViewGroup f6603a;
    public MimoAdInfo b;
    public a3 c;
    public m3 d;
    public String e;
    public String f;
    public SplashAdView g;
    public ViewMeasureHelper h;
    public boolean i = true;

    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f6604a;

        public a(View view) {
            this.f6604a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            NCall.IV(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_GET_FIRST_AUDIO_PTS), this});
        }
    }

    @Override // com.miui.zeus.mimo.sdk.a3
    public void a(MimoAdError mimoAdError, h4 h4Var) {
        NCall.IV(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_LAST_VIDEO_DEMUX_TIME), this, mimoAdError, h4Var});
    }

    @Override // com.miui.zeus.mimo.sdk.SplashAd.SplashAdInteractionListener
    public void onAdClick() {
        NCall.IV(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_LAST_AUDIO_DEMUX_TIME), this});
    }

    @Override // com.miui.zeus.mimo.sdk.SplashAd.SplashAdInteractionListener
    public void onAdDismissed() {
        NCall.IV(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_LAST_VIDEO_DECODE_TIME), this});
    }

    @Override // com.miui.zeus.mimo.sdk.SplashAd.SplashAdInteractionListener
    public void onAdRenderFailed(int i, String str) {
        NCall.IV(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_LAST_AUDIO_DECODE_TIME), this, Integer.valueOf(i), str});
    }

    @Override // com.miui.zeus.mimo.sdk.SplashAd.SplashAdInteractionListener
    public void onAdShow() {
        NCall.IV(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_PTS_SYNCED_SEI_NOTIFICATION), this});
    }
}
