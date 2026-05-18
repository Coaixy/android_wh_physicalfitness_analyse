package com.tianmu.e.r.q;

import androidx.annotation.NonNull;
import androidx.core.util.Pools;
import com.tianmu.e.r.q.i;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class t<Data, ResourceType, Transcode> {

    /* renamed from: a, reason: collision with root package name */
    private final Pools.Pool<List<Throwable>> f10958a;
    private final List<? extends i<Data, ResourceType, Transcode>> b;
    private final String c;

    public t(Class<Data> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<i<Data, ResourceType, Transcode>> list, Pools.Pool<List<Throwable>> pool) {
        this.f10958a = pool;
        this.b = (List) com.tianmu.e.w.k.a(list);
        this.c = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + com.alipay.sdk.util.f.d;
    }

    public v<Transcode> a(com.tianmu.e.r.p.e<Data> eVar, @NonNull com.tianmu.e.r.k kVar, int i, int i2, i.a<ResourceType> aVar) {
        List<Throwable> list = (List) com.tianmu.e.w.k.a(this.f10958a.acquire());
        try {
            v<Transcode> a2 = a(eVar, kVar, i, i2, aVar, list);
            return a2;
        } finally {
            this.f10958a.release(list);
        }
    }

    public String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.b.toArray()) + '}';
    }

    private v<Transcode> a(com.tianmu.e.r.p.e<Data> eVar, @NonNull com.tianmu.e.r.k kVar, int i, int i2, i.a<ResourceType> aVar, List<Throwable> list) {
        int size = this.b.size();
        v<Transcode> vVar = null;
        for (int i3 = 0; i3 < size; i3++) {
            try {
                vVar = this.b.get(i3).a(eVar, i, i2, kVar, aVar);
            } catch (q e) {
                list.add(e);
            }
            if (vVar != null) {
                break;
            }
        }
        if (vVar != null) {
            return vVar;
        }
        throw new q(this.c, new ArrayList(list));
    }
}
