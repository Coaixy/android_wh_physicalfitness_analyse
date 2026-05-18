package com.zjwh.android_wh_physicalfitness.utils;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.Notification;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.SoundPool;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.os.Environment;
import android.os.StatFs;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Base64;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.webkit.CookieManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.collection.ArrayMap;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import com.amap.api.maps.AMap;
import com.amap.api.maps.model.Circle;
import com.amap.api.maps.model.LatLng;
import com.baidu.mobads.sdk.internal.cn;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import com.google.gson.reflect.TypeToken;
import com.huawei.hms.framework.common.ContainerUtils;
import com.igexin.push.g.s;
import com.umeng.analytics.AnalyticsConfig;
import com.umeng.analytics.MobclickAgent;
import com.zjwh.android_wh_physicalfitness.BuildConfig;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.application.MyApplication;
import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.config.Constant;
import com.zjwh.android_wh_physicalfitness.config.MyKey;
import com.zjwh.android_wh_physicalfitness.config.PictureMimeType;
import com.zjwh.android_wh_physicalfitness.config.SpKey;
import com.zjwh.android_wh_physicalfitness.entity.database.AnalysisStateDB;
import com.zjwh.android_wh_physicalfitness.entity.database.FivePoint;
import com.zjwh.android_wh_physicalfitness.entity.database.MyLocation;
import com.zjwh.android_wh_physicalfitness.entity.database.NearBySchoolBean;
import com.zjwh.android_wh_physicalfitness.entity.database.SpeedPerTenSec;
import com.zjwh.android_wh_physicalfitness.entity.database.SportRecord;
import com.zjwh.android_wh_physicalfitness.entity.database.SportRecordV2;
import com.zjwh.android_wh_physicalfitness.entity.database.StepsPerTenSec;
import com.zjwh.android_wh_physicalfitness.entity.database.TopicTagBean;
import com.zjwh.android_wh_physicalfitness.entity.database.UserInfo;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import com.zjwh.android_wh_physicalfitness.utils.log.Log;
import com.zjwh.android_wh_physicalfitness.utils.pic.PictureFileUtils;
import com.zjwh.android_wh_physicalfitness.view.CircleBuilder;
import com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog;
import com.zjwh.android_wh_physicalfitness.view.nifty.Configuration;
import com.zjwh.android_wh_physicalfitness.view.nifty.Effects;
import com.zjwh.android_wh_physicalfitness.view.nifty.Manager;
import com.zjwh.android_wh_physicalfitness.view.nifty.NiftyNotificationView;
import com.zjwh.sw.map.interfaces.IRunPointControl;
import com.zjwh.sw.sport.SportJniUtils;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.security.MessageDigest;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.zip.GZIPInputStream;
import okhttp3.HttpUrl;
import org.json.JSONException;
import org.json.JSONObject;
import org.xutils.DbManager;
import org.xutils.common.util.DensityUtil;
import org.xutils.db.sqlite.WhereBuilder;
import org.xutils.ex.DbException;
import org.xutils.x;

