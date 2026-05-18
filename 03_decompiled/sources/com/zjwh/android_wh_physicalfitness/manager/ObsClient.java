package com.zjwh.android_wh_physicalfitness.manager;

import android.content.Context;
import com.amap.api.col.p0003nsl.nt;
import com.huawei.hms.ads.jsb.constant.Constant;
import com.huawei.hms.framework.common.BundleUtil;
import com.zjwh.android_wh_physicalfitness.entity.rundata.RunDataEntity;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.OutIndoorManager;
import java.io.File;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0006J>\u0010\r\u001a\u00020\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00102\u0006\u0010\u0011\u001a\u00020\u00042\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000e0\u0012H\u0082@¢\u0006\u0002\u0010\u0014JJ\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00182\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000e0\u00122\u0016\u0010\u001a\u001a\u0012\u0012\b\u0012\u00060\u001bj\u0002`\u001c\u0012\u0004\u0012\u00020\u000e0\u0012H\u0086@¢\u0006\u0002\u0010\u001dJ\u001a\u0010\u001e\u001a\u00020\u001f2\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e0\u0012JZ\u0010 \u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00182\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000e0\u00122\u0016\u0010\u001a\u001a\u0012\u0012\b\u0012\u00060\u001bj\u0002`\u001c\u0012\u0004\u0012\u00020\u000e0\u0012H\u0086@¢\u0006\u0002\u0010#J\u0010\u0010$\u001a\u00020\u00042\u0006\u0010%\u001a\u00020\u0018H\u0002J\u0006\u0010&\u001a\u00020\u0004J\u0006\u0010'\u001a\u00020\u0004Jf\u0010(\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020*2\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e0\u00122\u0006\u0010,\u001a\u00020\u00042\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00102\u0006\u0010\u0011\u001a\u00020\u00042\u0016\u0010-\u001a\u0012\u0012\b\u0012\u00060\u001bj\u0002`\u001c\u0012\u0004\u0012\u00020\u000e0\u0012H\u0082@¢\u0006\u0002\u0010.J:\u0010/\u001a\u0002002\u0006\u0010)\u001a\u00020*2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00102\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u00101\u001a\u00020\u0004H\u0082@¢\u0006\u0002\u00102Jy\u00103\u001a\u00020\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00102\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u00104\u001a\u0002052\u0006\u00101\u001a\u00020\u00042\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e0\u00122\u0006\u0010,\u001a\u00020\u00042!\u0010\u001a\u001a\u001d\u0012\u0013\u0012\u001106¢\u0006\f\b7\u0012\b\b8\u0012\u0004\b\b(9\u0012\u0004\u0012\u00020\u000e0\u0012H\u0082@¢\u0006\u0002\u0010:J.\u0010;\u001a\u0002002\u0006\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020*2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0006H\u0086@¢\u0006\u0002\u0010?JB\u0010@\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020*2\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e0\u00122\u0016\u0010-\u001a\u0012\u0012\b\u0012\u00060\u001bj\u0002`\u001c\u0012\u0004\u0012\u00020\u000e0\u0012H\u0086@¢\u0006\u0002\u0010AJU\u0010B\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u00042\u0006\u0010C\u001a\u00020D2\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e0\u00122!\u0010\u001a\u001a\u001d\u0012\u0013\u0012\u001106¢\u0006\f\b7\u0012\b\b8\u0012\u0004\b\b(9\u0012\u0004\u0012\u00020\u000e0\u0012H\u0086@¢\u0006\u0002\u0010EJB\u0010F\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020*2\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e0\u00122\u0016\u0010-\u001a\u0012\u0012\b\u0012\u00060\u001bj\u0002`\u001c\u0012\u0004\u0012\u00020\u000e0\u0012H\u0086@¢\u0006\u0002\u0010AR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0012\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006G"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/manager/ObsClient;", "", "()V", "APPLICATION_GZIP", "", "getSportType", "", "imageHost", "jsonHost", "videoHost", "appLogObjectKey", "dateYmd", "uid", "download", "", "actualSignedRequestHeaders", "", "signedUrl", "Lkotlin/Function1;", "Lorg/json/JSONObject;", "(Ljava/util/Map;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "downloadJsonSync", "rrids", "types", "Lcom/zjwh/android_wh_physicalfitness/utils/OutIndoorManager$TYPE;", "success", "failure", "Ljava/lang/Exception;", "Lkotlin/Exception;", "(ILcom/zjwh/android_wh_physicalfitness/utils/OutIndoorManager$TYPE;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "downloadOAid", "Lkotlinx/coroutines/Job;", "downloadTimeJsonSync", "startTime", Constant.MAP_KEY_UUID, "(Ljava/lang/String;Ljava/lang/String;ILcom/zjwh/android_wh_physicalfitness/utils/OutIndoorManager$TYPE;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getType", "type", "getTypeIndoor", "getTypeOutdoor", "putObsFile", "file", "Ljava/io/File;", "uploadSuccess", "jsonUrl", "uploadError", "(Ljava/io/File;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "putObsFileWithContentType", "", "contentType", "(Ljava/io/File;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "putObst", "content", "", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/HttpResult$Error;", "Lkotlin/ParameterName;", "name", nt.h, "(Ljava/util/Map;Ljava/lang/String;[BLjava/lang/String;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uploadAppDiagNdjson", "context", "Landroid/content/Context;", "plainNdjsonFile", "(Landroid/content/Context;Ljava/io/File;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uploadImageFile", "(Ljava/io/File;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uploadStartTimeRunData", "json", "Lcom/zjwh/android_wh_physicalfitness/entity/rundata/RunDataEntity;", "(Ljava/lang/String;Lcom/zjwh/android_wh_physicalfitness/entity/rundata/RunDataEntity;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uploadVideoFile", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ObsClient {

    @NotNull
    private static final String APPLICATION_GZIP = "application/gzip";

    @NotNull
    public static final ObsClient INSTANCE = new ObsClient();

    @JvmField
    public static int getSportType = 0;

    @NotNull
    private static final String imageHost = "https://gxapp-images.iydsj.com/";

    @NotNull
    private static final String jsonHost = "https://iydsj-hbase-hot.obs.cn-east-3.myhuaweicloud.com/";

    @NotNull
    private static final String videoHost = "https://gxapp-vedio.iydsj.com/";

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OutIndoorManager.TYPE.values().length];
            try {
                iArr[OutIndoorManager.TYPE.INDOOR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OutIndoorManager.TYPE.OUTDOOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private ObsClient() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object download(Map<String, String> map, String str, Function1<? super JSONObject, Unit> function1, Continuation<? super Unit> continuation) {
        Object withContext = BuildersKt.withContext(Dispatchers.getIO(), new ObsClient$download$2(map, str, function1, null), continuation);
        return withContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? withContext : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getType(OutIndoorManager.TYPE type) {
        int i = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
        if (i == 1) {
            return getTypeIndoor();
        }
        if (i == 2) {
            return getTypeOutdoor();
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object putObsFile(File file, Function1<? super String, Unit> function1, String str, Map<String, String> map, String str2, Function1<? super Exception, Unit> function12, Continuation<? super Unit> continuation) {
        Object withContext = BuildersKt.withContext(Dispatchers.getIO(), new ObsClient$putObsFile$2(map, str2, file, function1, str, function12, null), continuation);
        return withContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? withContext : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object putObsFileWithContentType(File file, Map<String, String> map, String str, String str2, Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new ObsClient$putObsFileWithContentType$2(map, str, file, str2, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object putObst(Map<String, String> map, String str, byte[] bArr, String str2, Function1<? super String, Unit> function1, String str3, Function1<? super HttpResult.Error, Unit> function12, Continuation<? super Unit> continuation) {
        Object withContext = BuildersKt.withContext(Dispatchers.getIO(), new ObsClient$putObst$2(map, str, bArr, str2, function1, str3, function12, null), continuation);
        return withContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? withContext : Unit.INSTANCE;
    }

    @NotNull
    public final String appLogObjectKey(@NotNull String dateYmd, int uid) {
        Intrinsics.checkNotNullParameter(dateYmd, "dateYmd");
        return "app_log/" + dateYmd + "/" + uid + BundleUtil.UNDERLINE_TAG + dateYmd + "_0.gz";
    }

    @Nullable
    public final Object downloadJsonSync(int i, @NotNull OutIndoorManager.TYPE type, @NotNull Function1<? super JSONObject, Unit> function1, @NotNull Function1<? super Exception, Unit> function12, @NotNull Continuation<? super Unit> continuation) {
        Object withContext = BuildersKt.withContext(Dispatchers.getIO(), new ObsClient$downloadJsonSync$2(i, type, function12, function1, null), continuation);
        return withContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? withContext : Unit.INSTANCE;
    }

    @NotNull
    public final Job downloadOAid(@NotNull final Function1<? super String, Unit> success) {
        Intrinsics.checkNotNullParameter(success, "success");
        return AppExtendKt.collectEx(FlowKt.flowOn(FlowKt.m2405catch(FlowKt.flow(new ObsClient$downloadOAid$1(null)), new ObsClient$downloadOAid$2(success, null)), Dispatchers.getIO()), new Function1<String, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.manager.ObsClient$downloadOAid$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull String collectEx) {
                Intrinsics.checkNotNullParameter(collectEx, "$this$collectEx");
                success.invoke(collectEx);
            }
        });
    }

    @Nullable
    public final Object downloadTimeJsonSync(@NotNull String str, @NotNull String str2, int i, @NotNull OutIndoorManager.TYPE type, @NotNull Function1<? super JSONObject, Unit> function1, @NotNull Function1<? super Exception, Unit> function12, @NotNull Continuation<? super Unit> continuation) {
        Object withContext = BuildersKt.withContext(Dispatchers.getIO(), new ObsClient$downloadTimeJsonSync$2(type, str, str2, i, function1, function12, null), continuation);
        return withContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? withContext : Unit.INSTANCE;
    }

    @NotNull
    public final String getTypeIndoor() {
        return "indoor_json";
    }

    @NotNull
    public final String getTypeOutdoor() {
        return "run_data";
    }

    @Nullable
    public final Object uploadAppDiagNdjson(@NotNull Context context, @NotNull File file, @NotNull String str, int i, @NotNull Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new ObsClient$uploadAppDiagNdjson$2(context, i, str, file, null), continuation);
    }

    @Nullable
    public final Object uploadImageFile(@NotNull File file, @NotNull Function1<? super String, Unit> function1, @NotNull Function1<? super Exception, Unit> function12, @NotNull Continuation<? super Unit> continuation) {
        Object withContext = BuildersKt.withContext(Dispatchers.getIO(), new ObsClient$uploadImageFile$2(file, function12, function1, null), continuation);
        return withContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? withContext : Unit.INSTANCE;
    }

    @Nullable
    public final Object uploadStartTimeRunData(@NotNull String str, @NotNull RunDataEntity runDataEntity, @NotNull Function1<? super String, Unit> function1, @NotNull Function1<? super HttpResult.Error, Unit> function12, @NotNull Continuation<? super Unit> continuation) {
        Object withContext = BuildersKt.withContext(Dispatchers.getIO(), new ObsClient$uploadStartTimeRunData$2(runDataEntity, str, function12, function1, null), continuation);
        return withContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? withContext : Unit.INSTANCE;
    }

    @Nullable
    public final Object uploadVideoFile(@NotNull File file, @NotNull Function1<? super String, Unit> function1, @NotNull Function1<? super Exception, Unit> function12, @NotNull Continuation<? super Unit> continuation) {
        Object withContext = BuildersKt.withContext(Dispatchers.getIO(), new ObsClient$uploadVideoFile$2(file, function12, function1, null), continuation);
        return withContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? withContext : Unit.INSTANCE;
    }
}
