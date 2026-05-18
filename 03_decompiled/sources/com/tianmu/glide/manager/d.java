package com.tianmu.glide.manager;

import android.content.Context;
import androidx.annotation.NonNull;
import com.tianmu.glide.manager.b;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
final class d implements b {

    /* renamed from: a, reason: collision with root package name */
    private final Context f11132a;
    final b.a b;

    public d(@NonNull Context context, @NonNull b.a aVar) {
        this.f11132a = context.getApplicationContext();
        this.b = aVar;
    }

    private void d() {
        r.a(this.f11132a).a(this.b);
    }

    private void e() {
        r.a(this.f11132a).b(this.b);
    }

    @Override // com.tianmu.glide.manager.l
    public void a() {
        e();
    }

    @Override // com.tianmu.glide.manager.l
    public void b() {
        d();
    }

    @Override // com.tianmu.glide.manager.l
    public void c() {
    }
}
