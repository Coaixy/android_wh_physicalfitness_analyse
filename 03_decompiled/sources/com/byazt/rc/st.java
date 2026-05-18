package com.byazt.rc;

import android.text.TextUtils;
import com.igexin.sdk.PushConsts;
import com.tencent.smtt.sdk.QbSdk;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@com.byazt.od.st(st = {0, 1, 1425, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public Map<String, Object> eb;
    public String ix;
    public String k;
    public int l;
    public int st;

    public st() {
        this(QbSdk.EXTENSION_INIT_FAILURE, "no error message");
    }

    public static String st(int i) {
        switch (i) {
            case -2:
                break;
            case -1:
                break;
            case 1:
                break;
            case 10003:
                break;
            case 10012:
                break;
            case 10013:
                break;
            case 10014:
                break;
            case PushConsts.ACTION_POPUP_SHOW /* 10015 */:
                break;
            case 20005:
                break;
            case 40044:
                break;
            case 40045:
            case 840040:
                break;
            case 40047:
                break;
            case 40048:
                break;
            case 40052:
                break;
            case 40061:
                break;
            case 40062:
                break;
            case 40063:
                break;
            case 40064:
                break;
            case 41005:
                break;
            case 41007:
                break;
            case 41008:
                break;
            case 41041:
                break;
            case 41042:
                break;
            case 41043:
                break;
            case 41044:
                break;
            case 44404:
                break;
            case 44405:
                break;
            case 49000:
                break;
            case 49001:
                break;
            case 49002:
                break;
            case 49003:
                break;
            case 49004:
                break;
            case 49005:
                break;
            case 49006:
                break;
            case 49007:
                break;
            case 49008:
                break;
            case 49009:
                break;
            case 49010:
                break;
            case 49012:
                break;
            case 49015:
                break;
            case 49016:
                break;
            case 50100:
                break;
            case 81001:
                break;
            case 81002:
                break;
            case 81003:
                break;
            case 81004:
                break;
            case 81008:
                break;
            case 81009:
                break;
            case 81010:
                break;
            case 81011:
                break;
            case 81012:
                break;
            case 810085:
                break;
            case 840026:
                break;
            case 840027:
                break;
            case 840028:
                break;
            case 840029:
                break;
            case 840030:
                break;
            case 840031:
                break;
            case 840032:
                break;
            case 840033:
                break;
            case 840034:
                break;
            case 840035:
                break;
            case 840036:
                break;
            case 840037:
                break;
            case 840038:
                break;
            case 840039:
                break;
            case 840041:
                break;
            case 840042:
                break;
            case 840043:
                break;
        }
        return "信息流广告暂无广告返回，请稍后重试";
    }

    public String toString() {
        return "AdError{code=" + this.st + ", message='" + this.ix + "', thirdSdkErrorCode=" + this.l + ", thirdSdkErrorMessage='" + this.k + "'}";
    }

    public st(String str) {
        this(QbSdk.EXTENSION_INIT_FAILURE, str);
    }

    public st(int i, String str) {
        this(i, str, i, str);
    }

    public st(int i, String str, int i2, String str2) {
        this.eb = new ConcurrentHashMap(1);
        this.st = i;
        this.ix = str;
        this.l = i2;
        this.k = str2;
    }

    public void st(String str, Object obj) {
        if (this.eb == null || TextUtils.isEmpty(str) || obj == null) {
            return;
        }
        this.eb.put(str, obj);
    }

    public Object st(String str) {
        if (this.eb == null || TextUtils.isEmpty(str)) {
            return null;
        }
        return this.eb.get(str);
    }
}
