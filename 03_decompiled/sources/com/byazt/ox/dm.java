package com.byazt.ox;

import android.content.Context;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.byazt.hd.ax;
import com.byazt.hd.lg;
import com.byazt.hv.jf;
import com.byazt.iv.qj;
import com.google.android.exoplayer2.ExoPlayer;
import com.tencent.smtt.sdk.TbsListener;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

@com.byazt.od.st(st = {0, 1, 768, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class dm {
    public static volatile String eb;
    public static String re;
    public GLSurfaceView st;
    public static AtomicBoolean mi = new AtomicBoolean();
    public static AtomicInteger dm = new AtomicInteger();
    public AtomicBoolean k = new AtomicBoolean();
    public Handler ix = lg.st();
    public Handler l = lg.ix();

    public interface st {
        void st(GLSurfaceView gLSurfaceView);
    }

    public static String st() {
        if (!TextUtils.isEmpty(eb)) {
            return eb;
        }
        String l = com.byazt.eb.k.st().l("dev20", Long.MAX_VALUE);
        eb = l;
        if (!TextUtils.isEmpty(l)) {
            return eb;
        }
        if (!TextUtils.isEmpty(re)) {
            return re;
        }
        String l2 = com.byazt.eb.k.st().l("dev21", Long.MAX_VALUE);
        re = l2;
        if (!TextUtils.isEmpty(l2)) {
            return re;
        }
        if (dm.addAndGet(1) >= 3) {
            return re;
        }
        String ix = qj.ix("ro.board.gpu");
        re = ix;
        if (TextUtils.isEmpty(ix)) {
            re = qj.ix("ro.hardware.egl");
        }
        if (!TextUtils.isEmpty(re)) {
            com.byazt.eb.k.st().k("dev21", re);
        }
        return re;
    }

    public static void st(View view) {
        if (TextUtils.isEmpty(eb) && (view instanceof ViewGroup) && jf.ix().gu() && mi.compareAndSet(false, true)) {
            String l = com.byazt.eb.k.st().l("dev20", Long.MAX_VALUE);
            if (!TextUtils.isEmpty(l)) {
                eb = l;
            } else {
                new dm().st((ViewGroup) view, new mi() { // from class: com.byazt.ox.dm.1
                    @Override // com.byazt.ox.mi
                    public void st(String str) {
                        String unused = dm.eb = str;
                        if (TextUtils.isEmpty(str)) {
                            return;
                        }
                        com.byazt.eb.k.st().k("dev20", dm.eb);
                    }
                });
            }
        }
    }

    public void st(final ViewGroup viewGroup, final mi miVar) {
        Handler handler = this.l;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.byazt.ox.dm.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Context context = viewGroup.getContext();
                        dm.this.st = new GLSurfaceView(context);
                        dm.this.st.setAlpha(0.0f);
                        dm.this.st.setLayoutParams(new FrameLayout.LayoutParams(1, 1));
                        viewGroup.addView(dm.this.st);
                        dm dmVar = dm.this;
                        dmVar.st(viewGroup, dmVar.st, miVar, new st() { // from class: com.byazt.ox.dm.2.1
                            @Override // com.byazt.ox.dm.st
                            public void st(GLSurfaceView gLSurfaceView) {
                                dm.this.st(gLSurfaceView);
                            }
                        });
                    } catch (Throwable th) {
                        ax.k("gpuInfo", th.getMessage());
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(final GLSurfaceView gLSurfaceView) {
        Handler handler = this.l;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.byazt.ox.dm.3
                @Override // java.lang.Runnable
                public void run() {
                    ViewParent parent = gLSurfaceView.getParent();
                    if (parent instanceof ViewGroup) {
                        ((ViewGroup) parent).removeView(gLSurfaceView);
                    }
                    dm.this.st = null;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(ViewGroup viewGroup, final GLSurfaceView gLSurfaceView, final mi miVar, final st stVar) {
        final String[] strArr = new String[1];
        final Runnable runnable = new Runnable() { // from class: com.byazt.ox.dm.4
            @Override // java.lang.Runnable
            public void run() {
                mi miVar2;
                dm.this.k.set(true);
                try {
                    gLSurfaceView.onPause();
                    String str = strArr[0];
                    if (str != null && (miVar2 = miVar) != null) {
                        miVar2.st(str);
                    }
                    st stVar2 = stVar;
                    if (stVar2 != null) {
                        stVar2.st(gLSurfaceView);
                    }
                } catch (Throwable th) {
                    ax.k("gpuInfo2", th.getMessage());
                }
            }
        };
        try {
            gLSurfaceView.setEGLContextClientVersion(2);
            gLSurfaceView.setRenderer(new GLSurfaceView.Renderer() { // from class: com.byazt.ox.dm.5
                @Override // android.opengl.GLSurfaceView.Renderer
                public void onDrawFrame(GL10 gl10) {
                    gLSurfaceView.setRenderMode(0);
                }

                @Override // android.opengl.GLSurfaceView.Renderer
                public void onSurfaceChanged(GL10 gl10, int i, int i2) {
                }

                @Override // android.opengl.GLSurfaceView.Renderer
                public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
                    strArr[0] = GLES20.glGetString(7937);
                    Handler handler = dm.this.ix;
                    if (handler == null || dm.this.k.get()) {
                        return;
                    }
                    handler.removeCallbacks(runnable);
                    handler.post(runnable);
                }
            });
            gLSurfaceView.setRenderMode(0);
            Handler handler = this.ix;
            if (handler != null) {
                handler.postDelayed(runnable, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
            }
        } catch (Throwable th) {
            ax.k("gpuInfo1", th.getMessage());
        }
    }
}
