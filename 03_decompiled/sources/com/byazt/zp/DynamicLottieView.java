package com.byazt.zp;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.text.TextUtils;
import com.byazt.mr.e;
import com.byazt.mr.m;
import com.byazt.mr.x;
import com.byazt.ya.LottieAnimationView;
import com.byazt.ya.g;
import com.byazt.ya.k;
import com.byazt.ya.l;
import com.byazt.ya.lg;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.HashMap;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED, 2198})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class DynamicLottieView extends LottieAnimationView {
    public Map<String, String> dm;
    public int eb;
    public String ix;
    public boolean k;
    public boolean l;
    public int mi;
    public int re;
    public Map<String, Bitmap> st;

    public DynamicLottieView(Context context) {
        super(context);
        this.st = new HashMap();
    }

    private void m() {
        setAnimationFromUrl("https://sf3-fe-tos.pglstatp-toutiao.com/obj/ad-pattern/static/lotties/" + this.ix + ".json");
        setImageAssetDelegate(new k() { // from class: com.byazt.zp.DynamicLottieView.1
            @Override // com.byazt.ya.k
            public Bitmap st(final lg lgVar) {
                final String t;
                t = lgVar.t();
                t.hashCode();
                switch (t) {
                    case "{appIcon}":
                        if (DynamicLottieView.this.dm != null) {
                            t = (String) DynamicLottieView.this.dm.get("icon");
                            break;
                        }
                        break;
                    case "{adImage}":
                    case "{slot}":
                        if (DynamicLottieView.this.dm != null) {
                            t = (String) DynamicLottieView.this.dm.get("imageUrl");
                            break;
                        }
                        break;
                }
                Bitmap bitmap = (Bitmap) DynamicLottieView.this.st.get(t);
                if (bitmap != null) {
                    return bitmap;
                }
                com.byazt.cb.st.st().eb().from(t).type(2).converter(new m() { // from class: com.byazt.zp.DynamicLottieView.1.2
                    @Override // com.byazt.mr.m
                    public Bitmap coverterTo(Bitmap bitmap2) {
                        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap2, lgVar.st(), lgVar.ix(), false);
                        DynamicLottieView.this.st.put(t, createScaledBitmap);
                        return createScaledBitmap;
                    }
                }).to(new x<Bitmap>() { // from class: com.byazt.zp.DynamicLottieView.1.1
                    @Override // com.byazt.mr.x
                    public void onFailed(int i, String str, Throwable th) {
                    }

                    @Override // com.byazt.mr.x
                    public void onSuccess(e<Bitmap> eVar) {
                        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(eVar.getResult(), lgVar.st(), lgVar.ix(), false);
                        DynamicLottieView.this.st.put(t, createScaledBitmap);
                        DynamicLottieView.this.st(lgVar.sl(), createScaledBitmap);
                    }
                });
                return (Bitmap) DynamicLottieView.this.st.get(t);
            }
        });
        if (this.dm != null) {
            g gVar = new g(this);
            String str = this.dm.get("app_name");
            String str2 = this.dm.get("description");
            String str3 = this.dm.get("title");
            if (this.eb > 0 && str.length() > this.eb) {
                str = str.substring(0, this.eb - 1) + "...";
            } else if (this.eb <= 0) {
                str = "";
            }
            if (this.re > 0 && str3.length() > this.re) {
                str3 = str3.substring(0, this.re - 1) + "...";
            } else if (this.eb <= 0) {
                str3 = "";
            }
            if (this.mi > 0 && str2.length() > this.mi) {
                str2 = str2.substring(0, this.mi - 1) + "...";
            } else if (this.eb <= 0) {
                str2 = "";
            }
            gVar.ix("{appName}", str);
            gVar.ix("{adTitle}", str3);
            gVar.ix("{adDesc}", str2);
            setTextDelegate(gVar);
            setFontAssetDelegate(new l() { // from class: com.byazt.zp.DynamicLottieView.2
                @Override // com.byazt.ya.l
                public String ix(String str4) {
                    return null;
                }

                @Override // com.byazt.ya.l
                public Typeface st(String str4) {
                    return Typeface.MONOSPACE;
                }
            });
        }
        st();
    }

    private void v() {
        setAnimationFromUrl(this.ix);
        setImageAssetDelegate(new k() { // from class: com.byazt.zp.DynamicLottieView.3
            @Override // com.byazt.ya.k
            public Bitmap st(final lg lgVar) {
                if (lgVar == null) {
                    return null;
                }
                final String ax = lgVar.ax();
                String t = lgVar.t();
                if (TextUtils.isEmpty(ax) || !TextUtils.isEmpty(t)) {
                    if (!TextUtils.isEmpty(t) && TextUtils.isEmpty(ax)) {
                        ax = t;
                    } else if (TextUtils.isEmpty(t) || TextUtils.isEmpty(ax)) {
                        ax = "";
                    } else {
                        ax = ax + t;
                    }
                }
                if (TextUtils.isEmpty(ax)) {
                    return null;
                }
                Bitmap bitmap = DynamicLottieView.this.st == null ? null : (Bitmap) DynamicLottieView.this.st.get(ax);
                if (bitmap != null) {
                    return bitmap;
                }
                com.byazt.cb.st.st().eb().from(ax).converter(new m() { // from class: com.byazt.zp.DynamicLottieView.3.2
                    @Override // com.byazt.mr.m
                    public Bitmap coverterTo(Bitmap bitmap2) {
                        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap2, lgVar.st(), lgVar.ix(), false);
                        if (DynamicLottieView.this.st != null) {
                            DynamicLottieView.this.st.put(ax, createScaledBitmap);
                        }
                        return createScaledBitmap;
                    }
                }).to(new x<Bitmap>() { // from class: com.byazt.zp.DynamicLottieView.3.1
                    @Override // com.byazt.mr.x
                    public void onFailed(int i, String str, Throwable th) {
                    }

                    @Override // com.byazt.mr.x
                    public void onSuccess(e<Bitmap> eVar) {
                        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(eVar.getResult(), lgVar.st(), lgVar.ix(), false);
                        if (DynamicLottieView.this.st != null) {
                            DynamicLottieView.this.st.put(ax, createScaledBitmap);
                        }
                        DynamicLottieView.this.st(lgVar.sl(), createScaledBitmap);
                    }
                });
                if (DynamicLottieView.this.st == null) {
                    return null;
                }
                return (Bitmap) DynamicLottieView.this.st.get(ax);
            }
        });
        st();
    }

    public void lg() {
        if (TextUtils.isEmpty(this.ix)) {
            return;
        }
        setProgress(0.0f);
        st(this.l);
        if (this.k) {
            v();
        } else {
            m();
        }
    }

    @Override // com.byazt.ya.LottieAnimationView, android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        lg();
    }

    @Override // com.byazt.ya.LottieAnimationView, android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        re();
    }

    public void setAnimationsLoop(boolean z) {
        this.l = z;
    }

    public void setData(Map<String, String> map) {
        this.dm = map;
    }

    public void setImageLottieTosPath(String str) {
        this.ix = str;
    }

    public void setLottieAdDescMaxLength(int i) {
        this.mi = i;
    }

    public void setLottieAdTitleMaxLength(int i) {
        this.re = i;
    }

    public void setLottieAppNameMaxLength(int i) {
        this.eb = i;
    }

    public void setOnlyLoadNetImage(boolean z) {
        this.k = z;
    }
}