@SuppressLint({"SimpleDateFormat"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class Utils {
    public static final int NETWORK_2G = 2;
    public static final int NETWORK_3G = 3;
    public static final int NETWORK_4G = 4;
    public static final int NETWORK_MOBILE = 5;
    public static final int NETWORK_NONE = 0;
    public static final int NETWORK_WIFI = 1;
    public static final String SP_KEY_RUNNING_ANALYZE = "running_analyze";
    private static List<Circle> circleList;
    private static long lastClickTime;
    private static DbManager mDbManager;
    private static ValueAnimator valueAnimator;
    private static int[] mDepartmentRankBgColors = {R.color.rank_one, R.color.rank_two, R.color.rank_three, R.color.rank_four, R.color.rank_five, R.color.rank7, R.color.rank8, R.color.rank9, R.color.rank10, R.color.rank11, R.color.rank12, R.color.rank13, R.color.rank14, R.color.rank15, R.color.rank16, R.color.rank19, R.color.rank20, R.color.rank21, R.color.rank22, R.color.rank23, R.color.rank24, R.color.rank25, R.color.rank26};
    public static int[] imageRes = {R.drawable.level_zero_icon, R.drawable.level_one_icon, R.drawable.level_two_icon, R.drawable.level_three_icon, R.drawable.level_four_icon, R.drawable.level_five_icon, R.drawable.level_six_icon, R.drawable.level_seven_icon, R.drawable.level_eight_icon, R.drawable.level_nine_icon, R.drawable.level_ten_icon, R.drawable.level_eleven_icon, R.drawable.level_twelve_icon};
    private static SoundPool runningSoundPool = null;
    private static String CLOSE_BRODECAST_INTENT_ACTION_NAME = "com.zjwh.android_wh_physicalfitness.service.CloseService";

    /* renamed from: com.zjwh.android_wh_physicalfitness.utils.Utils$6, reason: invalid class name */
    public class AnonymousClass6 implements View.OnLongClickListener {
        final /* synthetic */ WebView val$webView;

        public AnonymousClass6(final WebView val$webView) {
            this.val$webView = val$webView;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v) {
            final WebView.HitTestResult hitTestResult = this.val$webView.getHitTestResult();
            if ((hitTestResult.getType() != 5 && hitTestResult.getType() != 8) || hitTestResult.getExtra() == null) {
                return false;
            }
            ((MessageDialog.Builder) ((MessageDialog.Builder) new MessageDialog.Builder(this.val$webView.getContext()).setCancelable(true)).setCanceledOnTouchOutside(true)).setTitle("提示").setMessage("保存图片到本地").setListener(new MessageDialog.OnListener() { // from class: com.zjwh.android_wh_physicalfitness.utils.Utils.6.1
                @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
                public void onCancel(@Nullable BaseDialog dialog) {
                }

                @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
                public void onConfirm(@Nullable BaseDialog dialog) {
                    if (hitTestResult.getExtra().contains("http")) {
                        Glide.with(AnonymousClass6.this.val$webView.getContext()).asBitmap().load(hitTestResult.getExtra()).into((RequestBuilder<Bitmap>) new CustomTarget<Bitmap>() { // from class: com.zjwh.android_wh_physicalfitness.utils.Utils.6.1.1
                            @Override // com.bumptech.glide.request.target.Target
                            public void onLoadCleared(@Nullable Drawable placeholder) {
                            }

                            @Override // com.bumptech.glide.request.target.Target
                            public /* bridge */ /* synthetic */ void onResourceReady(@NonNull Object resource, @Nullable Transition transition) {
                                onResourceReady((Bitmap) resource, (Transition<? super Bitmap>) transition);
                            }

                            public void onResourceReady(@NonNull Bitmap resource, @Nullable Transition<? super Bitmap> transition) {
                                BitmapUtil.saveImageToGallery(AnonymousClass6.this.val$webView.getContext(), resource);
                            }
                        });
                        return;
                    }
                    try {
                        Bitmap webData2bitmap = Utils.webData2bitmap(hitTestResult.getExtra());
                        if (webData2bitmap != null) {
                            BitmapUtil.saveImageToGallery(AnonymousClass6.this.val$webView.getContext(), webData2bitmap);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }).show();
            return true;
        }
    }

    public static class CloseServiceReceiver extends BroadcastReceiver {
        Service mService;

        public CloseServiceReceiver(Service service) {
            this.mService = service;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Service service = this.mService;
            if (service == null) {
                return;
            }
            service.onDestroy();
        }
    }

    public static void addWaveAnimation(LatLng latLng, AMap aMap, int max) {
        circleList = new ArrayList();
        int i = 50;
        for (int i2 = 0; i2 < 4; i2++) {
            i += i2 * 50;
            circleList.add(CircleBuilder.addCircle(latLng, i, aMap));
        }
        valueAnimator = AnimatorUtil.getValueAnimator(0, 50, new ValueAnimator.AnimatorUpdateListener() { // from class: q01
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                Utils.lambda$addWaveAnimation$2(valueAnimator2);
            }
        });
    }

    public static String atlasSign(String content) {
        try {
            if (TextUtils.isEmpty(content)) {
                return null;
            }
            return SignCode.getSign((BuildConfig.BASE_URL + content).replace("https", "http"), SportJniUtils.getSecretKey(5));
        } catch (Exception e) {
            e.printStackTrace();
            MobclickAgent.reportError(MyApplication.getMInstance(), "atlasSign ali sign error!");
            return null;
        }
    }

    public static Notification buildNotification(Context context) {
        Notification.Builder builder = new Notification.Builder(context);
        builder.setContentText("service");
        return builder.getNotification();
    }

    private static String byteArrayToHex(byte[] byteArray) {
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
        char[] cArr2 = new char[byteArray.length * 2];
        int i = 0;
        for (byte b : byteArray) {
            int i2 = i + 1;
            cArr2[i] = cArr[(b >>> 4) & 15];
            i += 2;
            cArr2[i2] = cArr[b & 15];
        }
        return new String(cArr2);
    }

    public static boolean checkFiles(Context c) {
        List<String> files = getFiles(c);
        int size = files.size();
        for (int i = 0; i < size; i++) {
            if (new File(files.get(i)).exists()) {
                return true;
            }
        }
        return false;
    }

    public static boolean checkFreeSpace(int minimum) {
        return getAvailableInternalMemorySize() > ((long) (minimum * 1048576));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean checkNetwork(final Context context) {
        if (isNetworkConnected(context)) {
            return true;
        }
        ((MessageDialog.Builder) ((MessageDialog.Builder) new MessageDialog.Builder(context).setCanceledOnTouchOutside(false)).setCancelable(false)).setTitle(R.string.no_network).setMessage(R.string.msg_no_network).setCancel(R.string.cancel).setConfirm(R.string.open).setListener(new MessageDialog.OnListener() { // from class: com.zjwh.android_wh_physicalfitness.utils.Utils.1
            @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
            public void onCancel(@Nullable BaseDialog dialog) {
            }

            @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
            public void onConfirm(@Nullable BaseDialog dialog) {
                try {
                    Intent intent = new Intent("android.settings.SETTINGS");
                    if (context.getPackageManager().resolveActivity(intent, 65536) != null) {
                        ((Activity) context).startActivityForResult(intent, 0);
                    } else {
                        ToastUtil.INSTANCE.show("启动错误，请重试");
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }).show();
        return false;
    }

    public static void cleanNifty() {
        Manager.getInstance().clean();
    }

    public static void clipText(Context context, String label, String text) {
        ClipboardManager clipboardManager = (ClipboardManager) context.getSystemService("clipboard");
        ClipData newPlainText = ClipData.newPlainText(label, text);
        if (clipboardManager != null) {
            clipboardManager.setPrimaryClip(newPlainText);
        }
    }

    public static boolean closeKeyboardUnFocusEdit(MotionEvent ev, Activity activity, boolean consumed) {
        View currentFocus;
        if (ev.getAction() == 1 && (currentFocus = activity.getCurrentFocus()) != null) {
            View currentFocus2 = activity.getCurrentFocus();
            if (currentFocus2 == null) {
                currentFocus2 = currentFocus;
            }
            if (currentFocus2.equals(currentFocus)) {
                Rect rect = new Rect();
                int[] iArr = new int[2];
                currentFocus.getLocationOnScreen(iArr);
                int i = iArr[0];
                rect.set(i, iArr[1], currentFocus.getWidth() + i, iArr[1] + currentFocus.getHeight());
                try {
                    if (rect.contains((int) ev.getX(), (int) ev.getY())) {
                        return consumed;
                    }
                } catch (IllegalArgumentException e) {
                    e.printStackTrace();
                }
            } else if (currentFocus2 instanceof EditText) {
                return consumed;
            }
            InputMethodManager inputMethodManager = (InputMethodManager) activity.getSystemService("input_method");
            if (inputMethodManager != null) {
                inputMethodManager.hideSoftInputFromWindow(currentFocus2.getWindowToken(), 0);
            }
            currentFocus2.clearFocus();
        }
        return consumed;
    }

    public static boolean containsEmoji(String source) {
        int length = source.length();
        for (int i = 0; i < length; i++) {
            if (!isEmojiCharacter(source.charAt(i))) {
                return true;
            }
        }
        return false;
    }

    public static double convertDouble(double value) {
        return new BigDecimal((value + 1.0E-4d) + "").setScale(2, 4).doubleValue();
    }

    public static String convertDouble2(double value) {
        return new DecimalFormat("#.##").format(value);
    }

    public static String convertDouble3(double value) {
        return new BigDecimal((value + 1.0E-4d) + "").setScale(2, 1) + "";
    }

    public static String convertDouble4(double value) {
        return new DecimalFormat(cn.d).format(value);
    }

    public static String convertDouble5(double value) {
        return new DecimalFormat("#.#").format(value);
    }

    public static double convertKmDouble(double value) {
        return new BigDecimal(((value / 1000.0d) + 1.0E-7d) + "").setScale(2, 1).doubleValue();
    }

    public static String convertKmDouble2(double value) {
        return new BigDecimal(((value / 1000.0d) + 1.0E-7d) + "").setScale(2, 1) + "";
    }

    public static void dialogFullScreen(Window win) {
        if (!SdkVersionUtil.greaterOrEqualP() || win == null) {
            return;
        }
        WindowManager.LayoutParams attributes = win.getAttributes();
        attributes.layoutInDisplayCutoutMode = 1;
        win.setAttributes(attributes);
        win.getDecorView().setSystemUiVisibility(1280);
    }

    public static void errDataCollection(int type, String id) {
    }

    @NonNull
    public static String formatSpeed(double speed) {
        double scaleSS = AppExtendKt.scaleSS(speed, 2);
        int i = (int) scaleSS;
        int round = (int) Math.round(AppExtendKt.scaleSS((scaleSS - i) * 60.0d, 2));
        if (round < 10) {
            return i + "'0" + round + "\"";
        }
        return i + "'" + round + "\"";
    }

    public static String formatTime(long timeSeconds) {
        if (timeSeconds <= 0) {
            return "00:00";
        }
        StringBuilder sb = new StringBuilder();
        long j = timeSeconds / 3600;
        long j2 = (timeSeconds % 3600) / 60;
        long j3 = timeSeconds % 60;
        if (j > 0) {
            if (j < 10) {
                sb.append("0");
                sb.append(j);
            } else {
                sb.append(j);
            }
            sb.append(":");
        }
        if (j2 < 10) {
            sb.append("0");
            sb.append(j2);
        } else {
            sb.append(j2);
        }
        sb.append(":");
        if (j3 < 10) {
            sb.append("0");
            sb.append(j3);
        } else {
            sb.append(j3);
        }
        return sb.toString();
    }

    public static String formatUrl(String url) {
        if (url.contains("http")) {
            return url;
        }
        return "http://" + url;
    }

    public static long getAvailableInternalMemorySize() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return statFs.getAvailableBlocks() * statFs.getBlockSize();
    }

    public static int getCalorie(float distance) {
        float f;
        UserInfo userInfo = UserManager.getInstance().getUserInfo();
        if (userInfo == null) {
            f = 50.0f;
        } else if (userInfo.getWeight() == 0.0f) {
            f = userInfo.getSex() == 1 ? 60 : 50;
        } else {
            f = userInfo.getWeight();
        }
        return Math.round(distance * 1.036f * f);
    }

    public static String getChannelNum(Context context) {
        String channel = AnalyticsConfig.getChannel(context);
        return !TextUtils.isEmpty(channel) ? channel : "000";
    }

    public static String getChannelNum2(Context context) {
        Bundle bundle;
        if (context == null) {
            return "000";
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            return (packageManager == null || (bundle = packageManager.getApplicationInfo(context.getPackageName(), 128).metaData) == null) ? "000" : String.valueOf(bundle.get("UMENG_CHANNEL"));
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return "000";
        }
    }

    @NonNull
    public static Intent getCloseBrodecastIntent() {
        return new Intent(CLOSE_BRODECAST_INTENT_ACTION_NAME);
    }

    @NonNull
    public static IntentFilter getCloseServiceFilter() {
        return new IntentFilter(CLOSE_BRODECAST_INTENT_ACTION_NAME);
    }

    public static int getColor(View view, int id) {
        return view.getResources().getColor(id, view.getContext().getTheme());
    }

    public static int getColorWithAlpha(float alpha, int baseColor) {
        return (Math.min(255, Math.max(0, (int) (alpha * 255.0f))) << 24) + (baseColor & ViewCompat.MEASURED_SIZE_MASK);
    }

    public static DbManager getDb() {
        if (mDbManager == null) {
            try {
                mDbManager = x.getDb(MyApplication.getMInstance().getDaoConfig());
            } catch (DbException e) {
                e.printStackTrace();
            }
        }
        return mDbManager;
    }

    public static Drawable getDrawable(View view, int id) {
        return view.getResources().getDrawable(id, view.getContext().getTheme());
    }

    @NonNull
    public static Intent getExplicitIntent(@NonNull Context context, Intent implicitIntent) {
        if (context.getApplicationInfo().targetSdkVersion < 21) {
            return implicitIntent;
        }
        List<ResolveInfo> queryIntentServices = context.getPackageManager().queryIntentServices(implicitIntent, 0);
        if (queryIntentServices == null || queryIntentServices.size() != 1) {
            return null;
        }
        ServiceInfo serviceInfo = queryIntentServices.get(0).serviceInfo;
        ComponentName componentName = new ComponentName(serviceInfo.packageName, serviceInfo.name);
        Intent intent = new Intent(implicitIntent);
        intent.setComponent(componentName);
        return intent;
    }

    private static List<String> getFiles(Context context) {
        List<String> list;
        String str = "";
        try {
            try {
                str = AiJiaMiUtils.decryptFromBase64((String) SPUtils.getParam(context, MyKey.Emulatorfile, HttpUrl.PATH_SEGMENT_ENCODE_SET_URI));
            } catch (Exception e) {
                e.printStackTrace();
            }
            list = (List) GsonUtil.getInstance().fromJson(str, new TypeToken<List<String>>() { // from class: com.zjwh.android_wh_physicalfitness.utils.Utils.5
            }.getType());
        } catch (Exception e2) {
            e2.printStackTrace();
            list = null;
        }
        return (list == null || list.isEmpty()) ? Arrays.asList(Constant.getKnown_bluestacks()) : list;
    }

    public static String getLoginInfo(int loginType, String uuid, String code) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("loginType", loginType);
            jSONObject.put("device_model", CacheDataUtils.getDeviceInfo().get(CacheDataUtils.DEVICE_KEY_DEVICE_NAME));
            jSONObject.put("os_version", CacheDataUtils.getDeviceInfo().get(CacheDataUtils.DEVICE_KEY_OS_VERSION));
            if (!TextUtils.isEmpty(uuid)) {
                jSONObject.put(com.huawei.hms.ads.jsb.constant.Constant.MAP_KEY_UUID, uuid);
            }
            if (!TextUtils.isEmpty(code)) {
                jSONObject.put("smscode", code);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject.toString();
    }

    public static Map<String, String> getMustAndEndMap() {
        int intValue = ((Integer) DataStoreUtils.INSTANCE.getSyncData("run_themeId", -1)).intValue();
        StringBuilder sb = new StringBuilder();
        sb.append(Log.getDiskCacheDir("res_img" + intValue).getAbsolutePath());
        sb.append(File.separator);
        String sb2 = sb.toString();
        ArrayMap arrayMap = new ArrayMap();
        String scaleStr = getScaleStr();
        arrayMap.put(IRunPointControl.POINT_MUST_NORMAL, sb2 + IRunPointControl.POINT_MUST_NORMAL + scaleStr + PictureMimeType.PNG);
        arrayMap.put(IRunPointControl.POINT_END, sb2 + IRunPointControl.POINT_END + scaleStr + PictureMimeType.PNG);
        return arrayMap;
    }

    public static int getNetworkState(Context context) {
        NetworkInfo activeNetworkInfo;
        NetworkInfo.State state;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager != null && (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null && activeNetworkInfo.isAvailable()) {
            NetworkInfo networkInfo = connectivityManager.getNetworkInfo(1);
            if (networkInfo != null && (state = networkInfo.getState()) != null && (state == NetworkInfo.State.CONNECTED || state == NetworkInfo.State.CONNECTING)) {
                return 1;
            }
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager != null) {
                switch (telephonyManager.getNetworkType()) {
                    case 1:
                    case 2:
                    case 4:
                    case 7:
                    case 11:
                        return 2;
                    case 3:
                    case 5:
                    case 6:
                    case 8:
                    case 9:
                    case 10:
                    case 12:
                    case 14:
                    case 15:
                        return 3;
                    case 13:
                        return 4;
                    default:
                        return 5;
                }
            }
        }
        return 0;
    }

    public static String getNetworkTypeName(Context context) {
        ConnectivityManager connectivityManager;
        NetworkInfo activeNetworkInfo;
        return (context == null || (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || !activeNetworkInfo.isAvailable()) ? "none" : activeNetworkInfo.getTypeName();
    }

    public static Map<String, String> getPlaySoundMap(int themeSportId) {
        StringBuilder sb = new StringBuilder();
        sb.append(Log.getDiskCacheDir("res_video_" + themeSportId).getAbsolutePath());
        sb.append(File.separator);
        String sb2 = sb.toString();
        HashMap hashMap = new HashMap();
        hashMap.put(IRunPointControl.VIDEO_PASS_ONE, sb2 + IRunPointControl.VIDEO_PASS_ONE + PictureFileUtils.POST_AUDIO);
        hashMap.put(IRunPointControl.VIDEO_PASS_TWO, sb2 + IRunPointControl.VIDEO_PASS_TWO + PictureFileUtils.POST_AUDIO);
        hashMap.put(IRunPointControl.VIDEO_PASS_THREE, sb2 + IRunPointControl.VIDEO_PASS_THREE + PictureFileUtils.POST_AUDIO);
        hashMap.put(IRunPointControl.VIDEO_PASS_FOUR, sb2 + IRunPointControl.VIDEO_PASS_FOUR + PictureFileUtils.POST_AUDIO);
        hashMap.put(IRunPointControl.VIDEO_PASS_ASSES, sb2 + IRunPointControl.VIDEO_PASS_ASSES + PictureFileUtils.POST_AUDIO);
        hashMap.put(IRunPointControl.VIDEO_PASS_END_POINT, sb2 + IRunPointControl.VIDEO_PASS_END_POINT + PictureFileUtils.POST_AUDIO);
        hashMap.put(IRunPointControl.VIDEO_SPORT_PAUSE, sb2 + IRunPointControl.VIDEO_SPORT_PAUSE + PictureFileUtils.POST_AUDIO);
        hashMap.put(IRunPointControl.VIDEO_SPORT_RESTART, sb2 + IRunPointControl.VIDEO_SPORT_RESTART + PictureFileUtils.POST_AUDIO);
        hashMap.put(IRunPointControl.VIDEO_SPORT_FINISH, sb2 + IRunPointControl.VIDEO_SPORT_FINISH + PictureFileUtils.POST_AUDIO);
        hashMap.put(IRunPointControl.VIDEO_SPORT_START, sb2 + IRunPointControl.VIDEO_SPORT_START + PictureFileUtils.POST_AUDIO);
        return hashMap;
    }

    public static List<NearBySchoolBean> getRecentCampus() throws DbException {
        return getDb().selector(NearBySchoolBean.class).orderBy("id", true).limit(3).findAll();
    }

    public static Map<String, String> getRunPointMap() {
        int intValue = ((Integer) DataStoreUtils.INSTANCE.getSyncData("run_themeId", -1)).intValue();
        StringBuilder sb = new StringBuilder();
        sb.append(Log.getDiskCacheDir("res_img" + intValue).getAbsolutePath());
        sb.append(File.separator);
        String sb2 = sb.toString();
        AppExtendKt.log(sb2 + "查看图片");
        AppExtendKt.log(sb2 + IRunPointControl.POINT_NORMAL + "查看图片");
        String scaleStr = getScaleStr();
        Map<String, String> startAndEndMap = getStartAndEndMap();
        startAndEndMap.put(IRunPointControl.POINT_NORMAL, sb2 + IRunPointControl.POINT_NORMAL + scaleStr + PictureMimeType.PNG);
        startAndEndMap.put(IRunPointControl.POINT_NORMAL_PASS, sb2 + IRunPointControl.POINT_NORMAL_PASS + scaleStr + PictureMimeType.PNG);
        startAndEndMap.put(IRunPointControl.POINT_MUST_NORMAL, sb2 + IRunPointControl.POINT_MUST_NORMAL + scaleStr + PictureMimeType.PNG);
        startAndEndMap.put(IRunPointControl.POINT_MUST_PASS, sb2 + IRunPointControl.POINT_MUST_PASS + scaleStr + PictureMimeType.PNG);
        startAndEndMap.put(IRunPointControl.POINT_FIRST_LOCK, sb2 + IRunPointControl.POINT_FIRST_LOCK + scaleStr + PictureMimeType.PNG);
        startAndEndMap.put(IRunPointControl.POINT_SECOND_LOCK, sb2 + IRunPointControl.POINT_SECOND_LOCK + scaleStr + PictureMimeType.PNG);
        startAndEndMap.put(IRunPointControl.POINT_THIRD_LOCK, sb2 + IRunPointControl.POINT_THIRD_LOCK + scaleStr + PictureMimeType.PNG);
        startAndEndMap.put(IRunPointControl.POINT_FOURTH_LOCK, sb2 + IRunPointControl.POINT_FOURTH_LOCK + scaleStr + PictureMimeType.PNG);
        startAndEndMap.put(IRunPointControl.POINT_FIFTH_LOCK, sb2 + IRunPointControl.POINT_FIFTH_LOCK + scaleStr + PictureMimeType.PNG);
        startAndEndMap.put(IRunPointControl.POINT_FIRST, sb2 + IRunPointControl.POINT_FIRST + scaleStr + PictureMimeType.PNG);
        startAndEndMap.put(IRunPointControl.POINT_SECOND, sb2 + IRunPointControl.POINT_SECOND + scaleStr + PictureMimeType.PNG);
        startAndEndMap.put(IRunPointControl.POINT_THIRD, sb2 + IRunPointControl.POINT_THIRD + scaleStr + PictureMimeType.PNG);
        startAndEndMap.put(IRunPointControl.POINT_FOURTH, sb2 + IRunPointControl.POINT_FOURTH + scaleStr + PictureMimeType.PNG);
        startAndEndMap.put(IRunPointControl.POINT_FIFTH, sb2 + IRunPointControl.POINT_FIFTH + scaleStr + PictureMimeType.PNG);
        StringBuilder sb3 = new StringBuilder();
        sb3.append(sb2);
        sb3.append(IRunPointControl.POINT_ASSIGN_END_NORMAL);
        sb3.append(PictureMimeType.PNG);
        startAndEndMap.put(IRunPointControl.POINT_ASSIGN_END_NORMAL, sb3.toString());
        startAndEndMap.put(IRunPointControl.POINT_ASSIGN_END_PASS, sb2 + IRunPointControl.POINT_ASSIGN_END_PASS + PictureMimeType.PNG);
        return startAndEndMap;
    }

    public static int getRunUnId() {
        int intValue = ((Integer) SPUtils.getParam(SpKey.SP_KEY_RUN_UNID, -1)).intValue();
        UserInfo userInfo = UserManager.getInstance().getUserInfo();
        return (userInfo == null || intValue != -1) ? intValue : userInfo.getUnid();
    }

    public static String getRunningAnalyzeUUID() {
        String str = (String) SPUtils.getParam(SP_KEY_RUNNING_ANALYZE, "");
        if (!TextUtils.isEmpty(str)) {
            String[] split = str.split(",");
            long currentTimeMillis = System.currentTimeMillis() - Long.parseLong(split[0]);
            if (currentTimeMillis < 600000 && currentTimeMillis > 0) {
                return split[1];
            }
        }
        String uuid = getUUID();
        SPUtils.setParam(SP_KEY_RUNNING_ANALYZE, System.currentTimeMillis() + "," + uuid);
        return uuid;
    }

    private static SoundPool getRunningSoundPool() {
        if (runningSoundPool == null) {
            SoundPool build = new SoundPool.Builder().setMaxStreams(2).setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(2).build()).build();
            runningSoundPool = build;
            build.setOnLoadCompleteListener(new SoundPool.OnLoadCompleteListener() { // from class: r01
                @Override // android.media.SoundPool.OnLoadCompleteListener
                public final void onLoadComplete(SoundPool soundPool, int i, int i2) {
                    Utils.lambda$getRunningSoundPool$0(soundPool, i, i2);
                }
            });
        }
        return runningSoundPool;
    }

    public static String getScaleStr() {
        return DensityUtil.getScreenWidth() > 720 ? "@3x" : "@2x";
    }

    public static Point getScreenSize(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        Point point = new Point();
        if (windowManager != null) {
            windowManager.getDefaultDisplay().getSize(point);
        }
        return point;
    }

    public static int getSoundPoolVolumePercent(Context context) {
        try {
            AudioManager audioManager = (AudioManager) context.getSystemService("audio");
            if (audioManager == null) {
                return 0;
            }
            int streamVolume = audioManager.getStreamVolume(3);
            int streamMaxVolume = audioManager.getStreamMaxVolume(3);
            if (streamMaxVolume > 0) {
                return (int) Math.round((streamVolume * 100.0d) / streamMaxVolume);
            }
            return 0;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public static Map<String, String> getStartAndEndMap() {
        int intValue = ((Integer) DataStoreUtils.INSTANCE.getSyncData("run_themeId", -1)).intValue();
        StringBuilder sb = new StringBuilder();
        sb.append(Log.getDiskCacheDir("res_img" + intValue).getAbsolutePath());
        sb.append(File.separator);
        String sb2 = sb.toString();
        String scaleStr = getScaleStr();
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put(IRunPointControl.POINT_START, sb2 + IRunPointControl.POINT_START + scaleStr + PictureMimeType.PNG);
        arrayMap.put(IRunPointControl.POINT_END, sb2 + IRunPointControl.POINT_END + scaleStr + PictureMimeType.PNG);
        return arrayMap;
    }

    public static long getTotalInternalMemorySize() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return statFs.getBlockCount() * statFs.getBlockSize();
    }

    public static String getUUID() {
        return UUID.randomUUID().toString();
    }

    public static ArrayList<String> getYearData(int size) {
        ArrayList<String> arrayList = new ArrayList<>();
        Calendar calendar = Calendar.getInstance();
        for (int i = size - 2; i >= -1; i += -1) {
            arrayList.add((calendar.get(1) - i) + "");
        }
        return arrayList;
    }

    public static MyLocation initPoint(int count, double lat, double lng, String getTime, int locType, float radius, double bdAltitude, float bdDirection, int bdGpsStatus, float bdSpeed, double gLat, double gLng, int mockGps, String realAddress, int screenState, String locationId, String coorType, int mockGpsProbability, double disToRealLocation) {
        MyLocation myLocation = new MyLocation(gLat, gLng, getTime, count, bdAltitude, bdDirection, bdGpsStatus, bdSpeed, screenState);
        myLocation.setLocationId(locationId);
        myLocation.setCoorType(coorType);
        SportJniUtils.getSecretKey(6);
        SportJniUtils.getSecretKey(6);
        myLocation.setDtr(disToRealLocation);
        myLocation.setLocType(locType);
        myLocation.setRadius(radius);
        return myLocation;
    }

    private static boolean isEmojiCharacter(char codePoint) {
        return codePoint == 0 || codePoint == '\t' || codePoint == '\n' || codePoint == '\r' || (codePoint >= ' ' && codePoint <= 55295) || ((codePoint >= 57344 && codePoint <= 65533) || (codePoint >= 0 && codePoint <= 65535));
    }

    public static boolean isFastDoubleClick() {
        long currentTimeMillis = System.currentTimeMillis();
        long j = currentTimeMillis - lastClickTime;
        if (0 < j && j < 1000) {
            return true;
        }
        lastClickTime = currentTimeMillis;
        return false;
    }

    public static boolean isLocationEnabled(Context context) {
        try {
            return Settings.Secure.getInt(context.getContentResolver(), "location_mode") != 0;
        } catch (Settings.SettingNotFoundException e) {
            e.printStackTrace();
            return false;
        }
    }

    @RequiresApi(api = 17)
    public static boolean isMiUiFullMode(Context context) {
        return Settings.Global.getInt(context.getContentResolver(), "force_fsg_nav_bar", 0) != 0;
    }

    public static boolean isNetworkConnected(Context context) {
        ConnectivityManager connectivityManager;
        NetworkInfo activeNetworkInfo;
        if (context == null || (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null) {
            return false;
        }
        return activeNetworkInfo.isAvailable();
    }

    public static boolean isServiceRunning(String serviceName) {
        List<ActivityManager.RunningServiceInfo> runningServices;
        try {
            ActivityManager activityManager = (ActivityManager) MyApplication.getMInstance().getSystemService("activity");
            if (activityManager != null && (runningServices = activityManager.getRunningServices(Integer.MAX_VALUE)) != null && runningServices.size() > 0) {
                Iterator<ActivityManager.RunningServiceInfo> it = runningServices.iterator();
                while (it.hasNext()) {
                    if (it.next().service.getClassName().equals(serviceName)) {
                        return true;
                    }
                }
                return false;
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean isSoundPoolVolumeAbovePercent(Context context, int percent) {
        return getSoundPoolVolumePercent(context) > percent;
    }

    public static boolean isVibrateOrSilentMode(Context context) {
        try {
            AudioManager audioManager = (AudioManager) context.getSystemService("audio");
            if (audioManager != null) {
                int ringerMode = audioManager.getRingerMode();
                return ringerMode == 1 || ringerMode == 0;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$addWaveAnimation$2(ValueAnimator valueAnimator2) {
        int i;
        int i2;
        int intValue = ((Integer) valueAnimator2.getAnimatedValue()).intValue();
        for (int i3 = 0; i3 < circleList.size(); i3++) {
            Circle circle = circleList.get(i3);
            circle.setRadius((i3 * 50) + 50 + intValue);
            if (intValue < 25) {
                i = intValue * 8;
                i2 = (intValue * 20) / 50;
            } else {
                i = 100 - (intValue * 4);
                i2 = 20 - ((intValue * 20) / 50);
            }
            if (circle.getFillColor() != CircleBuilder.getStrokeColor(i)) {
                circle.setStrokeColor(CircleBuilder.getStrokeColor(i));
                circle.setFillColor(CircleBuilder.getFillColor(i2));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getRunningSoundPool$0(SoundPool soundPool, int i, int i2) {
        if (i2 == 0) {
            try {
                soundPool.play(i, 1.0f, 1.0f, 0, 0, 1.0f);
            } catch (Exception e) {
                e.printStackTrace();
                MobclickAgent.reportError(MyApplication.getMInstance(), "跑步音频播放crash --> " + GsonUtil.GsonString(e));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$setWebViewSetting$1(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if ((action != 0 && action != 1) || view.hasFocus()) {
            return false;
        }
        view.requestFocus();
        return false;
    }

    public static String md5Old(Context context, String content) {
        try {
            if (TextUtils.isEmpty(content)) {
                return null;
            }
            String replace = content.replace("https", "http");
            return byteArrayToHex(MessageDigest.getInstance("MD5").digest((replace + context.getString(R.string.md5_key)).getBytes(s.b)));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static boolean needChangeThemeRes() {
        int intValue = ((Integer) DataStoreUtils.INSTANCE.getSyncData("run_themeId", -1)).intValue();
        return !TextUtils.isEmpty((CharSequence) r0.getSyncData("run_point_res_url_" + intValue, ""));
    }

    public static boolean needChangeThemeVideoRes(int themeId) {
        DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
        return !TextUtils.isEmpty((CharSequence) dataStoreUtils.getSyncData("run_video_res_url_" + themeId, ""));
    }

    public static void playSound(Context context, int passCount) {
        if (passCount == 0) {
            return;
        }
        int intValue = ((Integer) DataStoreUtils.INSTANCE.getSyncData("run_themeId", -1)).intValue();
        boolean needChangeThemeVideoRes = needChangeThemeVideoRes(intValue);
        int i = R.raw.pass_one;
        String str = needChangeThemeVideoRes ? getPlaySoundMap(intValue).get(IRunPointControl.VIDEO_PASS_ONE) : null;
        switch (passCount) {
            case 1:
                i = R.raw.pass_one;
                str = getPlaySoundMap(intValue).get(IRunPointControl.VIDEO_PASS_ONE);
                break;
            case 2:
                i = R.raw.pass_two;
                str = getPlaySoundMap(intValue).get(IRunPointControl.VIDEO_PASS_TWO);
                break;
            case 3:
                i = R.raw.pass_three;
                str = getPlaySoundMap(intValue).get(IRunPointControl.VIDEO_PASS_THREE);
                break;
            case 4:
                i = R.raw.pass_four;
                str = getPlaySoundMap(intValue).get(IRunPointControl.VIDEO_PASS_FOUR);
                break;
            case 5:
                i = R.raw.pass_asses;
                str = getPlaySoundMap(intValue).get(IRunPointControl.VIDEO_PASS_ASSES);
                break;
            case 6:
                i = R.raw.pass_end_point;
                str = getPlaySoundMap(intValue).get(IRunPointControl.VIDEO_PASS_END_POINT);
                break;
            case 10:
                i = R.raw.sport_start;
                str = getPlaySoundMap(intValue).get(IRunPointControl.VIDEO_SPORT_START);
                break;
            case 11:
                i = R.raw.sport_pause;
                str = getPlaySoundMap(intValue).get(IRunPointControl.VIDEO_SPORT_PAUSE);
                break;
            case 12:
                i = R.raw.sport_restart;
                str = getPlaySoundMap(intValue).get(IRunPointControl.VIDEO_SPORT_RESTART);
                break;
            case 13:
                str = getPlaySoundMap(intValue).get(IRunPointControl.VIDEO_SPORT_FINISH);
                i = R.raw.sport_finish;
                break;
            case 14:
                i = R.raw.oi_click;
                break;
        }
        try {
            SoundPool runningSoundPool2 = getRunningSoundPool();
            if (!needChangeThemeVideoRes || str == null) {
                runningSoundPool2.load(context, i, 1);
            } else if (new File(str).exists()) {
                runningSoundPool2.load(str, 1);
            } else {
                runningSoundPool2.load(context, i, 1);
            }
        } catch (Exception e) {
            e.printStackTrace();
            MobclickAgent.reportError(MyApplication.getMInstance(), "跑步音频加载crash --> " + GsonUtil.GsonString(e));
        }
    }

    public static void removeCircleWave() {
        ValueAnimator valueAnimator2 = valueAnimator;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        List<Circle> list = circleList;
        if (list != null) {
            Iterator<Circle> it = list.iterator();
            while (it.hasNext()) {
                it.next().remove();
            }
            circleList.clear();
        }
    }

    public static void removeUnusedRecord() {
        new SafeAsyncTask<Void>() { // from class: com.zjwh.android_wh_physicalfitness.utils.Utils.3
            @Override // java.util.concurrent.Callable
            public Void call() throws Exception {
                DbManager db = Utils.getDb();
                List findAll = db.selector(SportRecord.class).where("isUpload", ContainerUtils.KEY_VALUE_DELIMITER, Boolean.FALSE).findAll();
                StringBuilder sb = new StringBuilder();
                if (findAll != null && findAll.size() > 0) {
                    sb.append("(");
                    int size = findAll.size();
                    for (int i = 0; i < size; i++) {
                        SportRecord sportRecord = (SportRecord) findAll.get(i);
                        if (i > 0) {
                            sb.append(",");
                        }
                        sb.append("'");
                        sb.append(sportRecord.getTimestamp());
                        sb.append("'");
                    }
                    sb.append(")");
                }
                if (TextUtils.isEmpty(sb.toString())) {
                    return null;
                }
                db.executeUpdateDelete("DELETE FROM sport_record WHERE timestamp NOT IN " + sb.toString());
                db.executeUpdateDelete("DELETE FROM my_location WHERE flag NOT IN " + sb.toString());
                db.executeUpdateDelete("DELETE FROM five_point WHERE flag NOT IN " + sb.toString());
                db.executeUpdateDelete("DELETE FROM steps_record WHERE flag NOT IN " + sb.toString());
                db.executeUpdateDelete("DELETE FROM speed_record WHERE flag NOT IN " + sb.toString());
                return null;
            }
        }.execute();
    }

    public static void removeUnusedRecordV2() {
        new SafeAsyncTask<Void>() { // from class: com.zjwh.android_wh_physicalfitness.utils.Utils.4
            @Override // java.util.concurrent.Callable
            public Void call() throws Exception {
                DbManager db = Utils.getDb();
                List findAll = db.selector(SportRecordV2.class).where("isUpload", ContainerUtils.KEY_VALUE_DELIMITER, Boolean.FALSE).findAll();
                StringBuilder sb = new StringBuilder();
                if (findAll != null && findAll.size() > 0) {
                    sb.append("(");
                    int size = findAll.size();
                    for (int i = 0; i < size; i++) {
                        SportRecordV2 sportRecordV2 = (SportRecordV2) findAll.get(i);
                        if (i > 0) {
                            sb.append(",");
                        }
                        sb.append("'");
                        sb.append(sportRecordV2.getTimestamp());
                        sb.append("'");
                    }
                    sb.append(")");
                }
                if (TextUtils.isEmpty(sb.toString())) {
                    return null;
                }
                db.executeUpdateDelete("DELETE FROM sportRecordV2 WHERE timestamp NOT IN " + sb.toString());
                db.executeUpdateDelete("DELETE FROM steps_record WHERE flag NOT IN " + sb.toString());
                return null;
            }
        }.execute();
    }

    public static void reportError(String error) {
        MobclickAgent.reportError(MyApplication.getMInstance(), error);
        SportLogUtils.getInstanceLog().writeLogToSDCard(error);
    }

    public static String resizeImg(String imgPath, int width, int height) {
        if (TextUtils.isEmpty(imgPath)) {
            return "";
        }
        return imgPath + "?x-oss-process=image/resize,m_fill,h_" + height + ",w_" + width;
    }

    public static int saveAndGetUnId() {
        int intValue = ((Integer) SPUtils.getParam(SpKey.SP_KEY_RUN_UNID, -1)).intValue();
        String str = (String) SPUtils.getParam(SpKey.SP_KEY_RUN_CAMPUS, "");
        UserInfo userInfo = UserManager.getInstance().getUserInfo();
        if (userInfo != null) {
            if (intValue == -1) {
                intValue = userInfo.getUnid();
            }
            if (TextUtils.isEmpty(str)) {
                str = userInfo.getCampusName();
            }
        }
        if (intValue == -1) {
            return -1;
        }
        NearBySchoolBean nearBySchoolBean = new NearBySchoolBean(intValue, str);
        DbManager db = getDb();
        try {
            if (db.selector(NearBySchoolBean.class).where(WhereBuilder.b("unid", ContainerUtils.KEY_VALUE_DELIMITER, Integer.valueOf(nearBySchoolBean.getUnid()))).findAll() != null) {
                db.delete(NearBySchoolBean.class, WhereBuilder.b("unid", ContainerUtils.KEY_VALUE_DELIMITER, Integer.valueOf(nearBySchoolBean.getUnid())));
                db.save(nearBySchoolBean);
            } else {
                db.save(nearBySchoolBean);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return intValue;
    }

    public static void saveUsedTopicTag(int topicId, String topicTitle, long time) {
        TopicTagBean topicTagBean = new TopicTagBean(topicId, topicTitle, time);
        DbManager db = getDb();
        try {
            if (db.selector(TopicTagBean.class).where("topicId", ContainerUtils.KEY_VALUE_DELIMITER, Integer.valueOf(topicId)).findAll() != null) {
                db.delete(TopicTagBean.class, WhereBuilder.b("topicId", ContainerUtils.KEY_VALUE_DELIMITER, Integer.valueOf(topicId)));
                db.save(topicTagBean);
            } else {
                db.save(topicTagBean);
            }
        } catch (DbException e) {
            e.printStackTrace();
        }
    }

    public static Activity scanForActivity(Context cont) {
        if (cont == null) {
            return null;
        }
        if (cont instanceof Activity) {
            return (Activity) cont;
        }
        if (cont instanceof ContextWrapper) {
            return scanForActivity(((ContextWrapper) cont).getBaseContext());
        }
        return null;
    }

    public static void setBackgroundDrawable(View view, Drawable drawable) {
        view.setBackground(drawable);
    }

    public static void setIcon(Context context, String iconUrl, ImageView ivHead, int sex) {
        try {
            int i = sex == Constant.getFemale() ? R.drawable.default_round_female : R.drawable.default_round_male;
            if (TextUtils.isEmpty(iconUrl)) {
                Glide.with(context).load(Integer.valueOf(i)).apply((BaseRequestOptions<?>) new RequestOptions().circleCrop()).into(ivHead);
            } else {
                Glide.with(context).load(userIcon(iconUrl)).apply((BaseRequestOptions<?>) new RequestOptions().placeholder(i).error(i).circleCrop()).into(ivHead);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static boolean setSoundPoolVolumeToPercent(Context context, int percent) {
        int streamMaxVolume;
        try {
            AudioManager audioManager = (AudioManager) context.getSystemService("audio");
            if (audioManager != null && (streamMaxVolume = audioManager.getStreamMaxVolume(3)) > 0) {
                audioManager.setStreamVolume(3, Math.max(0, Math.min((int) Math.round((percent * streamMaxVolume) / 100.0d), streamMaxVolume)), 1);
                return true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public static void setTextFont(Context context, TextView tv2, String fontpath) {
        try {
            tv2.setTypeface(Typeface.createFromAsset(context.getAssets(), fontpath));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void setTvBackgroundColor(View view, String name) {
        if (TextUtils.isEmpty(name)) {
            return;
        }
        ((GradientDrawable) view.getBackground()).setColor(ContextCompat.getColor(view.getContext(), mDepartmentRankBgColors[name.hashCode() % 23]));
    }

    @SuppressLint({"SetJavaScriptEnabled", "ClickableViewAccessibility"})
    public static void setWebViewSetting(final WebView webView) {
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setGeolocationDatabasePath(webView.getContext().getApplicationContext().getDir("database", 0).getPath());
        settings.setSavePassword(false);
        settings.setDomStorageEnabled(true);
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);
        settings.setAllowFileAccess(true);
        settings.setAllowFileAccessFromFileURLs(false);
        settings.setAllowUniversalAccessFromFileURLs(false);
        settings.setCacheMode(2);
        settings.setSupportZoom(true);
        settings.setDisplayZoomControls(false);
        settings.setGeolocationEnabled(true);
        settings.setDatabaseEnabled(true);
        settings.setUserAgentString(settings.getUserAgentString() + " sportWorld");
        settings.setMixedContentMode(0);
        CookieManager.getInstance().setAcceptThirdPartyCookies(webView, true);
        webView.setOnTouchListener(new View.OnTouchListener() { // from class: o01
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                boolean lambda$setWebViewSetting$1;
                lambda$setWebViewSetting$1 = Utils.lambda$setWebViewSetting$1(view, motionEvent);
                return lambda$setWebViewSetting$1;
            }
        });
        webView.setOnLongClickListener(new AnonymousClass6(webView));
    }

    public static void showNifty(Activity act, int msgResId) {
        showNifty(act, act.getString(msgResId));
    }

    public static String uncompress(String str) throws IOException {
        if (str == null || str.length() == 0) {
            return str;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        GZIPInputStream gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream(str.getBytes("ISO-8859-1")));
        byte[] bArr = new byte[256];
        while (true) {
            int read = gZIPInputStream.read(bArr);
            if (read < 0) {
                return byteArrayOutputStream.toString();
            }
            byteArrayOutputStream.write(bArr, 0, read);
        }
    }

    public static void updateDataRecord() {
        new SafeAsyncTask<Void>() { // from class: com.zjwh.android_wh_physicalfitness.utils.Utils.2
            @Override // java.util.concurrent.Callable
            public Void call() throws Exception {
                DbManager db = x.getDb(MyApplication.getMInstance().getDaoConfigOld());
                DbManager db2 = Utils.getDb();
                List findAll = db.selector(SportRecord.class).where("isUpload", ContainerUtils.KEY_VALUE_DELIMITER, Boolean.FALSE).findAll();
                if (findAll != null && !findAll.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList arrayList5 = new ArrayList();
                    db2.saveBindingId(findAll);
                    Iterator it = findAll.iterator();
                    while (it.hasNext()) {
                        long timestamp = ((SportRecord) it.next()).getTimestamp();
                        Iterator it2 = it;
                        List findAll2 = db.selector(MyLocation.class).where("flag", ContainerUtils.KEY_VALUE_DELIMITER, Long.valueOf(timestamp)).findAll();
                        if (findAll2 != null && !findAll2.isEmpty()) {
                            arrayList.addAll(findAll2);
                        }
                        List findAll3 = db.selector(StepsPerTenSec.class).where("flag", ContainerUtils.KEY_VALUE_DELIMITER, Long.valueOf(timestamp)).findAll();
                        if (findAll3 != null && !findAll3.isEmpty()) {
                            arrayList2.addAll(findAll3);
                        }
                        List findAll4 = db.selector(SpeedPerTenSec.class).where("flag", ContainerUtils.KEY_VALUE_DELIMITER, Long.valueOf(timestamp)).findAll();
                        if (findAll4 != null && !findAll4.isEmpty()) {
                            arrayList3.addAll(findAll4);
                        }
                        try {
                            List findAll5 = db.selector(FivePoint.class).where("flag", ContainerUtils.KEY_VALUE_DELIMITER, Long.valueOf(timestamp)).findAll();
                            if (findAll5 != null && !findAll5.isEmpty()) {
                                arrayList4.addAll(findAll5);
                            }
                        } catch (Exception unused) {
                        }
                        try {
                            List findAll6 = db.selector(AnalysisStateDB.class).where("flag", ContainerUtils.KEY_VALUE_DELIMITER, Long.valueOf(timestamp)).orderBy("id", false).findAll();
                            if (findAll6 != null && !findAll6.isEmpty()) {
                                arrayList5.addAll(findAll6);
                            }
                        } catch (Exception unused2) {
                        }
                        it = it2;
                    }
                    if (!arrayList.isEmpty()) {
                        db2.saveBindingId(arrayList);
                    }
                    if (!arrayList2.isEmpty()) {
                        db2.saveBindingId(arrayList2);
                    }
                    if (!arrayList3.isEmpty()) {
                        db2.saveBindingId(arrayList3);
                    }
                    if (!arrayList4.isEmpty()) {
                        db2.saveBindingId(arrayList4);
                    }
                    if (!arrayList5.isEmpty()) {
                        db2.saveBindingId(arrayList5);
                    }
                    db.delete(findAll);
                }
                List<SportRecordV2> findAll7 = db.selector(SportRecordV2.class).where("isUpload", ContainerUtils.KEY_VALUE_DELIMITER, Boolean.FALSE).findAll();
                if (findAll7 == null || findAll7.isEmpty()) {
                    return null;
                }
                ArrayList arrayList6 = new ArrayList();
                db2.saveBindingId(findAll7);
                for (SportRecordV2 sportRecordV2 : findAll7) {
                    List findAll8 = db.selector(StepsPerTenSec.class).where("flag", ContainerUtils.KEY_VALUE_DELIMITER, Long.valueOf(sportRecordV2.getTimestamp())).findAll();
                    if (findAll8 != null && !findAll8.isEmpty()) {
                        arrayList6.addAll(findAll8);
                    }
                    db.delete(sportRecordV2);
                }
                if (arrayList6.isEmpty()) {
                    return null;
                }
                db2.saveBindingId(arrayList6);
                return null;
            }
        }.execute();
    }

    public static String userIcon(String icon) {
        return icon.replace("gxapp-images.oss-cn-qingdao.aliyuncs.com", "gxapp-images.iydsj.com").replace("gxapp-images.obs.cn-east-3.myhuaweicloud.com", "gxapp-images.iydsj.com");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Bitmap webData2bitmap(String data) {
        byte[] decode = Base64.decode(data.split(",")[1], 0);
        return BitmapFactory.decodeByteArray(decode, 0, decode.length);
    }

    public boolean isMobileAva(@NonNull Context context) {
        boolean z = false;
        for (NetworkInfo networkInfo : ((ConnectivityManager) context.getSystemService("connectivity")).getAllNetworkInfo()) {
            if (networkInfo.getTypeName().equalsIgnoreCase("MOBILE") && networkInfo.isConnected()) {
                z = true;
            }
        }
        return z;
    }

    public boolean isWifiCon(@NonNull Context context) {
        boolean z = false;
        for (NetworkInfo networkInfo : ((ConnectivityManager) context.getSystemService("connectivity")).getAllNetworkInfo()) {
            if (networkInfo.getTypeName().equalsIgnoreCase("WIFI") && networkInfo.isConnected()) {
                z = true;
            }
        }
        return z;
    }

    public static void showNifty(Activity act, String msg) {
        if (act.isFinishing()) {
            return;
        }
        NiftyNotificationView.build(act, msg, Effects.standard, android.R.id.content, new Configuration.Builder().setAnimDuration(700L).setDispalyDuration(3000L).setBackgroundColor("#FFFF4438").setTextColor("#FFFFFFFF").setViewHeight(DensityUtil.dip2px(100.0f)).setTextLines(5).setTextGravity(17).build()).show();
    }
}
