package com.zjwh.android_wh_physicalfitness.utils.rundata;

import androidx.exifinterface.media.ExifInterface;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.huawei.hms.ads.jsb.constant.Constant;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.tencent.smtt.sdk.TbsListener;
import com.zjwh.android_wh_physicalfitness.application.MyApplication;
import com.zjwh.android_wh_physicalfitness.entity.GetDrawChanceBean;
import com.zjwh.android_wh_physicalfitness.entity.database.AnalysisStateDB;
import com.zjwh.android_wh_physicalfitness.entity.database.FivePoint;
import com.zjwh.android_wh_physicalfitness.entity.database.MyLocation;
import com.zjwh.android_wh_physicalfitness.entity.database.SpeedPerTenSec;
import com.zjwh.android_wh_physicalfitness.entity.database.SportRecord;
import com.zjwh.android_wh_physicalfitness.entity.database.SportRecordV2;
import com.zjwh.android_wh_physicalfitness.entity.database.StepsPerTenSec;
import com.zjwh.android_wh_physicalfitness.entity.rundata.RunDataEntity;
import com.zjwh.android_wh_physicalfitness.entity.rundata.RunFaceCheckEntity;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.mvi.WebViewActivity;
import com.zjwh.android_wh_physicalfitness.net.CommonApiManager;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.DbUtils;
import com.zjwh.android_wh_physicalfitness.utils.DeepKnowUtils;
import com.zjwh.android_wh_physicalfitness.utils.MyRunningGoalStore;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.xutils.DbManager;
import org.xutils.x;

