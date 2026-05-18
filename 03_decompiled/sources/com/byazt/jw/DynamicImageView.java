package com.byazt.jw;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.byazt.ft.dm;
import com.byazt.hd.ax;
import com.byazt.hd.i;
import com.byazt.mr.e;
import com.byazt.mr.m;
import com.byazt.mr.x;
import com.byazt.nw.AnimationImageView;
import com.byazt.pl.lg;
import com.byazt.qh.re;
import com.byazt.ty.t;
import com.byazt.zg.UpieImageView;
import com.byazt.zp.DynamicLottieView;
import com.byazt.zp.GifView;
import com.byazt.zp.TTRoundRectImageView;
import com.umeng.analytics.pro.aw;
import defpackage.oO00o00;
import defpackage.oO00o000;
import java.lang.ref.WeakReference;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 54, 1313})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class DynamicImageView extends DynamicBaseWidgetImp {
    public String st;

    @com.byazt.od.st(st = {0, 1, 54, 1187})
    public static class ix implements x<Bitmap> {
        public Resources ix;
        public WeakReference<View> st;

        public ix(View view, Resources resources) {
            this.st = new WeakReference<>(view);
            this.ix = resources;
        }

        @Override // com.byazt.mr.x
        public void onFailed(int i, String str, Throwable th) {
        }

        @Override // com.byazt.mr.x
        public void onSuccess(e<Bitmap> eVar) {
            Bitmap result;
            View view = this.st.get();
            if (view == null || (result = eVar.getResult()) == null || eVar.getOriginResult() == null) {
                return;
            }
            view.setBackground(new BitmapDrawable(this.ix, result));
        }
    }

    @com.byazt.od.st(st = {0, 1, 54, 1113})
    public static class st implements m {
        public final WeakReference<Context> st;

        public st(Context context) {
            this.st = new WeakReference<>(context);
        }

        @Override // com.byazt.mr.m
        public Bitmap coverterTo(Bitmap bitmap) {
            Context context = this.st.get();
            if (context != null) {
                return com.byazt.qh.ix.st(context, bitmap, 25);
            }
            return null;
        }
    }

    public DynamicImageView(Context context, DynamicRootView dynamicRootView, dm dmVar) {
        super(context, dynamicRootView, dmVar);
        if (!TextUtils.isEmpty(this.sl.tf()) && dmVar.q()) {
            DynamicLottieView dynamicLottieView = new DynamicLottieView(context);
            dynamicLottieView.setAnimationsLoop(this.sl.oy());
            dynamicLottieView.setImageLottieTosPath(this.sl.tf());
            dynamicLottieView.setLottieAppNameMaxLength(this.sl.wg());
            dynamicLottieView.setLottieAdTitleMaxLength(this.sl.vz());
            dynamicLottieView.setLottieAdDescMaxLength(this.sl.qm());
            dynamicLottieView.setData(dmVar.g());
            this.ek = dynamicLottieView;
        } else if (this.sl.ek() > 0.0f) {
            TTRoundRectImageView tTRoundRectImageView = new TTRoundRectImageView(context);
            this.ek = tTRoundRectImageView;
            tTRoundRectImageView.setXRound((int) com.byazt.qh.dm.st(context, this.sl.ek()));
            ((TTRoundRectImageView) this.ek).setYRound((int) com.byazt.qh.dm.st(context, this.sl.ek()));
        } else if (!mi() && "arrowButton".equals(dmVar.m().getType())) {
            AnimationImageView animationImageView = new AnimationImageView(context);
            animationImageView.setBrickNativeValue(this.sl);
            this.ek = animationImageView;
        } else if (com.byazt.qh.m.ix(this.sl.v())) {
            this.ek = new GifView(context);
        } else {
            String v = this.sl.v();
            t renderRequest = dynamicRootView.getRenderRequest();
            if (renderRequest == null || renderRequest.ix() == null || !TextUtils.equals(v, renderRequest.st())) {
                this.ek = new ImageView(context);
            } else {
                this.ek = renderRequest.ix();
            }
        }
        this.st = ix(this.sl.v());
        this.ek.setTag(Integer.valueOf(getClickArea()));
        if ("arrowButton".equals(dmVar.m().getType())) {
            if (this.sl.ix() > 0 || this.sl.st() > 0) {
                int min = Math.min(this.mi, this.dm);
                this.mi = min;
                this.dm = Math.min(min, this.dm);
                this.lg = (int) (this.lg + com.byazt.qh.dm.st(context, this.sl.ix() + (this.sl.st() / 2) + 0.5f));
            } else {
                int max = Math.max(this.mi, this.dm);
                this.mi = max;
                this.dm = Math.max(max, this.dm);
            }
            this.sl.st(this.mi / 2);
        }
        addView(this.ek, new FrameLayout.LayoutParams(this.mi, this.dm));
    }

    private boolean lg() {
        String sl = this.sl.sl();
        if (this.sl.g()) {
            return true;
        }
        if (TextUtils.isEmpty(sl)) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(sl);
            return Math.abs((((float) this.mi) / (((float) this.dm) * 1.0f)) - (((float) jSONObject.optInt("width")) / (((float) jSONObject.optInt("height")) * 1.0f))) > 0.01f;
        } catch (JSONException e) {
            ax.st(e);
            return false;
        }
    }

    private void st(com.byazt.mr.ax axVar) {
        axVar.type(3).to(new x() { // from class: com.byazt.jw.DynamicImageView.1
            @Override // com.byazt.mr.x
            public void onFailed(int i, String str, Throwable th) {
            }

            @Override // com.byazt.mr.x
            public void onSuccess(e eVar) {
                Object result = eVar.getResult();
                if (result instanceof byte[]) {
                    DynamicImageView dynamicImageView = DynamicImageView.this;
                    View view = dynamicImageView.ek;
                    if (view instanceof ImageView) {
                        re.ix((ImageView) view, (byte[]) result, dynamicImageView.mi, dynamicImageView.dm);
                    }
                }
            }
        }, 4);
    }

    @Override // com.byazt.jw.DynamicBaseWidgetImp, com.byazt.jw.k
    public boolean dm() {
        super.dm();
        try {
            View view = this.ek;
            if (view instanceof UpieImageView) {
                view.setBackgroundColor(this.sl.qj());
                if (lg()) {
                    ((UpieImageView) this.ek).setScaleType(ImageView.ScaleType.FIT_CENTER);
                } else {
                    ((UpieImageView) this.ek).setScaleType(ImageView.ScaleType.FIT_XY);
                }
                if ("cover".equals(getImageObjectFit())) {
                    ((UpieImageView) this.ek).setScaleType(ImageView.ScaleType.CENTER_CROP);
                }
                return true;
            }
        } catch (Throwable th) {
            ax.st(th);
        }
        if (!TextUtils.isEmpty(this.sl.tf())) {
            ((ImageView) this.ek).setScaleType(ImageView.ScaleType.CENTER_CROP);
            return true;
        }
        if ("arrowButton".equals(this.t.m().getType())) {
            ((ImageView) this.ek).setImageResource(i.eb(this.v, "tt_white_righterbackicon_titlebar"));
            if (((ImageView) this.ek).getDrawable() != null) {
                ((ImageView) this.ek).getDrawable().setAutoMirrored(true);
            }
            this.ek.setPadding(0, 0, 0, 0);
            ((ImageView) this.ek).setScaleType(ImageView.ScaleType.FIT_XY);
            return true;
        }
        this.ek.setBackgroundColor(this.sl.qj());
        String ix2 = this.t.m().ix();
        if (aw.m.equals(ix2)) {
            ((ImageView) this.ek).setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            ((ImageView) this.ek).setColorFilter(this.sl.mi());
            i.st(getContext(), "tt_user", (ImageView) this.ek);
            ImageView imageView = (ImageView) this.ek;
            int i = this.mi;
            imageView.setPadding(i / 10, this.dm / 5, i / 10, 0);
        } else if (ix2 != null && ix2.startsWith("@")) {
            try {
                ((ImageView) this.ek).setImageResource(Integer.parseInt(ix2.substring(1)));
            } catch (Exception e) {
                ax.st(e);
            }
        }
        com.byazt.mr.i eb = com.byazt.cb.st.st().eb();
        String v = this.sl.v();
        if (!TextUtils.isEmpty(v) && !v.startsWith("http:") && !v.startsWith("https:")) {
            DynamicRootView dynamicRootView = this.ax;
            v = lg.ix(v, (dynamicRootView == null || dynamicRootView.getRenderRequest() == null) ? null : this.ax.getRenderRequest().gi());
        }
        com.byazt.mr.ax key = eb.from(v).key(this.st);
        String iy = this.ax.getRenderRequest().iy();
        if (!TextUtils.isEmpty(iy)) {
            key.cacheDir(iy);
        }
        if (lg()) {
            ((ImageView) this.ek).setScaleType(ImageView.ScaleType.FIT_CENTER);
            key.config(Bitmap.Config.ARGB_4444).type(2).converter(new st(this.v)).to(new ix(this.ek, getResources()));
        } else {
            if (com.byazt.xf.k.st()) {
                key.to((ImageView) this.ek);
            }
            ((ImageView) this.ek).setScaleType(ImageView.ScaleType.FIT_XY);
        }
        if ((this.ek instanceof ImageView) && "cover".equals(getImageObjectFit())) {
            ((ImageView) this.ek).setScaleType(ImageView.ScaleType.CENTER_CROP);
        }
        if (!com.byazt.xf.k.st()) {
            st(key);
        }
        return true;
    }

    public String ix(String str) {
        Map<String, String> ax = this.ax.getRenderRequest().ax();
        if (ax == null || ax.size() <= 0) {
            return null;
        }
        return ax.get(str);
    }

    @Override // com.byazt.jw.DynamicBaseWidgetImp, com.byazt.jw.DynamicBaseWidget, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        View view = this.ek;
        if (view instanceof ImageView) {
            Drawable drawable = ((ImageView) view).getDrawable();
            if (Build.VERSION.SDK_INT < 28 || !oO00o000.OooO00o(drawable)) {
                return;
            }
            oO00o00.OooO00o(drawable).start();
        }
    }

    @Override // com.byazt.jw.DynamicBaseWidgetImp, com.byazt.jw.DynamicBaseWidget, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        View view = this.ek;
        if (view instanceof ImageView) {
            Drawable drawable = ((ImageView) view).getDrawable();
            if (Build.VERSION.SDK_INT < 28 || !oO00o000.OooO00o(drawable)) {
                return;
            }
            oO00o00.OooO00o(drawable).stop();
        }
    }
}
