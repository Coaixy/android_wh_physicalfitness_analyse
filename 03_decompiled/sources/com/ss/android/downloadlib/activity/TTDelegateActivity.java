package com.ss.android.downloadlib.activity;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.byazt.bgu.re;
import com.byazt.cvx.dm;
import com.byazt.cvx.t;
import com.byazt.hd.ax;
import com.byazt.hx.l;
import com.byazt.js.ix;
import com.byazt.juy.Downloader;
import com.byazt.lkz.ix;
import com.byazt.mk.m;
import com.byazt.pw.BaseConstants;
import com.byazt.suh.jf;
import com.byazt.up.st;
import com.byazt.vr.eb;
import com.byazt.wmm.AdBaseConstants;
import com.byazt.yon.DownloadInfo;
import com.byazt.yyx.ek;
import com.byazt.yyx.sl;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class TTDelegateActivity extends Activity {
    private static st k;
    private boolean ix;
    private ix l;
    protected Intent st = null;

    public static void ix(String str, com.byazt.js.st stVar) {
        Intent l = l(stVar);
        l.addFlags(268435456);
        l.putExtra("type", 11);
        l.putExtra("package_name", str);
        if (sl.getContext() != null) {
            sl.getContext().startActivity(l);
        }
    }

    private static Intent l(@NonNull com.byazt.js.st stVar) {
        return new Intent(sl.getContext(), (Class<?>) TTDelegateActivity.class);
    }

    public static void st(String str, String[] strArr) {
        Intent intent = new Intent(sl.getContext(), (Class<?>) TTDelegateActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("type", 1);
        intent.putExtra("permission_id_key", str);
        intent.putExtra("permission_content_key", strArr);
        if (sl.getContext() != null) {
            sl.getContext().startActivity(intent);
        }
    }

    @Override // android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        ix();
        this.st = getIntent();
        sl.ix(this);
        st();
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        this.st = intent;
        sl.ix(this);
        st();
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        sl.eb().st(this, i, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onStop() {
        ix ixVar;
        super.onStop();
        if (!this.ix || (ixVar = this.l) == null) {
            return;
        }
        DownloadInfo st = !TextUtils.isEmpty(ixVar.aa()) ? m.st(sl.getContext()).st(this.l.aa(), null, true) : m.st(sl.getContext()).ix(this.l.st());
        if (st == null || st.getCurBytes() < st.getTotalBytes() || isFinishing()) {
            return;
        }
        finish();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:40:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void l() {
        /*
            Method dump skipped, instructions count: 440
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.downloadlib.activity.TTDelegateActivity.l():void");
    }

    public static void ix(String str, long j, String str2) {
        Intent intent = new Intent(sl.getContext(), (Class<?>) TTDelegateActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("type", 14);
        intent.putExtra("package_name", str);
        intent.putExtra("model_id", j);
        intent.putExtra("market_app_id", str2);
        if (sl.getContext() != null) {
            sl.getContext().startActivity(intent);
        }
    }

    public static void st(String str, com.byazt.js.st stVar) {
        Intent l = l(stVar);
        l.addFlags(268435456);
        l.putExtra("type", 2);
        l.putExtra(AdBaseConstants.MARKET_OPEN_INTENT_OPEN_URL, str);
        if (sl.getContext() != null) {
            sl.getContext().startActivity(l);
        }
    }

    public static void st(com.byazt.js.st stVar) {
        Intent l = l(stVar);
        l.addFlags(268435456);
        l.putExtra("type", 4);
        l.putExtra("model_id", stVar.ix());
        if (sl.getContext() != null) {
            sl.getContext().startActivity(l);
        }
    }

    public static void ix(@NonNull com.byazt.js.st stVar) {
        st(stVar, 5, "", "", "", "");
    }

    public static void ix(@NonNull com.byazt.js.st stVar, String str, String str2, String str3) {
        st(stVar, 7, str, str2, str3, "");
    }

    public static void ix(@NonNull com.byazt.js.st stVar, String str, String str2, String str3, String str4) {
        st(stVar, 20, str, str2, str3, str4);
    }

    private void ix() {
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.alpha = 0.0f;
        window.setAttributes(attributes);
    }

    public static void st(com.byazt.js.st stVar, st stVar2) {
        Intent l = l(stVar);
        l.addFlags(268435456);
        l.putExtra("type", 9);
        k = stVar2;
        if (sl.getContext() != null) {
            sl.getContext().startActivity(l);
        }
    }

    private void ix(final String str, String[] strArr) {
        if (!TextUtils.isEmpty(str) && strArr != null && strArr.length > 0) {
            jf jfVar = new jf() { // from class: com.ss.android.downloadlib.activity.TTDelegateActivity.1
                public WeakReference<Activity> l;

                {
                    this.l = new WeakReference<>(TTDelegateActivity.this);
                }

                @Override // com.byazt.suh.jf
                public void st() {
                    com.byazt.cvx.m.st(str);
                    l.st(this.l.get());
                }

                @Override // com.byazt.suh.jf
                public void st(String str2) {
                    com.byazt.cvx.m.st(str, str2);
                    l.st(this.l.get());
                }
            };
            try {
                sl.eb().st(this, strArr, jfVar);
                return;
            } catch (Exception e) {
                sl.g().st(e, "requestPermission");
                jfVar.st();
                return;
            }
        }
        l.st((Activity) this);
    }

    public static void st(long j) {
        Intent intent = new Intent(sl.getContext(), (Class<?>) TTDelegateActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("type", 10);
        intent.putExtra("app_info_id", j);
        if (sl.getContext() != null) {
            sl.getContext().startActivity(intent);
        }
    }

    private void ix(String str) {
        Intent mi = t.mi(this, str);
        if (mi == null) {
            return;
        }
        try {
            mi.addFlags(268435456);
            mi.putExtra(BaseConstants.START_ONLY_FOR_ANDROID, true);
            startActivity(mi);
        } catch (Exception e) {
            ax.st(e);
        } finally {
            l.st((Activity) this);
        }
    }

    public static void st(String str, long j, String str2, @NonNull JSONObject jSONObject) {
        Intent intent = new Intent(sl.getContext(), (Class<?>) TTDelegateActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("type", 12);
        intent.putExtra("package_name", str);
        intent.putExtra("model_id", j);
        intent.putExtra(RemoteMessageConst.MessageBody.PARAM, str2);
        intent.putExtra("ext_json", jSONObject.toString());
        if (sl.getContext() != null) {
            sl.getContext().startActivity(intent);
        }
    }

    private void ix(long j) {
        final ix k2 = re.st().k(j);
        if (k2 == null) {
            com.byazt.uzz.l.st().st("showOpenAppDialogInner nativeModel null");
            l.st((Activity) this);
        } else {
            sl.l().ix(new ix.st(this).st("已安装完成").ix(String.format("%1$s已安装完成，是否立即打开？", TextUtils.isEmpty(k2.tp()) ? "刚刚下载的应用" : k2.tp())).l("打开").k("取消").st(false).st(t.k(this, k2.eb())).st(new ix.InterfaceC0206ix() { // from class: com.ss.android.downloadlib.activity.TTDelegateActivity.2
                @Override // com.byazt.lkz.ix.InterfaceC0206ix
                public void ix(DialogInterface dialogInterface) {
                    com.byazt.lt.st.st().ix("market_openapp_cancel", k2);
                    TTDelegateActivity tTDelegateActivity = TTDelegateActivity.this;
                    if (tTDelegateActivity != null && !tTDelegateActivity.isFinishing()) {
                        dialogInterface.dismiss();
                    }
                    l.st((Activity) TTDelegateActivity.this);
                }

                @Override // com.byazt.lkz.ix.InterfaceC0206ix
                public void l(DialogInterface dialogInterface) {
                    l.st((Activity) TTDelegateActivity.this);
                }

                @Override // com.byazt.lkz.ix.InterfaceC0206ix
                public void st(DialogInterface dialogInterface) {
                    com.byazt.ht.st.ix(k2);
                    TTDelegateActivity tTDelegateActivity = TTDelegateActivity.this;
                    if (tTDelegateActivity != null && !tTDelegateActivity.isFinishing()) {
                        dialogInterface.dismiss();
                    }
                    l.st((Activity) TTDelegateActivity.this);
                }
            }).st(2).st());
            com.byazt.lt.st.st().ix("market_openapp_window_show", k2);
        }
    }

    public static void st(String str, long j, String str2) {
        Intent intent = new Intent(sl.getContext(), (Class<?>) TTDelegateActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("type", 13);
        intent.putExtra("package_name", str);
        intent.putExtra("model_id", j);
        intent.putExtra(BaseConstants.VIVO_MARKET_NEED_COMMENT, str2);
        if (sl.getContext() != null) {
            sl.getContext().startActivity(intent);
        }
    }

    public static void st(String str, long j) {
        Intent intent = new Intent(sl.getContext(), (Class<?>) TTDelegateActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("type", 15);
        intent.putExtra("package_name", str);
        intent.putExtra("model_id", j);
        if (sl.getContext() != null) {
            sl.getContext().startActivity(intent);
        }
    }

    private void l(long j) {
        new com.byazt.yrd.st(this, j).show();
    }

    public static void st(Context context, String str, long j) {
        Intent intent = new Intent(context, (Class<?>) TTDelegateActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("type", 16);
        intent.putExtra("package_name", str);
        intent.putExtra("model_id", j);
        if (context != null) {
            context.startActivity(intent);
        }
    }

    public static void st(@NonNull com.byazt.js.st stVar, String str) {
        st(stVar, 19, "", "", "", str);
    }

    public static void st(@NonNull com.byazt.js.st stVar, String str, String str2, String str3) {
        st(stVar, 8, str, str2, str3, "");
    }

    public static void st(@NonNull com.byazt.js.st stVar, String str, String str2, String str3, String str4) {
        st(stVar, 21, str, str2, str3, str4);
    }

    private static void st(@NonNull com.byazt.js.st stVar, int i, String str, String str2, String str3, String str4) {
        Intent l = l(stVar);
        l.addFlags(268435456);
        l.putExtra("type", i);
        if (!TextUtils.isEmpty(str2)) {
            l.putExtra("positive_button_text", str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            l.putExtra("negative_button_text", str3);
        }
        if (!TextUtils.isEmpty(str4)) {
            l.putExtra("delete_button_text", str4);
        }
        if (!TextUtils.isEmpty(str)) {
            l.putExtra("message_text", str);
        }
        l.putExtra("model_id", stVar.ix());
        if (sl.getContext() != null) {
            sl.getContext().startActivity(l);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public void st() {
        Intent intent = this.st;
        if (intent != null) {
            switch (intent.getIntExtra("type", 0)) {
                case 1:
                    ix(this.st.getStringExtra("permission_id_key"), this.st.getStringArrayExtra("permission_content_key"));
                    break;
                case 2:
                    st(this.st.getStringExtra(AdBaseConstants.MARKET_OPEN_INTENT_OPEN_URL));
                    break;
                case 3:
                case 6:
                case 17:
                case 18:
                default:
                    l.st((Activity) this);
                    break;
                case 4:
                    ix(this.st.getLongExtra("model_id", 0L));
                    break;
                case 5:
                    st(this.st.getLongExtra("model_id", 0L), "");
                    break;
                case 7:
                case 8:
                case 20:
                case 21:
                    l();
                    break;
                case 9:
                    st stVar = k;
                    if (stVar != null) {
                        stVar.st();
                    }
                    l.st((Activity) this);
                    break;
                case 10:
                    l(this.st.getLongExtra("app_info_id", 0L));
                    break;
                case 11:
                    ix(this.st.getStringExtra("package_name"));
                    break;
                case 12:
                    dm.st(this, this.st.getStringExtra("package_name"), this.st.getLongExtra("model_id", 0L), this.st.getStringExtra(RemoteMessageConst.MessageBody.PARAM), this.st.getStringExtra("ext_json"));
                    l.st((Activity) this);
                    break;
                case 13:
                    dm.st(this, this.st.getStringExtra("package_name"), this.st.getLongExtra("model_id", 0L), this.st.getStringExtra(BaseConstants.VIVO_MARKET_NEED_COMMENT));
                    l.st((Activity) this);
                    break;
                case 14:
                    dm.ix(this, this.st.getStringExtra("package_name"), this.st.getLongExtra("model_id", 0L), this.st.getStringExtra("market_app_id"));
                    l.st((Activity) this);
                    break;
                case 15:
                    dm.st(this, this.st.getStringExtra("package_name"), this.st.getLongExtra("model_id", 0L));
                    l.st((Activity) this);
                    break;
                case 16:
                    dm.ix(this, this.st.getStringExtra("package_name"), this.st.getLongExtra("model_id", 0L));
                    l.st((Activity) this);
                    break;
                case 19:
                    st(this.st.getLongExtra("model_id", 0L), this.st.getStringExtra("delete_button_text"));
                    break;
            }
            this.st = null;
        }
    }

    private void st(long j, String str) {
        if (ek.st() == null) {
            return;
        }
        com.byazt.js.ix k2 = re.st().k(j);
        if (k2 != null) {
            DownloadInfo downloadInfo = Downloader.getInstance(sl.getContext()).getDownloadInfo(k2.q());
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("time_after_click", Long.valueOf(System.currentTimeMillis() - k2.b()));
                jSONObject.putOpt("click_download_size", Long.valueOf(k2.a()));
                if (downloadInfo != null) {
                    jSONObject.putOpt("download_length", Long.valueOf(downloadInfo.getCurBytes()));
                    jSONObject.putOpt("download_percent", Long.valueOf(downloadInfo.getCurBytes() / downloadInfo.getTotalBytes()));
                    jSONObject.putOpt("download_apk_size", Long.valueOf(downloadInfo.getTotalBytes()));
                    jSONObject.putOpt("download_current_bytes", Integer.valueOf((int) (downloadInfo.getCurBytes() / 1048576)));
                    jSONObject.putOpt("download_total_bytes", Integer.valueOf((int) (downloadInfo.getTotalBytes() / 1048576)));
                }
            } catch (Exception e) {
                ax.st(e);
            }
            if (!TextUtils.isEmpty(str)) {
                com.byazt.lt.st.st().st("cancel_pause_reserve_wifi_dialog_show", jSONObject, k2);
            } else {
                com.byazt.lt.st.st().ix("pause_reserve_wifi_dialog_show", jSONObject, k2);
            }
        }
        eb.st st = new eb.st(this).st(false).st(ek.st());
        if (!TextUtils.isEmpty(str)) {
            st.k(str).st(ek.ix());
        }
        st.st().show();
        this.ix = true;
        this.l = k2;
    }

    private void st(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                l.st((Activity) this);
                return;
            }
            try {
                Uri parse = Uri.parse(str);
                Intent intent = new Intent(CommonConstant.ACTION.HWID_SCHEME_URL);
                intent.setData(parse);
                intent.putExtra(AdBaseConstants.MARKET_OPEN_INTENT_OPEN_URL, str);
                intent.addFlags(268435456);
                if (com.byazt.ytr.st.l().st("fix_app_link_flag")) {
                    intent.addFlags(67108864);
                }
                intent.putExtra(BaseConstants.START_ONLY_FOR_ANDROID, true);
                startActivity(intent);
                l.st((Activity) this);
            } catch (Exception e) {
                ax.st(e);
                l.st((Activity) this);
            }
        } catch (Throwable th) {
            l.st((Activity) this);
            throw th;
        }
    }
}
