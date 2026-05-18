package com.tianmu.c.r.b.b;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tianmu.TianmuSDK;
import com.tianmu.c.r.b.b.a;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class e<P extends a> extends f<P> {
    protected ImageView B;
    private String C;
    private boolean D;
    private int E;
    private int F;
    private Bitmap G;
    private Bitmap H;
    private Handler I;

    public e(@NonNull Context context) {
        super(context);
        this.I = new Handler(Looper.getMainLooper());
    }

    private void A() {
        Bitmap bitmap = this.G;
        if (bitmap != null) {
            bitmap.recycle();
            this.G = null;
        }
        Bitmap bitmap2 = this.H;
        if (bitmap2 != null) {
            bitmap2.recycle();
            this.H = null;
        }
        Handler handler = this.I;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.I = null;
        }
    }

    @Override // com.tianmu.c.r.b.b.f, com.tianmu.c.r.b.b.a.InterfaceC1104a
    public void b(int i, int i2) {
        super.b(i, i2);
        if (this.e != null) {
            z();
        }
    }

    @Override // com.tianmu.c.r.b.b.f
    public void j() {
        super.j();
        ImageView imageView = new ImageView(getContext());
        this.B = imageView;
        imageView.setBackgroundColor(this.x);
        this.B.setScaleType(ImageView.ScaleType.CENTER_CROP);
        addView(this.B, 0, new FrameLayout.LayoutParams(-1, -1));
    }

    @Override // com.tianmu.c.r.b.b.f
    public void r() {
        super.r();
        A();
    }

    @Override // com.tianmu.c.r.b.b.f
    public void setPlayerBackgroundColor(int i) {
        ImageView imageView = this.B;
        if (imageView != null) {
            imageView.setBackgroundColor(i);
        }
    }

    public void setPlayerBackgroundImage(String str) {
        this.C = str;
    }

    public void z() {
        if (this.D) {
            return;
        }
        this.D = true;
        this.E = getWidth();
        int height = getHeight();
        this.F = height;
        int i = this.E;
        int[] iArr = this.h;
        if (com.tianmu.c.r.b.d.d.a(i, height, iArr[0], iArr[1]) || this.B == null || TextUtils.isEmpty(this.C)) {
            return;
        }
        TianmuSDK.getInstance().getImageLoader().loadImage(getContext(), this.C, this.B);
    }

    public e(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.I = new Handler(Looper.getMainLooper());
    }

    public e(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.I = new Handler(Looper.getMainLooper());
    }
}
