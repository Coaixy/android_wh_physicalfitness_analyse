package com.kwad.sdk.core.video.videoview;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.media.AudioManager;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.TextureView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.internal.view.SupportMenu;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.model.VideoPlayerStatus;
import com.kwad.sdk.core.video.a.c;
import com.kwad.sdk.core.video.a.e;
import com.kwad.sdk.core.video.a.f;
import com.kwad.sdk.core.view.AdBasePvFrameLayout;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.a.i;
import com.kwad.sdk.utils.ai;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.by;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

@Deprecated
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a extends AdBasePvFrameLayout implements TextureView.SurfaceTextureListener, c {
    private static AtomicBoolean aYE = new AtomicBoolean(false);
    private int UM;
    private AudioManager aYA;
    private com.kwad.sdk.core.video.a aYB;
    private b aYC;
    private boolean aYD;
    private boolean aYF;
    private boolean aYG;
    private ImageView aYH;
    private boolean aYI;
    private com.kwad.sdk.core.video.a.c alT;
    private int alU;
    private long alV;
    private com.kwad.sdk.contentalliance.a.a.b alX;
    private c.e ami;
    private c.i amj;
    private c.b amk;
    private c.InterfaceC0795c aml;
    private c.d amm;
    private c.a amn;
    private SurfaceTexture amv;
    private TextView amw;
    private Surface amx;
    private InterfaceC0796a cG;
    private FrameLayout dt;
    private com.kwad.sdk.contentalliance.a.a.a fo;
    private Context mContext;
    private Map<String, String> mHeaders;
    private String mUrl;
    private final long maxTimeOut;

    /* renamed from: com.kwad.sdk.core.video.videoview.a$a, reason: collision with other inner class name */
    public interface InterfaceC0796a {
        com.kwad.sdk.core.video.a.c a(com.kwad.sdk.contentalliance.a.a.b bVar);
    }

    public a(Context context) {
        this(context, null);
    }

    private ImageView OC() {
        ImageView imageView = new ImageView(this.mContext);
        addView(imageView, new FrameLayout.LayoutParams(-1, -1));
        return imageView;
    }

    private boolean OD() {
        return this.UM == 6;
    }

    private void OF() {
        if (this.alT == null) {
            f fVar = (f) ServiceProvider.get(f.class);
            boolean z = fVar != null && fVar.Fr();
            boolean z2 = fVar != null && fVar.Fs();
            InterfaceC0796a interfaceC0796a = this.cG;
            com.kwad.sdk.core.video.a.c a2 = interfaceC0796a != null ? interfaceC0796a.a(this.alX) : null;
            if ((z && e.HV() && e.OB()) || a2 == null) {
                this.alT = e.a(this.mContext, false, z, z2, 0);
            } else {
                this.alT = a2;
            }
            this.alT.setAudioStreamType(3);
            if (this.aYF) {
                return;
            }
            this.alT.setVolume(0.0f, 0.0f);
        }
    }

    private void OG() {
        this.dt.removeView(this.aYB);
        this.dt.addView(this.aYB, 0, new FrameLayout.LayoutParams(-1, -1, 17));
    }

    private void OH() {
        if (!com.kwad.framework.c.a.oF.booleanValue() || this.alT == null || this.dt == null) {
            return;
        }
        if (this.amw == null) {
            this.amw = new TextView(this.mContext);
        }
        this.dt.removeView(this.amw);
        this.amw.setText(String.valueOf(this.alT.getMediaPlayerType()));
        this.amw.setTextColor(SupportMenu.CATEGORY_MASK);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 53;
        this.dt.addView(this.amw, r1.getChildCount() - 1, layoutParams);
    }

    private void OI() {
        com.kwad.sdk.contentalliance.a.a.a aVar;
        this.dt.setKeepScreenOn(true);
        com.kwad.sdk.core.video.a.c cVar = this.alT;
        if (cVar == null) {
            com.kwad.sdk.core.d.c.w("KSVideoPlayerViewView", "mMediaPlayer is null");
            return;
        }
        cVar.b(this.ami);
        this.alT.a(this.amj);
        this.alT.a(this.amk);
        this.alT.a(this.aml);
        this.alT.c(this.amm);
        this.alT.a(this.amn);
        try {
            com.kwad.sdk.contentalliance.a.a.b bVar = this.alX;
            if (bVar != null && (aVar = this.fo) != null) {
                bVar.aJZ = aVar;
            }
            this.alT.b(bVar);
            if (this.amx == null) {
                this.amx = new Surface(this.amv);
            }
            this.alT.setSurface(this.amx);
            if (this.alT.prepareAsync()) {
                this.UM = 1;
                this.aYC.onPlayStateChanged(1);
                com.kwad.sdk.core.d.c.i("KSVideoPlayerViewView", "STATE_PREPARING");
            }
        } catch (Exception e) {
            com.kwad.sdk.core.d.c.printStackTrace(e);
            com.kwad.sdk.core.d.c.e("KSVideoPlayerViewView", "打开播放器发生错误", e);
        }
    }

    private void OJ() {
        AudioManager audioManager = this.aYA;
        if (audioManager != null) {
            audioManager.abandonAudioFocus(null);
            this.aYA = null;
        }
        com.kwad.sdk.core.video.a.c cVar = this.alT;
        if (cVar != null) {
            cVar.release();
            this.alT = null;
            com.kwad.sdk.core.video.a.a.a.fq("videoFinishPlay");
        }
        by.runOnUiThread(new bi() { // from class: com.kwad.sdk.core.video.videoview.a.7
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                a.this.dt.removeView(a.this.aYB);
            }
        });
        Surface surface = this.amx;
        if (surface != null) {
            surface.release();
            this.amx = null;
        }
        SurfaceTexture surfaceTexture = this.amv;
        if (surfaceTexture != null) {
            surfaceTexture.release();
            this.amv = null;
        }
        this.UM = 0;
    }

    private void fl(AdTemplate adTemplate) {
        i iVar = (i) ServiceProvider.get(i.class);
        if (iVar != null) {
            iVar.load(this.aYH, com.kwad.sdk.core.response.b.e.eQ(adTemplate), adTemplate);
        }
    }

    private void init() {
        this.aYH = OC();
        this.dt = new FrameLayout(this.mContext);
        addView(this.dt, new FrameLayout.LayoutParams(-1, -1));
    }

    private boolean isPreparing() {
        return this.UM == 1;
    }

    private void setPlayType(int i) {
        VideoPlayerStatus videoPlayerStatus;
        com.kwad.sdk.contentalliance.a.a.b bVar = this.alX;
        if (bVar == null || (videoPlayerStatus = bVar.videoPlayerStatus) == null) {
            return;
        }
        videoPlayerStatus.mVideoPlayerType = i;
    }

    private void xt() {
        if (this.aYB == null) {
            com.kwad.sdk.core.video.a aVar = new com.kwad.sdk.core.video.a(this.mContext);
            this.aYB = aVar;
            aVar.setSurfaceTextureListener(this);
        }
    }

    @Override // com.kwad.sdk.core.video.videoview.c
    public final boolean OE() {
        return this.UM == 7;
    }

    public final void OK() {
        if (this.aYD) {
            if (isPlaying() || OD() || OE() || isPaused()) {
                ai.e(this.mContext, this.mUrl, getCurrentPosition());
            } else if (isCompleted()) {
                ai.e(this.mContext, this.mUrl, 0L);
            }
        }
        OJ();
        b bVar = this.aYC;
        if (bVar != null) {
            bVar.reset();
        }
        this.aYI = false;
    }

    public final void a(@NonNull com.kwad.sdk.contentalliance.a.a.b bVar, Map<String, String> map) {
        this.alX = bVar;
        this.mUrl = bVar.videoUrl;
        this.mHeaders = null;
        fl(bVar.adTemplate);
    }

    @Override // com.kwad.sdk.core.video.videoview.c
    public final int getBufferPercentage() {
        return this.alU;
    }

    public final b getController() {
        return this.aYC;
    }

    @Override // com.kwad.sdk.core.video.videoview.c
    public final long getCurrentPosition() {
        com.kwad.sdk.core.video.a.c cVar = this.alT;
        if (cVar != null) {
            return cVar.getCurrentPosition();
        }
        return 0L;
    }

    @Override // com.kwad.sdk.core.video.videoview.c
    public final long getDuration() {
        com.kwad.sdk.core.video.a.c cVar = this.alT;
        if (cVar != null) {
            return cVar.getDuration();
        }
        return 0L;
    }

    public final int getMaxVolume() {
        AudioManager audioManager = this.aYA;
        if (audioManager != null) {
            return audioManager.getStreamMaxVolume(3);
        }
        return 0;
    }

    @Override // com.kwad.sdk.core.video.videoview.c
    public final int getMediaPlayerType() {
        com.kwad.sdk.core.video.a.c cVar = this.alT;
        if (cVar != null) {
            return cVar.getMediaPlayerType();
        }
        return 0;
    }

    public final b getVideoController() {
        return this.aYC;
    }

    public final int getVolume() {
        AudioManager audioManager = this.aYA;
        if (audioManager != null) {
            return audioManager.getStreamVolume(3);
        }
        return 0;
    }

    public final boolean isCompleted() {
        return this.UM == 9;
    }

    @Override // com.kwad.sdk.core.video.videoview.c
    public final boolean isIdle() {
        return this.UM == 0;
    }

    @Override // com.kwad.sdk.core.video.videoview.c
    public final boolean isPaused() {
        return this.UM == 5;
    }

    public final boolean isPlaying() {
        return this.UM == 4;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        SurfaceTexture surfaceTexture2 = this.amv;
        if (surfaceTexture2 != null) {
            this.aYB.setSurfaceTexture(surfaceTexture2);
        } else {
            this.amv = surfaceTexture;
            OI();
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // com.kwad.sdk.core.video.videoview.c
    public final void pause() {
        com.kwad.sdk.core.video.a.c cVar = this.alT;
        if (cVar == null) {
            return;
        }
        int i = this.UM;
        if (i == 4) {
            cVar.pause();
            com.kwad.sdk.core.video.a.a.a.fq("videoPausePlay");
            this.UM = 5;
            this.aYC.onPlayStateChanged(5);
            com.kwad.sdk.core.d.c.i("KSVideoPlayerViewView", "STATE_PAUSED");
            return;
        }
        if (i == 6) {
            cVar.pause();
            com.kwad.sdk.core.video.a.a.a.fq("videoPausePlay");
            this.UM = 7;
            this.aYC.onPlayStateChanged(7);
            com.kwad.sdk.core.d.c.i("KSVideoPlayerViewView", "STATE_BUFFERING_PAUSED");
        }
    }

    @Override // com.kwad.sdk.core.video.videoview.c
    public final void release() {
        if (isPreparing()) {
            this.aYI = true;
            postDelayed(new bi() { // from class: com.kwad.sdk.core.video.videoview.a.8
                @Override // com.kwad.sdk.utils.bi
                public final void doTask() {
                    if (a.this.aYI) {
                        a.this.OK();
                    }
                }
            }, 10000L);
            return;
        }
        if (this.aYD) {
            if (isPlaying() || OD() || OE() || isPaused()) {
                ai.e(this.mContext, this.mUrl, getCurrentPosition());
            } else if (isCompleted()) {
                ai.e(this.mContext, this.mUrl, 0L);
            }
        }
        OJ();
        b bVar = this.aYC;
        if (bVar != null) {
            bVar.reset();
        }
        this.aYI = false;
    }

    @Override // com.kwad.sdk.core.video.videoview.c
    public final void restart() {
        int i = this.UM;
        if (i == 5) {
            this.alT.start();
            com.kwad.sdk.core.video.a.a.a.fq("videoResumePlay");
            this.UM = 4;
            this.aYC.onPlayStateChanged(4);
            setPlayType(2);
            com.kwad.sdk.core.d.c.i("KSVideoPlayerViewView", "STATE_PLAYING");
            return;
        }
        if (i == 7) {
            this.alT.start();
            com.kwad.sdk.core.video.a.a.a.fq("videoResumePlay");
            this.UM = 6;
            this.aYC.onPlayStateChanged(6);
            com.kwad.sdk.core.d.c.i("KSVideoPlayerViewView", "STATE_BUFFERING_PLAYING");
            return;
        }
        if (i == 9 || i == -1) {
            this.alT.reset();
            OI();
            setPlayType(3);
        } else {
            com.kwad.sdk.core.d.c.i("KSVideoPlayerViewView", "KSVideoPlayer在状态为 " + this.UM + " 时不能调用restart()方法.");
        }
    }

    public final void seekTo(int i) {
        com.kwad.sdk.core.video.a.c cVar = this.alT;
        if (cVar != null) {
            cVar.seekTo(i);
        }
    }

    public final void setController(b bVar) {
        this.dt.removeView(this.aYC);
        this.aYC = bVar;
        bVar.reset();
        this.dt.addView(this.aYC, new FrameLayout.LayoutParams(-1, -1));
    }

    public final void setExternalPlayerListener(InterfaceC0796a interfaceC0796a) {
        this.cG = interfaceC0796a;
    }

    @Override // com.kwad.sdk.core.video.videoview.c
    public final void setKsPlayLogParam(@NonNull com.kwad.sdk.contentalliance.a.a.a aVar) {
        this.fo = aVar;
    }

    public final void setLooping(boolean z) {
        com.kwad.sdk.core.video.a.c cVar = this.alT;
        if (cVar != null) {
            cVar.setLooping(z);
        }
    }

    public final void setPortraitFullscreen(boolean z) {
        this.aYG = z;
    }

    public final void setVideoSoundEnable(boolean z) {
        this.aYF = z;
        com.kwad.sdk.core.video.a.c cVar = this.alT;
        if (cVar != null) {
            if (z) {
                cVar.setVolume(1.0f, 1.0f);
            } else {
                cVar.setVolume(0.0f, 0.0f);
            }
        }
    }

    public final void setVolume(int i) {
        AudioManager audioManager = this.aYA;
        if (audioManager != null) {
            audioManager.setStreamVolume(3, i, 0);
        }
    }

    @Override // com.kwad.sdk.core.video.videoview.c
    public final void start() {
        VideoPlayerStatus videoPlayerStatus;
        if (this.UM != 0) {
            com.kwad.sdk.core.d.c.i("KSVideoPlayerViewView", "KSVideoPlayer只有在状态为STATE_IDLE时才能调用start方法.");
            return;
        }
        OF();
        xt();
        OG();
        OH();
        com.kwad.sdk.contentalliance.a.a.b bVar = this.alX;
        if (bVar != null && (videoPlayerStatus = bVar.videoPlayerStatus) != null) {
            if (videoPlayerStatus.mVideoPlayerType == 0) {
                setPlayType(1);
            } else {
                setPlayType(3);
            }
        }
        com.kwad.sdk.core.video.a.a.a.fq("videoStartPlay");
    }

    private a(Context context, AttributeSet attributeSet) {
        super(context, null);
        this.UM = 0;
        this.aYD = false;
        this.aYF = false;
        this.aYG = false;
        this.maxTimeOut = 10000L;
        this.ami = new c.e() { // from class: com.kwad.sdk.core.video.videoview.a.1
            @Override // com.kwad.sdk.core.video.a.c.e
            public final void a(com.kwad.sdk.core.video.a.c cVar) {
                try {
                    a.this.UM = 2;
                    a.this.aYC.onPlayStateChanged(a.this.UM);
                    com.kwad.sdk.core.d.c.i("KSVideoPlayerViewView", "onPrepared ——> STATE_PREPARED");
                    if (a.this.aYI) {
                        a.this.release();
                        return;
                    }
                    cVar.start();
                    if (a.this.aYD) {
                        cVar.seekTo((int) ai.ab(a.this.mContext, a.this.mUrl));
                    }
                    if (a.this.alV != 0) {
                        cVar.seekTo((int) a.this.alV);
                    }
                } catch (Throwable th) {
                    ServiceProvider.reportSdkCaughtException(th);
                }
            }
        };
        this.amj = new c.i() { // from class: com.kwad.sdk.core.video.videoview.a.2
            @Override // com.kwad.sdk.core.video.a.c.i
            public final void m(int i, int i2) {
                if (!a.this.aYG || i2 <= i) {
                    a.this.aYB.adaptVideoSize(i, i2);
                    com.kwad.sdk.core.d.c.i("KSVideoPlayerViewView", "onVideoSizeChanged ——> width：" + i + "， height：" + i2);
                }
            }
        };
        this.amk = new c.b() { // from class: com.kwad.sdk.core.video.videoview.a.3
            @Override // com.kwad.sdk.core.video.a.c.b
            public final void tJ() {
                if (a.this.UM != 9) {
                    a.this.UM = 9;
                    a.this.aYC.onPlayStateChanged(a.this.UM);
                    com.kwad.sdk.core.d.c.i("KSVideoPlayerViewView", "onCompletion ——> STATE_COMPLETED");
                    a.this.dt.setKeepScreenOn(false);
                }
            }
        };
        this.aml = new c.InterfaceC0795c() { // from class: com.kwad.sdk.core.video.videoview.a.4
            @Override // com.kwad.sdk.core.video.a.c.InterfaceC0795c
            public final boolean n(int i, int i2) {
                if (i == -38) {
                    return true;
                }
                a.this.UM = -1;
                a.this.aYC.q(i, i2);
                a.this.aYC.onPlayStateChanged(a.this.UM);
                com.kwad.sdk.core.d.c.i("KSVideoPlayerViewView", "onError ——> STATE_ERROR ———— what：" + i + ", extra: " + i2);
                return true;
            }
        };
        this.amm = new c.d() { // from class: com.kwad.sdk.core.video.videoview.a.5
            @Override // com.kwad.sdk.core.video.a.c.d
            public final boolean o(int i, int i2) {
                if (i == 3) {
                    a.this.UM = 4;
                    a.this.aYC.onPlayStateChanged(a.this.UM);
                    com.kwad.sdk.core.d.c.i("KSVideoPlayerViewView", "onInfo ——> MEDIA_INFO_VIDEO_RENDERING_START：STATE_PLAYING");
                    return true;
                }
                if (i == 701) {
                    if (a.this.UM == 5 || a.this.UM == 7) {
                        a.this.UM = 7;
                        com.kwad.sdk.core.d.c.i("KSVideoPlayerViewView", "onInfo ——> MEDIA_INFO_BUFFERING_START：STATE_BUFFERING_PAUSED");
                    } else {
                        a.this.UM = 6;
                        com.kwad.sdk.core.d.c.i("KSVideoPlayerViewView", "onInfo ——> MEDIA_INFO_BUFFERING_START：STATE_BUFFERING_PLAYING");
                    }
                    a.this.aYC.onPlayStateChanged(a.this.UM);
                    return true;
                }
                if (i == 702) {
                    if (a.this.UM == 6) {
                        a.this.UM = 4;
                        a.this.aYC.onPlayStateChanged(a.this.UM);
                        com.kwad.sdk.core.d.c.i("KSVideoPlayerViewView", "onInfo ——> MEDIA_INFO_BUFFERING_END： STATE_PLAYING");
                    }
                    if (a.this.UM != 7) {
                        return true;
                    }
                    a.this.UM = 5;
                    a.this.aYC.onPlayStateChanged(a.this.UM);
                    com.kwad.sdk.core.d.c.i("KSVideoPlayerViewView", "onInfo ——> MEDIA_INFO_BUFFERING_END： STATE_PAUSED");
                    return true;
                }
                if (i == 10001) {
                    if (a.this.aYB == null) {
                        return true;
                    }
                    a.this.aYB.setRotation(i2);
                    com.kwad.sdk.core.d.c.i("KSVideoPlayerViewView", "视频旋转角度：" + i2);
                    return true;
                }
                if (i == 801) {
                    com.kwad.sdk.core.d.c.i("KSVideoPlayerViewView", "视频不能seekTo，为直播视频");
                    return true;
                }
                com.kwad.sdk.core.d.c.i("KSVideoPlayerViewView", "onInfo ——> what：" + i);
                return true;
            }
        };
        this.amn = new c.a() { // from class: com.kwad.sdk.core.video.videoview.a.6
            @Override // com.kwad.sdk.core.video.a.c.a
            public final void bh(int i) {
                a.this.alU = i;
            }
        };
        this.mContext = context;
        init();
    }
}
