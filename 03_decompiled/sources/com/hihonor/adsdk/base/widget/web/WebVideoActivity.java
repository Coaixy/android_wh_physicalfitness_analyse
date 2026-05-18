package com.hihonor.adsdk.base.widget.web;

import android.content.res.Configuration;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import com.hihonor.adsdk.base.R;
import com.hihonor.adsdk.base.api.BaseAd;
import com.hihonor.adsdk.base.bean.Video;
import com.hihonor.adsdk.base.player.HnWebPlayerView;
import com.hihonor.adsdk.base.widget.RadiusFrameLayout;
import com.hihonor.adsdk.common.video.OnVideoPlayListener;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class WebVideoActivity extends WebCommonActivity {
    protected static final String x = "WebVideoActivity";
    private static final String y = "scene_source";
    protected static final String z = "is_media_use_custom_video";
    private HnWebPlayerView l;
    private View m;
    private View n;
    private TextView o;
    private View p;
    private Video q;
    private ImageView r;
    private View s;
    private RadiusFrameLayout u;
    private boolean v;
    private boolean t = false;
    private final OnVideoPlayListener w = new a();

    public class a extends OnVideoPlayListener {
        public a() {
        }

        @Override // com.hihonor.adsdk.common.video.OnVideoPlayListener
        public void onProgressUpdate(long j, long j2, long j3) {
            String hnadsa = com.hihonor.adsdk.base.player.b.hnadsa(j, j3);
            if (WebVideoActivity.this.o != null) {
                WebVideoActivity.this.o.setText(hnadsa);
            }
        }

        @Override // com.hihonor.adsdk.common.video.OnVideoPlayListener
        public void onVideoBuffering(boolean z) {
            com.hihonor.adsdk.common.b.b.hnadsc(WebVideoActivity.x, "web--->onVideoBuffering,isBuffering:" + z, new Object[0]);
        }

        @Override // com.hihonor.adsdk.common.video.OnVideoPlayListener
        public void onVideoEnd() {
            com.hihonor.adsdk.common.b.b.hnadsc(WebVideoActivity.x, "web--->onVideoEnd", new Object[0]);
            WebVideoActivity.this.hnadsa(true);
        }

        @Override // com.hihonor.adsdk.common.video.OnVideoPlayListener
        public void onVideoError(int i, String str) {
            com.hihonor.adsdk.common.b.b.hnadsc(WebVideoActivity.x, "web--->onVideoError,errorCode: " + i + ",message: " + str, new Object[0]);
        }

        @Override // com.hihonor.adsdk.common.video.OnVideoPlayListener
        public void onVideoMute(boolean z) {
            com.hihonor.adsdk.common.b.b.hnadsc(WebVideoActivity.x, "web--->onVideoMute,isMute: " + z, new Object[0]);
        }

        @Override // com.hihonor.adsdk.common.video.OnVideoPlayListener
        public void onVideoPause() {
            com.hihonor.adsdk.common.b.b.hnadsc(WebVideoActivity.x, "web--->onVideoPause", new Object[0]);
        }

        @Override // com.hihonor.adsdk.common.video.OnVideoPlayListener
        public void onVideoResume() {
            com.hihonor.adsdk.common.b.b.hnadsc(WebVideoActivity.x, "web--->onVideoResume", new Object[0]);
        }

        @Override // com.hihonor.adsdk.common.video.OnVideoPlayListener
        public void onVideoStart() {
            WebVideoActivity.this.hnadsa(false);
            com.hihonor.adsdk.common.b.b.hnadsc(WebVideoActivity.x, "web--->onVideoStart", new Object[0]);
        }
    }

    public class b implements Runnable {
        final /* synthetic */ int hnadsd;

        public b(int i) {
            this.hnadsd = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            WebVideoActivity webVideoActivity = WebVideoActivity.this;
            webVideoActivity.hnadse(this.hnadsd + webVideoActivity.l.getHeight());
        }
    }

    private int b() {
        return R.layout.honor_ads_web_video_landingpage_bottom;
    }

    private native void c();

    private native void d();

    private native void e();

    private native void f();

    public static native void hnadsa(BaseAd baseAd, int i);

    /* JADX INFO: Access modifiers changed from: private */
    public native void hnadsa(boolean z2);

    private native void hnadsb(boolean z2);

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void hnadse(View view) {
        HnWebPlayerView hnWebPlayerView = this.l;
        if (hnWebPlayerView != null) {
            boolean isMuted = hnWebPlayerView.isMuted();
            com.hihonor.adsdk.common.b.b.hnadsc(x, "onClick,muted: " + isMuted, new Object[0]);
            boolean z2 = isMuted ^ true;
            this.l.setMuted(z2);
            hnadsb(z2);
        }
    }

    @Override // com.hihonor.adsdk.base.widget.web.WebCommonActivity
    public native void hnadsa(@NonNull Configuration configuration);

    @Override // com.hihonor.adsdk.base.widget.web.WebCommonActivity
    public native void hnadsf(int i);

    @Override // com.hihonor.adsdk.base.widget.web.WebCommonActivity, com.hihonor.adsdk.base.widget.base.c
    public native void hnadsv();

    @Override // com.hihonor.adsdk.base.widget.web.WebCommonActivity
    @DrawableRes
    public int hnadsx() {
        return R.drawable.honor_ads_bg_shadow_top_video;
    }

    @Override // com.hihonor.adsdk.base.widget.web.WebCommonActivity
    public native View hnadsy();

    @Override // com.hihonor.adsdk.base.widget.base.f, android.app.Activity
    public native void onDestroy();

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void hnadsf(View view) {
        com.hihonor.adsdk.common.b.b.hnadsc(x, "webVideo replay--->start", new Object[0]);
        HnWebPlayerView hnWebPlayerView = this.l;
        if (hnWebPlayerView != null) {
            hnWebPlayerView.replay();
        }
    }
}
