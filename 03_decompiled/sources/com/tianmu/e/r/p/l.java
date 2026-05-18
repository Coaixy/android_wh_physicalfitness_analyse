package com.tianmu.e.r.p;

import android.content.ContentResolver;
import android.net.Uri;
import androidx.annotation.NonNull;
import com.tianmu.e.r.p.d;
import java.io.FileNotFoundException;
import java.io.IOException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class l<T> implements d<T> {

    /* renamed from: a, reason: collision with root package name */
    private final Uri f10891a;
    private final ContentResolver b;
    private T c;

    public l(ContentResolver contentResolver, Uri uri) {
        this.b = contentResolver;
        this.f10891a = uri;
    }

    public abstract T a(Uri uri, ContentResolver contentResolver);

    @Override // com.tianmu.e.r.p.d
    public final void a(@NonNull com.tianmu.e.i iVar, @NonNull d.a<? super T> aVar) {
        try {
            T a2 = a(this.f10891a, this.b);
            this.c = a2;
            aVar.a((d.a<? super T>) a2);
        } catch (FileNotFoundException e) {
            aVar.a((Exception) e);
        }
    }

    public abstract void a(T t);

    @Override // com.tianmu.e.r.p.d
    public void b() {
        T t = this.c;
        if (t != null) {
            try {
                a(t);
            } catch (IOException unused) {
            }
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
