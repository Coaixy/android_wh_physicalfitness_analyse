package com.byazt.mjm;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.HashMap;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_CURRENT_DOWNLOAD_INDEX, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re {
    public Map<String, String> dm;
    public final String st = "TTMediationSDK";
    public String ix = "";
    public String l = "";
    public String k = "";
    public int eb = 0;
    public String re = "";
    public String mi = "";

    public int eb() {
        return this.eb;
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x00b1, code lost:
    
        if (r7 == null) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean equals(java.lang.Object r7) {
        /*
            r6 = this;
            r0 = 1
            if (r6 != r7) goto L4
            return r0
        L4:
            r1 = 0
            if (r7 == 0) goto Lba
            java.lang.Class r2 = r6.getClass()
            java.lang.Class r3 = r7.getClass()
            if (r2 == r3) goto L13
            goto Lba
        L13:
            com.byazt.mjm.re r7 = (com.byazt.mjm.re) r7
            int r2 = r6.eb()
            int r3 = r7.eb()
            if (r2 != r3) goto L67
            java.lang.String r2 = r6.mi()
            java.lang.String r3 = r7.mi()
            boolean r2 = android.text.TextUtils.equals(r2, r3)
            if (r2 == 0) goto L67
            java.lang.String r2 = r6.ix()
            java.lang.String r3 = r7.ix()
            boolean r2 = android.text.TextUtils.equals(r2, r3)
            if (r2 == 0) goto L67
            java.lang.String r2 = r6.l()
            java.lang.String r3 = r7.l()
            boolean r2 = android.text.TextUtils.equals(r2, r3)
            if (r2 == 0) goto L67
            java.lang.String r2 = r6.k()
            java.lang.String r3 = r7.k()
            boolean r2 = android.text.TextUtils.equals(r2, r3)
            if (r2 == 0) goto L67
            java.lang.String r2 = r6.re()
            java.lang.String r3 = r7.re()
            boolean r2 = android.text.TextUtils.equals(r2, r3)
            if (r2 == 0) goto L67
            r2 = r0
            goto L68
        L67:
            r2 = r1
        L68:
            java.util.Map r7 = r7.st()
            java.util.Map<java.lang.String, java.lang.String> r3 = r6.dm
            if (r3 == 0) goto Laf
            if (r7 == 0) goto Laf
            int r3 = r3.size()
            int r4 = r7.size()
            if (r3 != r4) goto Lb4
            java.util.Map<java.lang.String, java.lang.String> r3 = r6.dm
            java.util.Set r3 = r3.keySet()
            java.util.Iterator r3 = r3.iterator()
        L86:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto Lad
            java.lang.Object r4 = r3.next()
            java.lang.String r4 = (java.lang.String) r4
            boolean r5 = android.text.TextUtils.isEmpty(r4)
            if (r5 != 0) goto L86
            java.util.Map<java.lang.String, java.lang.String> r5 = r6.dm
            java.lang.Object r5 = r5.get(r4)
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            java.lang.Object r4 = r7.get(r4)
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            boolean r4 = android.text.TextUtils.equals(r5, r4)
            if (r4 == 0) goto Lb4
            goto L86
        Lad:
            r7 = r0
            goto Lb5
        Laf:
            if (r3 != 0) goto Lb4
            if (r7 != 0) goto Lb4
            goto Lad
        Lb4:
            r7 = r1
        Lb5:
            if (r2 == 0) goto Lba
            if (r7 == 0) goto Lba
            return r0
        Lba:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.mjm.re.equals(java.lang.Object):boolean");
    }

    @Nullable
    public String ix() {
        return this.ix;
    }

    @Nullable
    public String k() {
        return this.k;
    }

    @Nullable
    public String l() {
        return this.l;
    }

    @Nullable
    public String mi() {
        return this.mi;
    }

    @Nullable
    public String re() {
        return this.re;
    }

    public void st(Map<String, String> map) {
        this.dm = new HashMap();
        if (map == null || map.size() <= 0) {
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (entry != null) {
                if (!re(entry.getKey())) {
                    com.byazt.hd.ax.k("TTMediationSDK", "流量分组" + entry.getKey() + "字段存在不合法输入");
                } else if (re(entry.getValue())) {
                    this.dm.put(entry.getKey(), entry.getValue());
                } else {
                    com.byazt.hd.ax.k("TTMediationSDK", "流量分组" + entry.getKey() + "字段的值" + entry.getValue() + "存在不合法输入");
                }
            }
        }
    }

    public static boolean re(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.matches("[A-Za-z0-9-_]{1,100}");
    }

    public void eb(String str) {
        if (re(str)) {
            this.mi = str;
        } else {
            com.byazt.hd.ax.k("TTMediationSDK", "流量分组user_value_group字段存在不合法输入");
        }
    }

    public void ix(String str) {
        if (re(str)) {
            this.l = str;
        } else {
            com.byazt.hd.ax.k("TTMediationSDK", "流量分组channer字段存在不合法输入");
        }
    }

    public void k(String str) {
        if (re(str)) {
            this.re = str;
        } else {
            com.byazt.hd.ax.k("TTMediationSDK", "流量分组gender字段存在不合法输入");
        }
    }

    public void l(String str) {
        if (re(str)) {
            this.k = str;
        } else {
            com.byazt.hd.ax.k("TTMediationSDK", "流量分组sub_channer字段存在不合法输入");
        }
    }

    @Nullable
    public Map<String, String> st() {
        return this.dm;
    }

    public void st(String str) {
        if (re(str)) {
            this.ix = str;
        } else {
            com.byazt.hd.ax.k("TTMediationSDK", "流量分组user_id字段存在不合法输入");
        }
    }

    public void st(int i) {
        this.eb = i;
    }
}
