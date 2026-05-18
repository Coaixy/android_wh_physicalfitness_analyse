package com.opos.mobad;

import android.content.Context;
import com.opos.mobad.activity.AdActivity;
import com.opos.mobad.ad.privacy.ComplianceInfo;
import com.opos.mobad.t.a;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class q implements com.opos.mobad.cmn.a.b {
    @Override // com.opos.mobad.cmn.a.b
    public boolean a(Context context, ComplianceInfo complianceInfo, a.AbstractBinderC0973a abstractBinderC0973a) {
        return AdActivity.b(context, complianceInfo, abstractBinderC0973a);
    }

    @Override // com.opos.mobad.cmn.a.b
    public boolean b(Context context, ComplianceInfo complianceInfo, a.AbstractBinderC0973a abstractBinderC0973a) {
        return AdActivity.a(context, complianceInfo, abstractBinderC0973a);
    }

    @Override // com.opos.mobad.cmn.a.b
    public boolean c(Context context, ComplianceInfo complianceInfo, a.AbstractBinderC0973a abstractBinderC0973a) {
        return AdActivity.c(context, complianceInfo, abstractBinderC0973a);
    }
}
