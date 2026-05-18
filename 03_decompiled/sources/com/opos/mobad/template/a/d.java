package com.opos.mobad.template.a;

import android.animation.TypeEvaluator;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class d<T> implements TypeEvaluator<T> {

    /* renamed from: a, reason: collision with root package name */
    private long f8737a = 0;
    private int c = 0;
    private List<a<T>> b = new ArrayList();

    public static class a<T> {

        /* renamed from: a, reason: collision with root package name */
        private long f8738a;
        private TypeEvaluator<T> b;
        private long c;

        public a(TypeEvaluator<T> typeEvaluator, long j, long j2) {
            this.f8738a = j;
            this.b = typeEvaluator;
            this.c = j2;
        }
    }

    public long a() {
        return this.f8737a;
    }

    @Override // android.animation.TypeEvaluator
    public T evaluate(float f, T t, T t2) {
        List<a<T>> list = this.b;
        if (list == null || list.isEmpty()) {
            return null;
        }
        a a2 = a(f);
        if (a2 != null) {
            return (T) a2.b.evaluate((float) (((f * this.f8737a) - a2.c) / a2.f8738a), t, t2);
        }
        StringBuilder sb = new StringBuilder();
        sb.append("null node:");
        sb.append(f);
        return t2;
    }

    private a a(float f) {
        float f2 = this.f8737a * f;
        for (int i = this.c; i < this.b.size(); i++) {
            a<T> aVar = this.b.get(i);
            if (f2 >= ((a) aVar).c && f2 <= ((a) aVar).f8738a + ((a) aVar).c) {
                this.c = i;
                return aVar;
            }
        }
        if (this.c <= 0) {
            return null;
        }
        this.c = 0;
        return a(f);
    }

    public d a(TypeEvaluator<T> typeEvaluator, long j) {
        if (j > 0 && typeEvaluator != null) {
            this.b.add(new a<>(typeEvaluator, j, this.f8737a));
            this.f8737a += j;
        }
        return this;
    }
}
