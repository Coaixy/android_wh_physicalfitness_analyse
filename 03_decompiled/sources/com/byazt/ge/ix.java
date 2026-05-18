package com.byazt.ge;

import com.tencent.smtt.utils.TbsLog;
import java.util.Map;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, TbsLog.TBSLOG_CODE_SDK_INVOKE_ERROR, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix {
    public JSONObject eb;
    public Map<String, String> ix;
    public int k;
    public JSONObject l;
    public byte[] st;

    public Map<String, String> eb() {
        return this.ix;
    }

    public int ix() {
        return this.k;
    }

    public JSONObject k() {
        return this.l;
    }

    public byte[] l() {
        return this.st;
    }

    public JSONObject st() {
        return this.eb;
    }

    public void ix(JSONObject jSONObject) {
        this.l = jSONObject;
    }

    public void st(JSONObject jSONObject) {
        this.eb = jSONObject;
    }

    public void st(int i) {
        this.k = i;
    }

    public void st(byte[] bArr) {
        this.st = bArr;
    }

    public void st(Map<String, String> map) {
        this.ix = map;
    }
}
