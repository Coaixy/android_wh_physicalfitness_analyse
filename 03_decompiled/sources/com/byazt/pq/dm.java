package com.byazt.pq;

import android.content.Context;
import android.graphics.Color;
import android.os.Looper;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.StyleSpan;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.byazt.hd.z;
import com.byazt.hv.jf;
import com.byazt.id.lg;
import com.byazt.iv.tp;
import com.byazt.iv.uh;
import com.byazt.tmb.a;
import com.byazt.tmb.g;
import com.byazt.tmb.lg;
import com.byazt.tmb.q;
import com.byazt.tmb.zw;
import com.byazt.vl.ax;
import com.huawei.openalliance.ad.constant.ba;
import com.tencent.smtt.sdk.TbsListener;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 975, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class dm {
    public static boolean eb(zw zwVar) {
        return (zwVar == null || zwVar.or() == null || zwVar.br() != 1 || !k(zwVar) || q.t(zwVar)) ? false : true;
    }

    public static String ix(zw zwVar) {
        if (zwVar == null) {
            return "";
        }
        com.byazt.tmb.eb iv = zwVar.iv();
        return (iv == null || TextUtils.isEmpty(iv.l())) ? !TextUtils.isEmpty(zwVar.ce()) ? zwVar.ce() : !TextUtils.isEmpty(zwVar.gc()) ? zwVar.gc() : !TextUtils.isEmpty(zwVar.lv()) ? zwVar.lv() : "" : iv.l();
    }

    private static boolean mi(zw zwVar) {
        com.byazt.tmb.re yx = zwVar.yx();
        return (yx == null || TextUtils.isEmpty(yx.ax()) || TextUtils.isEmpty(yx.eb()) || TextUtils.isEmpty(yx.mi()) || yx.st() == null || yx.st().size() <= 0 || TextUtils.isEmpty(yx.dm()) || TextUtils.isEmpty(yx.lg())) ? false : true;
    }

    private static boolean re(zw zwVar) {
        if (zwVar == null) {
            return false;
        }
        return mi(zwVar);
    }

    public static int st(zw zwVar) {
        if (zwVar == null || zwVar.pr() != 1) {
            return 0;
        }
        if (zwVar.fi() == 0) {
            return 1;
        }
        return zwVar.fi() == 1 ? re(zwVar) ? 0 : 1 : zwVar.fi() == 2 ? 2 : 1;
    }

    public static boolean k(zw zwVar) {
        g or;
        if (zwVar != null && (or = zwVar.or()) != null && or.l() && zwVar.br() == 1) {
            return l(zwVar);
        }
        return false;
    }

    public static boolean l(zw zwVar) {
        int v;
        return (zwVar == null || zwVar.nh() == null || a.st(zwVar) == 1 || zwVar.br() != 1 || (v = uh.v(zwVar)) == 1 || v == 2 || v == 5 || v == 6) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void re(zw zwVar, String str, Context context, String str2) {
        if (zwVar == null || context == null || TextUtils.isEmpty(str2)) {
            return;
        }
        st(context, zwVar);
        com.byazt.iv.mi.ix(zwVar, str, context, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void eb(zw zwVar, String str, Context context, String str2) {
        if (zwVar == null || context == null || TextUtils.isEmpty(str2)) {
            return;
        }
        st(context, zwVar);
        com.byazt.iv.mi.l(zwVar, str, context, str2);
    }

    public static void st(final Context context, zw zwVar, String str) {
        if (context == null) {
            context = jf.getContext();
        }
        st(zwVar, str);
        if (Looper.getMainLooper() == Looper.myLooper()) {
            z.st(context, "应用信息缺失，暂无法响应下载", 1);
        } else {
            com.byazt.hv.q.re().post(new lg("tt_download_toast") { // from class: com.byazt.pq.dm.1
                @Override // java.lang.Runnable
                public void run() {
                    z.st(context, "应用信息缺失，暂无法响应下载", 1);
                }
            });
        }
    }

    public static void ix(zw zwVar, String str, Context context, String str2) {
        if (zwVar == null || context == null || TextUtils.isEmpty(str2)) {
            return;
        }
        st(context, zwVar);
        com.byazt.iv.mi.st(context, str, zwVar, str2);
    }

    public static void st(zw zwVar, String str) {
        if (zwVar != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("reqId", zwVar.kr());
                jSONObject.putOpt(ba.D, zwVar.yj());
                jSONObject.putOpt("adId", zwVar.bq());
                jSONObject.putOpt("dlscene", str);
            } catch (Exception unused) {
            }
            ax.st().st("download_no_response", jSONObject, (Throwable) null);
        }
    }

    public static com.byazt.tmb.re st(String str) {
        JSONObject jSONObject = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException unused) {
        }
        return com.byazt.hv.st.eb(jSONObject);
    }

    public static FrameLayout st(final Context context, final zw zwVar, com.byazt.tmb.k kVar) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        int i;
        int i2;
        String str7;
        int i3;
        int i4;
        int i5;
        if (context == null) {
            return null;
        }
        com.byazt.tmb.re yx = zwVar.yx();
        final String ix = uh.ix(zwVar);
        if (kVar != null) {
            str = kVar.st();
            str2 = kVar.l();
            str3 = kVar.ix();
            str4 = kVar.re();
            String dm = kVar.dm();
            str6 = kVar.eb();
            str5 = dm;
        } else if (yx != null) {
            String ax = yx.ax();
            String mi = yx.mi();
            String eb = yx.eb();
            str5 = null;
            str6 = null;
            str4 = yx.v();
            str = ax;
            str2 = mi;
            str3 = eb;
        } else {
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
            str5 = null;
            str6 = null;
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        final int parseColor = Color.parseColor("#99FFFFFF");
        StringBuilder sb = new StringBuilder();
        sb.append("点击上方按钮 立即下载应用\n应用名称：");
        sb.append(str);
        sb.append("   |   开发者：");
        sb.append(str2);
        sb.append("\n版本号：");
        sb.append(str3);
        if (TextUtils.isEmpty(str4)) {
            sb.append("  |  功能  |  权限  |  隐私  ");
        } else {
            sb.append("  |  功能  |  权限  |  隐私  |  备案  ");
        }
        SpannableString spannableString = new SpannableString(sb.toString());
        int indexOf = sb.indexOf("功能");
        int i6 = indexOf + 2;
        int indexOf2 = sb.indexOf("隐私");
        int i7 = indexOf2 + 2;
        int indexOf3 = sb.indexOf("权限");
        int i8 = indexOf3 + 2;
        if (TextUtils.isEmpty(str4)) {
            i = i8;
            i2 = indexOf3;
            str7 = str5;
            i3 = indexOf2;
            i4 = i7;
            i5 = 34;
        } else {
            int indexOf4 = sb.indexOf("备案");
            int i9 = indexOf4 + 2;
            spannableString.setSpan(new StyleSpan(1), indexOf4, i9, 34);
            i3 = indexOf2;
            i4 = i7;
            i5 = 34;
            final String str8 = str5;
            i = i8;
            str7 = str5;
            i2 = indexOf3;
            spannableString.setSpan(new ClickableSpan() { // from class: com.byazt.pq.dm.2
                @Override // android.text.style.ClickableSpan
                public void onClick(@NonNull View view) {
                    dm.st(zw.this, str8, context, ix);
                }

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public void updateDrawState(@NonNull TextPaint textPaint) {
                    super.updateDrawState(textPaint);
                    if (textPaint != null) {
                        textPaint.setColor(parseColor);
                        textPaint.setUnderlineText(false);
                        textPaint.bgColor = 0;
                    }
                }
            }, indexOf4, i9, 34);
        }
        spannableString.setSpan(new StyleSpan(1), indexOf, i6, i5);
        final String str9 = str6;
        spannableString.setSpan(new ClickableSpan() { // from class: com.byazt.pq.dm.3
            @Override // android.text.style.ClickableSpan
            public void onClick(View view) {
                dm.ix(zw.this, str9, context, ix);
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint textPaint) {
                super.updateDrawState(textPaint);
                if (textPaint != null) {
                    textPaint.setColor(parseColor);
                    textPaint.setUnderlineText(false);
                    textPaint.bgColor = 0;
                }
            }
        }, indexOf, i6, i5);
        int i10 = i3;
        int i11 = i4;
        spannableString.setSpan(new StyleSpan(1), i10, i11, i5);
        final String str10 = str7;
        spannableString.setSpan(new ClickableSpan() { // from class: com.byazt.pq.dm.4
            @Override // android.text.style.ClickableSpan
            public void onClick(View view) {
                dm.re(zw.this, str10, context, ix);
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint textPaint) {
                super.updateDrawState(textPaint);
                if (textPaint != null) {
                    textPaint.setColor(parseColor);
                    textPaint.setUnderlineText(false);
                    textPaint.bgColor = 0;
                }
            }
        }, i10, i11, i5);
        int i12 = i;
        int i13 = i2;
        spannableString.setSpan(new StyleSpan(1), i13, i12, i5);
        spannableString.setSpan(new ClickableSpan() { // from class: com.byazt.pq.dm.5
            @Override // android.text.style.ClickableSpan
            public void onClick(View view) {
                dm.eb(zw.this, str10, context, ix);
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint textPaint) {
                super.updateDrawState(textPaint);
                if (textPaint != null) {
                    textPaint.setColor(parseColor);
                    textPaint.setUnderlineText(false);
                    textPaint.bgColor = 0;
                }
            }
        }, i13, i12, i5);
        TextView textView = new TextView(context);
        FrameLayout frameLayout = new FrameLayout(context);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setTextColor(parseColor);
        textView.setTextSize(10.0f);
        textView.setLineSpacing(9.0f, 1.0f);
        textView.setText(spannableString);
        textView.setGravity(17);
        textView.setHighlightColor(0);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        frameLayout.addView(textView, layoutParams);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        return frameLayout;
    }

    private static void st(Context context, zw zwVar) {
        HashMap hashMap = new HashMap();
        hashMap.put("downloadstatuscontroller_type", 2);
        String ix = uh.ix(zwVar);
        lg.st stVar = new lg.st();
        float re = tp.re(context);
        int dm = tp.dm(context);
        com.byazt.zc.k.st("click", zwVar, stVar.st(re).st(dm).st((byte) 3).ix(tp.mi(context)).st(), ix, true, hashMap, 1, false, false);
    }

    public static void st(zw zwVar, String str, Context context, String str2) {
        if (zwVar == null || context == null || TextUtils.isEmpty(str2)) {
            return;
        }
        st(context, zwVar);
        com.byazt.iv.mi.st(zwVar, str, context, str2);
    }
}
