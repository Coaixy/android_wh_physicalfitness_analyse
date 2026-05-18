package com.byazt.hv;

import android.app.Application;
import android.content.Context;
import android.util.SparseArray;
import androidx.annotation.Keep;
import com.byazt.nt.PluginConstants;
import com.bytedance.pangle.ComponentManager;
import com.bytedance.pangle.annotations.ForbidWrapParam;
import java.util.Map;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 26, 1135})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class TTApplication extends Application {

    @com.byazt.od.st(st = {0, 1, 26, 758})
    public static final class st {
        public static final String[] st = {"com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity", "com.bytedance.sdk.openadsdk.core.activity.base.TTSevenScreenWebPageActivity", "com.bytedance.msdk.api.activity.TTDelegateActivity", "com.bytedance.msdk.api.activity.TTTransparentActivity", "com.bytedance.msdk.core.admanager.reward.rewardagain.GMRewardAgainDialogActivity"};
        public static final String[] ix = {"com.bytedance.sdk.openadsdk.core.component.reward.activity.TTFullScreenVideoActivity", "com.bytedance.sdk.openadsdk.core.component.reward.activity.TTRewardVideoActivity"};
        public static final String[] l = {"com.bytedance.sdk.openadsdk.core.activity.base.TTVideoWebPageActivity", "com.bytedance.sdk.openadsdk.core.activity.base.TTVideoScrollWebPageActivity", "com.bytedance.sdk.openadsdk.core.activity.base.TTWebPageActivity", "com.bytedance.sdk.openadsdk.core.activity.base.TTNativePageActivity"};
        public static final String[] k = {"com.bytedance.sdk.openadsdk.core.component.reward.activity.TTFullScreenVideoLandscapeActivity", "com.bytedance.sdk.openadsdk.core.component.reward.activity.TTRewardVideoLandscapeActivity"};
        public static final String[] eb = {"com.ss.android.socialbase.appdownloader.view.DownloadTaskDeleteActivity", "com.ss.android.socialbase.appdownloader.view.DownloadHandleNotificationActivity", "com.ss.android.downloadlib.activity.TTDelegateActivity"};
    }

    private String st(Map map, String str, String str2) {
        Object obj;
        return (map == null || (obj = map.get(str)) == null) ? str2 : String.valueOf(obj);
    }

    @Keep
    public Function attach(Function function) {
        if (function != null) {
            dm.iy().st((Function<SparseArray<Object>, Object>) function);
        }
        return gi.st();
    }

    @Override // android.content.ContextWrapper
    public void attachBaseContext(@ForbidWrapParam final Context context) {
        Map map;
        super.attachBaseContext(context);
        Function<SparseArray<Object>, Object> an = dm.iy().an();
        if (an != null) {
            try {
                SparseArray<Object> sparseArray = new SparseArray<>();
                sparseArray.put(-99999987, 15);
                map = (Map) an.apply(sparseArray);
            } catch (Exception e) {
                com.byazt.vl.ax.st().st("init", e);
            }
            ComponentManager.registerActivity("com.byted.pangle", st(map, "STUB_STANDARD_ACTIVITY_T", PluginConstants.STUB_STANDARD_ACTIVITY_T), st.st);
            ComponentManager.registerActivity("com.byted.pangle", st(map, "STUB_STANDARD_PORTRAIT_ACTIVITY_T", PluginConstants.STUB_STANDARD_PORTRAIT_ACTIVITY_T), st.ix);
            ComponentManager.registerActivity("com.byted.pangle", st(map, "STUB_STANDARD_ACTIVITY", PluginConstants.STUB_STANDARD_ACTIVITY), st.l);
            ComponentManager.registerActivity("com.byted.pangle", st(map, "STUB_STANDARD_LANDSCAPE_ACTIVITY", PluginConstants.STUB_STANDARD_LANDSCAPE_ACTIVITY), st.k);
            ComponentManager.registerActivity("com.byted.pangle", st(map, "STUB_SINGLE_TASK_ACTIVITY_T", PluginConstants.STUB_SINGLE_TASK_ACTIVITY_T), st.eb);
            com.byazt.oz.st.st();
            com.byazt.id.mi.ix(new com.byazt.id.lg("init_init") { // from class: com.byazt.hv.TTApplication.1
                @Override // java.lang.Runnable
                public void run() {
                    com.byazt.id.v.ix.sl();
                    com.byazt.hd.lg.st();
                    String ix = com.byazt.hd.q.ix(context);
                    if (ix == null || !ix.endsWith(":downloader")) {
                        return;
                    }
                    int st2 = com.byazt.nf.sl.st("com.byted.pangle", 101);
                    if (st2 > 0) {
                        z.k = st2;
                    }
                    com.byazt.ln.lg.eb();
                }
            });
        }
        map = null;
        ComponentManager.registerActivity("com.byted.pangle", st(map, "STUB_STANDARD_ACTIVITY_T", PluginConstants.STUB_STANDARD_ACTIVITY_T), st.st);
        ComponentManager.registerActivity("com.byted.pangle", st(map, "STUB_STANDARD_PORTRAIT_ACTIVITY_T", PluginConstants.STUB_STANDARD_PORTRAIT_ACTIVITY_T), st.ix);
        ComponentManager.registerActivity("com.byted.pangle", st(map, "STUB_STANDARD_ACTIVITY", PluginConstants.STUB_STANDARD_ACTIVITY), st.l);
        ComponentManager.registerActivity("com.byted.pangle", st(map, "STUB_STANDARD_LANDSCAPE_ACTIVITY", PluginConstants.STUB_STANDARD_LANDSCAPE_ACTIVITY), st.k);
        ComponentManager.registerActivity("com.byted.pangle", st(map, "STUB_SINGLE_TASK_ACTIVITY_T", PluginConstants.STUB_SINGLE_TASK_ACTIVITY_T), st.eb);
        com.byazt.oz.st.st();
        com.byazt.id.mi.ix(new com.byazt.id.lg("init_init") { // from class: com.byazt.hv.TTApplication.1
            @Override // java.lang.Runnable
            public void run() {
                com.byazt.id.v.ix.sl();
                com.byazt.hd.lg.st();
                String ix = com.byazt.hd.q.ix(context);
                if (ix == null || !ix.endsWith(":downloader")) {
                    return;
                }
                int st2 = com.byazt.nf.sl.st("com.byted.pangle", 101);
                if (st2 > 0) {
                    z.k = st2;
                }
                com.byazt.ln.lg.eb();
            }
        });
    }
}
