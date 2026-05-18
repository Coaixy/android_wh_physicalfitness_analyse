package com.opos.mobad.cmn.a;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.KeyEvent;
import com.heytap.msp.mobad.api.R;
import com.opos.mobad.ad.privacy.ComplianceInfo;
import com.opos.mobad.ui.b.e;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class e {
    private Activity b;
    private e.a c;
    private com.opos.mobad.activity.webview.b.c d;

    /* renamed from: a, reason: collision with root package name */
    private boolean f8082a = false;
    private a e = new a() { // from class: com.opos.mobad.cmn.a.e.2
        @Override // com.opos.mobad.cmn.a.a
        public void a() {
            Activity activity = e.this.b;
            if (e.this.f8082a || activity == null || activity.isFinishing() || activity.isDestroyed()) {
                return;
            }
            com.opos.cmn.an.f.a.b("PrivacyWebPresenter", "finish remote");
            activity.finish();
        }
    };

    public e(com.opos.mobad.activity.webview.b.c cVar) {
        this.d = cVar;
        if (cVar != null) {
            cVar.a();
        }
    }

    private String a(Context context, int i) {
        Resources resources;
        int i2;
        if (context == null) {
            return "";
        }
        if (i == 3) {
            resources = context.getResources();
            i2 = R.string.opos_mob_privacy_title;
        } else if (i == 4) {
            resources = context.getResources();
            i2 = R.string.opos_mob_permission_title;
        } else {
            if (i != 5) {
                return "";
            }
            resources = context.getResources();
            i2 = R.string.opos_mob_app_desc_title;
        }
        return resources.getString(i2);
    }

    private String a(ComplianceInfo complianceInfo, int i) {
        return i != 3 ? i != 4 ? i != 5 ? "" : complianceInfo.c() : complianceInfo.b() : complianceInfo.a();
    }

    public void a() {
        this.f8082a = true;
        this.c.a();
        com.opos.mobad.activity.webview.b.c cVar = this.d;
        if (cVar != null) {
            cVar.b();
            this.d = null;
        }
        this.e = null;
    }

    public void a(Activity activity, int i, ComplianceInfo complianceInfo) {
        if (this.f8082a) {
            return;
        }
        if (activity == null) {
            com.opos.cmn.an.f.a.a("PrivacyWebPresenter", "null activity");
            return;
        }
        if (complianceInfo == null) {
            com.opos.cmn.an.f.a.a("PrivacyWebPresenter", "illegal data");
            return;
        }
        this.b = activity;
        e.a a2 = com.opos.mobad.ui.b.e.a(activity.getApplicationContext(), a(activity, i), a(complianceInfo, i), i == 4 ? complianceInfo.d() : null, new e.b() { // from class: com.opos.mobad.cmn.a.e.1
            @Override // com.opos.mobad.ui.b.e.b
            public void a() {
                if (e.this.f8082a) {
                    return;
                }
                e.this.e.a();
            }
        });
        this.c = a2;
        activity.setContentView(a2);
    }

    public boolean a(int i, KeyEvent keyEvent) {
        com.opos.cmn.an.f.a.b("PrivacyWebPresenter", "onKeyDown keyCode = " + i);
        if (i != 4) {
            return false;
        }
        a aVar = this.e;
        if (aVar == null) {
            return true;
        }
        aVar.a();
        return true;
    }
}
