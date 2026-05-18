package com.tianmu.c.b.d.d.c;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.tianmu.TianmuSDK;
import com.tianmu.ad.entity.AdSize;
import com.tianmu.biz.widget.AdTargetView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class c extends FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    protected ImageView f10507a;
    protected TextView b;
    protected TextView c;
    protected AdTargetView d;
    protected ImageView e;
    protected ViewGroup f;
    private com.tianmu.listener.b g;

    public c(Context context) {
        super(context);
        b();
        a();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.tianmu.c.b.d.d.c.c a(android.content.Context r0, int r1, java.lang.String r2, com.tianmu.listener.b r3) {
        /*
            r2 = 1
            if (r1 == r2) goto Lf
            r2 = 4
            if (r1 == r2) goto L8
            r0 = 0
            goto L15
        L8:
            com.tianmu.c.b.d.d.c.b r1 = new com.tianmu.c.b.d.d.c.b
            r1.<init>(r0)
        Ld:
            r0 = r1
            goto L15
        Lf:
            com.tianmu.c.b.d.d.c.a r1 = new com.tianmu.c.b.d.d.c.a
            r1.<init>(r0)
            goto Ld
        L15:
            if (r0 == 0) goto L1a
            r0.a(r3)
        L1a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tianmu.c.b.d.d.c.c.a(android.content.Context, int, java.lang.String, com.tianmu.listener.b):com.tianmu.c.b.d.d.c.c");
    }

    public abstract void a(int i, int i2, AdSize adSize);

    public abstract void b();

    public void c() {
    }

    public abstract View getClickView();

    public ImageView getCloseView() {
        return this.e;
    }

    public abstract View getView();

    public void setBannerAdTargetViewLongClickListener(View.OnLongClickListener onLongClickListener) {
        AdTargetView adTargetView;
        if (onLongClickListener == null || (adTargetView = this.d) == null) {
            return;
        }
        adTargetView.setOnLongClickListener(onLongClickListener);
    }

    public void a() {
    }

    public void a(com.tianmu.listener.b bVar) {
        this.g = bVar;
    }

    public void a(String str, String str2, String str3, String str4, String str5) {
        TextView textView;
        TianmuSDK.getInstance().getImageLoader().loadImage(this.f10507a.getContext(), str, this.f10507a, this.g);
        TextView textView2 = this.b;
        if (textView2 != null) {
            if (!TextUtils.isEmpty(str3)) {
                str2 = str3;
            }
            textView2.setText(str2);
        }
        AdTargetView adTargetView = this.d;
        if (adTargetView != null) {
            adTargetView.setText(str4);
        }
        if (TextUtils.isEmpty(str5) || (textView = this.c) == null) {
            return;
        }
        textView.setText(str5);
        this.c.setVisibility(0);
    }
}
