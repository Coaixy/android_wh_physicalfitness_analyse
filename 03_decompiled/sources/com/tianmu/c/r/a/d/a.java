package com.tianmu.c.r.a.d;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.tianmu.c.g.p;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a extends FrameLayout implements com.tianmu.c.r.b.a.c {

    /* renamed from: a, reason: collision with root package name */
    private com.tianmu.c.r.b.a.b f10794a;

    /* renamed from: com.tianmu.c.r.a.d.a$a, reason: collision with other inner class name */
    public class ViewOnClickListenerC1102a implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        final a f10795a;

        public ViewOnClickListenerC1102a(a aVar) {
            this.f10795a = aVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f10795a.f10794a.a(true);
        }
    }

    public a(@NonNull Context context) {
        super(context);
        setVisibility(8);
        LayoutInflater.from(getContext()).inflate(p.f10611a, (ViewGroup) this, true);
        findViewById(p.b).setOnClickListener(new ViewOnClickListenerC1102a(this));
    }

    @Override // com.tianmu.c.r.b.a.c
    public void b(int i) {
        if (com.tianmu.c.r.b.d.b.c(getContext()) != null) {
            this.f10794a.a();
        }
    }

    @Override // com.tianmu.c.r.b.a.c
    public View getView() {
        return this;
    }

    @Override // com.tianmu.c.r.b.a.c
    public void a(int i) {
        if (i != 5) {
            setVisibility(8);
        } else {
            setVisibility(0);
            bringToFront();
        }
    }

    @Override // com.tianmu.c.r.b.a.c
    public void a(int i, int i2) {
    }

    @Override // com.tianmu.c.r.b.a.c
    public void a(@NonNull com.tianmu.c.r.b.a.b bVar) {
        this.f10794a = bVar;
    }

    @Override // com.tianmu.c.r.b.a.c
    public void a(boolean z) {
    }

    @Override // com.tianmu.c.r.b.a.c
    public void a(boolean z, Animation animation) {
    }
}
