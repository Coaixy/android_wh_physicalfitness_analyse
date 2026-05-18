package com.byazt.zf;

import android.animation.Animator;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.byazt.lra.ix;
import com.byazt.u.SSRenderTextureView;
import com.byazt.u.ix;
import com.byazt.ya.LottieAnimationView;
import com.byazt.ya.g;
import com.byazt.ya.jf;
import com.byazt.ya.k;
import java.util.HashMap;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 318, 1368})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class UpieVideoView extends FrameLayout implements com.byazt.u.ix {
    public final Handler eb;
    public final LottieAnimationView ix;
    public final Map<String, Integer> k;
    public final Map<String, Bitmap> l;
    public ix.st mi;
    public final Runnable re;
    public final com.byazt.u.ix st;

    public UpieVideoView(final Context context, final com.byazt.lra.st stVar) {
        super(context);
        this.l = new HashMap();
        this.k = new HashMap();
        this.eb = new Handler(Looper.getMainLooper());
        this.re = new Runnable() { // from class: com.byazt.zf.UpieVideoView.6
            @Override // java.lang.Runnable
            public void run() {
                if (UpieVideoView.this.ix != null && UpieVideoView.this.ix.eb()) {
                    UpieVideoView.this.ix.invalidate();
                }
                UpieVideoView.this.eb.postDelayed(UpieVideoView.this.re, 40L);
            }
        };
        SSRenderTextureView sSRenderTextureView = new SSRenderTextureView(context);
        this.st = sSRenderTextureView;
        addView(sSRenderTextureView.getView());
        sSRenderTextureView.getView().setTranslationX(2.1474836E9f);
        LottieAnimationView lottieAnimationView = new LottieAnimationView(context);
        this.ix = lottieAnimationView;
        lottieAnimationView.setImageAssetDelegate(new k() { // from class: com.byazt.zf.UpieVideoView.1
            /* JADX WARN: Code restructure failed: missing block: B:14:0x0035, code lost:
            
                if (r1.startsWith("http") != false) goto L17;
             */
            @Override // com.byazt.ya.k
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public android.graphics.Bitmap st(com.byazt.ya.lg r6) {
                /*
                    r5 = this;
                    r0 = 0
                    if (r6 == 0) goto L56
                    java.lang.String r1 = r6.t()
                    boolean r2 = android.text.TextUtils.isEmpty(r1)
                    if (r2 != 0) goto L56
                    java.lang.String r2 = "${"
                    boolean r2 = r1.startsWith(r2)
                    if (r2 == 0) goto L38
                    java.lang.String r2 = "}"
                    boolean r2 = r1.endsWith(r2)
                    if (r2 == 0) goto L38
                    com.byazt.lra.st r2 = r2
                    if (r2 == 0) goto L37
                    org.json.JSONObject r2 = r2.mi()
                    java.lang.String r1 = com.byazt.sc.st.st(r1, r2)
                    boolean r2 = android.text.TextUtils.isEmpty(r1)
                    if (r2 != 0) goto L37
                    java.lang.String r2 = "http"
                    boolean r2 = r1.startsWith(r2)
                    if (r2 != 0) goto L38
                L37:
                    return r0
                L38:
                    com.byazt.zf.UpieVideoView r2 = com.byazt.zf.UpieVideoView.this
                    java.util.Map r2 = com.byazt.zf.UpieVideoView.st(r2)
                    java.lang.Object r2 = r2.get(r1)
                    android.graphics.Bitmap r2 = (android.graphics.Bitmap) r2
                    if (r2 == 0) goto L47
                    return r2
                L47:
                    com.byazt.zf.UpieVideoView r2 = com.byazt.zf.UpieVideoView.this
                    android.content.Context r3 = r3
                    int r4 = r6.st()
                    int r6 = r6.ix()
                    com.byazt.zf.UpieVideoView.st(r2, r3, r1, r4, r6)
                L56:
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: com.byazt.zf.UpieVideoView.AnonymousClass1.st(com.byazt.ya.lg):android.graphics.Bitmap");
            }
        });
        lottieAnimationView.setTextDelegate(new g(lottieAnimationView) { // from class: com.byazt.zf.UpieVideoView.2
            @Override // com.byazt.ya.g
            public String st(String str) {
                com.byazt.lra.st stVar2 = stVar;
                return com.byazt.sc.st.st(str, stVar2 != null ? stVar2.mi() : null);
            }
        });
        lottieAnimationView.setViewDelegate(new jf() { // from class: com.byazt.zf.UpieVideoView.3
            @Override // com.byazt.ya.jf
            public View st(String str, Map<String, Object> map) {
                if ("videoview:".equals(str)) {
                    return UpieVideoView.this.st.getView();
                }
                return null;
            }
        });
        lottieAnimationView.setRepeatMode(1);
        lottieAnimationView.setRepeatCount(-1);
        lottieAnimationView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        lottieAnimationView.setClickable(false);
        lottieAnimationView.st(new Animator.AnimatorListener() { // from class: com.byazt.zf.UpieVideoView.4
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                if (UpieVideoView.this.ix != null) {
                    UpieVideoView.this.ix.ix(this);
                }
                UpieVideoView.this.k();
            }
        });
        lottieAnimationView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.byazt.zf.UpieVideoView.5
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                if (UpieVideoView.this.ix == view) {
                    UpieVideoView.this.l();
                }
            }
        });
        addView(lottieAnimationView, new FrameLayout.LayoutParams(-1, -2));
    }

    public SurfaceHolder getHolder() {
        return null;
    }

    public LottieAnimationView getLottieAnimationView() {
        return this.ix;
    }

    @Override // com.byazt.u.ix
    public View getView() {
        return this;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        LottieAnimationView lottieAnimationView = this.ix;
        if (lottieAnimationView != null) {
            lottieAnimationView.invalidate();
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
    }

    public void setWindowVisibilityChangedListener(ix.st stVar) {
        this.mi = stVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        l();
        if (this.ix != null) {
            this.eb.postDelayed(this.re, 40L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        this.eb.removeCallbacksAndMessages(null);
    }

    public void ix() {
        com.byazt.sc.ix.st(new Runnable() { // from class: com.byazt.zf.UpieVideoView.9
            @Override // java.lang.Runnable
            public void run() {
                UpieVideoView.this.l();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(Context context, final String str, final int i, final int i2) {
        Integer num = this.k.get(str);
        if (num == null || num.intValue() != 1) {
            this.k.put(str, 1);
            com.byazt.lra.ix.st().st(context, str, new ix.st<Bitmap>() { // from class: com.byazt.zf.UpieVideoView.7
                @Override // com.byazt.lra.ix.st
                public void st(Bitmap bitmap) {
                    if (bitmap != null) {
                        if (bitmap.getWidth() != i || bitmap.getHeight() != i2) {
                            bitmap = Bitmap.createScaledBitmap(bitmap, i, i2, false);
                        }
                        UpieVideoView.this.l.put(str, bitmap);
                    }
                }

                @Override // com.byazt.lra.ix.st
                public void st(int i3, String str2) {
                    UpieVideoView.this.k.put(str, 2);
                }
            });
        }
    }

    @Override // com.byazt.u.ix
    public void st(com.byazt.u.st stVar) {
        com.byazt.u.ix ixVar = this.st;
        if (ixVar != null) {
            ixVar.st(stVar);
        }
    }

    @Override // com.byazt.u.ix
    public void st(int i, int i2) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = i2;
        layoutParams.width = i;
        setLayoutParams(layoutParams);
    }

    public void st() {
        com.byazt.sc.ix.st(new Runnable() { // from class: com.byazt.zf.UpieVideoView.8
            @Override // java.lang.Runnable
            public void run() {
                UpieVideoView.this.k();
            }
        });
    }
}
