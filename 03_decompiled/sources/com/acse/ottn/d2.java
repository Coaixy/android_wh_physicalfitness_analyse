package com.acse.ottn;

import com.acse.ottn.model.AccessiblityModel;
import com.alibaba.fastjson.JSON;
import java.io.ObjectStreamException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class d2 {

    /* renamed from: a, reason: collision with root package name */
    public static d2 f1920a;

    public static d2 b() {
        if (f1920a == null) {
            synchronized (d2.class) {
                try {
                    if (f1920a == null) {
                        f1920a = new d2();
                    }
                } finally {
                }
            }
        }
        return f1920a;
    }

    public void a() {
        n3.a().b("tb_lj_data", "");
    }

    public final Object c() throws ObjectStreamException {
        return f1920a;
    }

    public void a(AccessiblityModel accessiblityModel) {
        n3.a().b("tb_lj_data", JSON.toJSONString(accessiblityModel));
    }
}
