package com.amap.api.col.p0003nsl;

import android.content.Context;
import com.amap.api.col.p0003nsl.cu;
import com.amap.api.maps.MapsInitializer;
import com.autonavi.base.amap.mapcore.FileUtil;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class cv extends qd {

    /* renamed from: a, reason: collision with root package name */
    private Context f2518a;
    private cu b;
    private db c;
    private a d;

    public interface a {
        void a(String str, db dbVar);
    }

    public cv(Context context) {
        this.f2518a = context;
        if (this.b == null) {
            this.b = new cu(context, "");
        }
    }

    public final void a(String str) {
        cu cuVar = this.b;
        if (cuVar != null) {
            cuVar.b(str);
        }
    }

    public final void b() {
        dw.a().a(this);
    }

    @Override // com.amap.api.col.p0003nsl.qd
    public final void runTask() {
        String str;
        try {
            if (MapsInitializer.getNetWorkEnable()) {
                cu cuVar = this.b;
                if (cuVar != null) {
                    cu.a d = cuVar.d();
                    if (d == null || d.f2517a == null) {
                        str = null;
                    } else {
                        str = a(this.f2518a) + "/custom_texture_data";
                        a(str, d.f2517a);
                    }
                    a aVar = this.d;
                    if (aVar != null) {
                        aVar.a(str, this.c);
                    }
                }
                nv.a(this.f2518a, dy.a());
            }
        } catch (Throwable th) {
            nv.c(th, "CustomStyleTask", "download customStyle");
            th.printStackTrace();
        }
    }

    private static void a(String str, byte[] bArr) {
        FileUtil.writeDatasToFile(str, bArr);
    }

    private static String a(Context context) {
        return FileUtil.getMapBaseStorage(context);
    }

    public final void a() {
        this.f2518a = null;
        if (this.b != null) {
            this.b = null;
        }
    }

    public final void a(a aVar) {
        this.d = aVar;
    }

    public final void a(db dbVar) {
        this.c = dbVar;
    }
}
