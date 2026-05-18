package com.tianmu.e.r.q;

import androidx.annotation.NonNull;
import com.tianmu.e.r.q.b0.a;
import java.io.File;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
class e<DataType> implements a.b {

    /* renamed from: a, reason: collision with root package name */
    private final com.tianmu.e.r.d<DataType> f10931a;
    private final DataType b;
    private final com.tianmu.e.r.k c;

    public e(com.tianmu.e.r.d<DataType> dVar, DataType datatype, com.tianmu.e.r.k kVar) {
        this.f10931a = dVar;
        this.b = datatype;
        this.c = kVar;
    }

    @Override // com.tianmu.e.r.q.b0.a.b
    public boolean a(@NonNull File file) {
        return this.f10931a.a(this.b, file, this.c);
    }
}
