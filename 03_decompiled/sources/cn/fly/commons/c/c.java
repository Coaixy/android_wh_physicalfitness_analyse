package cn.fly.commons.c;

import android.content.Context;
import cn.fly.commons.c.h;
import cn.fly.commons.x;
import cn.fly.tools.utils.DH;
import cn.fly.tools.utils.ReflectHelper;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class c extends h {
    public c(Context context) {
        super(context);
    }

    @Override // cn.fly.commons.c.h
    public h.b b() {
        Object invokeInstanceMethodNoThrow;
        h.b bVar = new h.b();
        Object systemServiceSafe = DH.SyncMtd.getSystemServiceSafe(x.b("0080dg)e6dbdicfCcTcicb"));
        if (systemServiceSafe != null && (invokeInstanceMethodNoThrow = ReflectHelper.invokeInstanceMethodNoThrow(systemServiceSafe, x.b("010*cjeeVhcBch=dTfg+c-chcb"), null, new Object[0])) != null) {
            bVar.f1214a = invokeInstanceMethodNoThrow.toString();
        }
        return bVar;
    }
}
