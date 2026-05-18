package com.opos.mobad.j.c;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.view.PixelCopy;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.huawei.openalliance.ad.constant.ba;
import com.huawei.openalliance.ad.constant.br;
import com.opos.exoplayer.a.c;
import com.opos.exoplayer.core.e.c;
import com.opos.exoplayer.core.e.e;
import com.opos.exoplayer.core.g.a;
import com.opos.exoplayer.core.h;
import com.opos.exoplayer.core.h.g;
import com.opos.exoplayer.core.h.k;
import com.opos.exoplayer.core.h.m;
import com.opos.exoplayer.core.j;
import com.opos.exoplayer.core.p;
import com.opos.exoplayer.core.q;
import com.opos.exoplayer.core.s;
import com.opos.exoplayer.core.y;
import com.opos.exoplayer.core.z;
import com.yfanads.android.adx.thirdpart.filedownload.model.FileDownloadModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class a implements q.b, com.opos.mobad.d.d.a {

    /* renamed from: a, reason: collision with root package name */
    private final Context f8380a;
    private y b;
    private RelativeLayout c;
    private ImageView d;
    private com.opos.exoplayer.a.a e;
    private c f;
    private g.a g;
    private e h;
    private List<com.opos.mobad.d.d.b> i = new ArrayList();
    private int j = 0;
    private long k = 0;
    private boolean l = true;
    private View.OnAttachStateChangeListener m = new View.OnAttachStateChangeListener() { // from class: com.opos.mobad.j.c.a.3
        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            c cVar = a.this.f;
            if (cVar == null || cVar.isHardwareAccelerated()) {
                return;
            }
            com.opos.cmn.an.f.a.b("ExoVideoPlayer", "onViewAttachedToWindow switchSurfaceType");
            cVar.a(1);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    };

    public a(Context context, com.opos.mobad.d.d.b bVar) {
        this.f8380a = context;
        b(bVar);
        j();
    }

    private void j() {
        com.opos.cmn.an.f.a.b("ExoVideoPlayer", "init");
        try {
            b(false);
            k();
            Context context = this.f8380a;
            this.g = new m(context, com.opos.exoplayer.core.i.y.a(context, context.getPackageName()));
        } catch (Exception e) {
            com.opos.cmn.an.f.a.d("ExoVideoPlayer", "init", e);
        }
    }

    private void k() {
        com.opos.cmn.an.f.a.b("ExoVideoPlayer", "initPlayerView");
        try {
            this.c = new RelativeLayout(this.f8380a);
            c cVar = new c(this.f8380a);
            this.f = cVar;
            cVar.addOnAttachStateChangeListener(this.m);
            this.f.b(0);
            this.f.a(false);
            this.f.a(this.b);
            this.c.addView(this.f, new RelativeLayout.LayoutParams(-1, -1));
            com.opos.exoplayer.a.a aVar = new com.opos.exoplayer.a.a(this.f8380a);
            this.e = aVar;
            aVar.a(0);
            ImageView imageView = new ImageView(this.f8380a);
            this.d = imageView;
            imageView.setVisibility(8);
            this.e.addView(this.d, new FrameLayout.LayoutParams(-1, -1));
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.addRule(13);
            this.c.addView(this.e, layoutParams);
            l();
        } catch (Exception e) {
            com.opos.cmn.an.f.a.d("ExoVideoPlayer", "initPlayerView", e);
        }
    }

    private void l() {
        q.d a2 = this.b.a();
        if (a2 == null) {
            return;
        }
        a2.a(new com.opos.exoplayer.core.video.e() { // from class: com.opos.mobad.j.c.a.1
            @Override // com.opos.exoplayer.core.video.e
            public void a() {
                for (int i = 0; i < a.this.i.size(); i++) {
                    if (a.this.i.get(i) != null) {
                        ((com.opos.mobad.d.d.b) a.this.i.get(i)).j();
                    }
                }
                com.opos.cmn.an.f.a.b("ExoVideoPlayer", "onRenderFirstFrame");
            }

            @Override // com.opos.exoplayer.core.video.e
            public void a(int i, int i2, int i3, float f) {
                float f2 = (i2 == 0 || i == 0) ? 1.0f : (i * f) / i2;
                c cVar = a.this.f;
                if (cVar == null) {
                    com.opos.cmn.an.f.a.c("ExoVideoPlayer", "callback but playerView null");
                    return;
                }
                View b = cVar.b();
                if (b != null && (b instanceof TextureView) && (i3 == 90 || i3 == 270)) {
                    f2 = 1.0f / f2;
                }
                a.this.e.a(f2);
            }
        });
    }

    private void m() {
        com.opos.cmn.an.f.a.b("ExoVideoPlayer", "playVideo mCurrentState=" + this.j);
        try {
            e eVar = this.h;
            if (eVar != null) {
                this.j = 1;
                this.b.a(eVar);
            }
        } catch (Exception e) {
            com.opos.cmn.an.f.a.d("ExoVideoPlayer", "prepareVideo", e);
        }
    }

    private void n() {
        com.opos.cmn.an.f.a.b("ExoVideoPlayer", "hideCover()");
        this.d.setVisibility(8);
    }

    private void o() {
        com.opos.cmn.an.f.a.b("ExoVideoPlayer", "showCover()");
        this.d.setVisibility(0);
        this.d.setImageBitmap(null);
        if (Build.VERSION.SDK_INT >= 28) {
            return;
        }
        try {
            long currentTimeMillis = System.currentTimeMillis();
            c cVar = this.f;
            if (cVar == null) {
                return;
            }
            View b = cVar.b();
            if (b != null) {
                if (b instanceof TextureView) {
                    a((TextureView) b);
                } else if (b instanceof SurfaceView) {
                    a((SurfaceView) b);
                }
            }
            com.opos.cmn.an.f.a.b("ExoVideoPlayer", "showCover() end cost=" + (System.currentTimeMillis() - currentTimeMillis));
        } catch (Throwable th) {
            com.opos.cmn.an.f.a.c("ExoVideoPlayer", "showCover() fail", th);
        }
    }

    private void p() {
        try {
            y yVar = this.b;
            if (yVar != null) {
                yVar.f();
            }
            b(true);
            this.f.a(this.b);
            l();
            this.j = 0;
            a(0L);
            m();
        } catch (Exception e) {
            com.opos.cmn.an.f.a.d("ExoVideoPlayer", "resetPlayerWithoutAudio", e);
        }
    }

    @Override // com.opos.mobad.d.d.a
    public Bitmap b(String str) {
        c cVar = this.f;
        if (cVar == null) {
            return null;
        }
        return com.opos.mobad.j.a.b.a(cVar.b(), str);
    }

    @Override // com.opos.mobad.d.d.a
    public long c() {
        long j = 0;
        try {
            j = this.b.l();
            com.opos.cmn.an.f.a.b("ExoVideoPlayer", "getDuration=" + j);
            return j;
        } catch (Exception e) {
            com.opos.cmn.an.f.a.d("ExoVideoPlayer", "getDuration", e);
            return j;
        }
    }

    @Override // com.opos.mobad.d.d.a
    public long d() {
        long j = 0;
        try {
            j = this.b.m();
            com.opos.cmn.an.f.a.b("ExoVideoPlayer", "getCurrentPosition=" + j);
            return j;
        } catch (Exception e) {
            com.opos.cmn.an.f.a.d("ExoVideoPlayer", "getCurrentPosition", e);
            return j;
        }
    }

    @Override // com.opos.mobad.d.d.a
    public void e() {
        com.opos.cmn.an.f.a.b("ExoVideoPlayer", "start mCurrentState=" + this.j);
        try {
            y yVar = this.b;
            if (yVar != null) {
                yVar.a(true);
            }
        } catch (Exception e) {
            com.opos.cmn.an.f.a.d("ExoVideoPlayer", "start", e);
        }
    }

    @Override // com.opos.exoplayer.core.q.b
    public void e_() {
        com.opos.cmn.an.f.a.b("ExoVideoPlayer", "onSeekProcessed");
    }

    @Override // com.opos.mobad.d.d.a
    public void f() {
        com.opos.cmn.an.f.a.b("ExoVideoPlayer", "pauseVideo mCurrentState=" + this.j);
        try {
            int i = this.j;
            if (1 == i || 2 == i || 4 == i) {
                o();
                this.b.a(false);
                this.k = d();
                if (2 == this.j) {
                    this.j = 3;
                }
                for (int i2 = 0; i2 < this.i.size(); i2++) {
                    this.i.get(i2).g();
                }
                com.opos.cmn.an.f.a.b("ExoVideoPlayer", "onPause");
            }
        } catch (Exception e) {
            com.opos.cmn.an.f.a.d("ExoVideoPlayer", "pause", e);
        }
    }

    @Override // com.opos.mobad.d.d.a
    public void g() {
        com.opos.cmn.an.f.a.b("ExoVideoPlayer", "resume mCurrentState=" + this.j);
        try {
            com.opos.cmn.an.f.a.b("ExoVideoPlayer", "mCurrentState=" + this.j);
            int i = this.j;
            if (1 == i || 3 == i || 4 == i) {
                n();
                a(this.k);
                this.b.a(true);
                com.opos.cmn.an.f.a.b("ExoVideoPlayer", ba.ag);
                if (3 == this.j) {
                    this.j = 2;
                }
                for (int i2 = 0; i2 < this.i.size(); i2++) {
                    this.i.get(i2).f();
                }
                com.opos.cmn.an.f.a.b("ExoVideoPlayer", "onResume");
            }
        } catch (Exception e) {
            com.opos.cmn.an.f.a.d("ExoVideoPlayer", ba.ag, e);
        }
    }

    @Override // com.opos.mobad.d.d.a
    public void h() {
        com.opos.cmn.an.f.a.b("ExoVideoPlayer", "releaseExoVideoPlayer mCurrentState=" + this.j);
        try {
            y yVar = this.b;
            if (yVar != null) {
                yVar.f();
            }
            c cVar = this.f;
            if (cVar != null) {
                cVar.removeOnAttachStateChangeListener(this.m);
                this.f = null;
            }
            this.c = null;
            if (this.h != null) {
                this.h = null;
            }
            if (this.g != null) {
                this.g = null;
            }
        } catch (Exception e) {
            com.opos.cmn.an.f.a.d("ExoVideoPlayer", "release", e);
        }
    }

    @Override // com.opos.mobad.d.d.a
    public int i() {
        return this.j;
    }

    @Override // com.opos.mobad.d.d.a
    public void a(float f) {
        com.opos.cmn.an.f.a.b("ExoVideoPlayer", "setVolume =" + f);
        this.b.a(f);
    }

    @Override // com.opos.mobad.d.d.a
    public View b() {
        return this.c;
    }

    @Override // com.opos.exoplayer.core.q.b
    public void a(int i) {
        com.opos.cmn.an.f.a.b("ExoVideoPlayer", "onRepeatModeChanged repeatMode=" + i);
    }

    @Override // com.opos.mobad.d.d.a
    public void c(int i) {
        try {
            com.opos.cmn.an.f.a.b("ExoVideoPlayer", "setResizeMode=" + i);
            com.opos.exoplayer.a.a aVar = this.e;
            if (aVar != null) {
                aVar.a(i);
            }
            c cVar = this.f;
            if (cVar != null) {
                cVar.b(i);
            }
        } catch (Exception e) {
            com.opos.cmn.an.f.a.d("ExoVideoPlayer", "setResizeMode", e);
        }
    }

    @Override // com.opos.mobad.d.d.a
    public void d(int i) {
        c cVar = this.f;
        if (cVar != null) {
            cVar.c(i);
        }
    }

    private void c(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("initMediaSource path=");
        sb.append(str != null ? str : com.igexin.push.core.b.m);
        com.opos.cmn.an.f.a.b("ExoVideoPlayer", sb.toString());
        try {
            if (com.opos.cmn.an.d.a.a(str)) {
                com.opos.cmn.an.f.a.d("ExoVideoPlayer", "initMediaSource path is null!!!");
            } else {
                this.h = new c.a(this.g).a(Uri.parse(str));
            }
        } catch (Exception e) {
            com.opos.cmn.an.f.a.d("ExoVideoPlayer", "initMediaSource", e);
        }
    }

    @Override // com.opos.mobad.d.d.a
    public void a(long j) {
        com.opos.cmn.an.f.a.b("ExoVideoPlayer", "seekTo position=" + j);
        if (j >= 0) {
            try {
                this.b.a(j);
            } catch (Exception e) {
                com.opos.cmn.an.f.a.d("ExoVideoPlayer", "seekTo", e);
            }
        }
    }

    @Override // com.opos.exoplayer.core.q.b
    public void b(int i) {
        com.opos.cmn.an.f.a.b("ExoVideoPlayer", "onPositionDiscontinuity reason=" + i);
    }

    private void a(SurfaceView surfaceView) {
        com.opos.cmn.an.f.a.b("ExoVideoPlayer", "showCoverWithSurfaceView()");
        if (surfaceView == null) {
            return;
        }
        final Bitmap createBitmap = Bitmap.createBitmap(surfaceView.getWidth(), surfaceView.getHeight(), Bitmap.Config.ARGB_8888);
        PixelCopy.request(surfaceView, createBitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: com.opos.mobad.j.c.a.2
            @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
            public void onPixelCopyFinished(int i) {
                a.this.d.setImageBitmap(createBitmap);
            }
        }, surfaceView.getHandler());
    }

    public void b(com.opos.mobad.d.d.b bVar) {
        if (bVar != null) {
            this.i.add(bVar);
        }
    }

    private void a(TextureView textureView) {
        com.opos.cmn.an.f.a.b("ExoVideoPlayer", "showCoverWithTextureView()");
        if (textureView == null) {
            return;
        }
        this.d.setImageBitmap(textureView.getBitmap());
    }

    private void b(boolean z) {
        com.opos.cmn.an.f.a.b("ExoVideoPlayer", "initPlayer unsupportedAudio=" + z);
        try {
            com.opos.mobad.j.b.c.a(z);
            com.opos.exoplayer.core.g.c cVar = new com.opos.exoplayer.core.g.c(new a.C0900a(new k()));
            this.b = z ? j.a(new s(this.f8380a), cVar) : j.a(this.f8380a, cVar);
            this.b.a(this);
            this.b.a(this.l);
        } catch (Exception e) {
            com.opos.cmn.an.f.a.d("ExoVideoPlayer", "initPlayer", e);
        }
    }

    @Override // com.opos.exoplayer.core.q.b
    public void a(com.opos.exoplayer.core.e.m mVar, com.opos.exoplayer.core.g.g gVar) {
        StringBuilder sb = new StringBuilder();
        sb.append("onTracksChanged trackGroups=");
        String str = com.igexin.push.core.b.m;
        sb.append(mVar != null ? mVar.toString() : com.igexin.push.core.b.m);
        sb.append(",trackSelections=");
        if (gVar != null) {
            str = gVar.toString();
        }
        sb.append(str);
        com.opos.cmn.an.f.a.b("ExoVideoPlayer", sb.toString());
    }

    @Override // com.opos.exoplayer.core.q.b
    public void a(h hVar) {
        String str = com.igexin.push.core.b.m;
        com.opos.cmn.an.f.a.b("ExoVideoPlayer", "onPlayerError error=", hVar != null ? hVar.toString() : com.igexin.push.core.b.m, hVar);
        int i = -1;
        try {
            this.j = -1;
            if (hVar != null && hVar.f7807a == 3) {
                com.opos.cmn.an.f.a.b("ExoVideoPlayer", "onPlayerError TYPE_AUDIO_RENDERER");
                p();
                return;
            }
            String str2 = "unknown error.";
            if (hVar != null) {
                i = hVar.f7807a;
                StringBuilder sb = new StringBuilder();
                sb.append("cause: ");
                sb.append(hVar.getCause() != null ? hVar.getCause() : com.igexin.push.core.b.m);
                sb.append(", message: ");
                if (hVar.getMessage() != null) {
                    str = hVar.getMessage();
                }
                sb.append(str);
                sb.append(", exceptionTag: ");
                sb.append(hVar.a());
                str2 = sb.toString();
            }
            HashMap hashMap = new HashMap();
            hashMap.put(br.f.m, String.valueOf(i));
            hashMap.put(FileDownloadModel.ERR_MSG, str2);
            hashMap.put("playerType", "2");
            for (int i2 = 0; i2 < this.i.size(); i2++) {
                this.i.get(i2).a(hashMap);
            }
            com.opos.cmn.an.f.a.b("ExoVideoPlayer", "onError");
        } catch (Exception e) {
            com.opos.cmn.an.f.a.c("ExoVideoPlayer", "onPlayerError", e);
        }
    }

    @Override // com.opos.exoplayer.core.q.b
    public void a(p pVar) {
        StringBuilder sb = new StringBuilder();
        sb.append("onPlaybackParametersChanged playbackParameters=");
        sb.append(pVar != null ? pVar.toString() : com.igexin.push.core.b.m);
        com.opos.cmn.an.f.a.b("ExoVideoPlayer", sb.toString());
    }

    @Override // com.opos.exoplayer.core.q.b
    public void a(z zVar, Object obj, int i) {
        StringBuilder sb = new StringBuilder();
        sb.append("onTimelineChanged timeline=");
        String str = com.igexin.push.core.b.m;
        sb.append(zVar != null ? zVar.toString() : com.igexin.push.core.b.m);
        sb.append(",manifest=");
        if (obj != null) {
            str = obj.toString();
        }
        sb.append(str);
        sb.append(",reason=");
        sb.append(i);
        com.opos.cmn.an.f.a.b("ExoVideoPlayer", sb.toString());
    }

    @Override // com.opos.mobad.d.d.a
    public void a(com.opos.mobad.d.d.b bVar) {
        b(bVar);
    }

    @Override // com.opos.mobad.d.d.a
    public void a(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("setVideoPath path=");
        sb.append(str != null ? str : com.igexin.push.core.b.m);
        com.opos.cmn.an.f.a.b("ExoVideoPlayer", sb.toString());
        try {
            c(str);
            m();
        } catch (Exception e) {
            com.opos.cmn.an.f.a.d("ExoVideoPlayer", "setVideoPath", e);
        }
    }

    @Override // com.opos.mobad.d.d.a
    public void a(String str, boolean z) {
        y yVar;
        int i;
        if (z) {
            yVar = this.b;
            i = 2;
        } else {
            yVar = this.b;
            i = 0;
        }
        yVar.a(i);
        a(str);
    }

    @Override // com.opos.exoplayer.core.q.b
    public void a(boolean z) {
        com.opos.cmn.an.f.a.b("ExoVideoPlayer", "onLoadingChanged=" + z);
    }

    @Override // com.opos.exoplayer.core.q.b
    public void a(boolean z, int i) {
        String str;
        com.opos.cmn.an.f.a.b("ExoVideoPlayer", "onPlayerStateChanged playWhenReady=" + z + ",playbackState=" + i);
        StringBuilder sb = new StringBuilder();
        sb.append("mCurrentState=");
        sb.append(this.j);
        com.opos.cmn.an.f.a.b("ExoVideoPlayer", sb.toString());
        int i2 = 0;
        try {
            if (i == 2) {
                if (z && 2 == this.j) {
                    this.k = d();
                    while (i2 < this.i.size()) {
                        this.i.get(i2).h();
                        i2++;
                    }
                    com.opos.cmn.an.f.a.b("ExoVideoPlayer", "onBufferingStart");
                    this.j = 4;
                    return;
                }
                return;
            }
            if (i != 3) {
                if (i != 4) {
                    return;
                }
                this.j = 5;
                o();
                while (i2 < this.i.size()) {
                    this.i.get(i2).e();
                    i2++;
                }
                com.opos.cmn.an.f.a.b("ExoVideoPlayer", "onComplete");
                return;
            }
            if (z) {
                n();
                int i3 = this.j;
                if (1 != i3 && 5 != i3) {
                    if (4 == i3) {
                        while (i2 < this.i.size()) {
                            this.i.get(i2).i();
                            i2++;
                        }
                        str = "onBufferingEnd";
                        com.opos.cmn.an.f.a.b("ExoVideoPlayer", str);
                    }
                    this.j = 2;
                }
                while (i2 < this.i.size()) {
                    this.i.get(i2).c();
                    this.i.get(i2).d();
                    i2++;
                }
                com.opos.cmn.an.f.a.b("ExoVideoPlayer", "onPrepare");
                str = "onStart";
                com.opos.cmn.an.f.a.b("ExoVideoPlayer", str);
                this.j = 2;
            }
        } catch (Exception e) {
            com.opos.cmn.an.f.a.d("ExoVideoPlayer", "onPlayerStateChanged", e);
        }
    }
}
