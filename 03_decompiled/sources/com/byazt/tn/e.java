package com.byazt.tn;

import android.app.Activity;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.bgw.IDownloadFileUriProvider;
import com.byazt.gf.AdDownloadController;
import com.byazt.gf.AdDownloadEventConfig;
import com.byazt.gf.AdDownloadModel;
import com.byazt.hv.jf;
import com.byazt.hv.z;
import com.byazt.hx.DownloadHandlerService;
import com.byazt.iv.uh;
import com.byazt.lkz.DeepLink;
import com.byazt.lkz.k;
import com.byazt.qjk.DownloadController;
import com.byazt.qjk.DownloadEventConfig;
import com.byazt.qjk.DownloadModel;
import com.byazt.qjk.DownloadStatusChangeListener;
import com.byazt.suh.DownloadMarketInterceptor;
import com.byazt.suh.IDownloadButtonClickListener;
import com.byazt.suh.OnItemClickListener;
import com.byazt.tn.l;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bytedance.pangle.provider.ContentProviderManager;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.huawei.openalliance.ad.constant.ba;
import com.huawei.openalliance.ad.constant.br;
import com.tencent.smtt.sdk.TbsListener;
import com.umeng.commonsdk.framework.UMModuleRegister;
import com.zjwh.android_wh_physicalfitness.utils.CacheDataUtils;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 290, 106})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class e extends com.byazt.ls.k {
    public static volatile e st;
    public final Context ix;
    public Function<SparseArray<Object>, Object> lg;
    public Map<Integer, AdDownloadModel.Builder> l = new ConcurrentHashMap();
    public Map<Integer, AdDownloadModel> k = new ConcurrentHashMap();
    public Map<Integer, AdDownloadController.Builder> eb = new ConcurrentHashMap();
    public Map<Integer, AdDownloadController> re = new ConcurrentHashMap();
    public Map<Integer, AdDownloadEventConfig.Builder> mi = new ConcurrentHashMap();
    public Map<Integer, AdDownloadEventConfig> dm = new ConcurrentHashMap();

    private e(Context context) {
        this.ix = context;
    }

    private AdDownloadController co(int i) {
        return this.re.get(Integer.valueOf(i));
    }

    private OnItemClickListener dm(Object obj) {
        if (obj instanceof OnItemClickListener) {
            return (OnItemClickListener) obj;
        }
        return null;
    }

    private DownloadController eb(Object obj) {
        if (obj instanceof DownloadController) {
            return (DownloadController) obj;
        }
        return null;
    }

    private AdDownloadEventConfig eu(int i) {
        return this.dm.get(Integer.valueOf(i));
    }

    private Activity getActivity(Object obj) {
        if (obj instanceof Activity) {
            return (Activity) obj;
        }
        return null;
    }

    private int hu(int i) {
        AdDownloadController co = co(i);
        if (co == null) {
            return 0;
        }
        return co.getDownloadMode();
    }

    private Function<SparseArray<Object>, Object> ix() {
        Function<SparseArray<Object>, Object> function = this.lg;
        if (function != null) {
            return function;
        }
        if (!com.byazt.th.k.ix(z.k)) {
            return null;
        }
        this.lg = com.byazt.hv.dm.iy().re(3);
        HashMap hashMap = new HashMap();
        hashMap.put("n", com.byazt.hv.dm.iy().j());
        this.lg.apply(com.byazt.kz.k.st().st(159).st(Map.class).st(0, hashMap).ix());
        return this.lg;
    }

    private DownloadEventConfig k(Object obj) {
        if (obj instanceof DownloadEventConfig) {
            return (DownloadEventConfig) obj;
        }
        return null;
    }

    private static boolean l() {
        Field declaredField;
        try {
            try {
                declaredField = com.byazt.mk.k.class.getDeclaredField("ix");
                declaredField.setAccessible(true);
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            Field declaredField2 = com.byazt.mk.k.class.getDeclaredField("st");
            declaredField2.setAccessible(true);
            Object obj = declaredField2.get(null);
            if (obj instanceof Integer) {
                int intValue = ((Integer) obj).intValue();
                return intValue > 107000925 || (intValue <= 4061200 && intValue > 3000000);
            }
        }
        return declaredField.get(null) instanceof Integer;
    }

    private IDownloadButtonClickListener lg(Object obj) {
        if (obj instanceof IDownloadButtonClickListener) {
            return (IDownloadButtonClickListener) obj;
        }
        return null;
    }

    private DownloadMarketInterceptor mi(Object obj) {
        if (obj instanceof DownloadMarketInterceptor) {
            return (DownloadMarketInterceptor) obj;
        }
        return null;
    }

    private com.byazt.pll.st re(Object obj) {
        if (obj instanceof Function) {
            return new com.byazt.pll.st(obj);
        }
        return null;
    }

    private void rh(int i) {
        this.l.remove(Integer.valueOf(i));
        this.k.remove(Integer.valueOf(i));
        this.eb.remove(Integer.valueOf(i));
        this.re.remove(Integer.valueOf(i));
        this.mi.remove(Integer.valueOf(i));
        this.dm.remove(Integer.valueOf(i));
    }

    public static e st(Context context) {
        if (st == null) {
            synchronized (e.class) {
                try {
                    if (st == null) {
                        st = new e(context);
                    }
                } finally {
                }
            }
        }
        return st;
    }

    private int wd(int i) {
        return i + 1;
    }

    private AdDownloadModel.Builder yi(int i) {
        return this.l.get(Integer.valueOf(i));
    }

    private AdDownloadModel zh(int i) {
        return this.k.get(Integer.valueOf(i));
    }

    public String a(int i) {
        AdDownloadModel zh = zh(i);
        return zh == null ? "" : zh.getFilePath();
    }

    public String aa(int i) {
        AdDownloadModel zh = zh(i);
        return zh == null ? "" : zh.getPackageName();
    }

    public JSONObject ab(int i) {
        AdDownloadEventConfig eu = eu(i);
        if (eu == null) {
            return null;
        }
        return eu.getExtraJson();
    }

    public void an(int i) {
        AdDownloadModel zh = zh(i);
        if (zh == null) {
            return;
        }
        zh.forceWifi();
    }

    @Override // com.byazt.ls.k
    public <T> T applyFunction(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        return i == -99999986 ? (T) st().sparseArray() : (T) call(i, pluginValueSet, cls);
    }

    public int au(int i) {
        AdDownloadModel zh = zh(i);
        if (zh == null) {
            return 0;
        }
        return zh.getVersionCode();
    }

    public boolean ax(int i) {
        AdDownloadController co = co(i);
        if (co == null) {
            return false;
        }
        return co.enableAH();
    }

    public boolean b(int i) {
        AdDownloadModel zh = zh(i);
        if (zh == null) {
            return false;
        }
        return zh.isInExternalPublicDir();
    }

    public String by(int i) {
        AdDownloadModel zh = zh(i);
        return zh == null ? "" : zh.getDownloadUrl();
    }

    public String c(int i) {
        AdDownloadEventConfig eu = eu(i);
        return eu == null ? "" : eu.getStorageDenyLabel();
    }

    public boolean ca(int i) {
        AdDownloadModel zh = zh(i);
        if (zh == null) {
            return true;
        }
        return zh.enablePause();
    }

    public <T> T call(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        if (i != 20) {
            return (T) st(cls, i, (pluginValueSet == null || pluginValueSet.objectValue(0, Map.class) == null) ? new HashMap<>() : (Map) pluginValueSet.objectValue(0, Map.class));
        }
        st((Bundle) pluginValueSet.objectValue(0, Bundle.class));
        return null;
    }

    public boolean d(int i) {
        AdDownloadModel zh = zh(i);
        if (zh == null) {
            return true;
        }
        return zh.isAd();
    }

    public String ds(int i) {
        AdDownloadModel zh = zh(i);
        return zh == null ? "" : zh.getVersionName();
    }

    public Object dw(int i) {
        AdDownloadEventConfig eu = eu(i);
        if (eu == null) {
            return null;
        }
        return eu.getExtraEventObject();
    }

    public boolean e(int i) {
        AdDownloadController co = co(i);
        if (co == null) {
            return false;
        }
        return co.enableOppoAutoDownload();
    }

    public boolean ek(int i) {
        AdDownloadController co = co(i);
        if (co == null) {
            return false;
        }
        return co.enableAM();
    }

    public boolean el(int i) {
        AdDownloadModel zh = zh(i);
        if (zh == null) {
            return false;
        }
        return zh.distinctDir();
    }

    public String ez(int i) {
        AdDownloadModel zh = zh(i);
        return zh == null ? "" : zh.getStartToast();
    }

    public String f(int i) {
        AdDownloadEventConfig eu = eu(i);
        return eu == null ? "" : eu.getClickButtonTag();
    }

    public String g(int i) {
        AdDownloadEventConfig eu = eu(i);
        return eu == null ? "" : eu.getClickLabel();
    }

    public int gh(int i) {
        AdDownloadModel zh = zh(i);
        if (zh == null) {
            return 2;
        }
        return zh.getExecutorGroup();
    }

    public int gi(int i) {
        AdDownloadEventConfig eu = eu(i);
        if (eu == null) {
            return 0;
        }
        return eu.getDownloadScene();
    }

    public boolean gu(int i) {
        AdDownloadModel zh = zh(i);
        if (zh == null) {
            return true;
        }
        return zh.isShowToast();
    }

    public String i(int i) {
        AdDownloadEventConfig eu = eu(i);
        return eu == null ? "" : eu.getClickPauseLabel();
    }

    public String id(int i) {
        AdDownloadModel zh = zh(i);
        return zh == null ? "" : zh.getStartToast();
    }

    public String iy(int i) {
        AdDownloadEventConfig eu = eu(i);
        return eu == null ? "" : eu.getRefer();
    }

    public List<String> j(int i) {
        AdDownloadModel zh = zh(i);
        if (zh == null) {
            return null;
        }
        return zh.getBackupUrls();
    }

    public String ja(int i) {
        AdDownloadModel zh = zh(i);
        return zh == null ? "" : zh.getFileName();
    }

    public String jf(int i) {
        AdDownloadEventConfig eu = eu(i);
        return eu == null ? "" : eu.getClickStartLabel();
    }

    public int jn(int i) {
        AdDownloadModel zh = zh(i);
        if (zh == null) {
            return 1;
        }
        return zh.getFunnelType();
    }

    public boolean jz(int i) {
        AdDownloadModel zh = zh(i);
        if (zh == null) {
            return false;
        }
        return zh.isInExternalPublicDir();
    }

    public Object m(int i) {
        AdDownloadController co = co(i);
        if (co == null) {
            return null;
        }
        return co.getExtraObject();
    }

    public long mp(int i) {
        AdDownloadModel zh = zh(i);
        if (zh == null) {
            return 0L;
        }
        return zh.getId();
    }

    public String n(int i) {
        AdDownloadModel zh = zh(i);
        return zh == null ? "" : zh.getAppIcon();
    }

    public JSONObject nh(int i) {
        AdDownloadModel zh = zh(i);
        if (zh == null) {
            return null;
        }
        return zh.getDownloadSettings();
    }

    public String o(int i) {
        AdDownloadModel zh = zh(i);
        return zh == null ? "" : zh.getLogExtra();
    }

    public boolean oj(int i) {
        AdDownloadModel zh = zh(i);
        if (zh == null) {
            return false;
        }
        return zh.isNeedWifi();
    }

    public List<String> oy(int i) {
        AdDownloadModel zh = zh(i);
        if (zh == null) {
            return null;
        }
        return zh.getClickTrackUrl();
    }

    public String p(int i) {
        AdDownloadEventConfig eu = eu(i);
        return eu == null ? "" : eu.getClickPauseLabel();
    }

    public boolean px(int i) {
        AdDownloadModel zh = zh(i);
        if (zh == null) {
            return false;
        }
        return zh.needIndependentProcess();
    }

    public String q(int i) {
        AdDownloadEventConfig eu = eu(i);
        return eu == null ? "" : eu.getClickItemTag();
    }

    public boolean qj(int i) {
        AdDownloadEventConfig eu = eu(i);
        if (eu == null) {
            return true;
        }
        return eu.isEnableClickEvent();
    }

    public JSONObject qm(int i) {
        AdDownloadModel zh = zh(i);
        if (zh == null) {
            return null;
        }
        return zh.getExtra();
    }

    public boolean rt(int i) {
        AdDownloadModel zh = zh(i);
        if (zh == null) {
            return true;
        }
        return zh.isShowNotification();
    }

    public void s(int i) {
        AdDownloadModel zh = zh(i);
        if (zh == null) {
            return;
        }
        zh.forceHideToast();
    }

    public boolean sl(int i) {
        AdDownloadController co = co(i);
        if (co == null) {
            return false;
        }
        return co.isAutoDownloadOnCardShow();
    }

    public void sp(int i) {
        AdDownloadModel zh = zh(i);
        if (zh == null) {
            return;
        }
        zh.forceHideNotification();
    }

    public boolean t(int i) {
        AdDownloadController co = co(i);
        if (co == null) {
            return false;
        }
        return co.enableNewActivity();
    }

    public DeepLink tf(int i) {
        AdDownloadModel zh = zh(i);
        if (zh == null) {
            return null;
        }
        return zh.getDeepLink();
    }

    public String tp(int i) {
        AdDownloadModel zh = zh(i);
        return zh == null ? "" : zh.getMimeType();
    }

    public String uh(int i) {
        AdDownloadModel zh = zh(i);
        return zh == null ? "" : zh.getName();
    }

    public boolean uj(int i) {
        AdDownloadModel zh = zh(i);
        return zh == null ? com.byazt.lfu.ix.st(com.byazt.ytr.st.st(nh(i)), tp(i)) : zh.shouldDownloadWithPatchApply();
    }

    public long ut(int i) {
        AdDownloadModel zh = zh(i);
        if (zh == null) {
            return 0L;
        }
        return zh.getExtraValue();
    }

    public boolean v(int i) {
        AdDownloadController co = co(i);
        if (co == null) {
            return false;
        }
        return co.enableShowComplianceDialog();
    }

    public long vr(int i) {
        AdDownloadModel zh = zh(i);
        if (zh == null) {
            return 0L;
        }
        return zh.getExpectFileLength();
    }

    public boolean vu(int i) {
        AdDownloadModel zh = zh(i);
        if (zh == null) {
            return false;
        }
        return zh.autoInstallWithoutNotification();
    }

    public int vz(int i) {
        AdDownloadModel zh = zh(i);
        if (zh == null) {
            return 0;
        }
        return zh.getModelType();
    }

    public boolean w(int i) {
        AdDownloadModel zh = zh(i);
        if (zh == null) {
            return true;
        }
        return zh.isAutoInstall();
    }

    public com.byazt.lkz.k wg(int i) {
        AdDownloadModel zh = zh(i);
        if (zh == null) {
            return null;
        }
        return zh.getQuickAppModel();
    }

    public JSONObject wy(int i) {
        AdDownloadEventConfig eu = eu(i);
        if (eu == null) {
            return null;
        }
        return eu.getParamsJson();
    }

    public String x(int i) {
        AdDownloadEventConfig eu = eu(i);
        return eu == null ? "" : eu.getClickInstallLabel();
    }

    public String y(int i) {
        AdDownloadModel zh = zh(i);
        return zh == null ? "" : zh.getMd5();
    }

    public String yq(int i) {
        AdDownloadModel zh = zh(i);
        return zh == null ? "" : zh.getNotificationJumpUrl();
    }

    public boolean z(int i) {
        AdDownloadEventConfig eu = eu(i);
        if (eu == null) {
            return false;
        }
        return eu.isEnableV3Event();
    }

    public Map<String, String> zw(int i) {
        AdDownloadModel zh = zh(i);
        if (zh == null) {
            return null;
        }
        return zh.getHeaders();
    }

    private void eb(int i, Map<String, Object> map) {
        if (map == null || map.size() <= 0) {
            return;
        }
        String str = (String) map.get("clickButtonTag");
        String str2 = (String) map.get("clickItemTag");
        String str3 = (String) map.get("clickLabel");
        int intValue = ((Integer) map.get("downloadScene")).intValue();
        String str4 = (String) map.get("refer");
        JSONObject jSONObject = (JSONObject) map.get("extraJson");
        JSONObject jSONObject2 = (JSONObject) map.get("paramsJson");
        String str5 = (String) map.get("clickStartLabel");
        String str6 = (String) map.get("clickContinueLabel");
        String str7 = (String) map.get("clickPauseLabel");
        String str8 = (String) map.get("storageDenyLabel");
        String str9 = (String) map.get("clickInstallLabel");
        boolean booleanValue = ((Boolean) map.get("isEnableClickEvent")).booleanValue();
        boolean booleanValue2 = ((Boolean) map.get("isEnableV3Event")).booleanValue();
        JSONObject jSONObject3 = (JSONObject) map.get("extraEventObject");
        AdDownloadEventConfig.Builder paramsJson = new AdDownloadEventConfig.Builder().setClickButtonTag(str).setClickItemTag(str2).setClickLabel(str3).setClickStartLabel(str5).setClickContinueLabel(str6).setClickPauseLabel(str7).setStorageDenyLabel(str8).setClickInstallLabel(str9).setIsEnableClickEvent(booleanValue).setDownloadScene(intValue).setIsEnableV3Event(booleanValue2).setRefer(str4).setExtraJson(jSONObject).setParamsJson(jSONObject2);
        this.mi.put(Integer.valueOf(i), paramsJson);
        if (jSONObject3 != null) {
            paramsJson.setExtraEventObject(jSONObject3);
        }
        this.dm.put(Integer.valueOf(i), paramsJson.build());
    }

    private void k(int i, Map<String, Object> map) {
        if (map == null || map.size() <= 0) {
            return;
        }
        String str = (String) map.get("clickButtonTag");
        String str2 = (String) map.get("clickItemTag");
        String str3 = (String) map.get("clickStartLabel");
        String str4 = (String) map.get("clickContinueLabel");
        String str5 = (String) map.get("clickPauseLabel");
        String str6 = (String) map.get("storageDenyLabel");
        String str7 = (String) map.get("clickInstallLabel");
        boolean booleanValue = ((Boolean) map.get("isEnableClickEvent")).booleanValue();
        boolean booleanValue2 = ((Boolean) map.get("isEnableV3Event")).booleanValue();
        JSONObject jSONObject = (JSONObject) map.get("extraEventObject");
        AdDownloadEventConfig.Builder isEnableV3Event = new AdDownloadEventConfig.Builder().setClickButtonTag(str).setClickItemTag(str2).setClickStartLabel(str3).setClickContinueLabel(str4).setClickPauseLabel(str5).setStorageDenyLabel(str6).setClickInstallLabel(str7).setIsEnableClickEvent(booleanValue).setIsEnableV3Event(booleanValue2);
        this.mi.put(Integer.valueOf(i), isEnableV3Event);
        if (jSONObject != null) {
            isEnableV3Event.setExtraEventObject(jSONObject);
        }
        this.dm.put(Integer.valueOf(i), isEnableV3Event.build());
    }

    private void re(int i, int i2) {
        AdDownloadController co = co(i);
        if (co == null) {
            return;
        }
        co.setDownloadMode(i2);
    }

    public AdDownloadModel ax(int i, String str) {
        AdDownloadModel zh = zh(i);
        if (zh == null) {
            return null;
        }
        return zh.setMimeType(str);
    }

    public int dm(int i) {
        AdDownloadController co = co(i);
        if (co == null) {
            return 0;
        }
        return co.getInterceptFlag();
    }

    public AdDownloadModel e(int i, String str) {
        AdDownloadModel zh = zh(i);
        if (zh == null) {
            return null;
        }
        return zh.setFileName(str);
    }

    public AdDownloadModel ek(int i, String str) {
        AdDownloadModel zh = zh(i);
        if (zh == null) {
            return null;
        }
        return zh.setFilePath(str);
    }

    public JSONObject lg(int i) {
        AdDownloadController co = co(i);
        if (co == null) {
            return null;
        }
        return co.getExtraJson();
    }

    public AdDownloadModel m(int i, String str) {
        AdDownloadModel zh = zh(i);
        if (zh == null) {
            return null;
        }
        return zh.setPackageName(str);
    }

    public boolean mi(int i) {
        AdDownloadController co = co(i);
        if (co == null) {
            return false;
        }
        return co.shouldUseNewWebView();
    }

    public AdDownloadModel sl(int i, String str) {
        AdDownloadModel zh = zh(i);
        if (zh == null) {
            return null;
        }
        return zh.setDownloadUrl(str);
    }

    public AdDownloadModel t(int i, String str) {
        AdDownloadModel zh = zh(i);
        if (zh == null) {
            return null;
        }
        return zh.setNotificationJumpUrl(str);
    }

    public AdDownloadModel v(int i, String str) {
        AdDownloadModel zh = zh(i);
        if (zh == null) {
            return null;
        }
        return zh.setAppIcon(str);
    }

    public AdDownloadModel iy(int i, String str) {
        AdDownloadModel zh = zh(i);
        if (zh == null) {
            return null;
        }
        return zh.setVersionName(str);
    }

    public void dm(int i, String str) {
        AdDownloadModel zh = zh(i);
        if (zh == null) {
            return;
        }
        zh.setSdkMonitorScene(str);
    }

    public AdDownloadModel lg(int i, String str) {
        AdDownloadModel zh = zh(i);
        if (zh == null) {
            return null;
        }
        return zh.setLogExtra(str);
    }

    public void mi(int i, String str) {
        AdDownloadModel zh = zh(i);
        if (zh == null) {
            return;
        }
        zh.setStartToast(str);
    }

    public int re(int i) {
        AdDownloadController co = co(i);
        if (co == null) {
            return 1;
        }
        return co.getDowloadChunkCount();
    }

    private void re(int i, Map<String, Object> map) {
        if (map == null || map.size() <= 0) {
            return;
        }
        long longValue = ((Long) map.get("expectFileLength")).longValue();
        String str = (String) map.get("md5");
        long longValue2 = ((Long) map.get("extraValue")).longValue();
        boolean booleanValue = ((Boolean) map.get("isAd")).booleanValue();
        int intValue = ((Integer) map.get("modelType")).intValue();
        List<String> list = (List) map.get("clickTrackUrl");
        List<String> list2 = (List) map.get("backupUrls");
        String str2 = (String) map.get("notificationJumpUrl");
        String str3 = (String) map.get("mimeType");
        Map<String, String> map2 = (Map) map.get("headers");
        boolean booleanValue2 = ((Boolean) map.get("isShowToast")).booleanValue();
        boolean booleanValue3 = ((Boolean) map.get("needWifi")).booleanValue();
        String str4 = (String) map.get("fileName");
        int intValue2 = ((Integer) map.get(ba.aX)).intValue();
        String str5 = (String) map.get(CacheDataUtils.DEVICE_KEY_VERSION_NAME);
        String str6 = (String) map.get("quickAppModelOpenUrl");
        com.byazt.lkz.k st2 = new k.st().st(str6).ix((String) map.get("quickAppModelExtraData")).st();
        int intValue3 = ((Integer) map.get("executorGroup")).intValue();
        String str7 = (String) map.get("startToast");
        String str8 = (String) map.get("sdkMonitorScene");
        boolean booleanValue4 = ((Boolean) map.get("autoInstall")).booleanValue();
        boolean booleanValue5 = ((Boolean) map.get("distinctDir")).booleanValue();
        boolean booleanValue6 = ((Boolean) map.get("enablePause")).booleanValue();
        long longValue3 = ((Long) map.get("id")).longValue();
        String str9 = (String) map.get("appIcon");
        boolean booleanValue7 = ((Boolean) map.get("isShowNotification")).booleanValue();
        boolean booleanValue8 = ((Boolean) map.get("isAutoInstallWithoutNotification")).booleanValue();
        String str10 = (String) map.get("logExtra");
        JSONObject jSONObject = (JSONObject) map.get("extraJson");
        JSONObject jSONObject2 = (JSONObject) map.get("downloadSettings");
        String str11 = (String) map.get("filePath");
        String str12 = (String) map.get("downloadUrl");
        String str13 = (String) map.get("appName");
        String str14 = (String) map.get(CommonConstant.ReqAccessTokenParam.PACKAGE_NAME);
        boolean booleanValue9 = ((Boolean) map.get("isNeedIndependentProcess")).booleanValue();
        String str15 = (String) map.get("openUrl");
        String str16 = (String) map.get("webTitle");
        String str17 = (String) map.get("webUrl");
        AdDownloadModel.Builder fileUriProvider = new AdDownloadModel.Builder().setExpectFileLength(longValue).setMd5(str).setId(longValue3).setExtraValue(longValue2).setIsAd(booleanValue).setModelType(intValue).setLogExtra(str10).setAppIcon(str9).setBackupUrls(list2).setNotificationJumpUrl(str2).setClickTrackUrl(list).setMimeType(str3).setHeaders(map2).setIsShowToast(booleanValue2).setIsShowNotification(booleanValue7).setNeedWifi(booleanValue3).setFileName(str4).setVersionCode(intValue2).setVersionName(str5).setQuickAppModel(st2).setAutoInstallWithoutNotification(booleanValue8).setExecutorGroup(intValue3).setStartToast(str7).setSdkMonitorScene(str8).setAutoInstall(booleanValue4).setDistinctDir(booleanValue5).setEnablePause(booleanValue6).setExtra(jSONObject).setFileUriProvider(new IDownloadFileUriProvider() { // from class: com.byazt.tn.e.2
            @Override // com.byazt.bgw.IDownloadFileUriProvider
            public Uri getUriForFile(String str18, String str19) {
                return e.this.st(str18, str19);
            }
        });
        if (jSONObject2 != null) {
            fileUriProvider.setDownloadSettings(jSONObject2);
        }
        if (!TextUtils.isEmpty(str11)) {
            fileUriProvider.setFilePath(str11);
        }
        if (!TextUtils.isEmpty(str12)) {
            fileUriProvider.setDownloadUrl(str12);
        }
        if (!TextUtils.isEmpty(str13)) {
            fileUriProvider.setAppName(str13);
        }
        if (!TextUtils.isEmpty(str14)) {
            fileUriProvider.setPackageName(str14);
        }
        fileUriProvider.setNeedIndependentProcess(booleanValue9);
        fileUriProvider.setDeepLink(st(longValue3, str15, str16, str17));
        this.l.put(Integer.valueOf(i), fileUriProvider);
        this.k.put(Integer.valueOf(i), fileUriProvider.build());
    }

    public AdDownloadModel dm(int i, boolean z) {
        AdDownloadModel zh = zh(i);
        if (zh == null) {
            return null;
        }
        return zh.setNeedIndependentProcess(z);
    }

    public AdDownloadModel lg(int i, boolean z) {
        AdDownloadModel zh = zh(i);
        if (zh == null) {
            return null;
        }
        return zh.setAutoInstallWithoutNotification(z);
    }

    public AdDownloadModel mi(int i, boolean z) {
        AdDownloadModel zh = zh(i);
        if (zh == null) {
            return null;
        }
        return zh.setIsShowNotification(z);
    }

    public <T> T st(Class<T> cls, int i, Map<String, Object> map) {
        Object obj = map.get("hashCode");
        int intValue = obj instanceof Integer ? ((Integer) obj).intValue() : 0;
        DownloadModel zh = zh(intValue);
        switch (i) {
            case 3:
                ek.st(((Integer) map.get("hid")).intValue());
                break;
            case 4:
                ek.ix().st(zh == null ? (String) map.get("downloadUrl") : zh.getDownloadUrl(), intValue);
                rh(intValue);
                break;
            case 5:
                if (zh == null) {
                    zh = l(map.get("downloadModel"));
                }
                ek.ix().st(this.ix, intValue, ix(map.get("downloadStatusChangeListener")), zh);
                break;
            case 6:
                break;
            case 7:
                ek.l();
                break;
            case 8:
                ek.ix().st(zh == null ? (String) map.get("downloadUrl") : zh.getDownloadUrl(), ((Boolean) map.get("force")).booleanValue());
                break;
            case 9:
                ek.st(((Integer) map.get("hid")).intValue(), (l.st) map.get("onEventLogHandler"));
                break;
            case 10:
                ek.st((String) map.get("downloadPath"));
                break;
            case 12:
                Uri uri = (Uri) map.get(ContentProviderManager.PROVIDER_URI);
                if (zh == null) {
                    zh = l(map.get("downloadModel"));
                }
                DownloadModel downloadModel = zh;
                DownloadEventConfig eu = eu(intValue);
                if (eu == null) {
                    eu = k(map.get("downloadEventConfig"));
                }
                DownloadEventConfig downloadEventConfig = eu;
                DownloadController co = co(intValue);
                if (co == null) {
                    co = eb(map.get("downloadController"));
                }
                DownloadController downloadController = co;
                IDownloadButtonClickListener lg = lg(map.get("downloadButtonClickListener"));
                if (!st(lg)) {
                    break;
                } else {
                    break;
                }
            case 13:
                boolean booleanValue = ((Boolean) map.get("isDisableDialog")).booleanValue();
                String str = (String) map.get("userAgent");
                if (zh == null) {
                    zh = l(map.get("downloadModel"));
                }
                DownloadModel downloadModel2 = zh;
                DownloadEventConfig eu2 = eu(intValue);
                if (eu2 == null) {
                    eu2 = k(map.get("downloadEventConfig"));
                }
                DownloadEventConfig downloadEventConfig2 = eu2;
                DownloadController co2 = co(intValue);
                if (co2 == null) {
                    co2 = eb(map.get("downloadController"));
                }
                DownloadController downloadController2 = co2;
                DownloadStatusChangeListener ix = ix(map.get("downloadStatusChangeListener"));
                IDownloadButtonClickListener lg2 = lg(map.get("downloadButtonClickListener"));
                if (st(lg2)) {
                    ek.ix().eb().st(this.ix, str, booleanValue, downloadModel2, downloadEventConfig2, downloadController2, ix, intValue, lg2);
                    break;
                } else {
                    ek.ix().eb().st(this.ix, str, booleanValue, downloadModel2, downloadEventConfig2, downloadController2, ix, intValue);
                    break;
                }
            case 14:
                break;
            case 16:
                String downloadUrl = zh == null ? (String) map.get("downloadUrl") : zh.getDownloadUrl();
                long longValue = zh == null ? ((Long) map.get("id")).longValue() : zh.getId();
                int intValue2 = ((Integer) map.get("action_type_button")).intValue();
                DownloadEventConfig eu3 = eu(intValue);
                if (eu3 == null) {
                    eu3 = k(map.get("downloadEventConfig"));
                }
                DownloadEventConfig downloadEventConfig3 = eu3;
                AdDownloadController co3 = co(intValue);
                ek.ix().st(downloadUrl, longValue, intValue2, downloadEventConfig3, co3 == null ? eb(map.get("downloadController")) : co3);
                break;
            case 17:
                String downloadUrl2 = zh == null ? (String) map.get("downloadUrl") : zh.getDownloadUrl();
                long longValue2 = ((Long) map.get("id")).longValue();
                int intValue3 = ((Integer) map.get("action_type_button")).intValue();
                DownloadEventConfig eu4 = eu(intValue);
                if (eu4 == null) {
                    eu4 = k(map.get("downloadEventConfig"));
                }
                DownloadEventConfig downloadEventConfig4 = eu4;
                DownloadController co4 = co(intValue);
                if (co4 == null) {
                    co4 = eb(map.get("downloadController"));
                }
                ek.ix().st(downloadUrl2, longValue2, intValue3, downloadEventConfig4, co4, dm(map.get("itemClickListener")), lg(map.get("downloadButtonClickListener")));
                break;
            case 18:
                T t = (T) Boolean.valueOf(ek.ix().eb().st(zh == null ? ((Long) map.get("id")).longValue() : zh.getId(), intValue));
                rh(intValue);
                break;
            case 19:
                break;
            case 23:
                if (((Boolean) map.get("mateIsEmpty")).booleanValue()) {
                    AdDownloadModel.Builder builder = new AdDownloadModel.Builder();
                    this.l.put(Integer.valueOf(intValue), builder);
                    this.k.put(Integer.valueOf(intValue), builder.build());
                    break;
                } else {
                    ix(intValue, map);
                    break;
                }
            case 24:
                st(intValue, (String) map.get("appIcon"), (String) map.get("appName"), (String) map.get(CommonConstant.ReqAccessTokenParam.PACKAGE_NAME));
                break;
            case 25:
                st(intValue, ((Integer) map.get("autoOpen")).intValue(), ((Integer) map.get("downloadMode")).intValue(), ((Boolean) map.get("isHaveDownloadSdkConfig")).booleanValue(), ((Boolean) map.get("isEnableAH")).booleanValue(), ((Boolean) map.get("isEnableAM")).booleanValue());
                break;
            case 26:
                re(intValue, ((Integer) map.get("downloadMode")).intValue());
                break;
            case 28:
                st(intValue, ((Boolean) map.get("isEnableOppoAutoDownload")).booleanValue(), mi(map.get("downloadMarketInterceptor")));
                break;
            case 29:
                k(intValue, map);
                break;
            case 30:
                ix(intValue, ((Integer) map.get("downloadScene")).intValue());
                break;
            case 31:
                eb(intValue, ((Boolean) map.get("isShowToast")).booleanValue());
                break;
            case 32:
                l(intValue, map);
                break;
            case 44:
                st(intValue, ((Integer) map.get("linkMode")).intValue());
                break;
            case 46:
                st(intValue, ((Boolean) map.get("enableShowComplianceDialog")).booleanValue());
                break;
            case 49:
                ix(intValue, ((Boolean) map.get("isAutoDownloadOnCardShow")).booleanValue());
                break;
            case 50:
                l(intValue, ((Boolean) map.get("enableNewActivity")).booleanValue());
                break;
            case 53:
                st(intValue, map.get("extraObject"));
                break;
            case 54:
                st(intValue, (JSONObject) map.get("extraJson"));
                break;
            case 56:
                eb(intValue, map);
                break;
            case 72:
                ix(intValue, map.get("extraEventObject"));
                break;
            case 73:
                st(intValue, (String) map.get("clickButtonTag"));
                break;
            case 74:
                ix(intValue, (JSONObject) map.get("eventConfigExtraJson"));
                break;
            case 75:
                l(intValue, (JSONObject) map.get("paramsJson"));
                break;
            case 76:
                ix(intValue, (String) map.get("clickItemTag"));
                break;
            case 78:
                l(intValue, (String) map.get("refer"));
                break;
            case 79:
                k(intValue, (String) map.get("quickAppEventTag"));
                break;
            case 80:
                re(intValue, map);
                break;
            case 98:
                an(intValue);
                break;
            case 100:
                s(intValue);
                break;
            case 101:
                sp(intValue);
                break;
            case TbsListener.ErrorCode.DOWNLOAD_RETRYTIMES302_EXCEED /* 123 */:
                eb(intValue, (String) map.get("md5"));
                break;
            case TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY /* 124 */:
                st(intValue, ((Long) map.get("expectFileLength")).longValue());
                break;
            case TbsListener.ErrorCode.DOWNLOAD_THROWABLE /* 125 */:
                k(intValue, ((Boolean) map.get("needWifi")).booleanValue());
                break;
            case 127:
                ix(intValue, ((Long) map.get("extraValue")).longValue());
                break;
            case 128:
                re(intValue, (String) map.get("appName"));
                break;
            case 129:
                k(intValue, (JSONObject) map.get("extraJson"));
                break;
            case 130:
                mi(intValue, (String) map.get("startToast"));
                break;
            case 131:
                dm(intValue, (String) map.get("sdkMonitorScene"));
                break;
            case 132:
                l(intValue, ((Long) map.get("id")).longValue());
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_ACCURATE_START /* 133 */:
                re(intValue, ((Boolean) map.get("isAd")).booleanValue());
                break;
            case 134:
                l(intValue, ((Integer) map.get("modelType")).intValue());
                break;
            case 135:
                lg(intValue, (String) map.get("logExtra"));
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_DECLARE_LENGTH /* 136 */:
                m(intValue, (String) map.get(CommonConstant.ReqAccessTokenParam.PACKAGE_NAME));
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME /* 137 */:
                v(intValue, (String) map.get("appIcon"));
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_DEVICE /* 139 */:
                st(intValue, (List<String>) map.get("clickTrackUrl"));
                break;
            case 140:
                sl(intValue, (String) map.get("downloadUrl"));
                break;
            case 141:
                ix(intValue, (List<String>) map.get("backupUrls"));
                break;
            case 142:
                t(intValue, (String) map.get("notificationJumpUrl"));
                break;
            case 143:
                ax(intValue, (String) map.get("mimeType"));
                break;
            case 144:
                st(intValue, (Map<String, String>) map.get("headers"));
                break;
            case 145:
                mi(intValue, ((Boolean) map.get("isShowNotification")).booleanValue());
                break;
            case 146:
                ek(intValue, (String) map.get("filePath"));
                break;
            case 147:
                e(intValue, (String) map.get("fileName"));
                break;
            case 148:
                dm(intValue, ((Boolean) map.get("isNeedIndependentProcess")).booleanValue());
                break;
            case 149:
                k(intValue, ((Integer) map.get(ba.aX)).intValue());
                break;
            case 150:
                iy(intValue, (String) map.get(CacheDataUtils.DEVICE_KEY_VERSION_NAME));
                break;
            case 151:
                st(intValue, new k.st().st((String) map.get("quickAppModelOpenUrl")).ix((String) map.get("quickAppModelExtraData")).st());
                break;
            case 152:
                lg(intValue, ((Boolean) map.get("isAutoInstallWithoutNotification")).booleanValue());
                break;
            case 153:
                eb(intValue, ((Integer) map.get("funnelType")).intValue());
                break;
            case 154:
                st(intValue, mi(map.get("downloadMarketInterceptor")));
                break;
            case 157:
                Object obj2 = map.get("s");
                if (obj2 instanceof Service) {
                    com.byazt.juy.l.st((Context) obj2);
                    break;
                }
                break;
            case 158:
                Object obj3 = map.get("i");
                map.get("c");
                if (obj3 instanceof Intent) {
                    Intent intent = (Intent) obj3;
                    if (TextUtils.equals(intent.getAction(), "com.csj.install")) {
                        st(intent);
                        break;
                    } else {
                        intent.setComponent(new ComponentName(com.byazt.juy.l.zw(), (Class<?>) DownloadHandlerService.class));
                        com.byazt.juy.l.zw().startService(intent);
                        break;
                    }
                }
                break;
            case 160:
                st(map);
                break;
            case 162:
                Object obj4 = map.get(br.f.s);
                if (obj4 instanceof com.byazt.pll.ix) {
                    ek.st((com.byazt.pll.ix) obj4);
                    break;
                }
                break;
        }
        return null;
    }

    private DownloadModel l(Object obj) {
        if (obj instanceof DownloadModel) {
            return (DownloadModel) obj;
        }
        return null;
    }

    private DownloadStatusChangeListener ix(Object obj) {
        if (obj instanceof DownloadStatusChangeListener) {
            return (DownloadStatusChangeListener) obj;
        }
        return null;
    }

    private void l(int i, Map<String, Object> map) {
        if (map == null || map.size() <= 0) {
            return;
        }
        int intValue = ((Integer) map.get("linkMode")).intValue();
        int intValue2 = ((Integer) map.get("downloadMode")).intValue();
        boolean booleanValue = ((Boolean) map.get("isEnableBackDialog")).booleanValue();
        boolean booleanValue2 = ((Boolean) map.get("isAddToDownloadManage")).booleanValue();
        map.get("extraOperation");
        boolean booleanValue3 = ((Boolean) map.get("shouldUseNewWebView")).booleanValue();
        int intValue3 = ((Integer) map.get("interceptFlag")).intValue();
        JSONObject jSONObject = (JSONObject) map.get("extraJson");
        Object obj = map.get("extraObject");
        boolean booleanValue4 = ((Boolean) map.get("enableShowComplianceDialog")).booleanValue();
        boolean booleanValue5 = ((Boolean) map.get("isAutoDownloadOnCardShow")).booleanValue();
        boolean booleanValue6 = ((Boolean) map.get("enableNewActivity")).booleanValue();
        boolean booleanValue7 = ((Boolean) map.get("isEnableAH")).booleanValue();
        boolean booleanValue8 = ((Boolean) map.get("isEnableAM")).booleanValue();
        AdDownloadController.Builder enableOppoAutoDownload = new AdDownloadController.Builder().setLinkMode(intValue).setDownloadMode(intValue2).setIsEnableBackDialog(booleanValue).setIsAddToDownloadManage(booleanValue2).setShouldUseNewWebView(booleanValue3).setInterceptFlag(intValue3).setExtraJson(jSONObject).setExtraObject(obj).setEnableShowComplianceDialog(booleanValue4).setIsAutoDownloadOnCardShow(booleanValue5).setEnableNewActivity(booleanValue6).setEnableAH(booleanValue7).setEnableAM(booleanValue8).setEnableOppoAutoDownload(((Boolean) map.get("isEnableOppoAutoDownload")).booleanValue());
        this.eb.put(Integer.valueOf(i), enableOppoAutoDownload);
        this.re.put(Integer.valueOf(i), enableOppoAutoDownload.build());
    }

    private void ix(int i, Map<String, Object> map) {
        if (map == null || map.size() <= 0) {
            return;
        }
        AdDownloadModel.Builder st2 = st(((Long) map.get("id")).longValue(), (String) map.get("appIcon"), ((Boolean) map.get("isShowNotification")).booleanValue(), ((Boolean) map.get("isAutoInstallWithoutNotification")).booleanValue(), (String) map.get("logExtra"), (JSONObject) map.get("extraJson"), (JSONObject) map.get("downloadSettings"), (String) map.get("filePath"), (String) map.get("downloadUrl"), (String) map.get("appName"), (String) map.get(CommonConstant.ReqAccessTokenParam.PACKAGE_NAME), ((Boolean) map.get("isNeedIndependentProcess")).booleanValue(), (String) map.get("openUrl"), (String) map.get("webTitle"), (String) map.get("webUrl"));
        this.l.put(Integer.valueOf(i), st2);
        this.k.put(Integer.valueOf(i), st2.build());
    }

    public Object k(int i) {
        AdDownloadController co = co(i);
        if (co == null) {
            return null;
        }
        return co.getExtraClickOperation();
    }

    public void k(int i, String str) {
        AdDownloadEventConfig eu = eu(i);
        if (eu == null) {
            return;
        }
        eu.setQuickAppEventTag(str);
    }

    public void k(int i, boolean z) {
        AdDownloadModel zh = zh(i);
        if (zh == null) {
            return;
        }
        zh.setNeedWifi(z);
    }

    public boolean ix(int i) {
        AdDownloadController co = co(i);
        if (co == null) {
            return false;
        }
        return co.isEnableBackDialog();
    }

    public void k(int i, JSONObject jSONObject) {
        AdDownloadModel zh = zh(i);
        if (zh == null) {
            return;
        }
        zh.setExtra(jSONObject);
    }

    public void ix(int i, boolean z) {
        AdDownloadController co = co(i);
        if (co == null) {
            return;
        }
        co.setIsAutoDownloadOnCardShow(z);
    }

    public AdDownloadModel k(int i, int i2) {
        AdDownloadModel zh = zh(i);
        if (zh == null) {
            return null;
        }
        return zh.setVersionCode(i2);
    }

    public boolean eb(int i) {
        AdDownloadController co = co(i);
        if (co == null) {
            return false;
        }
        return co.isEnableMultipleDownload();
    }

    public void ix(int i, Object obj) {
        AdDownloadEventConfig eu = eu(i);
        if (eu == null) {
            return;
        }
        eu.setExtraEventObject(obj);
    }

    public void eb(int i, String str) {
        AdDownloadModel zh = zh(i);
        if (zh == null) {
            return;
        }
        zh.setMd5(str);
    }

    public void ix(int i, JSONObject jSONObject) {
        AdDownloadEventConfig eu = eu(i);
        if (eu == null) {
            return;
        }
        eu.setExtraJson(jSONObject);
    }

    public void eb(int i, boolean z) {
        AdDownloadModel zh = zh(i);
        if (zh == null) {
            return;
        }
        zh.setIsShowToast(z);
    }

    public void ix(int i, String str) {
        AdDownloadEventConfig eu = eu(i);
        if (eu == null) {
            return;
        }
        eu.setClickItemTag(str);
    }

    public AdDownloadModel eb(int i, int i2) {
        AdDownloadModel zh = zh(i);
        if (zh == null) {
            return null;
        }
        return zh.setFunnelType(i2);
    }

    public void ix(int i, int i2) {
        AdDownloadEventConfig eu = eu(i);
        if (eu == null) {
            return;
        }
        eu.setDownloadScene(i2);
    }

    public void ix(int i, long j) {
        AdDownloadModel zh = zh(i);
        if (zh == null) {
            return;
        }
        zh.setExtraValue(j);
    }

    public boolean l(int i) {
        AdDownloadController co = co(i);
        if (co == null) {
            return false;
        }
        return co.isAddToDownloadManage();
    }

    public AdDownloadModel ix(int i, List<String> list) {
        AdDownloadModel zh = zh(i);
        if (zh == null) {
            return null;
        }
        return zh.setBackupUrls(list);
    }

    public void l(int i, boolean z) {
        AdDownloadController co = co(i);
        if (this.re == null) {
            return;
        }
        co.setEnableNewActivity(z);
    }

    public void l(int i, JSONObject jSONObject) {
        AdDownloadEventConfig eu = eu(i);
        if (eu == null) {
            return;
        }
        eu.setParamsJson(jSONObject);
    }

    public void l(int i, String str) {
        AdDownloadEventConfig eu = eu(i);
        if (eu == null) {
            return;
        }
        eu.setRefer(str);
    }

    public AdDownloadModel l(int i, long j) {
        AdDownloadModel zh = zh(i);
        if (zh == null) {
            return null;
        }
        return zh.setId(j);
    }

    public AdDownloadModel l(int i, int i2) {
        AdDownloadModel zh = zh(i);
        if (zh == null) {
            return null;
        }
        return zh.setModelType(i2);
    }

    public void re(int i, String str) {
        AdDownloadModel zh = zh(i);
        if (zh == null) {
            return;
        }
        zh.setAppName(str);
    }

    public AdDownloadModel re(int i, boolean z) {
        AdDownloadModel zh = zh(i);
        if (zh == null) {
            return null;
        }
        return zh.setIsAd(z);
    }

    private void st(Intent intent) {
        String str;
        intent.getAction();
        int intExtra = intent.getIntExtra("extra_click_download_ids", -1);
        intent.getIntExtra("extra_click_download_type", -1);
        intent.getStringExtra("extra_tag");
        String stringExtra = intent.getStringExtra("extra_value");
        String stringExtra2 = intent.getStringExtra("extra_log_extra");
        String stringExtra3 = intent.getStringExtra("extra_package_name");
        boolean st2 = uh.st(stringExtra3);
        NotificationManager notificationManager = (NotificationManager) this.ix.getSystemService("notification");
        com.byazt.uo.st stVar = new com.byazt.uo.st();
        stVar.mi(stringExtra);
        stVar.k(stringExtra2);
        stVar.l(stringExtra3);
        String str2 = "success";
        if (st2) {
            com.byazt.cvx.lg.st(stringExtra3);
            str = "open";
        } else {
            if (!com.byazt.hx.k.st(this.ix, intExtra)) {
                str2 = "failure";
            }
            str = ba.ah;
        }
        com.byazt.ln.eb.st("notification", stVar, str, "click_other", null, str2);
        notificationManager.cancel(wd(intExtra));
    }

    private void st(int i, DownloadMarketInterceptor downloadMarketInterceptor) {
        AdDownloadController co = co(i);
        if (co == null) {
            return;
        }
        co.setDownloadMarketInterceptor(downloadMarketInterceptor);
    }

    private static boolean st(IDownloadButtonClickListener iDownloadButtonClickListener) {
        if (iDownloadButtonClickListener == null) {
            return false;
        }
        if (TextUtils.equals("main", UMModuleRegister.INNER)) {
            return l();
        }
        return true;
    }

    public void st(Bundle bundle) {
        ek.st(this.ix);
        ix();
    }

    private AdDownloadModel.Builder st(long j, String str, boolean z, boolean z2, String str2, JSONObject jSONObject, JSONObject jSONObject2, String str3, String str4, String str5, String str6, boolean z3, String str7, String str8, String str9) {
        AdDownloadModel.Builder fileUriProvider = new AdDownloadModel.Builder().setAdId(j).setAppIcon(str).setIsShowNotification(z).setAutoInstallWithoutNotification(z2).setLogExtra(str2).setExtra(jSONObject).setDistinctDir(true).setIsAd(true).setFileUriProvider(new IDownloadFileUriProvider() { // from class: com.byazt.tn.e.1
            @Override // com.byazt.bgw.IDownloadFileUriProvider
            public Uri getUriForFile(String str10, String str11) {
                return e.this.st(str10, str11);
            }
        });
        if (jSONObject2 != null) {
            fileUriProvider.setDownloadSettings(jSONObject2);
        }
        if (!TextUtils.isEmpty(str3)) {
            fileUriProvider.setFilePath(str3);
        }
        if (!TextUtils.isEmpty(str4)) {
            fileUriProvider.setDownloadUrl(str4);
        }
        if (!TextUtils.isEmpty(str5)) {
            fileUriProvider.setAppName(str5);
        }
        if (!TextUtils.isEmpty(str6)) {
            fileUriProvider.setPackageName(str6);
        }
        fileUriProvider.setNeedIndependentProcess(z3);
        fileUriProvider.setDeepLink(st(j, str7, str8, str9));
        return fileUriProvider;
    }

    private void st(Map<String, Object> map) {
        Function<SparseArray<Object>, Object> ix = ix();
        if (ix == null) {
            com.byazt.hd.ax.k("xgc_dl", "false");
            return;
        }
        Map map2 = (Map) ix.apply(com.byazt.kz.k.st().st(161).st(Map.class).st(0, map).ix());
        if (map2 != null) {
            Notification notification = (Notification) map2.get("notification");
            NotificationManager notificationManager = (NotificationManager) jf.getContext().getSystemService("notification");
            Object obj = map.get("install_download_id");
            try {
                notificationManager.notify(wd(obj != null ? ((Integer) obj).intValue() : 0), notification);
            } catch (Exception e) {
                com.byazt.hd.ax.k("xgc_dl", "e:" + e.getMessage());
            }
        }
    }

    public Map<String, Object> st(Object obj) {
        HashMap hashMap = new HashMap();
        hashMap.put("params", obj);
        Function<SparseArray<Object>, Object> ix = ix();
        if (ix == null) {
            return null;
        }
        return (Map) ix.apply(com.byazt.kz.k.st().st(156).st(Map.class).st(0, hashMap).ix());
    }

    public Uri st(String str, String str2) {
        HashMap hashMap = new HashMap();
        hashMap.put("custom_authority", str);
        hashMap.put("custom_file_path", str2);
        Function<SparseArray<Object>, Object> ix = ix();
        if (ix == null) {
            return null;
        }
        return (Uri) ix.apply(com.byazt.kz.k.st().st(155).st(Uri.class).st(0, hashMap).ix());
    }

    private DeepLink st(long j, String str, String str2, String str3) {
        DeepLink deepLink = new DeepLink();
        deepLink.setId(j);
        deepLink.setOpenUrl(str);
        deepLink.setWebTitle(str2);
        deepLink.setWebUrl(str3);
        return deepLink;
    }

    private void st(int i, String str, String str2, String str3) {
        AdDownloadModel.Builder yi = yi(i);
        if (yi == null) {
            return;
        }
        this.k.put(Integer.valueOf(i), yi.setAppIcon(str).setAppName(str2).setPackageName(str3).build());
    }

    private void st(int i, int i2, int i3, boolean z, boolean z2, boolean z3) {
        AdDownloadController.Builder isAddToDownloadManage = new AdDownloadController.Builder().setLinkMode(i2).setDownloadMode(i3).setIsEnableBackDialog(true).setIsAddToDownloadManage(false);
        this.eb.put(Integer.valueOf(i), isAddToDownloadManage);
        if (z) {
            isAddToDownloadManage.setEnableAH(z2);
            isAddToDownloadManage.setEnableAM(z3);
        }
        this.re.put(Integer.valueOf(i), isAddToDownloadManage.build());
    }

    public int st(int i) {
        AdDownloadController co = co(i);
        if (co == null) {
            return 0;
        }
        return co.getLinkMode();
    }

    public void st(int i, int i2) {
        AdDownloadController co = co(i);
        if (co == null) {
            return;
        }
        co.setLinkMode(i2);
    }

    public void st(int i, boolean z) {
        AdDownloadController co = co(i);
        if (co == null) {
            return;
        }
        co.setEnableShowComplianceDialog(z);
    }

    public void st(int i, Object obj) {
        AdDownloadController co = co(i);
        if (co == null) {
            return;
        }
        co.setExtraObject(obj);
    }

    public void st(int i, JSONObject jSONObject) {
        AdDownloadController co = co(i);
        if (co == null) {
            return;
        }
        co.setExtraJson(jSONObject);
    }

    private void st(int i, boolean z, DownloadMarketInterceptor downloadMarketInterceptor) {
        AdDownloadController co = co(i);
        if (co == null) {
            return;
        }
        try {
            co.setDownloadMarketInterceptor(downloadMarketInterceptor);
            co.setEnableOppoAutoDownload(z);
        } catch (Throwable unused) {
        }
    }

    public void st(int i, String str) {
        AdDownloadEventConfig eu = eu(i);
        if (eu == null) {
            return;
        }
        eu.setClickButtonTag(str);
    }

    public void st(int i, long j) {
        AdDownloadModel zh = zh(i);
        if (zh == null) {
            return;
        }
        zh.setExpectFileLength(j);
    }

    public AdDownloadModel st(int i, List<String> list) {
        AdDownloadModel zh = zh(i);
        if (zh == null) {
            return null;
        }
        return zh.setClickTrackUrl(list);
    }

    public AdDownloadModel st(int i, Map<String, String> map) {
        AdDownloadModel zh = zh(i);
        if (zh == null) {
            return null;
        }
        return zh.setHeaders(map);
    }

    public AdDownloadModel st(int i, com.byazt.lkz.k kVar) {
        AdDownloadModel zh = zh(i);
        if (zh == null) {
            return null;
        }
        return zh.setQuickAppModel(kVar);
    }

    public PluginValueSet st() {
        return com.byazt.n.st.st().st(0, ek.st).st(1, Boolean.valueOf(ek.ix)).st(10000, 3).ix();
    }
}
