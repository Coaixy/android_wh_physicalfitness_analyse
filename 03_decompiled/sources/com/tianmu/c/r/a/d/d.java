package com.tianmu.c.r.a.d;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import com.tianmu.TianmuSDK;
import com.tianmu.c.g.i0;
import com.tianmu.c.r.b.b.k;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class d extends FrameLayout implements com.tianmu.c.r.b.a.c {

    /* renamed from: a, reason: collision with root package name */
    private com.tianmu.c.r.b.a.b f10800a;
    private final ImageView b;
    private final ImageView c;
    private final ProgressBar d;
    private final FrameLayout e;

    public class a implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        final d f10801a;

        public a(d dVar) {
            this.f10801a = dVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f10801a.e.setVisibility(8);
            k.c().a(true);
            this.f10801a.f10800a.start();
        }
    }

    public d(@NonNull Context context) {
        super(context);
        LayoutInflater.from(getContext()).inflate(i0.f10592a, (ViewGroup) this, true);
        this.b = (ImageView) findViewById(i0.b);
        this.c = (ImageView) findViewById(i0.c);
        this.d = (ProgressBar) findViewById(i0.d);
        this.e = (FrameLayout) findViewById(i0.e);
        findViewById(i0.f).setOnClickListener(new a(this));
    }

    @Override // com.tianmu.c.r.b.a.c
    public View getView() {
        return this;
    }

    public void setCoverUrl(String str) {
        if (this.b == null || TextUtils.isEmpty(str)) {
            return;
        }
        TianmuSDK.getInstance().getImageLoader().loadImage(getContext(), str, this.b);
    }

    @Override // com.tianmu.c.r.b.a.c
    public void a(int i) {
        switch (i) {
            case -1:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                setVisibility(8);
                break;
            case 0:
                setVisibility(0);
                bringToFront();
                this.d.setVisibility(8);
                this.e.setVisibility(8);
                this.c.setVisibility(0);
                this.b.setVisibility(0);
                break;
            case 1:
                bringToFront();
                setVisibility(0);
                this.c.setVisibility(8);
                this.e.setVisibility(8);
                this.d.setVisibility(0);
                break;
            case 8:
                setVisibility(0);
                this.e.setVisibility(0);
                this.e.bringToFront();
                break;
        }
    }

    @Override // com.tianmu.c.r.b.a.c
    public void b(int i) {
    }

    @Override // com.tianmu.c.r.b.a.c
    public void a(int i, int i2) {
    }

    @Override // com.tianmu.c.r.b.a.c
    public void a(@NonNull com.tianmu.c.r.b.a.b bVar) {
        this.f10800a = bVar;
    }

    @Override // com.tianmu.c.r.b.a.c
    public void a(boolean z) {
    }

    @Override // com.tianmu.c.r.b.a.c
    public void a(boolean z, Animation animation) {
    }
}
