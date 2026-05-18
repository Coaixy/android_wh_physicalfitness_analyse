package com.tianmu.ad.error;

import com.tencent.connect.common.Constants;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class TianmuError {

    /* renamed from: a, reason: collision with root package name */
    private int f10322a;
    private String b;
    private String c;
    private String d;
    private List<ErrorDesc> e;

    public static class ErrorDesc {

        /* renamed from: a, reason: collision with root package name */
        private String f10323a;
        private String b;
        private int c;
        private String d;

        public ErrorDesc(String str, String str2, int i, String str3) {
            this.b = str;
            this.f10323a = str2;
            this.c = i;
            this.d = str3;
        }

        public int getCode() {
            return this.c;
        }

        public String getError() {
            return this.d;
        }

        public String getPlatform() {
            return this.b;
        }

        public String getPlatformPosId() {
            return this.f10323a;
        }
    }

    public TianmuError() {
    }

    public static TianmuError createErrorDesc(String str, String str2, int i, String str3) {
        TianmuError tianmuError = new TianmuError();
        tianmuError.setCode(-1);
        ErrorDesc errorDesc = new ErrorDesc(str, str2, i, str3);
        ArrayList arrayList = new ArrayList();
        tianmuError.e = arrayList;
        arrayList.add(errorDesc);
        return tianmuError;
    }

    public void appendDesc(TianmuError tianmuError) {
        List<ErrorDesc> list;
        if (tianmuError == null || (list = tianmuError.e) == null || list.size() <= 0) {
            return;
        }
        if (this.e == null) {
            this.e = new ArrayList();
        }
        this.e.addAll(tianmuError.e);
    }

    public int getCode() {
        return this.f10322a;
    }

    public String getError() {
        return this.d;
    }

    public void release() {
        List<ErrorDesc> list = this.e;
        if (list != null) {
            list.clear();
            this.e = null;
        }
    }

    public void setAdType(String str) {
        this.c = str;
    }

    public void setCode(int i) {
        this.f10322a = i;
    }

    public void setDescList(List<ErrorDesc> list) {
        this.e = list;
    }

    public void setError(String str) {
        this.d = str;
    }

    public void setPosId(String str) {
        this.b = str;
    }

    public String toString() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("posId", this.b);
            jSONObject.put("adType", this.c);
            jSONObject.put("code", this.f10322a);
            jSONObject.put("error", this.d);
            List<ErrorDesc> list = this.e;
            if (list != null && list.size() > 0) {
                JSONArray jSONArray = new JSONArray();
                for (int i = 0; i < this.e.size(); i++) {
                    ErrorDesc errorDesc = this.e.get(i);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(Constants.PARAM_PLATFORM, errorDesc.getPlatform());
                    jSONObject2.put("platformPosId", errorDesc.getPlatformPosId());
                    jSONObject2.put("code", errorDesc.getCode());
                    jSONObject2.put("error", errorDesc.getError());
                    jSONArray.put(jSONObject2);
                }
                jSONObject.put("descList", jSONArray);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return jSONObject.toString();
    }

    public TianmuError(int i, String str) {
        this.f10322a = i;
        this.d = str;
    }
}
