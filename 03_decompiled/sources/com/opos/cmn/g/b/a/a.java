package com.opos.cmn.g.b.a;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.opos.cmn.an.transactivity.api.b;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class a extends b {

    /* renamed from: a, reason: collision with root package name */
    private String f7493a;

    public a(String str) {
        this.f7493a = str;
    }

    @Override // com.opos.cmn.an.transactivity.api.b, com.opos.cmn.an.transactivity.a.a
    public void a(Activity activity, Bundle bundle) {
        try {
            if (activity != null) {
                try {
                    com.opos.cmn.an.f.a.b("MkdlTransLifeCallback", "marketUrl:" + this.f7493a);
                    com.opos.cmn.g.b.b.a.a((Context) activity, this.f7493a);
                } catch (Exception e) {
                    com.opos.cmn.an.f.a.b("MkdlTransLifeCallback", "onCreate", e);
                }
            }
        } finally {
            activity.finish();
        }
    }
}
