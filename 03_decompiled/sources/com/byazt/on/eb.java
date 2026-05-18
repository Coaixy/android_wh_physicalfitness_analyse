package com.byazt.on;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import com.byazt.eb.re;
import com.byazt.hd.ax;
import com.byazt.hv.c;
import com.byazt.hv.dm;
import com.byazt.hv.jf;
import com.byazt.hv.z;
import com.byazt.id.lg;
import com.byazt.iv.v;
import com.byazt.nf.mi;
import com.byazt.tmb.rt;
import com.byazt.tmb.zw;
import com.byazt.yi.st;
import com.tencent.smtt.sdk.TbsListener;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.UUID;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.INFO_CODE_MINIQB_STARTMINIQBTOLOADURL_ISNOTX5CORE, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb implements com.byazt.mi.st {
    public boolean eb;
    public final WeakReference<Context> ix;
    public String k;
    public final k l;
    public final zw st;

    public eb(zw zwVar, Context context, k kVar, boolean z) {
        this.st = zwVar;
        this.ix = new WeakReference<>(context);
        this.l = kVar;
        this.eb = z;
    }

    private String l(String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("app_name", dm.iy().p());
            jSONObject.putOpt("app_id", dm.iy().i());
            jSONObject.putOpt("os_api", Integer.valueOf(Build.VERSION.SDK_INT));
            jSONObject.putOpt("os_version", Build.VERSION.RELEASE);
            jSONObject.putOpt("manufacturer", Build.MANUFACTURER);
            jSONObject.putOpt("did", v.iy());
            jSONObject.putOpt("sdk_version", 7421);
            jSONObject.putOpt("sdk_api_version", Integer.valueOf(z.k));
            jSONObject.putOpt("live_sdk_version", com.byazt.qd.ix.st().mi());
            jSONObject.putOpt("msg", str);
            jSONObject.putOpt("recordId", str2);
            jSONObject.putOpt("os", "Android");
            jSONObject.putOpt("ad_info", this.st.hx());
            com.byazt.cy.ix tf = this.st.tf();
            if (tf != null) {
                jSONObject.putOpt("ad_slot_type", Integer.valueOf(tf.g()));
                jSONObject.putOpt("rit", tf.q());
            }
            return jSONObject.toString();
        } catch (Exception e) {
            ax.ix("#oncall#", e);
            return str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ix(final String str) {
        mi.st(new Runnable() { // from class: com.byazt.on.eb.3
            @Override // java.lang.Runnable
            public void run() {
                if (eb.this.ix.get() != null) {
                    com.byazt.hd.z.st((Context) eb.this.ix.get(), str, 1);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ix(String str, String str2) {
        File file = new File(com.byazt.nt.ix.ix(jf.getContext()), str);
        file.mkdirs();
        c cVar = (c) jf.st();
        com.byazt.cy.ix tf = this.st.tf();
        JSONObject st = cVar.st(tf, new rt(), tf.g(), false, 6, false);
        if (st == null) {
            return;
        }
        com.byazt.nf.k.st(re.st().ix(st.toString()).k().toString(), new File(file, "request.info"));
        HashMap hashMap = null;
        com.byazt.nf.k.st(com.byazt.hd.st.st(com.byazt.kl.dm.st((com.byazt.kl.eb) null).eb()).toString(), new File(file, "setting.info"));
        com.byazt.nf.k.st(com.byazt.hd.st.st(this.st.cb()).toString(), new File(file, "meta.info"));
        File st2 = com.byazt.nf.k.st(file, str + ".zip");
        String l = l(str2, str);
        HashMap hashMap2 = new HashMap();
        Pair<Integer, JSONObject> st3 = re.st().st(l, false);
        if (st3 != null) {
            hashMap = new HashMap();
            hashMap2.put("deviceInfo", ((JSONObject) st3.second).optString("message"));
            hashMap.put("x-pglcypher", String.valueOf(st3.first));
        }
        new com.byazt.yi.st().st(this.l.l(), st2, hashMap2, new st.InterfaceC0317st() { // from class: com.byazt.on.eb.5
            @Override // com.byazt.yi.st.InterfaceC0317st
            public void st(String str3) {
                eb ebVar = eb.this;
                ebVar.ix(ebVar.eb ? "已复制广告ID\r\n请前往应用内上报问题" : "反馈上传成功！");
            }

            @Override // com.byazt.yi.st.InterfaceC0317st
            public void st(int i, String str3) {
                eb ebVar = eb.this;
                ebVar.ix(ebVar.eb ? "反馈失败\r\n 请重新复制" : "反馈失败");
            }
        }, hashMap);
        st2.delete();
        com.byazt.nf.k.ix(file);
    }

    @Override // com.byazt.mi.st
    public boolean st(String str, Dialog dialog) {
        if (TextUtils.isEmpty(str) || this.ix.get() == null || !str.startsWith("#oncall#")) {
            return false;
        }
        return st(this.ix.get(), str, dialog);
    }

    @Override // com.byazt.mi.st
    public boolean st(com.byazt.uj.re reVar, String str, Dialog dialog) {
        com.byazt.su.l st = k.st();
        if (st == null || !TextUtils.equals(reVar.st(), st.st()) || !TextUtils.equals(reVar.ix(), st.ix())) {
            return false;
        }
        ax.ix("TTAdDislikeImpl", "click feedback :" + reVar.ix() + ":" + reVar.st());
        if (this.eb) {
            if (this.k != null) {
                return true;
            }
            String uuid = UUID.randomUUID().toString();
            this.k = uuid;
            st(uuid, str);
            st(this.k);
            return true;
        }
        return st(this.ix.get(), str, dialog);
    }

    private void st(String str) {
        try {
            Context context = this.ix.get();
            if (context == null) {
                return;
            }
            ((ClipboardManager) context.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(null, str));
        } catch (Throwable unused) {
        }
    }

    public boolean st(Context context, final String str, Dialog dialog) {
        try {
            if (this.k == null) {
                this.k = UUID.randomUUID().toString();
            }
            if (dialog != null) {
                dialog.dismiss();
            }
            new AlertDialog.Builder(context).setPositiveButton("确定", new DialogInterface.OnClickListener() { // from class: com.byazt.on.eb.2
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    if (dialogInterface != null) {
                        dialogInterface.dismiss();
                    }
                    eb ebVar = eb.this;
                    ebVar.st(ebVar.k, str);
                }
            }).setNegativeButton("取消", new DialogInterface.OnClickListener() { // from class: com.byazt.on.eb.1
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                }
            }).setMessage(this.l.k() + "\n\n您此次反馈的id为：" + this.k).setCancelable(true).create().show();
            return true;
        } catch (Exception e) {
            ax.st(e);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(final String str, final String str2) {
        ix("反馈上传中，请您稍等！");
        com.byazt.id.mi.ix(new lg("upload_oncall") { // from class: com.byazt.on.eb.4
            @Override // java.lang.Runnable
            public void run() {
                try {
                    eb.this.ix(str, str2);
                } catch (Throwable th) {
                    ax.ix("#oncall#", th);
                }
            }
        });
    }

    public static void st(Context context, com.byazt.ld.ix ixVar, zw zwVar) {
        if (ixVar == null || zwVar == null) {
            return;
        }
        boolean jj = jf.ix().jj();
        k hu = jf.ix().hu();
        if (hu == null || TextUtils.isEmpty(hu.l())) {
            return;
        }
        if (hu.ix() || jj) {
            ixVar.st(new eb(zwVar, context, hu, jj));
        }
    }
}