@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J(\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u001a2\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u001cJ\u000e\u0010\u001d\u001a\u00020\u0017H\u0082@¢\u0006\u0002\u0010\u001eJ8\u0010\u001f\u001a\u00020\u00172\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00170!2\u001c\b\u0002\u0010\"\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140#\u0012\u0004\u0012\u00020\u0017\u0018\u00010!J\b\u0010$\u001a\u00020\u0017H\u0002J\u0018\u0010%\u001a\u00020\u00172\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\tH\u0002J\u0016\u0010)\u001a\u00020\u00172\u0006\u0010*\u001a\u00020'H\u0082@¢\u0006\u0002\u0010+J\u000e\u0010,\u001a\u00020\u0017H\u0082@¢\u0006\u0002\u0010\u001eJ2\u0010-\u001a\u00020\u00172\u0006\u0010.\u001a\u00020\t2\u0006\u0010/\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\t2\u0006\u00100\u001a\u00020'2\u0006\u00101\u001a\u000202H\u0002J\b\u00103\u001a\u00020\u0017H\u0002J(\u00104\u001a\u00020\u00172\u0006\u00100\u001a\u00020\t2\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u00020\u00072\u0006\u00108\u001a\u00020'H\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\f\"\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R6\u0010\u0011\u001a*\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u000b0\u00130\u0012j\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u000b0\u0013`\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00069"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/rundata/RunSportUploadManger;", "", "()V", "dbManger", "Lorg/xutils/DbManager;", "kotlin.jvm.PlatformType", "errorCode", "", "geeToken", "", "isSessionIdPause", "", "()Z", "setSessionIdPause", "(Z)V", "scope", "Lkotlinx/coroutines/CoroutineScope;", "sportRecordList", "Ljava/util/ArrayList;", "Lkotlin/Pair;", "Lcom/zjwh/android_wh_physicalfitness/entity/database/SportRecord;", "Lkotlin/collections/ArrayList;", "addFaceCheckDataAndUpload", "", "sportRecord", "faceCheckData", "Lcom/zjwh/android_wh_physicalfitness/entity/rundata/RunFaceCheckEntity;", "onUploadComplete", "Lkotlin/Function0;", "autoObsData", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllSports", "onShowDialog", "Lkotlin/Function1;", "onNeedFaceCheck", "", "getEmitSenseData", "getFaceRecord", "sportId", "", Constant.MAP_KEY_UUID, "getLocSportRecord", CrashHianalyticsData.TIME, "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUpload", "getUploadObsError", "runStartTime", "errorMessage", "startTime", "runDataEntity", "Lcom/zjwh/android_wh_physicalfitness/entity/rundata/RunDataEntity;", "updateDataRecord", "upload", TtmlNode.TAG_BODY, "Lokhttp3/RequestBody;", WebViewActivity.SPORT_TYPE, "mFlag", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRunSportUploadManger.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RunSportUploadManger.kt\ncom/zjwh/android_wh_physicalfitness/utils/rundata/RunSportUploadManger\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 4 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 5 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,812:1\n1855#2:813\n1747#2,3:814\n1856#2:817\n1855#2,2:823\n49#3:818\n51#3:822\n46#4:819\n51#4:821\n105#5:820\n*S KotlinDebug\n*F\n+ 1 RunSportUploadManger.kt\ncom/zjwh/android_wh_physicalfitness/utils/rundata/RunSportUploadManger\n*L\n184#1:813\n203#1:814,3\n184#1:817\n550#1:823,2\n221#1:818\n221#1:822\n221#1:819\n221#1:821\n221#1:820\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunSportUploadManger {

    @NotNull
    public static final RunSportUploadManger INSTANCE = new RunSportUploadManger();
    private static final DbManager dbManger = Utils.getDb();

    @NotNull
    private static final ArrayList<Pair<SportRecord, Boolean>> sportRecordList = new ArrayList<>();

    @NotNull
    private static final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO());
    private static boolean isSessionIdPause = true;

    @Nullable
    private static String geeToken = "";
    private static int errorCode = -999;

    private RunSportUploadManger() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void addFaceCheckDataAndUpload$default(RunSportUploadManger runSportUploadManger, SportRecord sportRecord, RunFaceCheckEntity runFaceCheckEntity, Function0 function0, int i, Object obj) {
        if ((i & 4) != 0) {
            function0 = null;
        }
        runSportUploadManger.addFaceCheckDataAndUpload(sportRecord, runFaceCheckEntity, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(12:0|1|(2:3|(9:5|6|7|(1:(2:10|11)(2:35|36))(5:37|38|(2:40|(1:42))|32|33)|12|(4:15|(5:21|22|(1:24)|25|(2:27|28)(1:30))(3:17|18|19)|20|13)|31|32|33))|45|6|7|(0)(0)|12|(1:13)|31|32|33) */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x002f, code lost:
    
        r13 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00e7, code lost:
    
        r13.printStackTrace();
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0076 A[Catch: Exception -> 0x002f, TryCatch #0 {Exception -> 0x002f, blocks: (B:11:0x002b, B:13:0x0070, B:15:0x0076, B:22:0x0085, B:24:0x00af, B:25:0x00b4, B:18:0x00ce, B:38:0x003d, B:40:0x0047, B:42:0x0069), top: B:7:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object autoObsData(kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
        /*
            r12 = this;
            boolean r0 = r13 instanceof com.zjwh.android_wh_physicalfitness.utils.rundata.RunSportUploadManger$autoObsData$1
            if (r0 == 0) goto L13
            r0 = r13
            com.zjwh.android_wh_physicalfitness.utils.rundata.RunSportUploadManger$autoObsData$1 r0 = (com.zjwh.android_wh_physicalfitness.utils.rundata.RunSportUploadManger$autoObsData$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.zjwh.android_wh_physicalfitness.utils.rundata.RunSportUploadManger$autoObsData$1 r0 = new com.zjwh.android_wh_physicalfitness.utils.rundata.RunSportUploadManger$autoObsData$1
            r0.<init>(r12, r13)
        L18:
            java.lang.Object r13 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            long r4 = r0.J$0
            java.lang.Object r2 = r0.L$0
            java.util.Iterator r2 = (java.util.Iterator) r2
            kotlin.ResultKt.throwOnFailure(r13)     // Catch: java.lang.Exception -> L2f
            goto L70
        L2f:
            r13 = move-exception
            goto Le7
        L32:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L3a:
            kotlin.ResultKt.throwOnFailure(r13)
            com.zjwh.android_wh_physicalfitness.utils.UserManager r13 = com.zjwh.android_wh_physicalfitness.utils.UserManager.getInstance()     // Catch: java.lang.Exception -> L2f
            com.zjwh.android_wh_physicalfitness.entity.database.UserInfo r13 = r13.getUserInfo()     // Catch: java.lang.Exception -> L2f
            if (r13 == 0) goto Lea
            com.zjwh.android_wh_physicalfitness.utils.ServerDate r13 = com.zjwh.android_wh_physicalfitness.utils.ServerDate.INSTANCE     // Catch: java.lang.Exception -> L2f
            long r4 = r13.getServerDate()     // Catch: java.lang.Exception -> L2f
            r6 = 259200000(0xf731400, double:1.280618154E-315)
            long r4 = r4 - r6
            com.zjwh.android_wh_physicalfitness.utils.rundata.RunDataUploadManger r13 = com.zjwh.android_wh_physicalfitness.utils.rundata.RunDataUploadManger.INSTANCE     // Catch: java.lang.Exception -> L2f
            com.zjwh.android_wh_physicalfitness.utils.UserManager r2 = com.zjwh.android_wh_physicalfitness.utils.UserManager.getInstance()     // Catch: java.lang.Exception -> L2f
            com.zjwh.android_wh_physicalfitness.entity.database.UserInfo r2 = r2.getUserInfo()     // Catch: java.lang.Exception -> L2f
            int r2 = r2.getUid()     // Catch: java.lang.Exception -> L2f
            java.lang.String r2 = java.lang.String.valueOf(r2)     // Catch: java.lang.Exception -> L2f
            java.util.List r13 = r13.getSpecificPageData(r2)     // Catch: java.lang.Exception -> L2f
            if (r13 == 0) goto Lea
            java.lang.Iterable r13 = (java.lang.Iterable) r13     // Catch: java.lang.Exception -> L2f
            java.util.Iterator r13 = r13.iterator()     // Catch: java.lang.Exception -> L2f
            r2 = r13
        L70:
            boolean r13 = r2.hasNext()     // Catch: java.lang.Exception -> L2f
            if (r13 == 0) goto Lea
            java.lang.Object r13 = r2.next()     // Catch: java.lang.Exception -> L2f
            r8 = r13
            com.zjwh.android_wh_physicalfitness.entity.rundata.RunDataEntity r8 = (com.zjwh.android_wh_physicalfitness.entity.rundata.RunDataEntity) r8     // Catch: java.lang.Exception -> L2f
            long r6 = r8.getTimestamp()     // Catch: java.lang.Exception -> L2f
            int r13 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r13 < 0) goto Lce
            com.zjwh.android_wh_physicalfitness.utils.DateUtil r13 = com.zjwh.android_wh_physicalfitness.utils.DateUtil.INSTANCE     // Catch: java.lang.Exception -> L2f
            java.lang.String r6 = "yyyyMMddHH"
            long r9 = r8.getTimestamp()     // Catch: java.lang.Exception -> L2f
            java.lang.String r7 = r13.dateFormat(r6, r9)     // Catch: java.lang.Exception -> L2f
            java.lang.String r13 = r8.getSegment_json()     // Catch: java.lang.Exception -> L2f
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L2f
            r6.<init>()     // Catch: java.lang.Exception -> L2f
            java.lang.String r9 = "未上传的数据"
            r6.append(r9)     // Catch: java.lang.Exception -> L2f
            r6.append(r13)     // Catch: java.lang.Exception -> L2f
            java.lang.String r13 = r6.toString()     // Catch: java.lang.Exception -> L2f
            com.zjwh.android_wh_physicalfitness.utils.AppExtendKt.log(r13)     // Catch: java.lang.Exception -> L2f
            java.lang.String r13 = r8.getSegment_json()     // Catch: java.lang.Exception -> L2f
            if (r13 != 0) goto Lb4
            java.lang.String r13 = ""
            r8.setSegment_json(r13)     // Catch: java.lang.Exception -> L2f
        Lb4:
            com.zjwh.android_wh_physicalfitness.manager.ObsClient r6 = com.zjwh.android_wh_physicalfitness.manager.ObsClient.INSTANCE     // Catch: java.lang.Exception -> L2f
            com.zjwh.android_wh_physicalfitness.utils.rundata.RunSportUploadManger$autoObsData$2$1 r9 = new com.zjwh.android_wh_physicalfitness.utils.rundata.RunSportUploadManger$autoObsData$2$1     // Catch: java.lang.Exception -> L2f
            r9.<init>()     // Catch: java.lang.Exception -> L2f
            com.zjwh.android_wh_physicalfitness.utils.rundata.RunSportUploadManger$autoObsData$2$2 r10 = new com.zjwh.android_wh_physicalfitness.utils.rundata.RunSportUploadManger$autoObsData$2$2     // Catch: java.lang.Exception -> L2f
            r10.<init>()     // Catch: java.lang.Exception -> L2f
            r0.L$0 = r2     // Catch: java.lang.Exception -> L2f
            r0.J$0 = r4     // Catch: java.lang.Exception -> L2f
            r0.label = r3     // Catch: java.lang.Exception -> L2f
            r11 = r0
            java.lang.Object r13 = r6.uploadStartTimeRunData(r7, r8, r9, r10, r11)     // Catch: java.lang.Exception -> L2f
            if (r13 != r1) goto L70
            return r1
        Lce:
            long r6 = r8.getTimestamp()     // Catch: java.lang.Exception -> L2f
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L2f
            r13.<init>()     // Catch: java.lang.Exception -> L2f
            java.lang.String r8 = "数据超过3天，不再自动上传: "
            r13.append(r8)     // Catch: java.lang.Exception -> L2f
            r13.append(r6)     // Catch: java.lang.Exception -> L2f
            java.lang.String r13 = r13.toString()     // Catch: java.lang.Exception -> L2f
            com.zjwh.android_wh_physicalfitness.utils.AppExtendKt.log(r13)     // Catch: java.lang.Exception -> L2f
            goto L70
        Le7:
            r13.printStackTrace()
        Lea:
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.utils.rundata.RunSportUploadManger.autoObsData(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void getAllSports$default(RunSportUploadManger runSportUploadManger, Function1 function1, Function1 function12, int i, Object obj) {
        if ((i & 2) != 0) {
            function12 = null;
        }
        runSportUploadManger.getAllSports(function1, function12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getEmitSenseData() {
        DeepKnowUtils.INSTANCE.emitSenseData(new Function2<String, Integer, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.utils.rundata.RunSportUploadManger$getEmitSenseData$1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(String str, Integer num) {
                invoke(str, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(@Nullable String str, int i) {
                RunSportUploadManger.errorCode = i;
                RunSportUploadManger.geeToken = str;
                RunSportUploadManger.INSTANCE.setSessionIdPause(false);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getFaceRecord(long sportId, String uuid) {
        BuildersKt__Builders_commonKt.launch$default(scope, Dispatchers.getIO(), null, new RunSportUploadManger$getFaceRecord$1(sportId, uuid, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0143 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0091 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getLocSportRecord(long r15, kotlin.coroutines.Continuation<? super kotlin.Unit> r17) {
        /*
            Method dump skipped, instructions count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.utils.rundata.RunSportUploadManger.getLocSportRecord(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getUpload(Continuation<? super Unit> continuation) {
        final Flow flow = FlowKt.flow(new RunSportUploadManger$getUpload$2(null));
        Object collect = new Flow<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.utils.rundata.RunSportUploadManger$getUpload$$inlined$map$1

            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 9, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 RunSportUploadManger.kt\ncom/zjwh/android_wh_physicalfitness/utils/rundata/RunSportUploadManger\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,218:1\n50#2:219\n222#3,6:220\n228#3,124:230\n352#3,12:357\n364#3:371\n367#3,85:373\n453#3,3:461\n456#3,6:465\n463#3,44:472\n534#3,3:516\n537#3:520\n766#4:226\n857#4,2:227\n1855#4:229\n1747#4,3:354\n1747#4,2:369\n1749#4:372\n766#4:458\n857#4,2:459\n1855#4:464\n1856#4:471\n1856#4:519\n*S KotlinDebug\n*F\n+ 1 RunSportUploadManger.kt\ncom/zjwh/android_wh_physicalfitness/utils/rundata/RunSportUploadManger\n*L\n227#1:226\n227#1:227,2\n227#1:229\n351#1:354,3\n363#1:369,2\n363#1:372\n451#1:458\n451#1:459,2\n455#1:464\n455#1:471\n227#1:519\n*E\n"})
            /* renamed from: com.zjwh.android_wh_physicalfitness.utils.rundata.RunSportUploadManger$getUpload$$inlined$map$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
                @DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.utils.rundata.RunSportUploadManger$getUpload$$inlined$map$1$2", f = "RunSportUploadManger.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {286, 415, TbsListener.ErrorCode.RENAME_EXCEPTION}, m = "emit", n = {"threadPoolMap", "record", "runHistoryDataEntity", "ue", "stepsPerTenSecs", WebViewActivity.SPEED_PER_TEN_SEC, "isPassEnough", "isAssignPass", "isSequence", "isSequenceFinish", "passCount", "totalSteps", "countTime", "threadPoolMap", "record", "runHistoryDataEntity", "ue", "locLast", "stepsPerTenSecs", WebViewActivity.SPEED_PER_TEN_SEC, "locList", "totalSteps", "isRunFace", "isRunFaceCheck", "validDis", "validTime", "speed"}, s = {"L$1", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "J$0", "L$1", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "I$0", "I$1", "I$2", "D$0", "J$0", "D$1"})
                @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1$emit$1\n*L\n1#1,218:1\n*E\n"})
                /* renamed from: com.zjwh.android_wh_physicalfitness.utils.rundata.RunSportUploadManger$getUpload$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    double D$0;
                    double D$1;
                    int I$0;
                    int I$1;
                    int I$2;
                    int I$3;
                    int I$4;
                    int I$5;
                    long J$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    Object L$4;
                    Object L$5;
                    Object L$6;
                    Object L$7;
                    Object L$8;
                    Object L$9;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Can't wrap try/catch for region: R(13:87|(1:112)|91|92|(1:94)(1:111)|95|(1:110)(1:99)|100|101|102|103|(1:105)(1:107)|106) */
                /* JADX WARN: Code restructure failed: missing block: B:109:0x0b39, code lost:
                
                    r1 = r10;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:241:0x06c5, code lost:
                
                    if (r7 < ((com.zjwh.android_wh_physicalfitness.entity.database.SportRecord) r6.getFirst()).getSelMinRunTime()) goto L218;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:253:0x06fe, code lost:
                
                    if (r23 != 0) goto L218;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:255:0x0704, code lost:
                
                    if (r21 == 0) goto L192;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:286:0x058f, code lost:
                
                    r4 = true;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:29:0x0827, code lost:
                
                    if (r6 <= ((com.zjwh.android_wh_physicalfitness.entity.database.SportRecord) r25.getFirst()).getStepTop()) goto L251;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:310:0x04b0, code lost:
                
                    if (r0.getIsPass() == false) goto L97;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:311:0x04b2, code lost:
                
                    r20 = 1;
                    r21 = 1;
                    r23 = 1;
                 */
                /* JADX WARN: Removed duplicated region for block: B:116:0x012f  */
                /* JADX WARN: Removed duplicated region for block: B:148:0x02ec  */
                /* JADX WARN: Removed duplicated region for block: B:154:0x0351  */
                /* JADX WARN: Removed duplicated region for block: B:156:0x035a  */
                /* JADX WARN: Removed duplicated region for block: B:158:0x0367  */
                /* JADX WARN: Removed duplicated region for block: B:161:0x03bb  */
                /* JADX WARN: Removed duplicated region for block: B:171:0x0515  */
                /* JADX WARN: Removed duplicated region for block: B:187:0x05c7  */
                /* JADX WARN: Removed duplicated region for block: B:205:0x0600  */
                /* JADX WARN: Removed duplicated region for block: B:20:0x07cc  */
                /* JADX WARN: Removed duplicated region for block: B:225:0x06a1  */
                /* JADX WARN: Removed duplicated region for block: B:265:0x0883  */
                /* JADX WARN: Removed duplicated region for block: B:26:0x080c  */
                /* JADX WARN: Removed duplicated region for block: B:270:0x08b2  */
                /* JADX WARN: Removed duplicated region for block: B:291:0x0415  */
                /* JADX WARN: Removed duplicated region for block: B:32:0x084d A[ADDED_TO_REGION] */
                /* JADX WARN: Removed duplicated region for block: B:341:0x0b9c  */
                /* JADX WARN: Removed duplicated region for block: B:345:0x0a17  */
                /* JADX WARN: Removed duplicated region for block: B:346:0x09b6  */
                /* JADX WARN: Removed duplicated region for block: B:347:0x097d  */
                /* JADX WARN: Removed duplicated region for block: B:349:0x091d  */
                /* JADX WARN: Removed duplicated region for block: B:353:0x083a  */
                /* JADX WARN: Removed duplicated region for block: B:362:0x00e0  */
                /* JADX WARN: Removed duplicated region for block: B:38:0x08f4  */
                /* JADX WARN: Removed duplicated region for block: B:41:0x0917  */
                /* JADX WARN: Removed duplicated region for block: B:45:0x092d  */
                /* JADX WARN: Removed duplicated region for block: B:48:0x0941  */
                /* JADX WARN: Removed duplicated region for block: B:51:0x0956  */
                /* JADX WARN: Removed duplicated region for block: B:54:0x0993  */
                /* JADX WARN: Removed duplicated region for block: B:67:0x09c3  */
                /* JADX WARN: Removed duplicated region for block: B:87:0x0a40  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:217:0x0795 -> B:18:0x07ae). Please report as a decompilation issue!!! */
                @Override // kotlinx.coroutines.flow.FlowCollector
                @org.jetbrains.annotations.Nullable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r43, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r44) {
                    /*
                        Method dump skipped, instructions count: 3008
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.utils.rundata.RunSportUploadManger$getUpload$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            @Nullable
            public Object collect(@NotNull FlowCollector<? super Unit> flowCollector, @NotNull Continuation continuation2) {
                Object collect2 = Flow.this.collect(new AnonymousClass2(flowCollector), continuation2);
                return collect2 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? collect2 : Unit.INSTANCE;
            }
        }.collect(new FlowCollector() { // from class: com.zjwh.android_wh_physicalfitness.utils.rundata.RunSportUploadManger$getUpload$4
            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation2) {
                return emit((Unit) obj, (Continuation<? super Unit>) continuation2);
            }

            @Nullable
            public final Object emit(@NotNull Unit unit, @NotNull Continuation<? super Unit> continuation2) {
                Object autoObsData;
                autoObsData = RunSportUploadManger.INSTANCE.autoObsData(continuation2);
                return autoObsData == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? autoObsData : Unit.INSTANCE;
            }
        }, continuation);
        return collect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getUploadObsError(String runStartTime, String errorMessage, String errorCode2, long startTime, RunDataEntity runDataEntity) {
        FlowKt.launchIn(CommonApiManager.INSTANCE.getUploadObsError(errorMessage, errorCode2, startTime, runDataEntity, new HttpCallback<String>() { // from class: com.zjwh.android_wh_physicalfitness.utils.rundata.RunSportUploadManger$getUploadObsError$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable String result) {
            }
        }), scope);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateDataRecord() {
        DbManager db = x.getDb(MyApplication.INSTANCE.getMInstance().getDaoConfigOld());
        DbManager db2 = Utils.getDb();
        List findAll = db.selector(SportRecord.class).where("isUpload", ContainerUtils.KEY_VALUE_DELIMITER, Boolean.FALSE).findAll();
        List list = findAll;
        if (list != null && !list.isEmpty()) {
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
                if (findAll2 != null) {
                    List list2 = findAll2;
                    if (!list2.isEmpty()) {
                        arrayList.addAll(list2);
                    }
                }
                List findAll3 = db.selector(StepsPerTenSec.class).where("flag", ContainerUtils.KEY_VALUE_DELIMITER, Long.valueOf(timestamp)).findAll();
                if (findAll3 != null) {
                    List list3 = findAll3;
                    if (!list3.isEmpty()) {
                        arrayList2.addAll(list3);
                    }
                }
                List findAll4 = db.selector(SpeedPerTenSec.class).where("flag", ContainerUtils.KEY_VALUE_DELIMITER, Long.valueOf(timestamp)).findAll();
                if (findAll4 != null) {
                    List list4 = findAll4;
                    if (!list4.isEmpty()) {
                        arrayList3.addAll(list4);
                    }
                }
                try {
                    List findAll5 = db.selector(FivePoint.class).where("flag", ContainerUtils.KEY_VALUE_DELIMITER, Long.valueOf(timestamp)).findAll();
                    if (findAll5 != null && (!findAll5.isEmpty())) {
                        arrayList4.addAll(findAll5);
                    }
                } catch (Exception unused) {
                }
                try {
                    List findAll6 = db.selector(AnalysisStateDB.class).where("flag", ContainerUtils.KEY_VALUE_DELIMITER, Long.valueOf(timestamp)).orderBy("id", false).findAll();
                    if (findAll6 != null && (!findAll6.isEmpty())) {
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
        if (findAll7 == null || !(!findAll7.isEmpty())) {
            return;
        }
        ArrayList arrayList6 = new ArrayList();
        db2.saveBindingId(findAll7);
        for (SportRecordV2 sportRecordV2 : findAll7) {
            List findAll8 = db.selector(StepsPerTenSec.class).where("flag", ContainerUtils.KEY_VALUE_DELIMITER, Long.valueOf(sportRecordV2.getTimestamp())).findAll();
            if (findAll8 != null) {
                List list5 = findAll8;
                if (!list5.isEmpty()) {
                    arrayList6.addAll(list5);
                }
            }
            db.delete(sportRecordV2);
        }
        if (!arrayList6.isEmpty()) {
            db2.saveBindingId(arrayList6);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void upload(final String startTime, RequestBody body, final int sportType, final long mFlag) {
        FlowKt.launchIn(CommonApiManager.INSTANCE.getSaveSportRecord(body, sportType, new HttpCallback<GetDrawChanceBean>() { // from class: com.zjwh.android_wh_physicalfitness.utils.rundata.RunSportUploadManger$upload$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                MyRunningGoalStore myRunningGoalStore = MyRunningGoalStore.INSTANCE;
                MyRunningGoalStore.RunType runTypeFromSportType = myRunningGoalStore.runTypeFromSportType(sportType);
                if (runTypeFromSportType != null) {
                    myRunningGoalStore.clear(runTypeFromSportType);
                }
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable GetDrawChanceBean result) {
                if (sportType == 5) {
                    DbUtils.removeSportRecordV2(mFlag);
                } else {
                    DbUtils.removeSportRecord(mFlag);
                }
                AppExtendKt.log("自动上传成功");
                if (result != null) {
                    int i = sportType;
                    String str = startTime;
                    long j = mFlag;
                    if (i == 5) {
                        RunDataUploadManger runDataUploadManger = RunDataUploadManger.INSTANCE;
                        int rrid = result.getRrid();
                        StringBuilder sb = new StringBuilder();
                        sb.append(rrid);
                        runDataUploadManger.updateUUid(str, j, sb.toString());
                        return;
                    }
                    RunDataUploadManger runDataUploadManger2 = RunDataUploadManger.INSTANCE;
                    int rrid2 = result.getRrid();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(rrid2);
                    runDataUploadManger2.updateRRid(j, sb2.toString());
                    MyRunningGoalStore myRunningGoalStore = MyRunningGoalStore.INSTANCE;
                    MyRunningGoalStore.RunType runTypeFromSportType = myRunningGoalStore.runTypeFromSportType(i);
                    if (runTypeFromSportType != null) {
                        myRunningGoalStore.clear(runTypeFromSportType);
                    }
                }
            }
        }), scope);
    }

    public final void addFaceCheckDataAndUpload(@NotNull SportRecord sportRecord, @NotNull RunFaceCheckEntity faceCheckData, @Nullable Function0<Unit> onUploadComplete) {
        Intrinsics.checkNotNullParameter(sportRecord, "sportRecord");
        Intrinsics.checkNotNullParameter(faceCheckData, "faceCheckData");
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new RunSportUploadManger$addFaceCheckDataAndUpload$1(sportRecord, faceCheckData, onUploadComplete, null), 3, null);
    }

    public final void getAllSports(@NotNull final Function1<? super Integer, Unit> onShowDialog, @Nullable final Function1<? super List<? extends SportRecord>, Unit> onNeedFaceCheck) {
        Intrinsics.checkNotNullParameter(onShowDialog, "onShowDialog");
        sportRecordList.clear();
        FlowKt.launchIn(CommonApiManager.INSTANCE.getSystemTime(new HttpCallback<Long>() { // from class: com.zjwh.android_wh_physicalfitness.utils.rundata.RunSportUploadManger$getAllSports$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable Long result) {
                CoroutineScope coroutineScope;
                if (result != null) {
                    coroutineScope = RunSportUploadManger.scope;
                    BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new RunSportUploadManger$getAllSports$1$onSuccess$1(result, onNeedFaceCheck, onShowDialog, null), 3, null);
                }
            }
        }), scope);
    }

    public final boolean isSessionIdPause() {
        return isSessionIdPause;
    }

    public final void setSessionIdPause(boolean z) {
        isSessionIdPause = z;
    }
}
