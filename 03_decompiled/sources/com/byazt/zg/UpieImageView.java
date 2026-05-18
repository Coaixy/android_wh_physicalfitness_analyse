package com.byazt.zg;

import android.animation.Animator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.alipay.sdk.util.f;
import com.byazt.hd.ax;
import com.byazt.lra.ix;
import com.byazt.o.ix;
import com.byazt.o.l;
import com.byazt.ya.LottieAnimationView;
import com.byazt.ya.g;
import com.byazt.ya.k;
import com.byazt.ya.lg;
import java.util.HashMap;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 2, 1378})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class UpieImageView extends FrameLayout {
    public int dm;
    public Bitmap eb;
    public ImageView ix;
    public String k;
    public volatile LottieAnimationView l;
    public int lg;
    public st m;
    public final Map<String, Integer> mi;
    public final Map<String, Bitmap> re;
    public final Context st;
    public long v;

    public UpieImageView(Context context, com.byazt.lra.st stVar, ix ixVar, st stVar2) {
        super(context);
        this.re = new HashMap();
        this.mi = new HashMap();
        this.dm = 0;
        this.lg = 0;
        this.st = context;
        this.m = stVar2;
        st(stVar, ixVar, stVar2);
    }

    public static /* synthetic */ int dm(UpieImageView upieImageView) {
        int i = upieImageView.dm;
        upieImageView.dm = i + 1;
        return i;
    }

    public static /* synthetic */ int l(UpieImageView upieImageView) {
        int i = upieImageView.lg;
        upieImageView.lg = i + 1;
        return i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.l == null || this.k == null) {
            return;
        }
        this.l.st();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.l != null) {
            this.l.re();
        }
    }

    public void setScaleType(ImageView.ScaleType scaleType) {
        if (scaleType != null) {
            if (this.l != null) {
                this.l.setScaleType(scaleType);
                return;
            }
            ImageView imageView = this.ix;
            if (imageView != null) {
                imageView.setScaleType(scaleType);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ix(final String str) {
        if (TextUtils.isEmpty(str)) {
            new l(60008, 10002, "广告主图url为空");
        } else {
            com.byazt.lra.ix.st().ix(str, new ix.st<Bitmap>() { // from class: com.byazt.zg.UpieImageView.4
                @Override // com.byazt.lra.ix.st
                public void st(Bitmap bitmap) {
                    UpieImageView.this.eb = bitmap;
                    final Bitmap st = com.byazt.qh.ix.st(UpieImageView.this.st, UpieImageView.this.eb, 25);
                    com.byazt.sc.ix.ix(new Runnable() { // from class: com.byazt.zg.UpieImageView.4.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (UpieImageView.this.l != null) {
                                UpieImageView.this.l.invalidate();
                            }
                            UpieImageView.this.ix.setImageBitmap(UpieImageView.this.eb);
                            UpieImageView.this.ix.setScaleType(ImageView.ScaleType.FIT_CENTER);
                            if (st != null) {
                                UpieImageView.this.ix.setBackground(new BitmapDrawable(st));
                            }
                        }
                    });
                }

                @Override // com.byazt.lra.ix.st
                public void st(int i, String str2) {
                    UpieImageView.dm(UpieImageView.this);
                    if (UpieImageView.this.dm <= 3) {
                        UpieImageView.this.ix(str);
                    } else {
                        new l(60008, 10003, "广告主图url加载失败");
                    }
                }
            });
        }
    }

    public synchronized void st(final com.byazt.lra.st stVar, com.byazt.o.ix ixVar, st stVar2) {
        if (stVar == null) {
            return;
        }
        try {
            if (this.l != null) {
                return;
            }
            this.m = stVar2;
            final String l = stVar.l();
            String st = stVar.st();
            if (!TextUtils.isEmpty(st)) {
                this.l = new LottieAnimationView(this.st);
                this.l.setVideoStats(ixVar);
                this.l.setRepeatCount(-1);
                this.l.setRepeatMode(1);
                this.l.setClickable(false);
                this.l.setImageAssetDelegate(new k() { // from class: com.byazt.zg.UpieImageView.1
                    @Override // com.byazt.ya.k
                    public Bitmap st(lg lgVar) {
                        if (lgVar != null) {
                            String t = lgVar.t();
                            if (!TextUtils.isEmpty(t)) {
                                if (t.startsWith("${") && t.endsWith(f.d)) {
                                    t = com.byazt.sc.st.st(t, stVar.mi());
                                    if (TextUtils.isEmpty(t)) {
                                        return null;
                                    }
                                    if (TextUtils.equals(l, t)) {
                                        Bitmap bitmap = UpieImageView.this.eb;
                                        if (bitmap != null && (bitmap.getWidth() != lgVar.st() || bitmap.getHeight() != lgVar.ix())) {
                                            UpieImageView.this.eb = Bitmap.createScaledBitmap(bitmap, lgVar.st(), lgVar.ix(), false);
                                        }
                                        return UpieImageView.this.eb;
                                    }
                                }
                                Bitmap bitmap2 = (Bitmap) UpieImageView.this.re.get(t);
                                if (bitmap2 != null) {
                                    return bitmap2;
                                }
                                UpieImageView.this.st(t, lgVar.st(), lgVar.ix());
                            }
                        }
                        return null;
                    }
                });
                this.l.setTextDelegate(new g(this.l) { // from class: com.byazt.zg.UpieImageView.2
                    @Override // com.byazt.ya.g
                    public String st(String str) {
                        return com.byazt.sc.st.st(str, stVar.mi());
                    }
                });
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            layoutParams.gravity = 17;
            ImageView imageView = new ImageView(this.st);
            this.ix = imageView;
            addView(imageView, layoutParams);
            if (this.l != null) {
                addView(this.l, layoutParams);
            }
            this.v = SystemClock.elapsedRealtime();
            st(st);
            ix(l);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(final String str) {
        if (TextUtils.isEmpty(str)) {
            st(10000, "lottieJsonUrl为空");
        } else {
            com.byazt.sc.ix.l(new Runnable() { // from class: com.byazt.zg.UpieImageView.3
                @Override // java.lang.Runnable
                public void run() {
                    String st = com.byazt.lra.ix.st().st(str);
                    if (TextUtils.isEmpty(st)) {
                        com.byazt.lra.ix.st().st(str, new ix.st<String>() { // from class: com.byazt.zg.UpieImageView.3.1
                            @Override // com.byazt.lra.ix.st
                            public void st(String str2) {
                                ax.st("UpieImageView", "--==-- lottie jsonStr ok");
                                AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                                UpieImageView.this.st(str2, str);
                            }

                            @Override // com.byazt.lra.ix.st
                            public void st(int i, String str2) {
                                ax.st("UpieImageView", "--==-- lottie jsonStr load fail: " + i + ", " + str2);
                                if (i == 10006) {
                                    UpieImageView.this.st(i, str2);
                                    return;
                                }
                                UpieImageView.l(UpieImageView.this);
                                if (UpieImageView.this.lg > 3) {
                                    UpieImageView.this.st(i, str2);
                                } else {
                                    AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                                    UpieImageView.this.st(str);
                                }
                            }
                        });
                    } else {
                        UpieImageView.this.st(st, str);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(final String str, final int i, final int i2) {
        Integer num = this.mi.get(str);
        if (num == null || num.intValue() != 1) {
            this.mi.put(str, 1);
            com.byazt.lra.ix.st().st(this.st, str, new ix.st<Bitmap>() { // from class: com.byazt.zg.UpieImageView.5
                @Override // com.byazt.lra.ix.st
                public void st(Bitmap bitmap) {
                    if (bitmap != null) {
                        if (bitmap.getWidth() != i || bitmap.getHeight() != i2) {
                            bitmap = Bitmap.createScaledBitmap(bitmap, i, i2, false);
                        }
                        UpieImageView.this.re.put(str, bitmap);
                        com.byazt.sc.ix.st(new Runnable() { // from class: com.byazt.zg.UpieImageView.5.1
                            @Override // java.lang.Runnable
                            public void run() {
                                if (UpieImageView.this.l != null) {
                                    UpieImageView.this.l.invalidate();
                                }
                            }
                        });
                    }
                }

                @Override // com.byazt.lra.ix.st
                public void st(int i3, String str2) {
                    UpieImageView.this.mi.put(str, 2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(int i, String str) {
        st stVar = this.m;
        if (stVar != null) {
            stVar.st(i, str);
        }
        com.byazt.sc.ix.st(new Runnable() { // from class: com.byazt.zg.UpieImageView.6
            @Override // java.lang.Runnable
            public void run() {
                if (UpieImageView.this.l != null) {
                    UpieImageView upieImageView = UpieImageView.this;
                    upieImageView.removeView(upieImageView.l);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(long j) {
        if (this.m != null) {
            HashMap hashMap = new HashMap();
            hashMap.put("duration", Long.valueOf(j - this.v));
            this.m.st(hashMap);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(final String str, final String str2) {
        this.k = str;
        com.byazt.sc.ix.st(new Runnable() { // from class: com.byazt.zg.UpieImageView.7
            @Override // java.lang.Runnable
            public void run() {
                if (UpieImageView.this.l != null) {
                    UpieImageView.this.l.st(str, str2);
                    UpieImageView.this.l.st(new Animator.AnimatorListener() { // from class: com.byazt.zg.UpieImageView.7.1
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
                            UpieImageView.this.l.ix(this);
                            UpieImageView.this.st(SystemClock.elapsedRealtime());
                        }
                    });
                    UpieImageView.this.l.st();
                }
            }
        });
    }
}
