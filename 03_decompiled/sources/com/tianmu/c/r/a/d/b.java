package com.tianmu.c.r.a.d;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Animation;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tianmu.c.g.u;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class b extends LinearLayout implements com.tianmu.c.r.b.a.c {

    /* renamed from: a, reason: collision with root package name */
    private float f10796a;
    private float b;
    private com.tianmu.c.r.b.a.b c;

    public class a implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        final b f10797a;

        public a(b bVar) {
            this.f10797a = bVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f10797a.setVisibility(8);
            this.f10797a.c.a(false);
        }
    }

    public b(Context context) {
        this(context, null);
    }

    @Override // com.tianmu.c.r.b.a.c
    public void b(int i) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        boolean z;
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 2) {
                float abs = Math.abs(motionEvent.getX() - this.f10796a);
                float abs2 = Math.abs(motionEvent.getY() - this.b);
                if (abs > ViewConfiguration.get(getContext()).getScaledTouchSlop() || abs2 > ViewConfiguration.get(getContext()).getScaledTouchSlop()) {
                    parent = getParent();
                    z = false;
                }
            }
            return super.dispatchTouchEvent(motionEvent);
        }
        this.f10796a = motionEvent.getX();
        this.b = motionEvent.getY();
        parent = getParent();
        z = true;
        parent.requestDisallowInterceptTouchEvent(z);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.tianmu.c.r.b.a.c
    public View getView() {
        return this;
    }

    public b(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        setVisibility(8);
        LayoutInflater.from(getContext()).inflate(u.f10621a, (ViewGroup) this, true);
        findViewById(u.b).setOnClickListener(new a(this));
        setClickable(true);
    }

    @Override // com.tianmu.c.r.b.a.c
    public void a(int i) {
        int i2;
        if (i == -1) {
            bringToFront();
            i2 = 0;
        } else if (i != 0) {
            return;
        } else {
            i2 = 8;
        }
        setVisibility(i2);
    }

    @Override // com.tianmu.c.r.b.a.c
    public void a(int i, int i2) {
    }

    @Override // com.tianmu.c.r.b.a.c
    public void a(@NonNull com.tianmu.c.r.b.a.b bVar) {
        this.c = bVar;
    }

    @Override // com.tianmu.c.r.b.a.c
    public void a(boolean z) {
    }

    @Override // com.tianmu.c.r.b.a.c
    public void a(boolean z, Animation animation) {
    }
}
