package com.byazt.qlw;

import android.text.TextUtils;
import com.alibaba.idst.nui.FileUtil;
import com.byazt.cjq.m;
import com.byazt.qi.re;
import com.bytedance.pangle.log.ZeusLogger;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import java.io.File;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1356, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public File eb;
    public String ix;
    public List<File> k;
    public JSONObject l;
    public String mi;
    public JSONObject re;
    public String st;

    private boolean dm() {
        JSONObject jSONObject;
        Map<String, JSONObject> eb = m.st().eb();
        if (eb != null && eb.size() > 0 && (jSONObject = eb.get(this.ix)) != null && jSONObject.has(CommonConstant.ReqAccessTokenParam.PACKAGE_NAME) && TextUtils.equals(jSONObject.optString(CommonConstant.ReqAccessTokenParam.PACKAGE_NAME), this.ix)) {
            ZeusLogger.i(ZeusLogger.TAG_INSTALL, "DexPluginConfig check packageName success , packageName=" + this.ix);
            return true;
        }
        ZeusLogger.w(ZeusLogger.TAG_INSTALL, "DexPluginConfig check packageName fail, packageName=" + this.ix + ", packageManager=" + eb);
        return false;
    }

    private boolean lg() {
        JSONObject jSONObject;
        List<File> list = this.k;
        boolean z = false;
        if (list == null || list.size() == 0 || (jSONObject = this.l) == null || jSONObject.length() == 0) {
            StringBuilder sb = new StringBuilder("DexPluginConfig check md5 fail, packageName=");
            sb.append(this.ix);
            sb.append(" dexlist is ");
            sb.append(this.k);
            sb.append(" dexlist size is ");
            List<File> list2 = this.k;
            sb.append(list2 == null ? -1 : list2.size());
            ZeusLogger.w(ZeusLogger.TAG_INSTALL, sb.toString());
            return false;
        }
        int size = this.k.size();
        int length = this.l.length();
        for (File file : this.k) {
            String st = re.st(file);
            if (st != null) {
                st = st.toLowerCase();
            }
            String st2 = st(file.getName());
            if (TextUtils.equals(st2, st)) {
                size--;
                length--;
            } else {
                ZeusLogger.i(ZeusLogger.TAG_INSTALL, "DexPluginConfig check md5 fail, packageName=" + this.ix + "downloadFileMd5=" + st + " configMd5=" + st2);
            }
        }
        if (size == 0 && length == 0) {
            z = true;
        }
        StringBuilder sb2 = new StringBuilder("DexPluginConfig check md5 ");
        sb2.append(z ? "success" : "fail");
        sb2.append(", packageName=");
        sb2.append(this.ix);
        sb2.append(" fileSize=");
        sb2.append(size);
        sb2.append(" configFileSize=");
        sb2.append(length);
        ZeusLogger.i(ZeusLogger.TAG_INSTALL, sb2.toString());
        return z;
    }

    public static st st(JSONObject jSONObject, File file, List<File> list) {
        st stVar = new st();
        stVar.st = jSONObject.optString("version");
        stVar.ix = jSONObject.optString("package_name");
        stVar.l = jSONObject.optJSONObject("adn_adapter_md5");
        stVar.mi = jSONObject.optString("alias_package_name");
        stVar.k = list;
        stVar.eb = file;
        stVar.re = jSONObject;
        return stVar;
    }

    public File eb() {
        return this.eb;
    }

    public String ix() {
        return this.ix;
    }

    public List<File> k() {
        return this.k;
    }

    public int l() {
        if (TextUtils.isEmpty(this.st)) {
            return -1;
        }
        String replace = this.st.replace(FileUtil.FILE_EXTENSION_SEPARATOR, "");
        if (TextUtils.isEmpty(replace)) {
            return -1;
        }
        try {
            return Integer.valueOf(replace).intValue();
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    public String mi() {
        return this.mi;
    }

    public JSONObject re() {
        return this.re;
    }

    public String toString() {
        return "DexPluginConfig{mVersion='" + this.st + "', mPackageName='" + this.ix + "'}";
    }

    public boolean st() {
        return dm() && lg();
    }

    public String st(String str) {
        JSONObject jSONObject;
        if (!TextUtils.isEmpty(str) && (jSONObject = this.l) != null && jSONObject.has(str)) {
            return this.l.optString(str);
        }
        return "";
    }
}
