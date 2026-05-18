package com.opos.exoplayer.core.i;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
final class ab implements j {

    /* renamed from: a, reason: collision with root package name */
    private final Handler f7829a;

    public ab(Handler handler) {
        this.f7829a = handler;
    }

    @Override // com.opos.exoplayer.core.i.j
    public Looper a() {
        return this.f7829a.getLooper();
    }

    @Override // com.opos.exoplayer.core.i.j
    public void b(int i) {
        this.f7829a.removeMessages(i);
    }

    @Override // com.opos.exoplayer.core.i.j
    public Message a(int i, int i2, int i3) {
        return this.f7829a.obtainMessage(i, i2, i3);
    }

    @Override // com.opos.exoplayer.core.i.j
    public Message a(int i, int i2, int i3, Object obj) {
        return this.f7829a.obtainMessage(i, i2, i3, obj);
    }

    @Override // com.opos.exoplayer.core.i.j
    public Message a(int i, Object obj) {
        return this.f7829a.obtainMessage(i, obj);
    }

    @Override // com.opos.exoplayer.core.i.j
    public boolean a(int i) {
        return this.f7829a.sendEmptyMessage(i);
    }

    @Override // com.opos.exoplayer.core.i.j
    public boolean a(int i, long j) {
        return this.f7829a.sendEmptyMessageAtTime(i, j);
    }
}
