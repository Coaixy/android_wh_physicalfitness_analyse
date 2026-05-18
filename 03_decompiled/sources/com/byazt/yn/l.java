package com.byazt.yn;

import android.R;
import android.app.Activity;
import android.app.ActivityOptions;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatViewInflater;
import com.byazt.ip.re;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.pangle.ComponentManager;
import com.bytedance.pangle.GlobalParam;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.activity.IPluginActivity;
import com.bytedance.pangle.log.ZeusLogger;
import com.bytedance.pangle.plugin.Plugin;
import com.bytedance.pangle.plugin.PluginManager;
import com.bytedance.pangle.transform.ZeusTransformUtils;
import com.bytedance.pangle.util.FieldUtils;
import com.bytedance.pangle.util.MethodUtils;
import java.util.List;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_LAST_AUDIO_DEMUX_TIME, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l {
    /* JADX WARN: Multi-variable type inference failed */
    public static void st(ix ixVar, Bundle bundle) {
        List<String> list;
        if (!Zeus.hasInit()) {
            re.eb(ZeusLogger.TAG_INIT, "ProxyActivityUtils.onCreate finish. AppApplication == null.");
            ixVar.zeusSuperOnCreate(null);
            ixVar.finish();
            return;
        }
        Intent intent = ixVar.getIntent();
        String pluginPkgName = ixVar.getPluginPkgName();
        Plugin plugin = ixVar.getPlugin();
        if (plugin == null) {
            re.eb(ZeusLogger.TAG_INIT, "ProxyActivityUtils.onCreate finish. plugin == null");
            ixVar.zeusSuperOnCreate(null);
            ixVar.finish();
            return;
        }
        intent.setExtrasClassLoader(plugin.mClassLoader);
        IntentUtils.st(intent);
        String stringExtra = intent.getStringExtra("targetPlugin");
        if (TextUtils.isEmpty(stringExtra) && (list = ComponentManager.stubActivity2TargetActivities.get(ixVar.getClass().getName())) != null && list.size() == 1) {
            stringExtra = list.get(0);
            intent.putExtra("targetPlugin", stringExtra);
        }
        if (!plugin.isLoaded() || TextUtils.isEmpty(stringExtra)) {
            try {
                ixVar.zeusSuperOnCreate(null);
                ZeusLogger.w(ZeusLogger.TAG_ACTIVITY, "Cant start pluginActivity, plugin load failed! pluginPkgName: " + pluginPkgName + " targetActivity: " + stringExtra);
                ixVar.finish();
                return;
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
        ActivityInfo activityInfo = plugin.pluginActivities.get(stringExtra);
        if (activityInfo == null) {
            ZeusLogger.w(ZeusLogger.TAG_ACTIVITY, "Have you declared " + stringExtra + " in plugin's AndroidManifest.xml!");
            ixVar.zeusSuperOnCreate(null);
            ixVar.finish();
            st(stringExtra, "activityInfo null", plugin);
            return;
        }
        try {
            IPluginActivity iPluginActivity = (IPluginActivity) plugin.mClassLoader.loadClass(stringExtra).newInstance();
            FieldUtils.writeField(iPluginActivity, "mApplication", ixVar.getApplication());
            ixVar.setTargetActivity(iPluginActivity);
            iPluginActivity.setPluginProxyActivity(ixVar, plugin);
            ixVar.zeusSuperSetTheme(activityInfo.theme);
            TypedArray obtainStyledAttributes = ((Activity) ixVar).getTheme().obtainStyledAttributes(new int[]{R.attr.windowIsTranslucent});
            if (obtainStyledAttributes.getBoolean(obtainStyledAttributes.getIndex(0), false)) {
                st((Activity) ixVar);
            }
            obtainStyledAttributes.recycle();
            iPluginActivity.attachBaseContext(ixVar.getBaseContext());
            try {
                int requestedOrientation = ((Activity) ixVar).getRequestedOrientation();
                int i = activityInfo.screenOrientation;
                if (requestedOrientation != i) {
                    ((Activity) ixVar).setRequestedOrientation(i);
                }
            } catch (IllegalStateException unused) {
            }
            iPluginActivity.onCreate(bundle);
        } catch (Exception e2) {
            st(stringExtra, Log.getStackTraceString(e2), plugin);
        }
    }

    private static void st(String str, String str2, Plugin plugin) {
        try {
            com.byazt.xl.st reporter = GlobalParam.getInstance().getReporter();
            if (reporter == null || plugin == null) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("t_act", str);
            jSONObject.putOpt("p_pkg", plugin.mPkgName);
            jSONObject.putOpt("p_vc", Integer.valueOf(plugin.getVersion()));
            jSONObject.putOpt("p_avc", Integer.valueOf(plugin.getApiVersionCode()));
            jSONObject.putOpt("msg", str2);
            reporter.st(com.byazt.jcf.ix.v, jSONObject);
        } catch (Throwable unused) {
        }
    }

    public static void st(ix ixVar, Context context) {
        if (!Zeus.hasInit()) {
            re.eb(ZeusLogger.TAG_INIT, "ProxyActivityUtils.attachBaseContext. AppApplication == null.");
            ixVar.zeusSuperAttachBaseContext(context);
            return;
        }
        String pluginPkgName = ixVar.getPluginPkgName();
        boolean loadPlugin = PluginManager.getInstance().loadPlugin(pluginPkgName);
        try {
            ixVar.setPlugin(PluginManager.getInstance().getPlugin(pluginPkgName));
            if (loadPlugin) {
                ixVar.zeusSuperAttachBaseContext(ZeusTransformUtils.wrapperContext(context, pluginPkgName));
                FieldUtils.writeField(ixVar, "mResources", (Object) null);
            } else {
                ixVar.zeusSuperAttachBaseContext(context);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static void st(Activity activity, View view) {
        Object readField;
        if (view == null) {
            return;
        }
        try {
            Object readField2 = FieldUtils.readField(view, "mListenerInfo");
            if (readField2 != null && (readField = FieldUtils.readField(readField2, "mOnClickListener")) != null) {
                String name = readField.getClass().getName();
                if (!name.startsWith(AppCompatViewInflater.class.getName())) {
                    if (name.startsWith(View.class.getName())) {
                    }
                }
                view.setOnClickListener(new st(activity, view.getId(), (String) FieldUtils.readField(readField, "mMethodName")));
            }
        } catch (Exception e) {
            ZeusLogger.errReport(ZeusLogger.TAG_ACTIVITY, "checkOnClickListener failed!".concat(String.valueOf(view)));
            re.st(e);
        }
        if (!(view instanceof ViewGroup)) {
            return;
        }
        int i = 0;
        while (true) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (i >= viewGroup.getChildCount()) {
                return;
            }
            st(activity, viewGroup.getChildAt(i));
            i++;
        }
    }

    private static Class st() {
        Class<?> cls = null;
        for (Class<?> cls2 : Activity.class.getDeclaredClasses()) {
            if (cls2.getSimpleName().contains("TranslucentConversionListener")) {
                cls = cls2;
            }
        }
        return cls;
    }

    private static void st(Activity activity) {
        try {
            MethodUtils.getAccessibleMethod(Activity.class, "convertToTranslucent", st(), ActivityOptions.class).invoke(activity, null, MethodUtils.getAccessibleMethod(Activity.class, "getActivityOptions", new Class[0]).invoke(activity, null));
        } catch (Throwable unused) {
        }
    }
}
