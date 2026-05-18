package com.acse.ottn;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class k1<T> extends k3<T, Float> {
    public k1(String str) {
        super(Float.class, str);
    }

    public abstract void a(T t, float f);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.acse.ottn.k3
    public /* bridge */ /* synthetic */ void a(Object obj, Float f) {
        a2((k1<T>) obj, f);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    public final void a2(T t, Float f) {
        a((k1<T>) t, f.floatValue());
    }
}
