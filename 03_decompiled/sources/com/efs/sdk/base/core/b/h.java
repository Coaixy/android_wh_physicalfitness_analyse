package com.efs.sdk.base.core.b;

import com.efs.sdk.base.core.b.a;
import java.io.File;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class h implements f {
    @Override // com.efs.sdk.base.core.b.f
    public final boolean a(File file) {
        a unused;
        com.efs.sdk.base.core.d.b b = com.efs.sdk.base.core.util.b.b(file.getName());
        if (b != null) {
            return ("wa".equals(b.f4080a.f4079a) || com.efs.sdk.base.core.c.b.a().a(b.f4080a.f4079a, file.length())) ? false : true;
        }
        unused = a.b.f4052a;
        a.b(file);
        return true;
    }
}
