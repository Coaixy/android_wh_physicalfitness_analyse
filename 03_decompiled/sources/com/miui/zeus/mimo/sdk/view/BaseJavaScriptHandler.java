package com.miui.zeus.mimo.sdk.view;

import android.webkit.JavascriptInterface;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import ijiami_1011.NCall;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class BaseJavaScriptHandler {
    @JavascriptInterface
    public void cancelDownloadAppDirectly() {
        NCall.IV(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_AUDIO_FIRSTSEG_CONNECT_TIME), this});
    }

    @JavascriptInterface
    public boolean checkAppInstall() {
        return NCall.IZ(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_VIDEO_FIRSTSEG_CONNECT_TIME), this});
    }

    @JavascriptInterface
    public void clickAppIntroduction() {
        NCall.IV(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_HTTP_RES_FINISH_TIME), this});
    }

    @JavascriptInterface
    public void clickAppPermission() {
        NCall.IV(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_MPD_DNS_TIME), this});
    }

    @JavascriptInterface
    public void clickAppPrivacy() {
        NCall.IV(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_PARAM_SEND_OUTLET_TIME), this});
    }

    @JavascriptInterface
    public void onClick(String str) {
        NCall.IV(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_FIRST_VIDEO_SEND_OUTLET_TIME), this, str});
    }

    @JavascriptInterface
    public void onClose() {
        NCall.IV(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_TIMESCALE_ENABLE), this});
    }

    @JavascriptInterface
    public void onVolumeStatusChanged(int i) {
        NCall.IV(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_AVNOSYNC_REPORT_THRES), this, Integer.valueOf(i)});
    }

    @JavascriptInterface
    public boolean checkAppInstall(String str) {
        return NCall.IZ(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_HTTP_REQ_FINISH_TIME), this, str});
    }
}
