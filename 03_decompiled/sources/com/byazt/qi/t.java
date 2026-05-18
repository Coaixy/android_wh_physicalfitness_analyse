package com.byazt.qi;

import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.log.ZeusLogger;
import com.huawei.hms.framework.common.BundleUtil;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

@com.byazt.od.st(st = {0, 1, 1843, 71})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class t {
    public static volatile t st;
    public SharedPreferences ix = Zeus.getAppApplication().getSharedPreferences("pangle_meta_data_sp", 0);

    private t() {
    }

    public static t st() {
        if (st == null) {
            synchronized (t.class) {
                try {
                    if (st == null) {
                        st = new t();
                    }
                } finally {
                }
            }
        }
        return st;
    }

    public void ax(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String st2 = re.st(str);
        SharedPreferences.Editor edit = this.ix.edit();
        edit.remove("ALIAS_LAST_TIME_".concat(String.valueOf(st2)));
        edit.apply();
    }

    public void dm(String str) {
        SharedPreferences.Editor edit = this.ix.edit();
        edit.remove("UNINSTALL__".concat(String.valueOf(str)));
        edit.apply();
    }

    public int eb(String str) {
        int i = this.ix.getInt("PLUGIN_API_VERSION_".concat(String.valueOf(str)), 0);
        ZeusLogger.i(ZeusLogger.TAG_INIT, "ZeusSpUtils getPluginApiVersion pluginPKg = " + str + ", pluginApiVersion = " + i);
        return i;
    }

    public boolean ix(String str) {
        return !TextUtils.isEmpty(this.ix.getString("HOST_ABI_".concat(String.valueOf(str)), ""));
    }

    public void k(String str) {
        String string = this.ix.getString("HOST_ABI_".concat(String.valueOf(str)), "");
        SharedPreferences.Editor edit = this.ix.edit();
        edit.putString("HOST_ABI_".concat(String.valueOf(str)), Zeus.getHostAbi());
        edit.apply();
        ZeusLogger.i(ZeusLogger.TAG_INIT, "ZeusSpUtils setHostAbiUpdated HOST_ABI=" + string + " --> " + Zeus.getHostAbi());
    }

    public boolean l(String str) {
        boolean z = !TextUtils.equals(this.ix.getString("HOST_ABI_".concat(String.valueOf(str)), ""), Zeus.getHostAbi());
        ZeusLogger.i(ZeusLogger.TAG_INIT, "ZeusSpUtils isHostAbiUpdate HOST_ABI=" + this.ix.getString("HOST_ABI_".concat(String.valueOf(str)), "") + ", " + Zeus.getHostAbi() + ", result=" + z);
        return z;
    }

    public boolean lg(String str) {
        return this.ix.getBoolean("UNINSTALL__".concat(String.valueOf(str)), false);
    }

    public String m(String str) {
        return this.ix.getString("IDENTITY_".concat(String.valueOf(str)), "");
    }

    public void mi(String str) {
        SharedPreferences.Editor edit = this.ix.edit();
        edit.putBoolean("UNINSTALL__".concat(String.valueOf(str)), true);
        edit.apply();
        ZeusLogger.i(ZeusLogger.TAG_INIT, "ZeusSpUtils markUnInstallFlag packageName=".concat(String.valueOf(str)));
    }

    public String re(String str) {
        String string = this.ix.getString("HOST_IDENTITY_".concat(String.valueOf(str)), "");
        ZeusLogger.i(ZeusLogger.TAG_INIT, "ZeusSpUtils getHostIdentity pluginPKg = " + str + ", hostIdentity = " + string);
        return string;
    }

    public void sl(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String st2 = re.st(str);
        SharedPreferences.Editor edit = this.ix.edit();
        edit.remove("ALIAS_".concat(String.valueOf(st2)));
        edit.apply();
    }

    public List<String> t(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String string = this.ix.getString("ALIAS_LAST_TIME_".concat(String.valueOf(re.st(str))), "");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        return Arrays.asList(string.split(BundleUtil.UNDERLINE_TAG));
    }

    public String v(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.ix.getString("ALIAS_".concat(String.valueOf(re.st(str))), "");
    }

    public int ix(String str, int i) {
        return this.ix.getInt("API_MIN_" + str + BundleUtil.UNDERLINE_TAG + i, 0);
    }

    public int lg(String str, int i) {
        return this.ix.getInt("remove_entry_flag_" + str + BundleUtil.UNDERLINE_TAG + i, 0);
    }

    public void eb(String str, int i) {
        SharedPreferences.Editor edit = this.ix.edit();
        edit.putInt("OFFLINE_INTERNAL_".concat(String.valueOf(str)), i);
        edit.apply();
    }

    public void ix(String str, String str2) {
        SharedPreferences.Editor edit = this.ix.edit();
        edit.putString("IDENTITY_".concat(String.valueOf(str)), str2);
        edit.apply();
    }

    public int l(String str, int i) {
        int i2 = this.ix.getInt("API_MAX_" + str + BundleUtil.UNDERLINE_TAG + i, Integer.MAX_VALUE);
        if (i2 == 0) {
            return Integer.MAX_VALUE;
        }
        return i2;
    }

    public boolean re(String str, int i) {
        return this.ix.getInt(String.format(Locale.getDefault(), "OFFLINE_INTERNAL_%s", str), -1) == i;
    }

    public boolean dm(String str, int i) {
        return this.ix.getBoolean("dex_remove_state_" + str + BundleUtil.UNDERLINE_TAG + i, false);
    }

    public void l(String str, int i, boolean z) {
        SharedPreferences.Editor edit = this.ix.edit();
        edit.putBoolean("dex_opt_state_" + str + BundleUtil.UNDERLINE_TAG + i, z);
        edit.apply();
    }

    public boolean mi(String str, int i) {
        return this.ix.getBoolean("dex_opt_state_" + str + BundleUtil.UNDERLINE_TAG + i, false);
    }

    public void ix(String str, int i, boolean z) {
        SharedPreferences.Editor edit = this.ix.edit();
        String str2 = "INSTALLED_" + str + "-" + i;
        if (z) {
            edit.putBoolean(str2, true);
        } else {
            edit.remove(str2);
        }
        edit.apply();
    }

    public boolean k(String str, int i) {
        return this.ix.getBoolean(String.format(Locale.getDefault(), "INSTALLED_%s-%d", str, Integer.valueOf(i)), false);
    }

    public void k(String str, int i, boolean z) {
        SharedPreferences.Editor edit = this.ix.edit();
        edit.putBoolean("dex_remove_state_" + str + BundleUtil.UNDERLINE_TAG + i, z);
        edit.apply();
    }

    public void st(String str) {
        SharedPreferences.Editor edit = this.ix.edit();
        edit.putString("ROM_LAST_".concat(String.valueOf(str)), Build.VERSION.INCREMENTAL);
        edit.apply();
    }

    public void l(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String st2 = re.st(str);
        SharedPreferences.Editor edit = this.ix.edit();
        edit.putString("ALIAS_".concat(String.valueOf(st2)), str2);
        edit.apply();
    }

    public void st(String str, int i) {
        int eb = eb(str);
        if (eb != i) {
            SharedPreferences.Editor edit = this.ix.edit();
            edit.putInt("PLUGIN_API_VERSION_".concat(String.valueOf(str)), i);
            edit.apply();
        }
        ZeusLogger.i(ZeusLogger.TAG_INIT, "ZeusSpUtils setPluginApiVersion " + eb + " --> " + i);
    }

    public int ix(String str, int i, String str2) {
        return this.ix.getInt(str2 + "_failed_count_when_rm_entry_" + str + BundleUtil.UNDERLINE_TAG + i, 0);
    }

    public void k(String str, String str2) {
        SharedPreferences.Editor edit = this.ix.edit();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String st2 = re.st(str);
        String string = this.ix.getString("ALIAS_LAST_TIME_".concat(String.valueOf(st2)), "");
        if (TextUtils.isEmpty(string)) {
            edit.putString("ALIAS_LAST_TIME_".concat(String.valueOf(st2)), str2);
        } else {
            edit.putString("ALIAS_LAST_TIME_".concat(String.valueOf(st2)), string + BundleUtil.UNDERLINE_TAG + str2);
        }
        edit.apply();
    }

    public void st(String str, String str2) {
        String re = re(str);
        if (!TextUtils.equals(re, str2)) {
            SharedPreferences.Editor edit = this.ix.edit();
            edit.putString("HOST_IDENTITY_".concat(String.valueOf(str)), str2);
            edit.apply();
        }
        ZeusLogger.i(ZeusLogger.TAG_INIT, "ZeusSpUtils setHostIdentity(" + str + ") " + re + " --> " + str2);
    }

    public void st(String str, int i, int i2, int i3) {
        SharedPreferences.Editor edit = this.ix.edit();
        edit.putInt("API_MIN_" + str + BundleUtil.UNDERLINE_TAG + i, i2);
        edit.putInt("API_MAX_" + str + BundleUtil.UNDERLINE_TAG + i, i3);
        edit.apply();
    }

    public void st(String str, int i, boolean z) {
        SharedPreferences.Editor edit = this.ix.edit();
        String str2 = "DISABLE_DOWNLOAD_" + str + BundleUtil.UNDERLINE_TAG + i;
        if (z) {
            edit.putInt(str2, 0);
        } else {
            edit.remove(str2);
        }
        edit.apply();
        ZeusLogger.i(ZeusLogger.TAG_INIT, "ZeusSpUtils markAllowDownloadFlag packageName=" + str + " version=" + i + " disable=" + z);
    }

    public void st(String str, int i, int i2) {
        SharedPreferences.Editor edit = this.ix.edit();
        edit.putInt("remove_entry_flag_" + str + BundleUtil.UNDERLINE_TAG + i, i2);
        edit.apply();
    }

    public void st(String str, int i, String str2) {
        int ix = ix(str, i, str2);
        SharedPreferences.Editor edit = this.ix.edit();
        edit.putInt(str2 + "_failed_count_when_rm_entry_" + str + BundleUtil.UNDERLINE_TAG + i, ix + 1);
        edit.apply();
    }
}
