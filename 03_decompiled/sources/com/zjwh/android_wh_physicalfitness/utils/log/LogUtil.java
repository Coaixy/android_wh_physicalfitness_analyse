package com.zjwh.android_wh_physicalfitness.utils.log;

import com.amap.api.col.p0003nsl.nt;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.baidu.mobads.sdk.internal.cb;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.kuaishou.weapon.p0.t;
import com.vivo.push.PushClientConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0017B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004J\u000e\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004J\u000e\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0004H\u0002J\u0018\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u0004H\u0002J \u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0002J \u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0002J \u0010\u0013\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0004H\u0002J\u000e\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/log/LogUtil;", "", "()V", "TAG", "", t.t, "", "msg", nt.h, "i", "isJson", "", "json", "log", RemoteMessageConst.Notification.PRIORITY, "Lcom/zjwh/android_wh_physicalfitness/utils/log/LogUtil$PRIORITY;", "print", PushClientConstants.TAG_CLASS_NAME, "printJson", "printLog", "tag", "logMsg", IAdInterListener.AdReqParam.WIDTH, "PRIORITY", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLogUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LogUtil.kt\ncom/zjwh/android_wh_physicalfitness/utils/log/LogUtil\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,104:1\n1855#2,2:105\n37#3,2:107\n*S KotlinDebug\n*F\n+ 1 LogUtil.kt\ncom/zjwh/android_wh_physicalfitness/utils/log/LogUtil\n*L\n54#1:105,2\n83#1:107,2\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class LogUtil {

    @NotNull
    public static final LogUtil INSTANCE = new LogUtil();

    @NotNull
    private static final String TAG = "ApiCallLog";

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/log/LogUtil$PRIORITY;", "", "(Ljava/lang/String;I)V", "DEBUG", "INFO", "WARN", cb.l, "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class PRIORITY {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ PRIORITY[] $VALUES;
        public static final PRIORITY DEBUG = new PRIORITY("DEBUG", 0);
        public static final PRIORITY INFO = new PRIORITY("INFO", 1);
        public static final PRIORITY WARN = new PRIORITY("WARN", 2);
        public static final PRIORITY ERROR = new PRIORITY(cb.l, 3);

        private static final /* synthetic */ PRIORITY[] $values() {
            return new PRIORITY[]{DEBUG, INFO, WARN, ERROR};
        }

        static {
            PRIORITY[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private PRIORITY(String str, int i) {
        }

        @NotNull
        public static EnumEntries<PRIORITY> getEntries() {
            return $ENTRIES;
        }

        public static PRIORITY valueOf(String str) {
            return (PRIORITY) Enum.valueOf(PRIORITY.class, str);
        }

        public static PRIORITY[] values() {
            return (PRIORITY[]) $VALUES.clone();
        }
    }

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PRIORITY.values().length];
            try {
                iArr[PRIORITY.DEBUG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PRIORITY.INFO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PRIORITY.WARN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PRIORITY.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private LogUtil() {
    }

    private final boolean isJson(String json) {
        return StringsKt.startsWith$default(json, "{", false, 2, (Object) null) || StringsKt.startsWith$default(json, "[", false, 2, (Object) null);
    }

    private final void log(PRIORITY priority, String msg) {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        String fileName = stackTrace[4].getFileName();
        String methodName = stackTrace[4].getMethodName();
        String str = "[(" + fileName + ":" + stackTrace[4].getLineNumber() + ")#" + methodName + "]";
        try {
            Intrinsics.checkNotNull(fileName);
            printLog(priority, fileName, "╔═══════════════════════════════════════════════════════════════════════════════════════");
            print(priority, fileName, "ThreadName：" + Thread.currentThread().getName());
            print(priority, fileName, "invoke: " + str);
            print(priority, fileName, msg);
            print(priority, fileName, String.valueOf(Unit.INSTANCE));
            printLog(priority, fileName, "╚═══════════════════════════════════════════════════════════════════════════════════════");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private final void print(PRIORITY priority, String className, String msg) {
        for (String str : StringsKt.split$default((CharSequence) msg, new String[]{"\n"}, false, 0, 6, (Object) null)) {
            LogUtil logUtil = INSTANCE;
            if (logUtil.isJson(str)) {
                logUtil.printJson(priority, className, str);
            } else {
                logUtil.printLog(priority, className, "║ " + str);
            }
        }
    }

    private final void printJson(PRIORITY priority, String className, String json) {
        String jSONArray;
        if (StringsKt.startsWith$default(json, "{", false, 2, (Object) null)) {
            jSONArray = new JSONObject(json).toString(4);
        } else {
            if (!StringsKt.startsWith$default(json, "[", false, 2, (Object) null)) {
                printLog(priority, className, "║ " + json);
                return;
            }
            jSONArray = new JSONArray(json).toString(4);
        }
        String str = System.getProperty("line.separator") + jSONArray;
        String property = System.getProperty("line.separator");
        Intrinsics.checkNotNullExpressionValue(property, "getProperty(...)");
        for (String str2 : (String[]) StringsKt.split$default((CharSequence) str, new String[]{property}, false, 0, 6, (Object) null).toArray(new String[0])) {
            printLog(priority, className, "║ " + str2);
        }
    }

    private final void printLog(PRIORITY priority, String tag, String logMsg) {
        int i = WhenMappings.$EnumSwitchMapping$0[priority.ordinal()];
    }

    public final void d(@NotNull String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        log(PRIORITY.DEBUG, msg);
    }

    public final void e(@NotNull String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        log(PRIORITY.ERROR, msg);
    }

    public final void i(@NotNull String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        log(PRIORITY.INFO, msg);
    }

    public final void w(@NotNull String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        log(PRIORITY.WARN, msg);
    }
}
