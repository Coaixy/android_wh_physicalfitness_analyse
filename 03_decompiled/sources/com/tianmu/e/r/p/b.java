package com.tianmu.e.r.p;

import android.content.res.AssetManager;
import androidx.annotation.NonNull;
import com.tianmu.e.r.p.d;
import java.io.IOException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class b<T> implements d<T> {

    /* renamed from: a, reason: collision with root package name */
    private final String f10883a;
    private final AssetManager b;
    private T c;

    public b(AssetManager assetManager, String str) {
        this.b = assetManager;
        this.f10883a = str;
    }

    public abstract T a(AssetManager assetManager, String str);

    @Override // com.tianmu.e.r.p.d
    public void a(@NonNull com.tianmu.e.i iVar, @NonNull d.a<? super T> aVar) {
        try {
            T a2 = a(this.b, this.f10883a);
            this.c = a2;
            aVar.a((d.a<? super T>) a2);
        } catch (IOException e) {
            aVar.a((Exception) e);
        }
    }

    public abstract void a(T t);

    @Override // com.tianmu.e.r.p.d
    public void b() {
        T t = this.c;
        if (t == null) {
            return;
        }
        try {
            a(t);
        } catch (IOException unused) {
        }
    }

    @Override // com.tianmu.e.r.p.d
    @NonNull
    public com.tianmu.e.r.a c() {
        return com.tianmu.e.r.a.LOCAL;
    }

    @Override // com.tianmu.e.r.p.d
    public void cancel() {
    }
}
