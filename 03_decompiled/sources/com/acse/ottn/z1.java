package com.acse.ottn;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class z1<T> extends k3<T, Integer> {
    public z1(String str) {
        super(Integer.class, str);
    }

    public abstract void a(T t, int i);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.acse.ottn.k3
    public /* bridge */ /* synthetic */ void a(Object obj, Integer num) {
        a2((z1<T>) obj, num);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    public final void a2(T t, Integer num) {
        num.intValue();
        a2((z1<T>) t, num);
    }
}
