package com.tianmu.biz.listener;

import android.view.View;
import android.view.ViewGroup;
import com.tianmu.c.d.h;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class a extends h implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    private long f10375a = 0;
    private int b = 0;
    private ViewGroup c;

    private void a(View view, long j) {
        this.f10375a = j;
        onSingleClick(view);
    }

    public ViewGroup getContainer() {
        return this.c;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        long currentTimeMillis = System.currentTimeMillis();
        int id = view.getId();
        if (this.b != id) {
            this.b = id;
        } else if (currentTimeMillis - this.f10375a <= 500) {
            return;
        }
        a(view, currentTimeMillis);
    }

    public abstract void onSingleClick(View view);

    @Override // com.tianmu.c.d.h
    public void performClick(View view) {
        super.performClick(view);
    }

    public void setContainer(ViewGroup viewGroup) {
        this.c = viewGroup;
    }
}
