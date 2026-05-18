package com.opos.mobad.activity;

import android.content.Context;
import android.content.Intent;
import com.opos.mobad.ad.privacy.ComplianceInfo;
import com.opos.mobad.model.data.AdItemData;
import com.opos.mobad.t.a;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class AdActivity extends AdBaseActivity {
    public static native void a(Context context, String str, String str2, AdItemData adItemData, String str3, com.opos.mobad.t.a aVar);

    public static native void a(Context context, String str, String str2, AdItemData adItemData, String str3, String str4, com.opos.mobad.t.a aVar, com.opos.mobad.t.c cVar);

    private static native boolean a(Context context, ComplianceInfo complianceInfo, int i, a.AbstractBinderC0973a abstractBinderC0973a);

    public static native boolean a(Context context, ComplianceInfo complianceInfo, a.AbstractBinderC0973a abstractBinderC0973a);

    public static native boolean b(Context context, ComplianceInfo complianceInfo, a.AbstractBinderC0973a abstractBinderC0973a);

    public static native boolean c(Context context, ComplianceInfo complianceInfo, a.AbstractBinderC0973a abstractBinderC0973a);

    public native com.opos.mobad.b a();

    @Override // com.opos.mobad.activity.AdBaseActivity
    public native void a(Intent intent);
}
