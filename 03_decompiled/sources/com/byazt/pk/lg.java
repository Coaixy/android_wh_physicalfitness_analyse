package com.byazt.pk;

import android.text.TextUtils;

@com.byazt.od.st(st = {0, 1, 166, 57})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class lg extends k {
    public long dm;
    public String mi;
    public long re;

    public lg(String str, String str2, String str3, String str4, int i, String str5, String str6) {
        super(str, str2, str3, str4, i);
        this.dm = 0L;
        this.re = 0L;
        try {
            this.re = Long.parseLong(str5);
        } catch (Exception unused) {
        }
        this.mi = str6;
    }

    @Override // com.byazt.pk.k
    public boolean dm() {
        return (TextUtils.isEmpty(this.mi) || this.re == 0) ? false : true;
    }

    public long lg() {
        return this.re;
    }

    public String m() {
        return this.mi;
    }

    public boolean sl() {
        return this.dm != 0;
    }

    public void st(long j) {
        this.dm = j;
    }

    @Override // com.byazt.pk.k
    public String toString() {
        return "BaseIntervalBean{waterfallId='" + this.st + "', showRulesVersion='" + this.l + "', timingMode=" + this.eb + "}IntervalPacingBean{pacing=" + this.re + ", pacingRuleId='" + this.mi + "', effectiveTime=" + this.dm + '}';
    }

    public long v() {
        return this.dm;
    }

    public lg(String str, String str2, String str3, String str4, int i, String str5, String str6, String str7) {
        this(str, str2, str3, str4, i, str5, str6);
        this.dm = 0L;
        try {
            this.dm = Long.parseLong(str7);
        } catch (Exception unused) {
        }
    }
}
