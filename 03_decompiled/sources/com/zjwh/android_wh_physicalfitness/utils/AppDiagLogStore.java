package com.zjwh.android_wh_physicalfitness.utils;

import android.content.Context;
import com.huawei.hms.framework.common.BundleUtil;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.igexin.assist.sdk.AssistPushConsts;
import com.tianmu.biz.bean.AdType;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.FilesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001 B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0007J\u0018\u0010\u0010\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0004H\u0002J\u0016\u0010\u0012\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0004J\u0006\u0010\u0014\u001a\u00020\u0004J\u001c\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00162\u0006\u0010\u0018\u001a\u00020\u0019J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0018\u001a\u00020\u0019J\b\u0010\u001b\u001a\u00020\u0004H\u0002J\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00190\u001d2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\u001e\u001a\u00020\u00192\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\u001f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/AppDiagLogStore;", "", "()V", "FILE_PREFIX", "", "FILE_SUFFIX", "SUB_DIR", "appendLock", "appendJsonLine", "", "context", "Landroid/content/Context;", "json", "Lorg/json/JSONObject;", AdType.TYPE_FLOW, "Lcom/zjwh/android_wh_physicalfitness/utils/AppDiagLogStore$DiagFlow;", "appendNdjsonLine", AssistPushConsts.MSG_TYPE_PAYLOAD, "appendTextLine", "line", "dayKeyYmd", "extractUidAndYmd", "Lkotlin/Pair;", "", "file", "Ljava/io/File;", "extractYmd", "insertTimeYmdHms", "listNdjsonFiles", "", "logDir", "pruneOldFiles", "DiagFlow", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAppDiagLogStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppDiagLogStore.kt\ncom/zjwh/android_wh_physicalfitness/utils/AppDiagLogStore\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,128:1\n1#2:129\n13309#3,2:130\n3792#3:132\n4307#3,2:133\n1064#4,2:135\n1064#4,2:137\n*S KotlinDebug\n*F\n+ 1 AppDiagLogStore.kt\ncom/zjwh/android_wh_physicalfitness/utils/AppDiagLogStore\n*L\n90#1:130,2\n100#1:132\n100#1:133,2\n120#1:135,2\n121#1:137,2\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class AppDiagLogStore {

    @NotNull
    private static final String FILE_PREFIX = "app_diag_";

    @NotNull
    private static final String FILE_SUFFIX = ".ndjson";

    @NotNull
    private static final String SUB_DIR = "app_diag_logs";

    @NotNull
    public static final AppDiagLogStore INSTANCE = new AppDiagLogStore();

    @NotNull
    private static final Object appendLock = new Object();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/AppDiagLogStore$DiagFlow;", "", "(Ljava/lang/String;I)V", "SENSOR", "GENERAL", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class DiagFlow {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ DiagFlow[] $VALUES;
        public static final DiagFlow SENSOR = new DiagFlow("SENSOR", 0);
        public static final DiagFlow GENERAL = new DiagFlow("GENERAL", 1);

        private static final /* synthetic */ DiagFlow[] $values() {
            return new DiagFlow[]{SENSOR, GENERAL};
        }

        static {
            DiagFlow[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private DiagFlow(String str, int i) {
        }

        @NotNull
        public static EnumEntries<DiagFlow> getEntries() {
            return $ENTRIES;
        }

        public static DiagFlow valueOf(String str) {
            return (DiagFlow) Enum.valueOf(DiagFlow.class, str);
        }

        public static DiagFlow[] values() {
            return (DiagFlow[]) $VALUES.clone();
        }
    }

    private AppDiagLogStore() {
    }

    public static /* synthetic */ void appendJsonLine$default(AppDiagLogStore appDiagLogStore, Context context, JSONObject jSONObject, DiagFlow diagFlow, int i, Object obj) {
        if ((i & 4) != 0) {
            diagFlow = DiagFlow.GENERAL;
        }
        appDiagLogStore.appendJsonLine(context, jSONObject, diagFlow);
    }

    private final void appendNdjsonLine(Context context, String payload) {
        if (UserManager.getInstance() == null) {
            return;
        }
        int uId = UserManager.getInstance().getUId();
        if (uId <= 0) {
            uId = 0;
        }
        String dayKeyYmd = dayKeyYmd();
        File file = new File(logDir(context), FILE_PREFIX + uId + BundleUtil.UNDERLINE_TAG + dayKeyYmd + FILE_SUFFIX);
        String trimEnd = StringsKt.trimEnd(payload, '\r', '\n');
        StringBuilder sb = new StringBuilder();
        sb.append(trimEnd);
        sb.append("\n");
        String sb2 = sb.toString();
        AppExtendKt.log(sb2, "LogStore");
        synchronized (appendLock) {
            FilesKt.appendText(file, sb2, Charsets.UTF_8);
            Unit unit = Unit.INSTANCE;
        }
    }

    private final String insertTimeYmdHms() {
        String format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.CHINA).format(new Date());
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    @JvmOverloads
    public final void appendJsonLine(@NotNull Context context, @NotNull JSONObject json) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(json, "json");
        appendJsonLine$default(this, context, json, null, 4, null);
    }

    public final void appendTextLine(@NotNull Context context, @NotNull String line) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(line, "line");
        appendNdjsonLine(context, insertTimeYmdHms() + PPSLabelView.Code + line);
    }

    @NotNull
    public final String dayKeyYmd() {
        String format = new SimpleDateFormat("yyyyMMdd", Locale.CHINA).format(new Date());
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    @Nullable
    public final Pair<Integer, String> extractUidAndYmd(@NotNull File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        String name = file.getName();
        Intrinsics.checkNotNull(name);
        if (StringsKt.endsWith$default(name, FILE_SUFFIX, false, 2, (Object) null) && StringsKt.startsWith$default(name, FILE_PREFIX, false, 2, (Object) null)) {
            List split$default = StringsKt.split$default((CharSequence) StringsKt.removeSuffix(StringsKt.removePrefix(name, (CharSequence) FILE_PREFIX), (CharSequence) FILE_SUFFIX), new char[]{'_'}, false, 0, 6, (Object) null);
            if (split$default.size() != 2) {
                return null;
            }
            String str = (String) split$default.get(0);
            String str2 = (String) split$default.get(1);
            if (str.length() > 0) {
                int i = 0;
                while (true) {
                    if (i < str.length()) {
                        if (!Character.isDigit(str.charAt(i))) {
                            break;
                        }
                        i++;
                    } else if (str2.length() == 8) {
                        for (int i2 = 0; i2 < str2.length(); i2++) {
                            if (Character.isDigit(str2.charAt(i2))) {
                            }
                        }
                        return new Pair<>(Integer.valueOf(Integer.parseInt(str)), str2);
                    }
                }
            }
        }
        return null;
    }

    @Nullable
    public final String extractYmd(@NotNull File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        Pair<Integer, String> extractUidAndYmd = extractUidAndYmd(file);
        if (extractUidAndYmd != null) {
            return extractUidAndYmd.getSecond();
        }
        return null;
    }

    @NotNull
    public final List<File> listNdjsonFiles(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File[] listFiles = logDir(context).listFiles();
        if (listFiles == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (File file : listFiles) {
            if (file.isFile()) {
                String name = file.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                if (StringsKt.endsWith$default(name, FILE_SUFFIX, false, 2, (Object) null) && file.length() > 0) {
                    String name2 = file.getName();
                    Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                    if (StringsKt.startsWith$default(name2, FILE_PREFIX, false, 2, (Object) null)) {
                        AppDiagLogStore appDiagLogStore = INSTANCE;
                        Intrinsics.checkNotNull(file);
                        if (appDiagLogStore.extractUidAndYmd(file) != null) {
                            arrayList.add(file);
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    @NotNull
    public final File logDir(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File file = new File(context.getFilesDir(), SUB_DIR);
        file.mkdirs();
        return file;
    }

    public final void pruneOldFiles(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Calendar calendar = Calendar.getInstance();
        calendar.add(6, -7);
        String format = new SimpleDateFormat("yyyyMMdd", Locale.US).format(calendar.getTime());
        File[] listFiles = logDir(context).listFiles();
        if (listFiles != null) {
            for (File file : listFiles) {
                AppDiagLogStore appDiagLogStore = INSTANCE;
                Intrinsics.checkNotNull(file);
                String extractYmd = appDiagLogStore.extractYmd(file);
                if (extractYmd != null) {
                    Intrinsics.checkNotNull(format);
                    if (extractYmd.compareTo(format) < 0) {
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            Result.m863constructorimpl(Boolean.valueOf(file.delete()));
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.INSTANCE;
                            Result.m863constructorimpl(ResultKt.createFailure(th));
                        }
                    }
                }
            }
        }
    }

    @JvmOverloads
    public final void appendJsonLine(@NotNull Context context, @NotNull JSONObject json, @NotNull DiagFlow flow) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(flow, "flow");
        JSONObject jSONObject = new JSONObject(json.toString());
        jSONObject.put("insertTime", INSTANCE.insertTimeYmdHms());
        String lowerCase = flow.name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        jSONObject.put(AdType.TYPE_FLOW, lowerCase);
        String jSONObject2 = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
        appendNdjsonLine(context, jSONObject2);
    }
}
