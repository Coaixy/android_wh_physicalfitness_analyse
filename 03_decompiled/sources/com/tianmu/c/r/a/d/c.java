package com.tianmu.c.r.a.d;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.tianmu.c.g.g0;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class c extends FrameLayout implements com.tianmu.c.r.b.a.c {

    /* renamed from: a, reason: collision with root package name */
    private com.tianmu.c.r.b.a.b f10798a;
    private final ImageView b;

    public class a implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        final c f10799a;

        public a(c cVar) {
            this.f10799a = cVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f10799a.f10798a.start();
        }
    }

    public c(@NonNull Context context) {
        super(context);
        LayoutInflater.from(getContext()).inflate(g0.f10586a, (ViewGroup) this, true);
        ImageView imageView = (ImageView) findViewById(g0.b);
        this.b = imageView;
        imageView.setOnClickListener(new a(this));
    }

    @Override // com.tianmu.c.r.b.a.c
    public void b(int i) {
    }

    @Override // com.tianmu.c.r.b.a.c
    public View getView() {
        return this;
    }

    @Override // com.tianmu.c.r.b.a.c
    public void a(int i) {
        int i2;
        switch (i) {
            case -1:
            case 0:
            case 1:
            case 3:
            case 5:
            case 6:
            case 7:
            case 8:
                i2 = 8;
                break;
            case 2:
            default:
                return;
            case 4:
                i2 = 0;
                break;
        }
        setVisibility(i2);
    }

    @Override // com.tianmu.c.r.b.a.c
    public void a(int i, int i2) {
    }

    @Override // com.tianmu.c.r.b.a.c
    public void a(@NonNull com.tianmu.c.r.b.a.b bVar) {
        this.f10798a = bVar;
    }

    @Override // com.tianmu.c.r.b.a.c
    public void a(boolean z) {
    }

    @Override // com.tianmu.c.r.b.a.c
    public void a(boolean z, Animation animation) {
    }
}
