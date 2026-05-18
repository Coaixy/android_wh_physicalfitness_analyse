package com.kwad.components.core.page.widget.a;

import android.net.Uri;
import android.text.TextUtils;
import com.kwad.components.core.t.r;
import com.kwad.components.core.t.u;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class f implements g {
    private static boolean bb(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            return Boolean.parseBoolean(str);
        } catch (Throwable th) {
            com.kwad.sdk.core.d.c.printStackTraceOnly(th);
            return false;
        }
    }

    @Override // com.kwad.components.core.page.widget.a.g
    public final e ba(String str) {
        e eVar = new e();
        if (TextUtils.isEmpty(str)) {
            return eVar;
        }
        Uri parse = Uri.parse(str);
        eVar.agT = r.a(u.a(parse, "heightRatio", "0"), 0.0f);
        eVar.agU = r.a(u.a(parse, "absoluteHeight", "0"), 0.0f);
        eVar.agW = r.m(u.a(parse, "topRadius", "0"), 0);
        eVar.agV = r.a(u.a(parse, "maskAlpha", "0"), 0.0f);
        eVar.agX = bb(u.a(parse, "disableClickOutsideDismiss", "false"));
        eVar.agY = bb(u.a(parse, "enableDragHalfToFull", "false"));
        eVar.agZ = bb(u.a(parse, "showStatusBar", "false"));
        eVar.ahb = bb(u.a(parse, "isAdjustKeyBoard", "true"));
        eVar.ahd = u.a(parse);
        return eVar;
    }
}
