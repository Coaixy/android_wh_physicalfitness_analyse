package com.bytedance.sdk.openadsdk.core.activity.base;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.byazt.ax.dm;
import com.byazt.ax.e;
import com.byazt.ax.eb;
import com.byazt.ax.ix;
import com.byazt.ax.k;
import com.byazt.ax.l;
import com.byazt.ax.lg;
import com.byazt.ax.m;
import com.byazt.ax.mi;
import com.byazt.ax.v;
import com.byazt.hd.ax;
import com.byazt.hd.i;
import com.byazt.hd.ix;
import com.byazt.hv.f;
import com.byazt.hv.jf;
import com.byazt.iv.tp;
import com.byazt.iv.uh;
import com.byazt.ixa.re;
import com.byazt.ld.ix;
import com.byazt.pw.BaseConstants;
import com.byazt.sfz.mi;
import com.byazt.tmb.zw;
import com.byazt.tn.t;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.function.Function;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class TTDelegateActivity extends Activity {
    private static mi e;
    private static String f;
    private static String iy;
    public static zw st;
    private lg ax;
    private Dialog dm;
    private m eb;
    private e ek;
    private Intent ix;
    private ix k;
    private AlertDialog l;
    private dm lg;
    private Activity m;
    private eb mi;
    private k re;
    private com.byazt.ax.ix sl;
    private v t;
    private l v;

    @com.byazt.od.st(st = {0, 86, 87, 88, MediaPlayer.MEDIA_PLAYER_OPTION_LAST_VIDEO_DECODE_TIME, MediaPlayer.MEDIA_PLAYER_OPTION_NOTIFY_ALL_SEI_THRESHOLD, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_DECODER_START_TIME, 1005})
    public static class st extends com.byazt.id.lg {
        public st(String str) {
            super(str);
        }

        @Override // java.lang.Runnable
        public void run() {
            com.byazt.tn.k k = t.k();
            if (k != null) {
                Function<SparseArray<Object>, Object> j = com.byazt.hv.dm.iy().j();
                if (j != null) {
                    k.st(com.byazt.kz.l.ix(j).booleanValue(1));
                }
                f.m();
            }
        }
    }

    private void eb() {
        try {
            Intent intent = this.ix;
            if (intent == null) {
            }
            int intExtra = intent.getIntExtra("type", 0);
            String stringExtra = this.ix.getStringExtra("app_download_url");
            this.ix.getStringExtra("app_name");
            switch (intExtra) {
                case 1:
                    break;
                case 2:
                    re();
                    break;
                case 3:
                    l(stringExtra, this.ix.getStringExtra("dialog_title"), this.ix.getStringExtra("dialog_content_key"));
                    break;
                case 4:
                    ix(this.ix.getStringExtra("permission_id_key"), this.ix.getStringArrayExtra("permission_content_key"));
                    break;
                case 5:
                    ix(stringExtra, this.ix.getStringExtra("dialog_title"), this.ix.getStringExtra("dialog_content_key"), this.ix.getStringExtra("dialog_btn_yes_key"), this.ix.getStringExtra("dialog_btn_no_key"));
                    break;
                case 6:
                    eb(this.ix.getStringExtra("materialmeta"));
                    break;
                case 7:
                    l(stringExtra);
                    break;
                case 8:
                    st(this.ix.getStringExtra("dialog_app_manage_model"), stringExtra);
                    break;
                case 9:
                    l(this.ix.getStringExtra("dialog_app_privacy_url"), stringExtra);
                    break;
                case 10:
                    ix(this.ix.getStringExtra("dialog_content_key"));
                    break;
                case 11:
                    k(this.ix.getStringExtra("dialog_app_ad_info"));
                    break;
                case 12:
                    ix(this.ix.getStringExtra("web_url"), this.ix.getStringExtra("web_title"));
                    break;
                case 13:
                    ix();
                    break;
                case 14:
                    st(this.ix.getStringExtra("dialog_app_desc_url"), stringExtra, 1, true, (Dialog) null);
                    break;
                case 15:
                    st(this.ix.getStringExtra("web_url"));
                    break;
                case 16:
                    st(this.ix.getStringExtra("dialog_app_registration_url"), stringExtra, 3, true, (Dialog) null);
                    break;
                default:
                    finish();
                    break;
            }
        } catch (Exception unused) {
            finish();
        }
    }

    private void re() {
        ApplicationInfo applicationInfo;
        int i = Build.VERSION.SDK_INT;
        try {
            com.byazt.cy.k g = com.byazt.hv.dm.iy().g();
            boolean l = g.l();
            boolean eb = g.eb();
            ArrayList arrayList = new ArrayList();
            com.byazt.hmk.ix.st(g, arrayList);
            if (l) {
                arrayList.add("android.permission.READ_PHONE_STATE");
            }
            Context context = jf.getContext();
            if (context != null && (applicationInfo = context.getApplicationInfo()) != null) {
                if (applicationInfo.targetSdkVersion >= 33 && i >= 33) {
                    arrayList.add("android.permission.POST_NOTIFICATIONS");
                } else if (eb) {
                    arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
                }
            }
            String[] strArr = new String[arrayList.size()];
            arrayList.toArray(strArr);
            com.byazt.ixa.eb.st().st(this.m, strArr, new re() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity.14
                @Override // com.byazt.ixa.re
                public void st() {
                    com.byazt.id.mi.st(new st("checkNecessaryPermission"), 1);
                    TTDelegateActivity.this.finish();
                }

                @Override // com.byazt.ixa.re
                public void st(String str) {
                    "android.permission.READ_PHONE_STATE".equals(str);
                    com.byazt.id.mi.st(new st("checkNecessaryPermission"), 1);
                    TTDelegateActivity.this.finish();
                }
            });
        } catch (Exception unused) {
            finish();
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        l lVar = this.v;
        if (lVar == null || lVar.isShowing()) {
            return;
        }
        this.v.st();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.m = this;
        k();
        this.ix = getIntent();
        if (jf.getContext() == null) {
            jf.st(this.m);
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        try {
            st = null;
            AlertDialog alertDialog = this.l;
            if (alertDialog != null && alertDialog.isShowing()) {
                this.l.dismiss();
            }
            dm dmVar = this.lg;
            if (dmVar == null || !dmVar.isShowing()) {
                com.byazt.iv.mi.st(iy);
            } else {
                com.byazt.iv.mi.st(this.lg.st());
                if (this.lg.isShowing()) {
                    this.lg.dismiss();
                }
            }
            k kVar = this.re;
            if (kVar != null && kVar.isShowing()) {
                this.re.dismiss();
            }
            l lVar = this.v;
            if (lVar != null) {
                if (lVar.isShowing()) {
                    this.v.dismiss();
                }
                com.byazt.iv.mi.st(this.v.k());
            } else {
                com.byazt.iv.mi.st(f);
            }
            com.byazt.ax.ix ixVar = this.sl;
            if (ixVar != null && ixVar.isShowing()) {
                this.sl.dismiss();
            }
            eb ebVar = this.mi;
            if (ebVar != null && ebVar.isShowing()) {
                this.mi.dismiss();
            }
            v vVar = this.t;
            if (vVar != null && vVar.isShowing()) {
                this.t.dismiss();
            }
            Dialog dialog = this.dm;
            if (dialog != null && dialog.isShowing()) {
                this.dm.dismiss();
            }
            iy = null;
            f = null;
        } catch (Throwable th) {
            ax.l("dialog", "onDestroy", th);
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (jf.getContext() == null) {
            jf.st(this.m);
        }
        try {
            setIntent(intent);
            this.ix = intent;
        } catch (Throwable unused) {
        }
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        dm dmVar = this.lg;
        if (dmVar != null) {
            iy = dmVar.st();
        }
        l lVar = this.v;
        if (lVar != null) {
            f = lVar.k();
        }
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        com.byazt.ixa.eb.st().st(this.m, strArr, iArr);
        com.byazt.id.mi.st(new st("onRequestPermissionsResult"), 1);
        finish();
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        if (getIntent() != null) {
            eb();
        }
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        l();
    }

    public static void ix(Context context, String str, String str2) {
        if (context == null) {
            context = jf.getContext();
        }
        com.byazt.tmb.re st2 = com.byazt.pq.dm.st(str2);
        if (st2 == null) {
            return;
        }
        Intent st3 = st(context);
        st3.putExtra("type", 9);
        st3.putExtra("dialog_app_privacy_url", st2.dm());
        st3.putExtra("app_download_url", str);
        com.byazt.hd.ix.st(context, st3, null);
    }

    public static void k(Context context, String str, String str2) {
        if (context == null) {
            context = jf.getContext();
        }
        Intent st2 = st(context);
        st2.putExtra("type", 12);
        st2.putExtra("web_url", str);
        st2.putExtra("web_title", str2);
        com.byazt.hd.ix.st(context, st2, null);
    }

    public static void l(Context context, String str, String str2) {
        if (context == null) {
            context = jf.getContext();
        }
        Intent st2 = st(context);
        st2.putExtra("type", 14);
        st2.putExtra("dialog_app_desc_url", str2);
        st2.putExtra("app_download_url", str);
        com.byazt.hd.ix.st(context, st2, null);
    }

    public static void st(String str, String[] strArr) {
        Intent intent = new Intent(jf.getContext(), (Class<?>) TTDelegateActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("type", 4);
        intent.putExtra("permission_id_key", str);
        intent.putExtra("permission_content_key", strArr);
        if (jf.getContext() != null) {
            com.byazt.hd.ix.st(jf.getContext(), intent, new ix.st() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity.1
                @Override // com.byazt.hd.ix.st
                public void st() {
                }

                @Override // com.byazt.hd.ix.st
                public void st(Throwable th) {
                    ax.l("requestPermission->startActivity error :" + th.toString());
                }
            });
        }
    }

    private void k() {
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.alpha = 0.0f;
        window.setAttributes(attributes);
    }

    private void l() {
        if (com.byazt.hv.dm.iy().nh()) {
            if (this.v == null && this.lg == null && this.t == null) {
                return;
            }
            com.byazt.hv.dm.iy().m(false);
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ix(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            return;
        }
        com.byazt.zc.k.st(str, "click_other", str3, str2, new com.byazt.ao.st() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity.12
            @Override // com.byazt.ao.st
            public void st(JSONObject jSONObject) throws JSONException {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("refer", "reg");
                jSONObject.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject2);
            }
        });
    }

    public static void ix(Context context, String str) {
        if (context == null) {
            context = jf.getContext();
        }
        Intent st2 = st(context);
        st2.putExtra("type", 11);
        st2.putExtra("dialog_app_ad_info", str);
        com.byazt.hd.ix.st(context, st2, null);
    }

    private void k(String str) {
        try {
            if (tp.lg(this.m)) {
                v vVar = this.t;
                if (vVar != null) {
                    vVar.dismiss();
                }
                v vVar2 = new v(this.m, str);
                this.t = vVar2;
                vVar2.st(new v.st() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity.4
                    @Override // com.byazt.ax.v.st
                    public void st(Dialog dialog) {
                        TTDelegateActivity.this.finish();
                    }
                });
                this.t.show();
            }
        } catch (Throwable unused) {
        }
    }

    private void l(final String str) {
        String str2;
        JSONArray jSONArray;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        float f2;
        String str11;
        Intent intent = this.ix;
        if (intent == null) {
            return;
        }
        final String stringExtra = intent.getStringExtra("event_extInfo");
        final String stringExtra2 = this.ix.getStringExtra("event_adId");
        final String stringExtra3 = this.ix.getStringExtra("event_TAG");
        String stringExtra4 = this.ix.getStringExtra("dialog_app_manage_model");
        String stringExtra5 = this.ix.getStringExtra("dialog_title");
        final String stringExtra6 = this.ix.getStringExtra("dialog_icon_url");
        final String stringExtra7 = this.ix.getStringExtra("dialog_app_description");
        boolean z = false;
        boolean booleanExtra = this.ix.getBooleanExtra("is_easy_dl_dialog_pop_up_style", false);
        try {
            JSONArray jSONArray2 = null;
            String str12 = "";
            float f3 = 0.0f;
            if (TextUtils.isEmpty(stringExtra4)) {
                str2 = stringExtra4;
                jSONArray = null;
                str3 = null;
                str4 = "";
                str5 = str4;
                str6 = str5;
                str7 = str6;
            } else {
                JSONObject jSONObject = new JSONObject(stringExtra4);
                com.byazt.tmb.re st2 = com.byazt.pq.dm.st(stringExtra4);
                if (st2 != null) {
                    String eb = st2.eb();
                    String mi = st2.mi();
                    String m = st2.m();
                    String ax = st2.ax();
                    if (!TextUtils.isEmpty(ax)) {
                        stringExtra5 = ax;
                    }
                    JSONArray k = st2.k();
                    f2 = st2.l();
                    str8 = st2.v();
                    str12 = stringExtra5;
                    str9 = eb;
                    str11 = mi;
                    jSONArray2 = k;
                    str10 = m;
                } else {
                    str8 = null;
                    str9 = "";
                    str10 = str9;
                    f2 = 0.0f;
                    str11 = str10;
                }
                String optString = jSONObject.optString("ugen_url");
                String optString2 = jSONObject.optString("ugen_md5");
                if (!TextUtils.isEmpty(optString) && !TextUtils.isEmpty(optString2)) {
                    jSONObject.put("app_name", str12);
                    jSONObject.put("icon_url", stringExtra6);
                    jSONObject.put("description", stringExtra7);
                    stringExtra4 = jSONObject.toString();
                    z = true;
                }
                str2 = stringExtra4;
                str6 = str12;
                str3 = str8;
                str7 = str10;
                str4 = str9;
                str12 = jSONObject.optString("hand_icon_url");
                jSONArray = jSONArray2;
                float f4 = f2;
                str5 = str11;
                f3 = f4;
            }
            if (booleanExtra) {
                st(str, str2, stringExtra6, stringExtra7, str4, str5, str6, jSONArray, f3, str7, str3, stringExtra, stringExtra3, stringExtra2);
                return;
            }
            if (z) {
                final String str13 = str2;
                final float f5 = f3;
                final String str14 = str12;
                final JSONArray jSONArray3 = jSONArray;
                final String str15 = str4;
                final String str16 = str5;
                final String str17 = str6;
                final String str18 = str7;
                final String str19 = str3;
                st(str, str2, new mi() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity.18
                    @Override // com.byazt.sfz.mi
                    public void st(int i, String str20) {
                        TTDelegateActivity.this.st(str, str13, stringExtra6, f5, stringExtra7, str14, jSONArray3, str15, str16, str17, str18, str19, stringExtra2, stringExtra3, stringExtra);
                        if (TTDelegateActivity.this.lg != null) {
                            TTDelegateActivity.this.lg.st((mi) null);
                        }
                        if (TTDelegateActivity.e != null) {
                            TTDelegateActivity.e.st(i, str20);
                        }
                    }

                    @Override // com.byazt.sfz.mi
                    public void st(com.byazt.lr.l<View> lVar) {
                        if (TTDelegateActivity.e != null) {
                            TTDelegateActivity.e.st(null);
                        }
                    }
                }, stringExtra2, stringExtra3, stringExtra);
                return;
            }
            st(str, str2, stringExtra6, f3, stringExtra7, str12, jSONArray, str4, str5, str6, str7, str3, stringExtra2, stringExtra3, stringExtra);
        } catch (Throwable unused) {
        }
    }

    public static void st(Context context, String str, String str2, String str3) {
        if (context == null) {
            context = jf.getContext();
        }
        Intent st2 = st(context);
        st2.putExtra("type", 3);
        st2.putExtra("app_download_url", str);
        st2.putExtra("dialog_title", str2);
        st2.putExtra("dialog_content_key", str3);
        com.byazt.hd.ix.st(context, st2, null);
    }

    private void ix() {
        try {
            if (this.ax == null) {
                this.ax = new lg(this.m, getIntent());
            }
            if (this.ax.isShowing()) {
                this.ax.dismiss();
            }
            this.ax.st(new lg.st() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity.15
                @Override // com.byazt.ax.lg.st
                public void st(Dialog dialog) {
                    TTDelegateActivity.this.finish();
                }
            });
            this.ax.show();
        } catch (Throwable unused) {
        }
    }

    private static Intent st(Context context) {
        Intent intent = new Intent(context, (Class<?>) TTDelegateActivity.class);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        return intent;
    }

    private void ix(String str) {
        try {
            if (tp.lg(this.m)) {
                Dialog dialog = this.dm;
                if (dialog == null || !dialog.isShowing()) {
                    com.byazt.ax.st stVar = new com.byazt.ax.st(this.m, str);
                    this.dm = stVar;
                    stVar.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity.17
                        @Override // android.content.DialogInterface.OnDismissListener
                        public void onDismiss(DialogInterface dialogInterface) {
                            TTDelegateActivity.this.finish();
                        }
                    });
                    this.dm.show();
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static void st(mi miVar) {
        e = miVar;
    }

    public static void st(Context context, String str, String str2, String str3, mi miVar, zw zwVar) {
        try {
            st = zwVar;
            e = miVar;
            if (context == null) {
                context = jf.getContext();
            }
            Intent st2 = st(context);
            JSONObject jSONObject = new JSONObject(str3);
            st2.putExtra("type", 7);
            st2.putExtra("app_download_url", str);
            st2.putExtra("dialog_app_manage_model", str2);
            if (zwVar != null) {
                st2.putExtra("event_adId", zwVar.yj());
                st2.putExtra("event_extInfo", zwVar.oe());
                st2.putExtra("event_TAG", uh.ix(zwVar));
            }
            st2.putExtra("dialog_title", jSONObject.optString("dialog_title"));
            st2.putExtra("dialog_icon_url", jSONObject.optString("dialog_icon_url"));
            st2.putExtra("dialog_app_description", jSONObject.optString("dialog_app_description"));
            st2.putExtra("is_easy_dl_dialog_pop_up_style", jSONObject.optBoolean("is_easy_dl_dialog_pop_up_style"));
            com.byazt.hd.ix.st(context, st2, null);
        } catch (Exception e2) {
            ax.st(e2);
        }
    }

    private void ix(String str, String str2) {
        try {
            if (tp.lg(this.m)) {
                k kVar = this.re;
                if (kVar != null) {
                    kVar.dismiss();
                }
                k kVar2 = new k(this.m, str, str2);
                this.re = kVar2;
                kVar2.st(new k.st() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity.2
                    @Override // com.byazt.ax.k.st
                    public void st(Dialog dialog) {
                        if (TTDelegateActivity.this.re != null) {
                            TTDelegateActivity.this.re.dismiss();
                            TTDelegateActivity.this.finish();
                        }
                    }
                });
                this.re.show();
            }
        } catch (Throwable unused) {
        }
    }

    private void ix(final String str, String str2, String str3, String str4, String str5) {
        if (tp.lg(this.m)) {
            AlertDialog alertDialog = this.l;
            if (alertDialog != null) {
                alertDialog.dismiss();
            }
            if (this.eb == null) {
                this.eb = new m(this.m).st(str2).ix(str3).l(str4).k(str5).st(new m.st() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity.8
                    @Override // com.byazt.ax.m.st
                    public void onClickNo(Dialog dialog) {
                        com.byazt.iv.mi.l(str);
                        TTDelegateActivity.this.finish();
                    }

                    @Override // com.byazt.ax.m.st
                    public void onClickYes(Dialog dialog) {
                        com.byazt.iv.mi.ix(str);
                        TTDelegateActivity.this.finish();
                    }
                }).st(new DialogInterface.OnCancelListener() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity.7
                    @Override // android.content.DialogInterface.OnCancelListener
                    public void onCancel(DialogInterface dialogInterface) {
                        com.byazt.iv.mi.k(str);
                        TTDelegateActivity.this.finish();
                    }
                });
            }
            if (!this.eb.isShowing()) {
                this.eb.show();
            }
            this.l = this.eb;
        }
    }

    private void eb(String str) {
        if (tp.lg(this.m)) {
            if (str != null && this.k == null) {
                try {
                    zw st2 = com.byazt.hv.st.st(new JSONObject(str));
                    if (st2 != null) {
                        com.byazt.ld.ix ixVar = new com.byazt.ld.ix(this.m, st2.vc(), false, com.byazt.va.ix.st());
                        this.k = ixVar;
                        com.byazt.on.l.st(this.m, st2, ixVar);
                        this.k.st(new ix.st() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity.6
                            @Override // com.byazt.ld.ix.st
                            public void ix() {
                                TTDelegateActivity.this.finish();
                            }

                            @Override // com.byazt.ld.ix.st
                            public void st() {
                            }

                            @Override // com.byazt.ld.ix.st
                            public void st(int i, String str2, boolean z) {
                                TTDelegateActivity.this.finish();
                            }
                        });
                    }
                } catch (JSONException e2) {
                    ax.st(e2);
                }
            }
            com.byazt.ld.ix ixVar2 = this.k;
            if (ixVar2 != null) {
                ixVar2.st();
            }
        }
    }

    public static void st(Context context, String str, String str2, String str3, zw zwVar) {
        if (context == null) {
            try {
                context = jf.getContext();
            } catch (Exception e2) {
                ax.st(e2);
                return;
            }
        }
        Intent st2 = st(context);
        JSONObject jSONObject = new JSONObject(str3);
        st2.putExtra("type", 7);
        st2.putExtra("app_download_url", str);
        st2.putExtra("dialog_app_manage_model", str2);
        if (zwVar != null) {
            st2.putExtra("event_adId", zwVar.yj());
            st2.putExtra("event_extInfo", zwVar.oe());
            st2.putExtra("event_TAG", uh.ix(zwVar));
        }
        st2.putExtra("dialog_title", jSONObject.optString("dialog_title"));
        st2.putExtra("dialog_icon_url", jSONObject.optString("dialog_icon_url"));
        st2.putExtra("dialog_app_description", jSONObject.optString("dialog_app_description"));
        st2.putExtra("is_easy_dl_dialog_pop_up_style", jSONObject.optBoolean("is_easy_dl_dialog_pop_up_style"));
        com.byazt.hd.ix.st(context, st2, null);
    }

    private void l(String str, String str2) {
        if (this.ix == null) {
            return;
        }
        st(str, str2, 2, true, (Dialog) null);
    }

    private void l(final String str, String str2, String str3) {
        if (tp.lg(this.m)) {
            if (TextUtils.isEmpty(str2)) {
                str2 = i.st(this.m, "tt_tip");
            }
            String str4 = str2;
            if (TextUtils.isEmpty(str3)) {
                str3 = "";
            }
            st(str4, str3, new DialogInterface.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity.10
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    com.byazt.iv.mi.ix(str);
                    TTDelegateActivity.this.finish();
                }
            }, new DialogInterface.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity.11
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    com.byazt.iv.mi.l(str);
                    TTDelegateActivity.this.finish();
                }
            }, new DialogInterface.OnCancelListener() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity.13
                @Override // android.content.DialogInterface.OnCancelListener
                public void onCancel(DialogInterface dialogInterface) {
                    com.byazt.iv.mi.k(str);
                    TTDelegateActivity.this.finish();
                }
            });
        }
    }

    private void ix(final String str, String[] strArr) {
        if (!TextUtils.isEmpty(str) && strArr != null && strArr.length > 0) {
            try {
                com.byazt.ixa.eb.st().st(this.m, strArr, new re() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity.9
                    @Override // com.byazt.ixa.re
                    public void st() {
                        com.byazt.iv.dm.st(str);
                        TTDelegateActivity.this.finish();
                    }

                    @Override // com.byazt.ixa.re
                    public void st(String str2) {
                        com.byazt.iv.dm.st(str, str2);
                        TTDelegateActivity.this.finish();
                    }
                });
                return;
            } catch (Exception unused) {
                finish();
                return;
            }
        }
        finish();
    }

    public static void st(Context context, String str, String str2) {
        if (context == null) {
            context = jf.getContext();
        }
        Intent st2 = st(context);
        st2.putExtra("type", 8);
        st2.putExtra("app_download_url", str);
        st2.putExtra("dialog_app_manage_model", str2);
        com.byazt.hd.ix.st(context, st2, null);
    }

    public static void st(Context context, String str) {
        if (context == null) {
            context = jf.getContext();
        }
        Intent st2 = st(context);
        st2.putExtra("type", 10);
        st2.putExtra("dialog_content_key", str);
        com.byazt.hd.ix.st(context, st2, null);
    }

    public static void st(Context context, String str, String str2, zw zwVar) {
        if (context == null) {
            context = jf.getContext();
        }
        com.byazt.tmb.re st2 = com.byazt.pq.dm.st(str2);
        if (st2 == null) {
            return;
        }
        if (zwVar != null) {
            ix(uh.ix(zwVar), zwVar.oe(), zwVar.yj());
        }
        Intent st3 = st(context);
        st3.putExtra("type", 16);
        st3.putExtra("dialog_app_registration_url", st2.v());
        st3.putExtra("app_download_url", str);
        com.byazt.hd.ix.st(context, st3, null);
    }

    public static void st(Context context, String str, String str2, String str3, String str4, String str5) {
        if (context == null) {
            context = jf.getContext();
        }
        Intent st2 = st(context);
        st2.putExtra("type", 5);
        st2.putExtra("app_download_url", str);
        st2.putExtra("dialog_title", str2);
        st2.putExtra("dialog_content_key", str3);
        st2.putExtra("dialog_btn_yes_key", str4);
        st2.putExtra("dialog_btn_no_key", str5);
        com.byazt.hd.ix.st(context, st2, null);
    }

    public static void st(Context context, zw zwVar) {
        JSONObject cb;
        if (context == null) {
            context = jf.getContext();
        }
        Intent st2 = st(context);
        st2.putExtra("type", 6);
        if (zwVar != null && (cb = zwVar.cb()) != null) {
            st2.putExtra("materialmeta", cb.toString());
        }
        if (context != null) {
            try {
                context.startActivity(st2);
            } catch (Throwable unused) {
            }
        }
    }

    public void st(String str) {
        if (this.ek == null) {
            this.ek = new e(this.m, str);
        }
        if (this.ek.isShowing()) {
            this.ek.dismiss();
        }
        this.ek.st(new e.st() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity.16
            @Override // com.byazt.ax.e.st
            public void ix(String str2) {
                com.byazt.iv.mi.k(str2);
                TTDelegateActivity.this.finish();
            }

            @Override // com.byazt.ax.e.st
            public void st(String str2) {
                com.byazt.iv.mi.ix(str2);
                TTDelegateActivity.this.finish();
            }
        });
        this.ek.show();
    }

    public static void st(Context context, String str, boolean z) {
        if (context == null) {
            context = jf.getContext();
        }
        Intent st2 = st(context);
        st2.putExtra("type", 15);
        if (!z) {
            st2.putExtra("web_url", str);
        }
        com.byazt.hd.ix.st(context, st2, null);
    }

    public static void st(Context context, String str, zw zwVar) {
        if (context == null) {
            context = jf.getContext();
        }
        Intent st2 = st(context);
        st2.putExtra("type", 13);
        st = zwVar;
        st2.putExtra("event_tag", str);
        com.byazt.hd.ix.st(context, st2, null);
    }

    private void st(String str, String str2, mi miVar, String str3, String str4, String str5) {
        if (tp.lg(this.m)) {
            if (TextUtils.isEmpty(str2)) {
                miVar.st(7, "uegnData is empty");
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(str2);
                l lVar = this.v;
                if (lVar == null || !lVar.isShowing()) {
                    l lg = new com.byazt.ax.t(this.m, jSONObject, miVar).lg(str);
                    this.v = lg;
                    ((com.byazt.ax.t) lg).ix(st(str, str2, str3, str4, str5));
                    this.v.show();
                }
            } catch (Exception unused) {
            }
        }
    }

    private void st(final String str, final String str2, final String str3, final String str4, final String str5, final String str6, final String str7, final JSONArray jSONArray, final float f2, final String str8, final String str9, final String str10, final String str11, final String str12) {
        st(str, str2, str7, f2, new mi() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity.19
            @Override // com.byazt.sfz.mi
            public void st(int i, String str13) {
                TTDelegateActivity.this.st(str, str2, str3, f2, str4, "", jSONArray, str5, str6, str7, str8, str9, str12, str11, str10);
                if (TTDelegateActivity.this.lg != null) {
                    TTDelegateActivity.this.lg.st((mi) null);
                }
                if (TTDelegateActivity.e != null) {
                    TTDelegateActivity.e.st(i, str13);
                }
            }

            @Override // com.byazt.sfz.mi
            public void st(com.byazt.lr.l<View> lVar) {
                if (TTDelegateActivity.e != null) {
                    TTDelegateActivity.e.st(null);
                }
            }
        }, str10, str11, str12);
    }

    private void st(final String str, final String str2, String str3, float f2, mi miVar, final String str4, final String str5, final String str6) {
        if (tp.lg(this.m)) {
            if (TextUtils.isEmpty(str2)) {
                miVar.st(7, "uegnData is empty");
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(str2);
                if (!TextUtils.isEmpty(str3)) {
                    jSONObject.put("app_name", str3);
                }
                jSONObject.put("score", f2);
                JSONObject st2 = com.byazt.gx.m.st(jSONObject.getString("ugen_dialog_url"), jSONObject.getString("ugen_dialog_md5"), (com.byazt.gx.l) null);
                if (st2 == null) {
                    miVar.st(8, "uegnTemplate is empty");
                    return;
                }
                dm dmVar = this.lg;
                if (dmVar == null || !dmVar.isShowing()) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("easy_dl_dialog", jSONObject);
                    dm dmVar2 = new dm(str, this.m, st2, jSONObject2, miVar, st);
                    this.lg = dmVar2;
                    dmVar2.st(new mi.st() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity.20
                        public com.byazt.tmb.re mi = null;

                        @Override // com.byazt.ax.mi.st
                        public void ix(Dialog dialog) {
                            TTDelegateActivity tTDelegateActivity = TTDelegateActivity.this;
                            tTDelegateActivity.st(str2, str, false, (Dialog) tTDelegateActivity.lg);
                            if (TTDelegateActivity.this.lg != null) {
                                TTDelegateActivity.this.lg.hide();
                            }
                        }

                        @Override // com.byazt.ax.mi.st
                        public void k(Dialog dialog) {
                            if (this.mi == null) {
                                this.mi = com.byazt.pq.dm.st(str2);
                            }
                            com.byazt.tmb.re reVar = this.mi;
                            if (reVar != null) {
                                TTDelegateActivity.this.st(reVar.dm(), str, 2, false, (Dialog) TTDelegateActivity.this.lg);
                            }
                            if (TTDelegateActivity.this.lg != null) {
                                TTDelegateActivity.this.lg.hide();
                            }
                        }

                        @Override // com.byazt.ax.mi.st
                        public void l(Dialog dialog) {
                            com.byazt.iv.mi.k(str);
                            TTDelegateActivity.this.finish();
                        }

                        @Override // com.byazt.ax.mi.st
                        public void st(Dialog dialog) {
                            com.byazt.iv.mi.ix(str);
                            TTDelegateActivity.this.finish();
                        }

                        @Override // com.byazt.ax.mi.st
                        public void st() {
                            if (this.mi == null) {
                                this.mi = com.byazt.pq.dm.st(str2);
                            }
                            com.byazt.tmb.re reVar = this.mi;
                            if (reVar != null) {
                                TTDelegateActivity.this.st(reVar.lg(), str, 1, false, (Dialog) TTDelegateActivity.this.lg);
                            }
                            if (TTDelegateActivity.this.lg != null) {
                                TTDelegateActivity.this.lg.hide();
                            }
                        }
                    });
                    this.lg.show();
                }
            } catch (Exception e2) {
                ax.st(e2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(String str, String str2, String str3, float f2, String str4, String str5, JSONArray jSONArray, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13) {
        if (tp.lg(this.m)) {
            l lVar = this.v;
            if (lVar == null || !lVar.isShowing()) {
                l st2 = new l(this.m).st(str8).eb(str6).re(str9).ix(str3).dm(str7).lg(str).l(str5).st(f2).st(jSONArray).mi(str10).k(str4).st(st(str, str2, str11, str12, str13));
                this.v = st2;
                st2.show();
            }
        }
    }

    private l.st st(final String str, final String str2, final String str3, final String str4, final String str5) {
        return new l.st() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity.21
            public com.byazt.tmb.re mi = null;

            @Override // com.byazt.ax.l.st
            public void eb(Dialog dialog) {
                if (this.mi == null) {
                    this.mi = com.byazt.pq.dm.st(str2);
                }
                com.byazt.tmb.re reVar = this.mi;
                if (reVar == null) {
                    return;
                }
                TTDelegateActivity.this.st(reVar.lg(), str, 1, false, (Dialog) null);
            }

            @Override // com.byazt.ax.l.st
            public void ix(Dialog dialog) {
                TTDelegateActivity.this.st(str2, str, false, (Dialog) null);
            }

            @Override // com.byazt.ax.l.st
            public void k(Dialog dialog) {
                if (this.mi == null) {
                    this.mi = com.byazt.pq.dm.st(str2);
                }
                com.byazt.tmb.re reVar = this.mi;
                if (reVar != null) {
                    TTDelegateActivity.this.st(reVar.dm(), str, 2, false, (Dialog) null);
                }
            }

            @Override // com.byazt.ax.l.st
            public void l(Dialog dialog) {
                com.byazt.iv.mi.k(str);
                TTDelegateActivity.this.finish();
            }

            @Override // com.byazt.ax.l.st
            public void re(Dialog dialog) {
                TTDelegateActivity.ix(str4, str5, str3);
                if (this.mi == null) {
                    this.mi = com.byazt.pq.dm.st(str2);
                }
                com.byazt.tmb.re reVar = this.mi;
                if (reVar == null) {
                    return;
                }
                TTDelegateActivity.this.st(reVar.v(), str, 3, false, (Dialog) null);
            }

            @Override // com.byazt.ax.l.st
            public void st(Dialog dialog) {
                com.byazt.iv.mi.ix(str);
                TTDelegateActivity.this.finish();
            }
        };
    }

    private void st(String str, String str2) {
        if (this.ix == null) {
            return;
        }
        st(str, str2, true, (Dialog) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(String str, final String str2, int i, final boolean z, final Dialog dialog) {
        String str3;
        String str4;
        try {
            if (tp.lg(this.m)) {
                eb ebVar = this.mi;
                if (ebVar != null) {
                    ebVar.dismiss();
                }
                if (i == 1) {
                    str3 = "https://apps.bytesfield.com/app_package_ce/appIntro";
                    str4 = "应用简介";
                } else if (i == 2) {
                    str3 = "https://sf1-amtos-cdn.bytesmanager.com/obj/ad-app-package/personal-privacy-page.html";
                    str4 = "隐私政策";
                } else if (i == 3) {
                    str4 = "备案信息";
                    str3 = null;
                } else {
                    str3 = null;
                    str4 = null;
                }
                eb ebVar2 = new eb(this.m, str, str3, str4);
                this.mi = ebVar2;
                ebVar2.st(new eb.st() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity.3
                    @Override // com.byazt.ax.eb.st
                    public void ix(Dialog dialog2) {
                        com.byazt.iv.mi.k(str2);
                        TTDelegateActivity.this.finish();
                    }

                    @Override // com.byazt.ax.eb.st
                    public void l(Dialog dialog2) {
                        if (TTDelegateActivity.this.mi != null) {
                            if (z) {
                                com.byazt.iv.mi.k(str2);
                                TTDelegateActivity.this.finish();
                            } else {
                                Dialog dialog3 = dialog;
                                if (dialog3 != null) {
                                    dialog3.show();
                                }
                                TTDelegateActivity.this.mi.dismiss();
                            }
                        }
                    }

                    @Override // com.byazt.ax.eb.st
                    public void st(Dialog dialog2) {
                        com.byazt.iv.mi.ix(str2);
                        TTDelegateActivity.this.finish();
                    }
                });
                this.mi.show();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(String str, final String str2, final boolean z, final Dialog dialog) {
        try {
            if (tp.lg(this.m)) {
                com.byazt.ax.ix ixVar = this.sl;
                if (ixVar != null) {
                    ixVar.dismiss();
                }
                com.byazt.ax.ix ixVar2 = new com.byazt.ax.ix(this.m, str);
                this.sl = ixVar2;
                ixVar2.st(new ix.st() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity.5
                    @Override // com.byazt.ax.ix.st
                    public void ix(Dialog dialog2) {
                        com.byazt.iv.mi.k(str2);
                        TTDelegateActivity.this.finish();
                    }

                    @Override // com.byazt.ax.ix.st
                    public void l(Dialog dialog2) {
                        if (TTDelegateActivity.this.sl != null) {
                            if (z) {
                                com.byazt.iv.mi.k(str2);
                                TTDelegateActivity.this.finish();
                            } else {
                                Dialog dialog3 = dialog;
                                if (dialog3 != null) {
                                    dialog3.show();
                                }
                                TTDelegateActivity.this.sl.dismiss();
                            }
                        }
                    }

                    @Override // com.byazt.ax.ix.st
                    public void st(Dialog dialog2) {
                        com.byazt.iv.mi.ix(str2);
                        TTDelegateActivity.this.finish();
                    }
                });
                this.sl.show();
            }
        } catch (Throwable unused) {
        }
    }

    private void st(String str, String str2, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (this.l == null) {
                this.l = new AlertDialog.Builder(this.m, i.mi(this.m, "Theme.Dialog.TTDownload")).create();
            }
            this.l.setTitle(String.valueOf(str));
            this.l.setMessage(String.valueOf(str2));
            this.l.setButton(-1, i.st(this.m, "tt_label_ok"), onClickListener);
            this.l.setButton(-2, i.st(this.m, "tt_label_cancel"), onClickListener2);
            this.l.setOnCancelListener(onCancelListener);
            if (this.l.isShowing()) {
                return;
            }
            this.l.show();
        } catch (Exception e2) {
            ax.st(e2);
        }
    }
}
