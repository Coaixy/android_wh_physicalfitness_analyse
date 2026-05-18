package com.byazt.ln;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.hv.jf;
import com.byazt.iv.uh;
import com.byazt.mr.e;
import com.byazt.mr.x;
import com.byazt.pw.BaseConstants;
import com.huawei.hms.framework.common.BundleUtil;
import com.huawei.openalliance.ad.constant.ba;
import com.tencent.smtt.sdk.TbsListener;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 402, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb implements k {
    public l st;

    public eb(l lVar) {
        this.st = lVar;
    }

    private String k(com.byazt.uo.st stVar) {
        ApplicationInfo applicationInfo;
        if (!this.st.ix()) {
            return "enable_action_notification=0";
        }
        if (stVar.re() == 0) {
            return "enable_notification=0";
        }
        Context context = jf.getContext();
        if (context != null && (applicationInfo = context.getApplicationInfo()) != null && applicationInfo.targetSdkVersion >= 33 && Build.VERSION.SDK_INT >= 33 && !com.byazt.ixa.eb.st().ix(jf.getContext(), "android.permission.POST_NOTIFICATIONS")) {
            return "post_notifications_deny";
        }
        if (st(1440L, this.st.re(), 1000 * this.st.eb())) {
            return null;
        }
        return "max_times_limit";
    }

    private String l(com.byazt.uo.st stVar) {
        ApplicationInfo applicationInfo;
        if (!this.st.st()) {
            return "enable_install_notification";
        }
        com.byazt.cy.k f = com.byazt.hv.dm.iy().f();
        if (f != null && !f.dm()) {
            return "isCanUseMessage";
        }
        if (stVar.re() == 0) {
            return "enable_notification=0";
        }
        Context context = jf.getContext();
        if (context != null && (applicationInfo = context.getApplicationInfo()) != null && applicationInfo.targetSdkVersion >= 33 && Build.VERSION.SDK_INT >= 33 && !com.byazt.ixa.eb.st().ix(jf.getContext(), "android.permission.POST_NOTIFICATIONS")) {
            return "post_notifications_deny";
        }
        if (st(1440L, this.st.re(), 1000 * this.st.eb())) {
            return null;
        }
        return "max_times_limit";
    }

    @Override // com.byazt.ln.k
    public boolean ix(com.byazt.uo.st stVar) {
        String k = k(stVar);
        if (TextUtils.isEmpty(k)) {
            st(stVar, "pushUnActiveFromMarketMessage");
            return true;
        }
        st("notification", stVar, "open", "othershow", k, "failure");
        return false;
    }

    @Override // com.byazt.ln.k
    public boolean st(final com.byazt.uo.st stVar) {
        String l = l(stVar);
        if (TextUtils.isEmpty(l)) {
            com.byazt.hd.lg.st().postDelayed(new Runnable() { // from class: com.byazt.ln.eb.1
                @Override // java.lang.Runnable
                public void run() {
                    eb.this.st(stVar, "startUnInstallNotification");
                }
            }, this.st.k() * 1000);
            return true;
        }
        st("notification", stVar, ba.ah, "othershow", l, "failure");
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(final com.byazt.uo.st stVar, final String str) {
        if (stVar == null) {
            return;
        }
        com.byazt.va.ix.st(stVar.ix()).config(Bitmap.Config.ARGB_4444).type(2).to(new x<Bitmap>() { // from class: com.byazt.ln.eb.2
            @Override // com.byazt.mr.x
            public void onFailed(int i, String str2, Throwable th) {
            }

            @Override // com.byazt.mr.x
            public void onSuccess(e<Bitmap> eVar) {
                if (eVar != null) {
                    Bitmap result = eVar.getResult();
                    final Bitmap st = eb.st(result, 10.0f);
                    if (result != null) {
                        final boolean st2 = uh.st(stVar.l());
                        eb.st("notification", stVar, st2 ? "open" : ba.ah, "othershow", str + BundleUtil.UNDERLINE_TAG + stVar.l(), "success");
                        com.byazt.nf.mi.st(new Runnable() { // from class: com.byazt.ln.eb.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                com.byazt.uo.l.st(stVar, "com.csj.install", st2 ? 1 : 2, st);
                            }
                        });
                    }
                }
            }
        }, 4);
    }

    public static void st(String str, final com.byazt.uo.st stVar, final String str2, String str3, final String str4, final String str5) {
        com.byazt.zc.k.st(str, str3, stVar.dm(), stVar.eb(), new com.byazt.ao.st() { // from class: com.byazt.ln.eb.3
            @Override // com.byazt.ao.st
            public void st(JSONObject jSONObject) throws JSONException {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("type", str2);
                jSONObject2.put("installer_package_name", stVar.l());
                if (!TextUtils.isEmpty(str4)) {
                    jSONObject2.put("error_message", str4);
                }
                if (!TextUtils.isEmpty(str5)) {
                    jSONObject2.put("status", str5);
                }
                if (jSONObject != null) {
                    jSONObject.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject2);
                }
            }
        });
    }

    public static Bitmap st(Bitmap bitmap, float f) {
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        RectF rectF = new RectF(rect);
        paint.setAntiAlias(true);
        canvas.drawARGB(0, 0, 0, 0);
        paint.setColor(-12434878);
        canvas.drawRoundRect(rectF, f, f, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, rect, rect, paint);
        return createBitmap;
    }

    public boolean st(long j, int i, long j2) {
        int i2;
        try {
            Long l = -1L;
            try {
                l = Long.valueOf(60000 * j);
                i2 = i;
            } catch (Exception e) {
                ax.ix("xgc_notification", "error", e.getMessage());
                i2 = -1;
            }
            if (l.longValue() >= 0 && i2 >= 0 && l.longValue() != 0 && i2 != 0) {
                String st = st();
                StringBuilder sb = new StringBuilder();
                long currentTimeMillis = System.currentTimeMillis();
                if (TextUtils.isEmpty(st)) {
                    sb.append(currentTimeMillis);
                    st(sb.toString());
                    return true;
                }
                String[] split = st.split(BundleUtil.UNDERLINE_TAG);
                int length = split.length;
                if (length < i2) {
                    if (currentTimeMillis - Long.parseLong(split[length - 1]) <= j2) {
                        return false;
                    }
                    for (String str : split) {
                        sb.append(str);
                        sb.append(BundleUtil.UNDERLINE_TAG);
                    }
                    sb.append(currentTimeMillis);
                    st(sb.toString());
                    return true;
                }
                int i3 = length - i2;
                long parseLong = Long.parseLong(split[i3]);
                if (currentTimeMillis - Long.parseLong(split[length - 1]) > j2 && currentTimeMillis - parseLong > l.longValue()) {
                    for (int i4 = i3; i4 < length; i4++) {
                        String str2 = split[i4];
                        if (i4 != i3 && !TextUtils.isEmpty(str2)) {
                            sb.append(str2);
                            sb.append(BundleUtil.UNDERLINE_TAG);
                        }
                    }
                    sb.append(currentTimeMillis);
                    st(sb.toString());
                    return true;
                }
            }
            return false;
        } catch (Exception e2) {
            ax.st(e2);
            ax.ix("xgc_notification", "exception:" + e2.getMessage());
            return false;
        }
    }

    public static String st() {
        return com.byazt.hv.ix.st().get("notification_a", "");
    }

    public static void st(String str) {
        com.byazt.hv.ix.st().put("notification_a", str);
    }
}
