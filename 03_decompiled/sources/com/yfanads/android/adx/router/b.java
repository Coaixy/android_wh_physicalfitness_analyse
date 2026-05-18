package com.yfanads.android.adx.router;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.hihonor.adsdk.base.c;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.yfanads.android.adx.AdxSdkConfig;
import com.yfanads.android.adx.R;
import com.yfanads.android.adx.core.TransparentActivity;
import com.yfanads.android.adx.core.impl.NativeAdImpl;
import com.yfanads.android.adx.router.b;
import com.yfanads.android.adx.service.d;
import com.yfanads.android.adx.webview.AdxWebViewActivity;
import com.yfanads.android.custom.view.CustomDialog;
import com.yfanads.android.qapp.QuickMgr;
import com.yfanads.android.utils.YFLog;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final String f12500a;
    public final String b;
    public final int c;
    public final a d;
    public boolean e;
    public boolean f;
    public String g;
    public String h;
    public String i;
    public String j;
    public String k;
    public String l;
    public boolean m;
    public String n;
    public String o;
    public CustomDialog p;

    public interface a {
    }

    public b(String str, String str2, int i, String str3, a aVar) {
        this.f12500a = str;
        this.b = str2;
        this.c = i;
        this.d = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Activity activity, com.yfanads.android.adx.service.a aVar, View view) {
        CustomDialog customDialog = this.p;
        if (customDialog != null) {
            customDialog.dismissAllowingStateLoss();
            this.p = null;
        }
        a(activity, aVar);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void c(final Activity activity, final com.yfanads.android.adx.service.a aVar, View view) {
        String string;
        TextView textView = (TextView) view.findViewById(R.id.adx_open_other_app);
        int i = R.string.adx_open_other_app;
        AdxSdkConfig adxSdkConfig = d.c;
        String str = adxSdkConfig != null ? adxSdkConfig.appName : "";
        if (TextUtils.isEmpty(this.g)) {
            string = activity.getString(R.string.adx_other_app);
        } else {
            string = "\"" + this.g + "\"";
        }
        textView.setText(activity.getString(i, str, string));
        view.findViewById(R.id.adx_cancel).setOnClickListener(new View.OnClickListener() { // from class: xg1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                b.this.a(view2);
            }
        });
        view.findViewById(R.id.adx_sure).setOnClickListener(new View.OnClickListener() { // from class: kh1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                b.this.b(activity, aVar, view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(View view) {
        CustomDialog customDialog = this.p;
        if (customDialog != null) {
            customDialog.dismissAllowingStateLoss();
            this.p = null;
        }
        a aVar = this.d;
        if (aVar != null) {
            ((NativeAdImpl.c) aVar).a(1, 5, "0");
            ((NativeAdImpl.c) this.d).a(true, false, true, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a(final android.app.Activity r6, android.content.Context r7, final com.yfanads.android.adx.service.a r8) {
        /*
            r5 = this;
            java.lang.String r0 = r5.f12500a
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            r1 = 0
            r2 = 1
            if (r0 == 0) goto Lb
            goto L26
        Lb:
            android.content.Intent r0 = new android.content.Intent
            java.lang.String r3 = r5.f12500a
            android.net.Uri r3 = android.net.Uri.parse(r3)
            java.lang.String r4 = "android.intent.action.VIEW"
            r0.<init>(r4, r3)
            android.content.pm.PackageManager r7 = r7.getPackageManager()
            r3 = 65536(0x10000, float:9.1835E-41)
            android.content.pm.ResolveInfo r7 = r7.resolveActivity(r0, r3)
            if (r7 == 0) goto L26
            r7 = r2
            goto L27
        L26:
            r7 = r1
        L27:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "navigation isDeepLink = "
            r0.<init>(r3)
            r0.append(r7)
            java.lang.String r3 = " showDialog="
            r0.append(r3)
            boolean r3 = r5.e
            r0.append(r3)
            java.lang.String r3 = " dp="
            r0.append(r3)
            java.lang.String r3 = r5.f12500a
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            com.yfanads.android.utils.YFLog.high(r0)
            if (r7 == 0) goto La2
            com.yfanads.android.adx.router.b$a r7 = r5.d
            if (r7 == 0) goto L5a
            java.lang.String[] r0 = new java.lang.String[r1]
            com.yfanads.android.adx.core.impl.NativeAdImpl$c r7 = (com.yfanads.android.adx.core.impl.NativeAdImpl.c) r7
            r1 = 2
            r7.a(r2, r1, r0)
        L5a:
            boolean r7 = r5.e
            if (r7 == 0) goto L9e
            com.yfanads.android.custom.view.CustomDialog$CustomDialogBuilder r7 = new com.yfanads.android.custom.view.CustomDialog$CustomDialogBuilder
            r7.<init>()
            int r0 = com.yfanads.android.adx.R.layout.adx_dialog_confirm_layout
            com.yfanads.android.custom.view.CustomDialog$CustomDialogBuilder r7 = r7.setLayoutId(r0)
            r0 = -2
            com.yfanads.android.custom.view.BaseDialogFragment$Builder r7 = r7.setSize(r0, r0)
            com.yfanads.android.custom.view.CustomDialog$CustomDialogBuilder r7 = (com.yfanads.android.custom.view.CustomDialog.CustomDialogBuilder) r7
            r0 = 30
            com.yfanads.android.custom.view.BaseDialogFragment$Builder r7 = r7.setOffsetY(r0)
            com.yfanads.android.custom.view.CustomDialog$CustomDialogBuilder r7 = (com.yfanads.android.custom.view.CustomDialog.CustomDialogBuilder) r7
            r0 = 80
            com.yfanads.android.custom.view.BaseDialogFragment$Builder r7 = r7.setGravity(r0)
            com.yfanads.android.custom.view.CustomDialog$CustomDialogBuilder r7 = (com.yfanads.android.custom.view.CustomDialog.CustomDialogBuilder) r7
            com.yfanads.android.custom.view.CustomDialog r7 = r7.build()
            cg1 r0 = new cg1
            r0.<init>()
            com.yfanads.android.custom.view.CustomDialog r7 = r7.bindData(r0)
            r5.p = r7
            r7.setCancelable(r2)
            com.yfanads.android.custom.view.CustomDialog r7 = r5.p
            android.app.FragmentManager r6 = r6.getFragmentManager()
            java.lang.String r8 = "confirm"
            r7.show(r6, r8)
            goto La1
        L9e:
            r5.a(r6, r8)
        La1:
            return r2
        La2:
            java.lang.String r6 = r5.f12500a
            boolean r6 = android.text.TextUtils.isEmpty(r6)
            if (r6 != 0) goto Lc4
            com.yfanads.android.adx.router.b$a r6 = r5.d
            if (r6 == 0) goto Lc4
            java.lang.String r7 = "1"
            java.lang.String[] r7 = new java.lang.String[]{r7}
            com.yfanads.android.adx.core.impl.NativeAdImpl$c r6 = (com.yfanads.android.adx.core.impl.NativeAdImpl.c) r6
            r8 = 5
            r6.a(r2, r8, r7)
            com.yfanads.android.adx.router.b$a r6 = r5.d
            java.lang.String[] r7 = new java.lang.String[r1]
            com.yfanads.android.adx.core.impl.NativeAdImpl$c r6 = (com.yfanads.android.adx.core.impl.NativeAdImpl.c) r6
            r8 = 3
            r6.a(r2, r8, r7)
        Lc4:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yfanads.android.adx.router.b.a(android.app.Activity, android.content.Context, com.yfanads.android.adx.service.a):boolean");
    }

    public final boolean a(boolean z) {
        a aVar;
        if (TextUtils.isEmpty(this.b) || (aVar = this.d) == null) {
            return false;
        }
        NativeAdImpl.c cVar = (NativeAdImpl.c) aVar;
        if (cVar.get() != null) {
            return NativeAdImpl.a(cVar.get(), z, cVar.f12474a.get());
        }
        return false;
    }

    public final void a(Activity activity, com.yfanads.android.adx.service.a aVar) {
        if (TextUtils.isEmpty(this.f12500a)) {
            a aVar2 = this.d;
            if (aVar2 != null) {
                ((NativeAdImpl.c) aVar2).a(1, 5, "0");
                return;
            }
            return;
        }
        a aVar3 = this.d;
        if (aVar3 != null) {
            ((NativeAdImpl.c) aVar3).a(1, 1, new String[0]);
        }
        String str = this.h;
        String str2 = this.g;
        String str3 = this.f12500a;
        if (QuickMgr.isBlocked(str3)) {
            com.yfanads.android.adx.utils.a.a("openThirdApp use system default");
            a aVar4 = this.d;
            if (aVar4 != null) {
                ((NativeAdImpl.c) aVar4).a(1, 5, "0");
                ((NativeAdImpl.c) this.d).a(true, false, false, true);
                return;
            }
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) TransparentActivity.class);
        intent.putExtra("package_name", str);
        intent.putExtra(TransparentActivity.EXTRA_TYPE, aVar);
        intent.putExtra("app_name", str2);
        intent.putExtra(TransparentActivity.EXTRA_NPD, this.n);
        intent.putExtra(TransparentActivity.EXTRA_NPDW, this.o);
        if (str3 != null) {
            intent.putExtra(TransparentActivity.EXTRA_LAUNCH_URI, str3);
        }
        activity.startActivity(intent);
        TransparentActivity.setLaunchResultCallback(new com.yfanads.android.adx.router.a(this, activity));
        activity.overridePendingTransition(0, 0);
    }

    public final boolean a(Activity activity) {
        a aVar = this.d;
        if (aVar != null) {
            ((NativeAdImpl.c) aVar).a(2, 1, new String[0]);
        }
        try {
            String str = "";
            if (this.m && !TextUtils.isEmpty(this.f12500a)) {
                if (activity.getPackageManager().resolveActivity(new Intent(CommonConstant.ACTION.HWID_SCHEME_URL, Uri.parse(this.f12500a)), 65536) != null) {
                    str = this.f12500a;
                }
            }
            YFLog.debug("dUrl: " + this.b + " , dL:" + str + " , isLpaa:" + this.m);
            String str2 = this.b;
            int i = AdxWebViewActivity.e;
            activity.startActivityForResult(new Intent(activity, (Class<?>) AdxWebViewActivity.class).putExtra("url", str2).putExtra(c.r1.hnadsd, str), 101);
            a aVar2 = this.d;
            if (aVar2 != null) {
                ((NativeAdImpl.c) aVar2).a(2, 4, new String[0]);
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            a aVar3 = this.d;
            if (aVar3 != null) {
                ((NativeAdImpl.c) aVar3).a(2, 5, new String[0]);
            }
            return false;
        }
    }
}
