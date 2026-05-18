package com.zjwh.android_wh_physicalfitness.entity.reduction;

import com.huawei.hms.support.feature.result.CommonConstant;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.zjwh.android_wh_physicalfitness.mvi.me.reduction.ImageUploadItem;
import com.zjwh.android_wh_physicalfitness.mvi.me.reduction.UploadStatus;
import com.zjwh.android_wh_physicalfitness.utils.DateUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b1\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001B\u00ad\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\b\u0012\u0006\u0010\r\u001a\u00020\b\u0012\u0006\u0010\u000e\u001a\u00020\b\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\b\u0012\u0006\u0010\u0015\u001a\u00020\b\u0012\u0006\u0010\u0016\u001a\u00020\b\u0012\u0006\u0010\u0017\u001a\u00020\u0003\u0012\u0006\u0010\u0018\u001a\u00020\u0003\u0012\u0006\u0010\u0019\u001a\u00020\b\u0012\u0006\u0010\u001a\u001a\u00020\b\u0012\u0006\u0010\u001b\u001a\u00020\b\u0012\u0006\u0010\u001c\u001a\u00020\u0003\u0012\u0006\u0010\u001d\u001a\u00020\u0003\u0012\u0006\u0010\u001e\u001a\u00020\u0003\u0012\u0006\u0010\u001f\u001a\u00020\u0003\u0012\u0006\u0010 \u001a\u00020\u0003\u0012\u0006\u0010!\u001a\u00020\"\u0012\u0006\u0010#\u001a\u00020\u0003\u0012\u0006\u0010$\u001a\u00020\u0003\u0012\u0006\u0010%\u001a\u00020\b\u0012\u0006\u0010&\u001a\u00020\b\u0012\u0006\u0010'\u001a\u00020\u0003\u0012\u0006\u0010(\u001a\u00020\u0003\u0012\u0006\u0010)\u001a\u00020\b¢\u0006\u0002\u0010*J\f\u0010S\u001a\b\u0012\u0004\u0012\u00020U0TJ\t\u0010V\u001a\u00020\u0003HÆ\u0003J\t\u0010W\u001a\u00020\bHÆ\u0003J\t\u0010X\u001a\u00020\bHÆ\u0003J\t\u0010Y\u001a\u00020\u0003HÆ\u0003J\t\u0010Z\u001a\u00020\u0003HÆ\u0003J\t\u0010[\u001a\u00020\u0003HÆ\u0003J\t\u0010\\\u001a\u00020\u0003HÆ\u0003J\t\u0010]\u001a\u00020\u0003HÆ\u0003J\t\u0010^\u001a\u00020\bHÆ\u0003J\t\u0010_\u001a\u00020\bHÆ\u0003J\t\u0010`\u001a\u00020\bHÆ\u0003J\t\u0010a\u001a\u00020\u0003HÆ\u0003J\t\u0010b\u001a\u00020\u0003HÆ\u0003J\t\u0010c\u001a\u00020\u0003HÆ\u0003J\t\u0010d\u001a\u00020\bHÆ\u0003J\t\u0010e\u001a\u00020\bHÆ\u0003J\t\u0010f\u001a\u00020\bHÆ\u0003J\t\u0010g\u001a\u00020\u0003HÆ\u0003J\t\u0010h\u001a\u00020\u0003HÆ\u0003J\t\u0010i\u001a\u00020\u0003HÆ\u0003J\t\u0010j\u001a\u00020\u0003HÆ\u0003J\t\u0010k\u001a\u00020\u0003HÆ\u0003J\t\u0010l\u001a\u00020\u0003HÆ\u0003J\t\u0010m\u001a\u00020\"HÆ\u0003J\t\u0010n\u001a\u00020\u0003HÆ\u0003J\t\u0010o\u001a\u00020\u0003HÆ\u0003J\t\u0010p\u001a\u00020\bHÆ\u0003J\t\u0010q\u001a\u00020\bHÆ\u0003J\t\u0010r\u001a\u00020\u0003HÆ\u0003J\t\u0010s\u001a\u00020\u0003HÆ\u0003J\t\u0010t\u001a\u00020\bHÆ\u0003J\t\u0010u\u001a\u00020\u0003HÆ\u0003J\t\u0010v\u001a\u00020\bHÆ\u0003J\t\u0010w\u001a\u00020\u0003HÆ\u0003J\t\u0010x\u001a\u00020\u0003HÆ\u0003J\t\u0010y\u001a\u00020\u0003HÆ\u0003J\t\u0010z\u001a\u00020\bHÆ\u0003Jû\u0002\u0010{\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\b2\b\b\u0002\u0010\u0015\u001a\u00020\b2\b\b\u0002\u0010\u0016\u001a\u00020\b2\b\b\u0002\u0010\u0017\u001a\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\b2\b\b\u0002\u0010\u001a\u001a\u00020\b2\b\b\u0002\u0010\u001b\u001a\u00020\b2\b\b\u0002\u0010\u001c\u001a\u00020\u00032\b\b\u0002\u0010\u001d\u001a\u00020\u00032\b\b\u0002\u0010\u001e\u001a\u00020\u00032\b\b\u0002\u0010\u001f\u001a\u00020\u00032\b\b\u0002\u0010 \u001a\u00020\u00032\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020\u00032\b\b\u0002\u0010$\u001a\u00020\u00032\b\b\u0002\u0010%\u001a\u00020\b2\b\b\u0002\u0010&\u001a\u00020\b2\b\b\u0002\u0010'\u001a\u00020\u00032\b\b\u0002\u0010(\u001a\u00020\u00032\b\b\u0002\u0010)\u001a\u00020\bHÆ\u0001J\f\u0010|\u001a\b\u0012\u0004\u0012\u00020}0TJ\u0013\u0010~\u001a\u00020}2\b\u0010\u007f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\n\u0010\u0080\u0001\u001a\u00020\"HÖ\u0001J\u0007\u0010\u0081\u0001\u001a\u00020\u0003J\u0007\u0010\u0082\u0001\u001a\u00020\u0003J\t\u0010\u0083\u0001\u001a\u00020\u0003H\u0002J\u0007\u0010\u0084\u0001\u001a\u00020}J\u0007\u0010\u0085\u0001\u001a\u00020}J\u0007\u0010\u0086\u0001\u001a\u00020}J\u0007\u0010\u0087\u0001\u001a\u00020}J\u0007\u0010\u0088\u0001\u001a\u00020\u0003J\u0007\u0010\u0089\u0001\u001a\u00020\u0003J\b\u0010\u0017\u001a\u00020\u0003H\u0002J\u0007\u0010\u008a\u0001\u001a\u00020\u0003J\u0007\u0010\u008b\u0001\u001a\u00020\u0003J\b\u0010\u001c\u001a\u00020\u0003H\u0002J\u0010\u0010\u008c\u0001\u001a\u00020\u00032\u0007\u0010\u008d\u0001\u001a\u00020\bJ\n\u0010\u008e\u0001\u001a\u00020\u0003HÖ\u0001R\u0011\u0010(\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0011\u0010&\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010,R\u0011\u0010)\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b0\u0010.R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010,R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010,R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010,R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b4\u0010.R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u0010,R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u0010,R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b7\u0010,R\u0011\u0010\f\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b8\u0010.R\u0011\u0010\r\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b9\u0010.R\u0011\u0010\u000e\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b:\u0010.R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b;\u0010,R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b<\u0010,R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b=\u0010,R\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b>\u0010,R\u0011\u0010'\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b?\u0010,R\u0011\u0010%\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b@\u0010.R\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bA\u0010,R\u0011\u0010\u0014\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\bB\u0010.R\u0011\u0010\u0015\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\bC\u0010.R\u0011\u0010\u0016\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\bD\u0010.R\u0011\u0010\u0017\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bE\u0010,R\u0011\u0010\u0018\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bF\u0010,R\u0011\u0010\u0019\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\bG\u0010.R\u0011\u0010\u001a\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\bH\u0010.R\u0011\u0010\u001b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\bI\u0010.R\u0011\u0010\u001c\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010,R\u0011\u0010\u001d\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bK\u0010,R\u0011\u0010\u001e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bL\u0010,R\u0011\u0010\u001f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bM\u0010,R\u0011\u0010 \u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bN\u0010,R\u0011\u0010!\u001a\u00020\"¢\u0006\b\n\u0000\u001a\u0004\bO\u0010PR\u0011\u0010#\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010,R\u0011\u0010$\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bR\u0010,¨\u0006\u008f\u0001"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/reduction/ReductionDetail;", "", "adminId", "", "campusId", "campusName", "classId", "createTime", "", CommonConstant.KEY_GENDER, "id", "images", "indoor", "indoorGoal", "indoorReduced", "indoorUnit", "managerName", "managerPhone", "mid", "midAutoApproveLeft", "morningRun", "morningRunGoal", "morningRunReduced", "morningRunUnit", "name", "outRun", "outRunGoal", "outRunReduced", "outRunUnit", "reason", "rootUnid", "semeterName", "sid", "status", "", "uid", "updateTime", "midApproveTime", "adminApproveTime", "midApproveRemark", "adminApproveRemark", "backTime", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;JJJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJJLjava/lang/String;Ljava/lang/String;JJJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;JJLjava/lang/String;Ljava/lang/String;J)V", "getAdminApproveRemark", "()Ljava/lang/String;", "getAdminApproveTime", "()J", "getAdminId", "getBackTime", "getCampusId", "getCampusName", "getClassId", "getCreateTime", "getGender", "getId", "getImages", "getIndoor", "getIndoorGoal", "getIndoorReduced", "getIndoorUnit", "getManagerName", "getManagerPhone", "getMid", "getMidApproveRemark", "getMidApproveTime", "getMidAutoApproveLeft", "getMorningRun", "getMorningRunGoal", "getMorningRunReduced", "getMorningRunUnit", "getName", "getOutRun", "getOutRunGoal", "getOutRunReduced", "getOutRunUnit", "getReason", "getRootUnid", "getSemeterName", "getSid", "getStatus", "()I", "getUid", "getUpdateTime", "adapterData", "", "Lcom/zjwh/android_wh_physicalfitness/mvi/me/reduction/ImageUploadItem;", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component3", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "covertUiProgressStatus", "", "equals", "other", "hashCode", "indoorReducedDes", "indoorReducedDesTeacher", "indoorReducedUnit", "isReductionAll", "isShowIndoorReduced", "isShowMorningRun", "isShowOutRun", "morningRunDes", "morningRunDesTeacher", "outRunDes", "outRunDesTeacher", "timeFormat", "date", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nResponseEntity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResponseEntity.kt\ncom/zjwh/android_wh_physicalfitness/entity/reduction/ReductionDetail\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,270:1\n1549#2:271\n1620#2,3:272\n*S KotlinDebug\n*F\n+ 1 ResponseEntity.kt\ncom/zjwh/android_wh_physicalfitness/entity/reduction/ReductionDetail\n*L\n200#1:271\n200#1:272,3\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class ReductionDetail {

    @NotNull
    private final String adminApproveRemark;
    private final long adminApproveTime;

    @NotNull
    private final String adminId;
    private final long backTime;

    @NotNull
    private final String campusId;

    @NotNull
    private final String campusName;

    @NotNull
    private final String classId;
    private final long createTime;

    @NotNull
    private final String gender;

    @NotNull
    private final String id;

    @NotNull
    private final String images;
    private final long indoor;
    private final long indoorGoal;
    private final long indoorReduced;

    @NotNull
    private final String indoorUnit;

    @NotNull
    private final String managerName;

    @NotNull
    private final String managerPhone;

    @NotNull
    private final String mid;

    @NotNull
    private final String midApproveRemark;
    private final long midApproveTime;

    @NotNull
    private final String midAutoApproveLeft;
    private final long morningRun;
    private final long morningRunGoal;
    private final long morningRunReduced;

    @NotNull
    private final String morningRunUnit;

    @NotNull
    private final String name;
    private final long outRun;
    private final long outRunGoal;
    private final long outRunReduced;

    @NotNull
    private final String outRunUnit;

    @NotNull
    private final String reason;

    @NotNull
    private final String rootUnid;

    @NotNull
    private final String semeterName;

    @NotNull
    private final String sid;
    private final int status;

    @NotNull
    private final String uid;

    @NotNull
    private final String updateTime;

    public ReductionDetail(@NotNull String adminId, @NotNull String campusId, @NotNull String campusName, @NotNull String classId, long j, @NotNull String gender, @NotNull String id, @NotNull String images, long j2, long j3, long j4, @NotNull String indoorUnit, @NotNull String managerName, @NotNull String managerPhone, @NotNull String mid, @NotNull String midAutoApproveLeft, long j5, long j6, long j7, @NotNull String morningRunUnit, @NotNull String name, long j8, long j9, long j10, @NotNull String outRunUnit, @NotNull String reason, @NotNull String rootUnid, @NotNull String semeterName, @NotNull String sid, int i, @NotNull String uid, @NotNull String updateTime, long j11, long j12, @NotNull String midApproveRemark, @NotNull String adminApproveRemark, long j13) {
        Intrinsics.checkNotNullParameter(adminId, "adminId");
        Intrinsics.checkNotNullParameter(campusId, "campusId");
        Intrinsics.checkNotNullParameter(campusName, "campusName");
        Intrinsics.checkNotNullParameter(classId, "classId");
        Intrinsics.checkNotNullParameter(gender, "gender");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(images, "images");
        Intrinsics.checkNotNullParameter(indoorUnit, "indoorUnit");
        Intrinsics.checkNotNullParameter(managerName, "managerName");
        Intrinsics.checkNotNullParameter(managerPhone, "managerPhone");
        Intrinsics.checkNotNullParameter(mid, "mid");
        Intrinsics.checkNotNullParameter(midAutoApproveLeft, "midAutoApproveLeft");
        Intrinsics.checkNotNullParameter(morningRunUnit, "morningRunUnit");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(outRunUnit, "outRunUnit");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(rootUnid, "rootUnid");
        Intrinsics.checkNotNullParameter(semeterName, "semeterName");
        Intrinsics.checkNotNullParameter(sid, "sid");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(updateTime, "updateTime");
        Intrinsics.checkNotNullParameter(midApproveRemark, "midApproveRemark");
        Intrinsics.checkNotNullParameter(adminApproveRemark, "adminApproveRemark");
        this.adminId = adminId;
        this.campusId = campusId;
        this.campusName = campusName;
        this.classId = classId;
        this.createTime = j;
        this.gender = gender;
        this.id = id;
        this.images = images;
        this.indoor = j2;
        this.indoorGoal = j3;
        this.indoorReduced = j4;
        this.indoorUnit = indoorUnit;
        this.managerName = managerName;
        this.managerPhone = managerPhone;
        this.mid = mid;
        this.midAutoApproveLeft = midAutoApproveLeft;
        this.morningRun = j5;
        this.morningRunGoal = j6;
        this.morningRunReduced = j7;
        this.morningRunUnit = morningRunUnit;
        this.name = name;
        this.outRun = j8;
        this.outRunGoal = j9;
        this.outRunReduced = j10;
        this.outRunUnit = outRunUnit;
        this.reason = reason;
        this.rootUnid = rootUnid;
        this.semeterName = semeterName;
        this.sid = sid;
        this.status = i;
        this.uid = uid;
        this.updateTime = updateTime;
        this.midApproveTime = j11;
        this.adminApproveTime = j12;
        this.midApproveRemark = midApproveRemark;
        this.adminApproveRemark = adminApproveRemark;
        this.backTime = j13;
    }

    public static /* synthetic */ ReductionDetail copy$default(ReductionDetail reductionDetail, String str, String str2, String str3, String str4, long j, String str5, String str6, String str7, long j2, long j3, long j4, String str8, String str9, String str10, String str11, String str12, long j5, long j6, long j7, String str13, String str14, long j8, long j9, long j10, String str15, String str16, String str17, String str18, String str19, int i, String str20, String str21, long j11, long j12, String str22, String str23, long j13, int i2, int i3, Object obj) {
        String str24 = (i2 & 1) != 0 ? reductionDetail.adminId : str;
        String str25 = (i2 & 2) != 0 ? reductionDetail.campusId : str2;
        String str26 = (i2 & 4) != 0 ? reductionDetail.campusName : str3;
        String str27 = (i2 & 8) != 0 ? reductionDetail.classId : str4;
        long j14 = (i2 & 16) != 0 ? reductionDetail.createTime : j;
        String str28 = (i2 & 32) != 0 ? reductionDetail.gender : str5;
        String str29 = (i2 & 64) != 0 ? reductionDetail.id : str6;
        String str30 = (i2 & 128) != 0 ? reductionDetail.images : str7;
        long j15 = (i2 & 256) != 0 ? reductionDetail.indoor : j2;
        long j16 = (i2 & 512) != 0 ? reductionDetail.indoorGoal : j3;
        long j17 = (i2 & 1024) != 0 ? reductionDetail.indoorReduced : j4;
        String str31 = (i2 & 2048) != 0 ? reductionDetail.indoorUnit : str8;
        String str32 = (i2 & 4096) != 0 ? reductionDetail.managerName : str9;
        String str33 = (i2 & 8192) != 0 ? reductionDetail.managerPhone : str10;
        String str34 = (i2 & 16384) != 0 ? reductionDetail.mid : str11;
        String str35 = (i2 & 32768) != 0 ? reductionDetail.midAutoApproveLeft : str12;
        long j18 = j17;
        long j19 = (i2 & 65536) != 0 ? reductionDetail.morningRun : j5;
        long j20 = (i2 & 131072) != 0 ? reductionDetail.morningRunGoal : j6;
        long j21 = (i2 & 262144) != 0 ? reductionDetail.morningRunReduced : j7;
        String str36 = (i2 & 524288) != 0 ? reductionDetail.morningRunUnit : str13;
        String str37 = (1048576 & i2) != 0 ? reductionDetail.name : str14;
        long j22 = (i2 & 2097152) != 0 ? reductionDetail.outRun : j8;
        long j23 = (i2 & 4194304) != 0 ? reductionDetail.outRunGoal : j9;
        long j24 = (i2 & 8388608) != 0 ? reductionDetail.outRunReduced : j10;
        String str38 = (i2 & 16777216) != 0 ? reductionDetail.outRunUnit : str15;
        String str39 = (33554432 & i2) != 0 ? reductionDetail.reason : str16;
        String str40 = (i2 & 67108864) != 0 ? reductionDetail.rootUnid : str17;
        String str41 = (i2 & 134217728) != 0 ? reductionDetail.semeterName : str18;
        String str42 = (i2 & 268435456) != 0 ? reductionDetail.sid : str19;
        int i4 = (i2 & 536870912) != 0 ? reductionDetail.status : i;
        String str43 = (i2 & 1073741824) != 0 ? reductionDetail.uid : str20;
        return reductionDetail.copy(str24, str25, str26, str27, j14, str28, str29, str30, j15, j16, j18, str31, str32, str33, str34, str35, j19, j20, j21, str36, str37, j22, j23, j24, str38, str39, str40, str41, str42, i4, str43, (i2 & Integer.MIN_VALUE) != 0 ? reductionDetail.updateTime : str21, (i3 & 1) != 0 ? reductionDetail.midApproveTime : j11, (i3 & 2) != 0 ? reductionDetail.adminApproveTime : j12, (i3 & 4) != 0 ? reductionDetail.midApproveRemark : str22, (i3 & 8) != 0 ? reductionDetail.adminApproveRemark : str23, (i3 & 16) != 0 ? reductionDetail.backTime : j13);
    }

    private final String indoorReducedUnit() {
        String str = this.indoorUnit;
        return Intrinsics.areEqual(str, "METER") ? "公里" : Intrinsics.areEqual(str, "TIME") ? "次" : "";
    }

    private final String morningRunUnit() {
        String str = this.morningRunUnit;
        return Intrinsics.areEqual(str, "METER") ? "公里" : Intrinsics.areEqual(str, "TIME") ? "次" : "";
    }

    private final String outRunUnit() {
        String str = this.outRunUnit;
        return Intrinsics.areEqual(str, "METER") ? "公里" : Intrinsics.areEqual(str, "TIME") ? "次" : "";
    }

    @NotNull
    public final List<ImageUploadItem> adapterData() {
        ArrayList arrayList = new ArrayList();
        List split$default = StringsKt.split$default((CharSequence) this.images, new String[]{","}, false, 0, 6, (Object) null);
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(split$default, 10));
        Iterator it = split$default.iterator();
        while (it.hasNext()) {
            arrayList2.add(new ImageUploadItem((String) it.next(), UploadStatus.NONE));
        }
        arrayList.addAll(arrayList2);
        return arrayList;
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getAdminId() {
        return this.adminId;
    }

    /* renamed from: component10, reason: from getter */
    public final long getIndoorGoal() {
        return this.indoorGoal;
    }

    /* renamed from: component11, reason: from getter */
    public final long getIndoorReduced() {
        return this.indoorReduced;
    }

    @NotNull
    /* renamed from: component12, reason: from getter */
    public final String getIndoorUnit() {
        return this.indoorUnit;
    }

    @NotNull
    /* renamed from: component13, reason: from getter */
    public final String getManagerName() {
        return this.managerName;
    }

    @NotNull
    /* renamed from: component14, reason: from getter */
    public final String getManagerPhone() {
        return this.managerPhone;
    }

    @NotNull
    /* renamed from: component15, reason: from getter */
    public final String getMid() {
        return this.mid;
    }

    @NotNull
    /* renamed from: component16, reason: from getter */
    public final String getMidAutoApproveLeft() {
        return this.midAutoApproveLeft;
    }

    /* renamed from: component17, reason: from getter */
    public final long getMorningRun() {
        return this.morningRun;
    }

    /* renamed from: component18, reason: from getter */
    public final long getMorningRunGoal() {
        return this.morningRunGoal;
    }

    /* renamed from: component19, reason: from getter */
    public final long getMorningRunReduced() {
        return this.morningRunReduced;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getCampusId() {
        return this.campusId;
    }

    @NotNull
    /* renamed from: component20, reason: from getter */
    public final String getMorningRunUnit() {
        return this.morningRunUnit;
    }

    @NotNull
    /* renamed from: component21, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component22, reason: from getter */
    public final long getOutRun() {
        return this.outRun;
    }

    /* renamed from: component23, reason: from getter */
    public final long getOutRunGoal() {
        return this.outRunGoal;
    }

    /* renamed from: component24, reason: from getter */
    public final long getOutRunReduced() {
        return this.outRunReduced;
    }

    @NotNull
    /* renamed from: component25, reason: from getter */
    public final String getOutRunUnit() {
        return this.outRunUnit;
    }

    @NotNull
    /* renamed from: component26, reason: from getter */
    public final String getReason() {
        return this.reason;
    }

    @NotNull
    /* renamed from: component27, reason: from getter */
    public final String getRootUnid() {
        return this.rootUnid;
    }

    @NotNull
    /* renamed from: component28, reason: from getter */
    public final String getSemeterName() {
        return this.semeterName;
    }

    @NotNull
    /* renamed from: component29, reason: from getter */
    public final String getSid() {
        return this.sid;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getCampusName() {
        return this.campusName;
    }

    /* renamed from: component30, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    @NotNull
    /* renamed from: component31, reason: from getter */
    public final String getUid() {
        return this.uid;
    }

    @NotNull
    /* renamed from: component32, reason: from getter */
    public final String getUpdateTime() {
        return this.updateTime;
    }

    /* renamed from: component33, reason: from getter */
    public final long getMidApproveTime() {
        return this.midApproveTime;
    }

    /* renamed from: component34, reason: from getter */
    public final long getAdminApproveTime() {
        return this.adminApproveTime;
    }

    @NotNull
    /* renamed from: component35, reason: from getter */
    public final String getMidApproveRemark() {
        return this.midApproveRemark;
    }

    @NotNull
    /* renamed from: component36, reason: from getter */
    public final String getAdminApproveRemark() {
        return this.adminApproveRemark;
    }

    /* renamed from: component37, reason: from getter */
    public final long getBackTime() {
        return this.backTime;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getClassId() {
        return this.classId;
    }

    /* renamed from: component5, reason: from getter */
    public final long getCreateTime() {
        return this.createTime;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getGender() {
        return this.gender;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component8, reason: from getter */
    public final String getImages() {
        return this.images;
    }

    /* renamed from: component9, reason: from getter */
    public final long getIndoor() {
        return this.indoor;
    }

    @NotNull
    public final ReductionDetail copy(@NotNull String adminId, @NotNull String campusId, @NotNull String campusName, @NotNull String classId, long createTime, @NotNull String gender, @NotNull String id, @NotNull String images, long indoor, long indoorGoal, long indoorReduced, @NotNull String indoorUnit, @NotNull String managerName, @NotNull String managerPhone, @NotNull String mid, @NotNull String midAutoApproveLeft, long morningRun, long morningRunGoal, long morningRunReduced, @NotNull String morningRunUnit, @NotNull String name, long outRun, long outRunGoal, long outRunReduced, @NotNull String outRunUnit, @NotNull String reason, @NotNull String rootUnid, @NotNull String semeterName, @NotNull String sid, int status, @NotNull String uid, @NotNull String updateTime, long midApproveTime, long adminApproveTime, @NotNull String midApproveRemark, @NotNull String adminApproveRemark, long backTime) {
        Intrinsics.checkNotNullParameter(adminId, "adminId");
        Intrinsics.checkNotNullParameter(campusId, "campusId");
        Intrinsics.checkNotNullParameter(campusName, "campusName");
        Intrinsics.checkNotNullParameter(classId, "classId");
        Intrinsics.checkNotNullParameter(gender, "gender");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(images, "images");
        Intrinsics.checkNotNullParameter(indoorUnit, "indoorUnit");
        Intrinsics.checkNotNullParameter(managerName, "managerName");
        Intrinsics.checkNotNullParameter(managerPhone, "managerPhone");
        Intrinsics.checkNotNullParameter(mid, "mid");
        Intrinsics.checkNotNullParameter(midAutoApproveLeft, "midAutoApproveLeft");
        Intrinsics.checkNotNullParameter(morningRunUnit, "morningRunUnit");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(outRunUnit, "outRunUnit");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(rootUnid, "rootUnid");
        Intrinsics.checkNotNullParameter(semeterName, "semeterName");
        Intrinsics.checkNotNullParameter(sid, "sid");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(updateTime, "updateTime");
        Intrinsics.checkNotNullParameter(midApproveRemark, "midApproveRemark");
        Intrinsics.checkNotNullParameter(adminApproveRemark, "adminApproveRemark");
        return new ReductionDetail(adminId, campusId, campusName, classId, createTime, gender, id, images, indoor, indoorGoal, indoorReduced, indoorUnit, managerName, managerPhone, mid, midAutoApproveLeft, morningRun, morningRunGoal, morningRunReduced, morningRunUnit, name, outRun, outRunGoal, outRunReduced, outRunUnit, reason, rootUnid, semeterName, sid, status, uid, updateTime, midApproveTime, adminApproveTime, midApproveRemark, adminApproveRemark, backTime);
    }

    @NotNull
    public final List<Boolean> covertUiProgressStatus() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(Boolean.valueOf(this.status != 4));
        if (this.status == -2) {
            arrayList.add(Boolean.FALSE);
        }
        int i = this.status;
        if (i == 5 || i == -1 || i == 3) {
            arrayList.add(Boolean.TRUE);
        }
        if (this.status == -1) {
            arrayList.add(Boolean.FALSE);
        }
        if (this.status == 3) {
            arrayList.add(Boolean.TRUE);
        }
        return arrayList;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReductionDetail)) {
            return false;
        }
        ReductionDetail reductionDetail = (ReductionDetail) other;
        return Intrinsics.areEqual(this.adminId, reductionDetail.adminId) && Intrinsics.areEqual(this.campusId, reductionDetail.campusId) && Intrinsics.areEqual(this.campusName, reductionDetail.campusName) && Intrinsics.areEqual(this.classId, reductionDetail.classId) && this.createTime == reductionDetail.createTime && Intrinsics.areEqual(this.gender, reductionDetail.gender) && Intrinsics.areEqual(this.id, reductionDetail.id) && Intrinsics.areEqual(this.images, reductionDetail.images) && this.indoor == reductionDetail.indoor && this.indoorGoal == reductionDetail.indoorGoal && this.indoorReduced == reductionDetail.indoorReduced && Intrinsics.areEqual(this.indoorUnit, reductionDetail.indoorUnit) && Intrinsics.areEqual(this.managerName, reductionDetail.managerName) && Intrinsics.areEqual(this.managerPhone, reductionDetail.managerPhone) && Intrinsics.areEqual(this.mid, reductionDetail.mid) && Intrinsics.areEqual(this.midAutoApproveLeft, reductionDetail.midAutoApproveLeft) && this.morningRun == reductionDetail.morningRun && this.morningRunGoal == reductionDetail.morningRunGoal && this.morningRunReduced == reductionDetail.morningRunReduced && Intrinsics.areEqual(this.morningRunUnit, reductionDetail.morningRunUnit) && Intrinsics.areEqual(this.name, reductionDetail.name) && this.outRun == reductionDetail.outRun && this.outRunGoal == reductionDetail.outRunGoal && this.outRunReduced == reductionDetail.outRunReduced && Intrinsics.areEqual(this.outRunUnit, reductionDetail.outRunUnit) && Intrinsics.areEqual(this.reason, reductionDetail.reason) && Intrinsics.areEqual(this.rootUnid, reductionDetail.rootUnid) && Intrinsics.areEqual(this.semeterName, reductionDetail.semeterName) && Intrinsics.areEqual(this.sid, reductionDetail.sid) && this.status == reductionDetail.status && Intrinsics.areEqual(this.uid, reductionDetail.uid) && Intrinsics.areEqual(this.updateTime, reductionDetail.updateTime) && this.midApproveTime == reductionDetail.midApproveTime && this.adminApproveTime == reductionDetail.adminApproveTime && Intrinsics.areEqual(this.midApproveRemark, reductionDetail.midApproveRemark) && Intrinsics.areEqual(this.adminApproveRemark, reductionDetail.adminApproveRemark) && this.backTime == reductionDetail.backTime;
    }

    @NotNull
    public final String getAdminApproveRemark() {
        return this.adminApproveRemark;
    }

    public final long getAdminApproveTime() {
        return this.adminApproveTime;
    }

    @NotNull
    public final String getAdminId() {
        return this.adminId;
    }

    public final long getBackTime() {
        return this.backTime;
    }

    @NotNull
    public final String getCampusId() {
        return this.campusId;
    }

    @NotNull
    public final String getCampusName() {
        return this.campusName;
    }

    @NotNull
    public final String getClassId() {
        return this.classId;
    }

    public final long getCreateTime() {
        return this.createTime;
    }

    @NotNull
    public final String getGender() {
        return this.gender;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getImages() {
        return this.images;
    }

    public final long getIndoor() {
        return this.indoor;
    }

    public final long getIndoorGoal() {
        return this.indoorGoal;
    }

    public final long getIndoorReduced() {
        return this.indoorReduced;
    }

    @NotNull
    public final String getIndoorUnit() {
        return this.indoorUnit;
    }

    @NotNull
    public final String getManagerName() {
        return this.managerName;
    }

    @NotNull
    public final String getManagerPhone() {
        return this.managerPhone;
    }

    @NotNull
    public final String getMid() {
        return this.mid;
    }

    @NotNull
    public final String getMidApproveRemark() {
        return this.midApproveRemark;
    }

    public final long getMidApproveTime() {
        return this.midApproveTime;
    }

    @NotNull
    public final String getMidAutoApproveLeft() {
        return this.midAutoApproveLeft;
    }

    public final long getMorningRun() {
        return this.morningRun;
    }

    public final long getMorningRunGoal() {
        return this.morningRunGoal;
    }

    public final long getMorningRunReduced() {
        return this.morningRunReduced;
    }

    @NotNull
    public final String getMorningRunUnit() {
        return this.morningRunUnit;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final long getOutRun() {
        return this.outRun;
    }

    public final long getOutRunGoal() {
        return this.outRunGoal;
    }

    public final long getOutRunReduced() {
        return this.outRunReduced;
    }

    @NotNull
    public final String getOutRunUnit() {
        return this.outRunUnit;
    }

    @NotNull
    public final String getReason() {
        return this.reason;
    }

    @NotNull
    public final String getRootUnid() {
        return this.rootUnid;
    }

    @NotNull
    public final String getSemeterName() {
        return this.semeterName;
    }

    @NotNull
    public final String getSid() {
        return this.sid;
    }

    public final int getStatus() {
        return this.status;
    }

    @NotNull
    public final String getUid() {
        return this.uid;
    }

    @NotNull
    public final String getUpdateTime() {
        return this.updateTime;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((this.adminId.hashCode() * 31) + this.campusId.hashCode()) * 31) + this.campusName.hashCode()) * 31) + this.classId.hashCode()) * 31) + Long.hashCode(this.createTime)) * 31) + this.gender.hashCode()) * 31) + this.id.hashCode()) * 31) + this.images.hashCode()) * 31) + Long.hashCode(this.indoor)) * 31) + Long.hashCode(this.indoorGoal)) * 31) + Long.hashCode(this.indoorReduced)) * 31) + this.indoorUnit.hashCode()) * 31) + this.managerName.hashCode()) * 31) + this.managerPhone.hashCode()) * 31) + this.mid.hashCode()) * 31) + this.midAutoApproveLeft.hashCode()) * 31) + Long.hashCode(this.morningRun)) * 31) + Long.hashCode(this.morningRunGoal)) * 31) + Long.hashCode(this.morningRunReduced)) * 31) + this.morningRunUnit.hashCode()) * 31) + this.name.hashCode()) * 31) + Long.hashCode(this.outRun)) * 31) + Long.hashCode(this.outRunGoal)) * 31) + Long.hashCode(this.outRunReduced)) * 31) + this.outRunUnit.hashCode()) * 31) + this.reason.hashCode()) * 31) + this.rootUnid.hashCode()) * 31) + this.semeterName.hashCode()) * 31) + this.sid.hashCode()) * 31) + Integer.hashCode(this.status)) * 31) + this.uid.hashCode()) * 31) + this.updateTime.hashCode()) * 31) + Long.hashCode(this.midApproveTime)) * 31) + Long.hashCode(this.adminApproveTime)) * 31) + this.midApproveRemark.hashCode()) * 31) + this.adminApproveRemark.hashCode()) * 31) + Long.hashCode(this.backTime);
    }

    @NotNull
    public final String indoorReducedDes() {
        boolean areEqual = Intrinsics.areEqual(this.indoorUnit, "METER");
        long j = this.indoorGoal;
        if (areEqual) {
            j /= 1000;
        }
        return "室内锻炼：目标 " + j + PPSLabelView.Code + indoorReducedUnit() + " ，" + (this.indoorReduced > 0 ? "已减免" : "已增加") + PPSLabelView.Code + (Intrinsics.areEqual(this.indoorUnit, "METER") ? Math.abs(this.indoorReduced / 1000) : Math.abs(this.indoorReduced)) + PPSLabelView.Code + indoorReducedUnit();
    }

    @NotNull
    public final String indoorReducedDesTeacher() {
        return "室内锻炼：减免 " + Math.abs(this.indoor) + PPSLabelView.Code + indoorReducedUnit();
    }

    public final boolean isReductionAll() {
        return Math.abs(this.morningRunGoal) == Math.abs(this.morningRunReduced) && Math.abs(this.outRunGoal) == Math.abs(this.outRunReduced) && Math.abs(this.indoorGoal) == Math.abs(this.indoorReduced);
    }

    public final boolean isShowIndoorReduced() {
        long j = this.indoorGoal;
        return (j == -1 || j == 0) ? false : true;
    }

    public final boolean isShowMorningRun() {
        return this.morningRunGoal != -1;
    }

    public final boolean isShowOutRun() {
        long j = this.outRunGoal;
        return (j == -1 || j == 0) ? false : true;
    }

    @NotNull
    public final String morningRunDes() {
        boolean areEqual = Intrinsics.areEqual(this.morningRunUnit, "METER");
        long j = this.morningRunGoal;
        if (areEqual) {
            j /= 1000;
        }
        return "晨跑：目标 " + j + PPSLabelView.Code + morningRunUnit() + "，" + (this.morningRunReduced > 0 ? "已减免" : "已增加") + PPSLabelView.Code + (Intrinsics.areEqual(this.morningRunUnit, "METER") ? Math.abs(this.morningRunReduced / 1000) : Math.abs(this.morningRunReduced)) + PPSLabelView.Code + morningRunUnit();
    }

    @NotNull
    public final String morningRunDesTeacher() {
        return "晨跑：减免 " + Math.abs(this.morningRun) + PPSLabelView.Code + morningRunUnit();
    }

    @NotNull
    public final String outRunDes() {
        boolean areEqual = Intrinsics.areEqual(this.outRunUnit, "METER");
        long j = this.outRunGoal;
        return "课外锻炼跑：目标 " + (areEqual ? Float.valueOf(j / 1000.0f) : Long.valueOf(j)) + PPSLabelView.Code + outRunUnit() + " ，" + (this.outRunReduced > 0 ? "已减免" : "已增加") + PPSLabelView.Code + (Intrinsics.areEqual(this.outRunUnit, "METER") ? Float.valueOf(Math.abs(this.outRunReduced / 1000.0f)) : Long.valueOf(Math.abs(this.outRunReduced))) + PPSLabelView.Code + outRunUnit();
    }

    @NotNull
    public final String outRunDesTeacher() {
        return "课外锻炼跑：减免 " + Math.abs(this.outRun) + PPSLabelView.Code + outRunUnit();
    }

    @NotNull
    public final String timeFormat(long date) {
        return DateUtil.INSTANCE.dateFormat("yyyy-MM-dd HH:mm:ss", date);
    }

    @NotNull
    public String toString() {
        return "ReductionDetail(adminId=" + this.adminId + ", campusId=" + this.campusId + ", campusName=" + this.campusName + ", classId=" + this.classId + ", createTime=" + this.createTime + ", gender=" + this.gender + ", id=" + this.id + ", images=" + this.images + ", indoor=" + this.indoor + ", indoorGoal=" + this.indoorGoal + ", indoorReduced=" + this.indoorReduced + ", indoorUnit=" + this.indoorUnit + ", managerName=" + this.managerName + ", managerPhone=" + this.managerPhone + ", mid=" + this.mid + ", midAutoApproveLeft=" + this.midAutoApproveLeft + ", morningRun=" + this.morningRun + ", morningRunGoal=" + this.morningRunGoal + ", morningRunReduced=" + this.morningRunReduced + ", morningRunUnit=" + this.morningRunUnit + ", name=" + this.name + ", outRun=" + this.outRun + ", outRunGoal=" + this.outRunGoal + ", outRunReduced=" + this.outRunReduced + ", outRunUnit=" + this.outRunUnit + ", reason=" + this.reason + ", rootUnid=" + this.rootUnid + ", semeterName=" + this.semeterName + ", sid=" + this.sid + ", status=" + this.status + ", uid=" + this.uid + ", updateTime=" + this.updateTime + ", midApproveTime=" + this.midApproveTime + ", adminApproveTime=" + this.adminApproveTime + ", midApproveRemark=" + this.midApproveRemark + ", adminApproveRemark=" + this.adminApproveRemark + ", backTime=" + this.backTime + ")";
    }
}
