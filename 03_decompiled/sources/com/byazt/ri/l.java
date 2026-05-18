package com.byazt.ri;

import android.text.TextUtils;
import com.byazt.ze.iy;

@com.byazt.od.st(st = {0, 1, 1990, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l implements iy {
    public ix ix = new ix();
    public st l = new st();
    public boolean st = !this.ix.st();

    @Override // com.byazt.ze.iy
    public String get(String str) {
        String str2 = this.ix.st() ? this.ix.get(str) : "";
        return (this.st && TextUtils.isEmpty(str2)) ? this.l.get(str) : str2;
    }

    @Override // com.byazt.ze.iy
    public boolean getBoolean(String str) {
        boolean z = this.ix.st() ? this.ix.getBoolean(str) : false;
        return (!this.st || z) ? z : this.l.getBoolean(str);
    }

    @Override // com.byazt.ze.iy
    public int getInt(String str) {
        int i = this.ix.st() ? this.ix.getInt(str) : Integer.MAX_VALUE;
        return (this.st && i == Integer.MAX_VALUE) ? this.l.getInt(str) : i;
    }

    @Override // com.byazt.ze.iy
    public long getLong(String str) {
        long j = this.ix.st() ? this.ix.getLong(str) : Long.MAX_VALUE;
        return (this.st && j == 2147483647L) ? this.l.getLong(str) : j;
    }

    @Override // com.byazt.ze.iy
    public void set(String str, String str2) {
        if (this.ix.st()) {
            this.ix.set(str, str2);
        }
    }
}
