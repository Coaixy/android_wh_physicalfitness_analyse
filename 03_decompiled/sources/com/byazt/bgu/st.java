package com.byazt.bgu;

import com.byazt.cvx.t;
import com.byazt.hd.ax;
import com.tencent.smtt.sdk.TbsListener;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.TPATCH_FAIL, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st {
    public volatile long dm;
    public String eb;
    public long ix;
    public String k;
    public long l;
    public String mi;
    public String re;
    public long st;

    public st() {
    }

    public JSONObject st() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mDownloadId", this.st);
            jSONObject.put("mAdId", this.ix);
            jSONObject.put("mExtValue", this.l);
            jSONObject.put("mPackageName", this.k);
            jSONObject.put("mAppName", this.eb);
            jSONObject.put("mLogExtra", this.re);
            jSONObject.put("mFileName", this.mi);
            jSONObject.put("mTimeStamp", this.dm);
        } catch (JSONException e) {
            ax.st(e);
        }
        return jSONObject;
    }

    public st(long j, long j2, long j3, String str, String str2, String str3, String str4) {
        this.st = j;
        this.ix = j2;
        this.l = j3;
        this.k = str;
        this.eb = str2;
        this.re = str3;
        this.mi = str4;
    }

    public static st st(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        st stVar = new st();
        try {
            stVar.st = t.st(jSONObject, "mDownloadId");
            stVar.ix = t.st(jSONObject, "mAdId");
            stVar.l = t.st(jSONObject, "mExtValue");
            stVar.k = jSONObject.optString("mPackageName");
            stVar.eb = jSONObject.optString("mAppName");
            stVar.re = jSONObject.optString("mLogExtra");
            stVar.mi = jSONObject.optString("mFileName");
            stVar.dm = t.st(jSONObject, "mTimeStamp");
            return stVar;
        } catch (Exception e) {
            ax.st(e);
            return null;
        }
    }
}
