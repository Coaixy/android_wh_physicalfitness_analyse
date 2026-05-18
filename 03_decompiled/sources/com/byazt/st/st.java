package com.byazt.st;

import android.text.TextUtils;
import com.byazt.hd.ax;
import com.huawei.hms.push.constant.RemoteMessageConst;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 16, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st implements com.byazt.ul.ix {
    public String dm;
    public long eb;
    public ix ix;
    public byte k;
    public byte l;
    public String lg;
    public byte m;
    public long mi;
    public long re;
    public int sl;
    public JSONObject st;
    public String v;

    public st(String str, JSONObject jSONObject) {
        this.lg = str;
        this.st = jSONObject;
    }

    public static com.byazt.ul.ix k(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            int optInt = jSONObject.optInt("type");
            int optInt2 = jSONObject.optInt(RemoteMessageConst.Notification.PRIORITY);
            st stVar = new st();
            stVar.st((byte) optInt);
            stVar.ix((byte) optInt2);
            stVar.st(jSONObject.optJSONObject("event"));
            stVar.st(jSONObject.optString("localId"));
            stVar.ix(jSONObject.optString("genTime"));
            stVar.st(jSONObject.optInt("channel"));
            return stVar;
        } catch (JSONException e) {
            ax.st(e);
            return null;
        }
    }

    @Override // com.byazt.ul.ix
    public long dm() {
        return this.eb;
    }

    @Override // com.byazt.ul.ix
    public byte eb() {
        return this.k;
    }

    @Override // com.byazt.ul.ix
    public byte ix() {
        return this.m;
    }

    public void l(String str) {
        this.v = str;
    }

    @Override // com.byazt.ul.ix
    public long lg() {
        return this.re;
    }

    public String m() {
        return this.v;
    }

    @Override // com.byazt.ul.ix
    public synchronized JSONObject mi() {
        ix ixVar;
        try {
            if (this.st == null && (ixVar = this.ix) != null) {
                this.st = ixVar.st(m());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.st;
    }

    @Override // com.byazt.ul.ix
    public String re() {
        if (TextUtils.isEmpty(this.lg)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("localId", this.lg);
            jSONObject.put("event", mi());
            jSONObject.put("genTime", v());
            jSONObject.put(RemoteMessageConst.Notification.PRIORITY, (int) this.k);
            jSONObject.put("type", (int) this.l);
            jSONObject.put("channel", this.sl);
        } catch (Throwable unused) {
        }
        return jSONObject.toString();
    }

    @Override // com.byazt.ul.ix
    public ix st() {
        return this.ix;
    }

    public String v() {
        return this.dm;
    }

    @Override // com.byazt.ul.ix
    public void ix(String str) {
        this.dm = str;
    }

    public void l(byte b) {
        this.m = b;
    }

    @Override // com.byazt.ul.ix
    public void st(JSONObject jSONObject) {
        this.st = jSONObject;
    }

    @Override // com.byazt.ul.ix
    public void ix(long j) {
        this.re = j;
    }

    @Override // com.byazt.ul.ix
    public String l() {
        return this.lg;
    }

    @Override // com.byazt.ul.ix
    public void st(byte b) {
        this.l = b;
    }

    public st(String str, ix ixVar) {
        this.lg = str;
        this.ix = ixVar;
    }

    @Override // com.byazt.ul.ix
    public void ix(byte b) {
        this.k = b;
    }

    @Override // com.byazt.ul.ix
    public void l(long j) {
        this.mi = j;
    }

    @Override // com.byazt.ul.ix
    public void st(String str) {
        this.lg = str;
    }

    @Override // com.byazt.ul.ix
    public void st(long j) {
        this.eb = j;
    }

    @Override // com.byazt.ul.ix
    public void st(int i) {
        this.sl = i;
    }

    private st() {
    }

    @Override // com.byazt.ul.ix
    public byte k() {
        return this.l;
    }
}
