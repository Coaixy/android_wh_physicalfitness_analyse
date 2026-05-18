package com.byazt.gj;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.byazt.us.lg;
import com.byazt.ya.LottieAnimationView;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 28, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix extends mi {
    public LottieAnimationView ax;
    public float dm;
    public final Runnable e;
    public final Handler ek;
    public float lg;
    public com.byazt.h.k m;
    public volatile boolean sl;
    public st t;
    public lg.st v;

    @com.byazt.od.st(st = {0, 1, 28, 29})
    public static class st extends TextureView {
        public st(Context context) {
            super(context);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ix(com.byazt.ya.dm r3, com.byazt.gj.dm r4, final android.content.Context r5) {
        /*
            r2 = this;
            r2.<init>(r3, r4)
            r4 = -1082130432(0xffffffffbf800000, float:-1.0)
            r2.dm = r4
            r2.lg = r4
            android.os.Handler r4 = new android.os.Handler
            android.os.Looper r0 = android.os.Looper.getMainLooper()
            r4.<init>(r0)
            r2.ek = r4
            com.byazt.gj.ix$4 r4 = new com.byazt.gj.ix$4
            r4.<init>()
            r2.e = r4
            com.byazt.ya.lg r4 = r2.mi
            if (r4 == 0) goto La3
            if (r3 == 0) goto La3
            if (r5 == 0) goto La3
            com.byazt.ya.LottieAnimationView r4 = r3.ix()
            r2.ax = r4
            if (r4 != 0) goto L2c
            return
        L2c:
            float r4 = com.byazt.fn.lg.st()
            com.byazt.ya.lg r0 = r2.mi
            int r0 = r0.st()
            float r0 = (float) r0
            float r0 = r0 * r4
            int r0 = (int) r0
            float r0 = (float) r0
            r2.dm = r0
            com.byazt.ya.lg r0 = r2.mi
            int r0 = r0.ix()
            float r0 = (float) r0
            float r0 = r0 * r4
            int r4 = (int) r0
            float r4 = (float) r4
            r2.lg = r4
            com.byazt.ya.g r3 = r3.c()
            if (r3 == 0) goto L68
            com.byazt.ya.lg r4 = r2.mi
            java.lang.String r4 = r4.t()
            java.lang.String r3 = r3.st(r4)
            boolean r4 = android.text.TextUtils.isEmpty(r3)
            if (r4 != 0) goto L68
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch: org.json.JSONException -> L64
            r4.<init>(r3)     // Catch: org.json.JSONException -> L64
            goto L69
        L64:
            r3 = move-exception
            com.byazt.hd.ax.st(r3)
        L68:
            r4 = 0
        L69:
            if (r4 == 0) goto La3
            java.lang.String r3 = "file_hash"
            java.lang.String r3 = r4.optString(r3)
            java.lang.String r0 = "video_url"
            java.lang.String r0 = r4.optString(r0)
            java.lang.String r1 = "video_duration"
            r4.optString(r1)
            java.lang.String r1 = "resolution"
            r4.optString(r1)
            boolean r4 = android.text.TextUtils.isEmpty(r0)
            if (r4 != 0) goto La3
            com.byazt.gj.ix$st r4 = new com.byazt.gj.ix$st
            r4.<init>(r5)
            r2.t = r4
            com.byazt.gj.ix$1 r1 = new com.byazt.gj.ix$1
            r1.<init>()
            r4.setSurfaceTextureListener(r1)
            com.byazt.ya.LottieAnimationView r3 = r2.ax
            com.byazt.gj.ix$2 r4 = new com.byazt.gj.ix$2
            r4.<init>()
            r3.addOnAttachStateChangeListener(r4)
            r2.ek()
        La3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.gj.ix.<init>(com.byazt.ya.dm, com.byazt.gj.dm, android.content.Context):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ax() {
        if (this.m != null) {
            if (this.sl) {
                this.m.stop();
            }
            this.m.release();
            this.m = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        this.ek.removeCallbacksAndMessages(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ek() {
        ViewParent parent = this.t.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.t);
        }
        ViewParent parent2 = this.ax.getParent();
        if (parent2 instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) parent2;
            int i = 0;
            while (i < viewGroup.getChildCount()) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt instanceof st) {
                    viewGroup.removeView(childAt);
                    i--;
                }
                i++;
            }
            this.t.setTranslationX(2.1474836E9f);
            viewGroup.addView(this.t);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void iy() {
        e();
        if (this.ax != null) {
            this.ek.postDelayed(this.e, 40L);
        }
    }

    @Override // com.byazt.gj.mi, com.byazt.gj.l
    public void ix(Canvas canvas, Matrix matrix, int i) {
        if (this.dm <= 0.0f || this.t == null) {
            return;
        }
        canvas.save();
        canvas.concat(matrix);
        st(i);
        float dm = dm();
        st(this.t, (int) this.dm, (int) this.lg);
        this.t.setAlpha(dm);
        this.t.draw(canvas);
        canvas.restore();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(String str, String str2, Context context, SurfaceTexture surfaceTexture) {
        ax();
        LottieAnimationView lottieAnimationView = this.ax;
        com.byazt.h.k kVar = new com.byazt.h.k("uttie", lottieAnimationView != null ? lottieAnimationView.getVideoStats() : null);
        this.m = kVar;
        kVar.setSurface(surfaceTexture);
        lg.st stVar = new lg.st() { // from class: com.byazt.gj.ix.3
            @Override // com.byazt.us.lg.st
            public void onBufferEnd(com.byazt.us.lg lgVar, int i) {
            }

            @Override // com.byazt.us.lg.st
            public void onBufferStart(com.byazt.us.lg lgVar, int i, int i2, int i3) {
            }

            @Override // com.byazt.us.lg.st
            public void onBufferingUpdate(com.byazt.us.lg lgVar, int i) {
            }

            @Override // com.byazt.us.lg.st
            public void onCompletion(com.byazt.us.lg lgVar) {
            }

            @Override // com.byazt.us.lg.st
            public void onError(com.byazt.us.lg lgVar, com.byazt.us.eb ebVar) {
                com.byazt.hd.ax.k("uttie-video", ebVar.getCode() + ":" + ebVar.getExtraCode() + ":" + ebVar.getMsg());
            }

            @Override // com.byazt.us.lg.st
            public void onMonitorLog(com.byazt.us.lg lgVar, JSONObject jSONObject, String str3) {
            }

            @Override // com.byazt.us.lg.st
            public void onPause(com.byazt.us.lg lgVar) {
            }

            @Override // com.byazt.us.lg.st
            public void onPlayPositionUpdate(com.byazt.us.lg lgVar, long j, long j2) {
            }

            @Override // com.byazt.us.lg.st
            public void onPrepared(com.byazt.us.lg lgVar) {
                ix.this.sl = true;
                lgVar.setLoop(true);
            }

            @Override // com.byazt.us.lg.st
            public void onRelease(com.byazt.us.lg lgVar) {
            }

            @Override // com.byazt.us.lg.st
            public void onRenderStart(com.byazt.us.lg lgVar, long j) {
            }

            @Override // com.byazt.us.lg.st
            public void onResume(com.byazt.us.lg lgVar) {
            }

            @Override // com.byazt.us.lg.st
            public void onSeekCompletion(com.byazt.us.lg lgVar, boolean z) {
            }

            @Override // com.byazt.us.lg.st
            public void onVideoSizeChanged(com.byazt.us.lg lgVar, int i, int i2) {
            }
        };
        this.v = stVar;
        this.m.addIVideoPlayerCallback(stVar);
        com.byazt.o.k kVar2 = new com.byazt.o.k();
        kVar2.setVideo_url(str);
        kVar2.setFileHash(str2);
        this.m.setDataSource(new com.byazt.o.re(com.byazt.fn.ix.ix(context), kVar2, null, 0, 0));
        this.m.setQuietPlay(true);
        this.m.start(true, 0L, true);
    }

    private static void st(View view, int i, int i2) {
        view.layout(0, 0, i, i2);
        view.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(i2, 1073741824));
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
    }
}
