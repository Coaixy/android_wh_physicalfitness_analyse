package com.opos.mobad.template.c;

import android.content.Context;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.opos.mobad.template.a;
import com.opos.mobad.template.h.aa;
import com.opos.mobad.template.h.v;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class h implements d {
    @Override // com.opos.mobad.template.c.d
    public com.opos.mobad.template.a a(Context context, int i, com.opos.mobad.template.l.a aVar, a.InterfaceC0977a interfaceC0977a, com.opos.mobad.d.a aVar2) {
        com.opos.mobad.template.a a2;
        if (i == 27) {
            a2 = aa.a(context, i, aVar.a(context), aVar2);
        } else if (i == 28) {
            a2 = aa.b(context, i, aVar.a(context), aVar2);
        } else if (i == 2082) {
            a2 = v.e(context, i, aVar.a(context), aVar2);
        } else if (i == 2102) {
            a2 = v.j(context, i, aVar.a(context), aVar2);
        } else if (i == 2114) {
            a2 = com.opos.mobad.template.h.c.a(context, i, aVar.a(context), aVar2);
        } else if (i != 2115) {
            switch (i) {
                case 2028:
                    a2 = v.a(context, i, aVar.a(context), aVar2);
                    break;
                case 2029:
                    a2 = v.c(context, i, aVar.a(context), aVar2);
                    break;
                case 2030:
                    a2 = v.b(context, i, aVar.a(context), aVar2);
                    break;
                case CommonConstant.RETCODE.LOGOUT_REQUEST_SUCCESS /* 2031 */:
                    a2 = v.d(context, i, aVar.a(context), aVar2);
                    break;
                default:
                    switch (i) {
                        case 2084:
                            a2 = v.f(context, i, aVar.a(context), aVar2);
                            break;
                        case 2085:
                            a2 = v.g(context, i, aVar.a(context), aVar2);
                            break;
                        case 2086:
                            a2 = v.h(context, i, aVar.a(context), aVar2);
                            break;
                        case 2087:
                            a2 = v.i(context, i, aVar.a(context), aVar2);
                            break;
                        default:
                            return null;
                    }
            }
        } else {
            a2 = com.opos.mobad.template.h.c.b(context, i, aVar.a(context), aVar2);
        }
        a2.a(interfaceC0977a);
        return a2;
    }
}
