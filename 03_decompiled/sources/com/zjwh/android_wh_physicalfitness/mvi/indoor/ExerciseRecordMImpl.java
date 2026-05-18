package com.zjwh.android_wh_physicalfitness.mvi.indoor;

import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.openalliance.ad.constant.br;
import com.zjwh.android_wh_physicalfitness.entity.UploadFormatEntity;
import com.zjwh.android_wh_physicalfitness.entity.database.SportRecordV2;
import com.zjwh.android_wh_physicalfitness.entity.database.StepsPerTenSec;
import com.zjwh.android_wh_physicalfitness.entity.sport.ExerciseRecordBean;
import com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRecordContract;
import com.zjwh.android_wh_physicalfitness.utils.SafeAsyncTask;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.xutils.db.Selector;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016J\u0018\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0002\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J(\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0016H\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/indoor/ExerciseRecordMImpl;", "Lcom/zjwh/android_wh_physicalfitness/mvi/indoor/ExerciseRecordContract$IModel;", "()V", "mUploadFormatEntity", "Lcom/zjwh/android_wh_physicalfitness/entity/UploadFormatEntity;", "distinctData", "", "list", "", "Lcom/zjwh/android_wh_physicalfitness/entity/sport/ExerciseRecordBean;", "getLocalRecord", "isAll", "", br.f.L, "Lcom/zjwh/android_wh_physicalfitness/mvi/indoor/ExerciseRecordContract$ExerciseRecordCallback;", "getSportRecord", "timestamp", "", "(Ljava/lang/Long;)Lcom/zjwh/android_wh_physicalfitness/entity/UploadFormatEntity;", "getSportRecordByFlag", "Lcom/zjwh/android_wh_physicalfitness/entity/database/SportRecordV2;", "getUnCompleteReason", "", "totalTime", "totalSteps", "minTime", "limitStep", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExerciseRecordMImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExerciseRecordMImpl.kt\ncom/zjwh/android_wh_physicalfitness/mvi/indoor/ExerciseRecordMImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,159:1\n1549#2:160\n1620#2,3:161\n*S KotlinDebug\n*F\n+ 1 ExerciseRecordMImpl.kt\ncom/zjwh/android_wh_physicalfitness/mvi/indoor/ExerciseRecordMImpl\n*L\n37#1:160\n37#1:161,3\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ExerciseRecordMImpl implements ExerciseRecordContract.IModel {

    @Nullable
    private UploadFormatEntity mUploadFormatEntity;

    private final SportRecordV2 getSportRecordByFlag(long timestamp) {
        return (SportRecordV2) Utils.getDb().selector(SportRecordV2.class).where("isUpload", ContainerUtils.KEY_VALUE_DELIMITER, Boolean.FALSE).and("timestamp", ContainerUtils.KEY_VALUE_DELIMITER, Long.valueOf(timestamp)).findFirst();
    }

    private final int getUnCompleteReason(long totalTime, int totalSteps, int minTime, int limitStep) {
        if (totalTime < minTime) {
            return 10;
        }
        return totalSteps < limitStep ? 11 : 0;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRecordContract.IModel
    public void distinctData(@NotNull List<ExerciseRecordBean> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        CollectionsKt.sort(list);
        ArrayList arrayList = new ArrayList();
        if (!(!list.isEmpty()) || list.size() <= 1) {
            return;
        }
        int size = list.size() - 1;
        int i = 0;
        while (i < size) {
            ExerciseRecordBean exerciseRecordBean = list.get(i);
            i++;
            ExerciseRecordBean exerciseRecordBean2 = list.get(i);
            if (exerciseRecordBean.getUuid() != null && exerciseRecordBean2.getUuid() != null && StringsKt.equals$default(exerciseRecordBean.getUuid(), exerciseRecordBean2.getUuid(), false, 2, null)) {
                if (exerciseRecordBean.getState() == 99) {
                    arrayList.add(exerciseRecordBean);
                } else if (exerciseRecordBean2.getState() == 99) {
                    arrayList.add(exerciseRecordBean2);
                }
            }
        }
        if (!arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(Boolean.valueOf(list.remove((ExerciseRecordBean) it.next())));
            }
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRecordContract.IModel
    public void getLocalRecord(final boolean isAll, @NotNull final ExerciseRecordContract.ExerciseRecordCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        new SafeAsyncTask<Void>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRecordMImpl$getLocalRecord$1

            @NotNull
            private final List<ExerciseRecordBean> list = new ArrayList();

            private final ExerciseRecordBean initRecordBean(SportRecordV2 sportRecordV2) {
                ExerciseRecordBean exerciseRecordBean = new ExerciseRecordBean(0L, false, 0, 0, 0, false, 0, 0L, 0, null, null, 0L, null, 0L, 0, 32767, null);
                exerciseRecordBean.setUuid(sportRecordV2.getUuid());
                exerciseRecordBean.setStartTime(sportRecordV2.getCreateTime());
                exerciseRecordBean.setTotalStep(sportRecordV2.getTotalStep());
                exerciseRecordBean.setTotalTime((int) sportRecordV2.getTotalTime());
                exerciseRecordBean.setTimestamp(sportRecordV2.getTimestamp());
                exerciseRecordBean.setMinRunTime(sportRecordV2.getSelMinRunTime());
                exerciseRecordBean.setMinSteps(sportRecordV2.getLimitStep());
                exerciseRecordBean.setComplete(sportRecordV2.getTotalTime() >= ((long) sportRecordV2.getSelMinRunTime()) && sportRecordV2.getTotalStep() >= sportRecordV2.getLimitStep());
                exerciseRecordBean.setState(99);
                exerciseRecordBean.setImgStatus(0);
                return exerciseRecordBean;
            }

            @NotNull
            public final List<ExerciseRecordBean> getList() {
                return this.list;
            }

            @Override // com.zjwh.android_wh_physicalfitness.utils.SafeAsyncTask
            public void onException(@Nullable Exception e) {
                super.onException(e);
                callback.onSuccess(this.list);
            }

            @Override // java.util.concurrent.Callable
            @Nullable
            public Void call() {
                try {
                    Selector and = Utils.getDb().selector(SportRecordV2.class).where("isUpload", ContainerUtils.KEY_VALUE_DELIMITER, Boolean.FALSE).and("uid", ContainerUtils.KEY_VALUE_DELIMITER, Integer.valueOf(UserManager.getInstance().getUId())).and("stopTime", ">", 1000);
                    if (!isAll) {
                        SportRecordV2 sportRecordV2 = (SportRecordV2) and.orderBy("createTime", false).findFirst();
                        if (sportRecordV2 == null) {
                            return null;
                        }
                        this.list.add(initRecordBean(sportRecordV2));
                        return null;
                    }
                    List findAll = and.orderBy("createTime", false).findAll();
                    if (findAll == null || !(!findAll.isEmpty())) {
                        return null;
                    }
                    Iterator it = findAll.iterator();
                    while (it.hasNext()) {
                        this.list.add(initRecordBean((SportRecordV2) it.next()));
                    }
                    return null;
                } catch (Exception e) {
                    e.printStackTrace();
                    return null;
                }
            }

            @Override // com.zjwh.android_wh_physicalfitness.utils.SafeAsyncTask
            public void onSuccess(@Nullable Void aVoid) throws Exception {
                super.onSuccess((ExerciseRecordMImpl$getLocalRecord$1) aVoid);
                callback.onSuccess(this.list);
            }
        }.execute();
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRecordContract.IModel
    @Nullable
    public UploadFormatEntity getSportRecord(@Nullable Long timestamp) {
        SportRecordV2 sportRecordByFlag;
        if (timestamp != null && (sportRecordByFlag = getSportRecordByFlag(timestamp.longValue())) != null) {
            List<StepsPerTenSec> steps = sportRecordByFlag.getSteps(Utils.getDb());
            long totalTime = sportRecordByFlag.getTotalTime();
            int totalStep = sportRecordByFlag.getTotalStep();
            UploadFormatEntity uploadFormatEntity = new UploadFormatEntity();
            this.mUploadFormatEntity = uploadFormatEntity;
            uploadFormatEntity.setUuid(sportRecordByFlag.getUuid());
            uploadFormatEntity.setUid(sportRecordByFlag.getUid());
            uploadFormatEntity.setSportType(sportRecordByFlag.getSportType());
            uploadFormatEntity.setComplete(totalTime >= ((long) sportRecordByFlag.getSelMinRunTime()) && totalStep >= sportRecordByFlag.getLimitStep());
            uploadFormatEntity.setStartTime(sportRecordByFlag.getCreateTime());
            uploadFormatEntity.setStopTime(sportRecordByFlag.getStopTime());
            uploadFormatEntity.setTotalTime(totalTime);
            uploadFormatEntity.setTotalSteps(totalStep);
            uploadFormatEntity.setAvgStepFreq(MathKt.roundToInt((totalStep * 60.0f) / totalTime));
            if (steps == null) {
                steps = CollectionsKt.emptyList();
            }
            uploadFormatEntity.setStepsPerTenSec(steps);
            uploadFormatEntity.setSelectedUnid(sportRecordByFlag.getUnid());
            uploadFormatEntity.setPolicy(sportRecordByFlag.getPolicy());
            uploadFormatEntity.setRoomId(sportRecordByFlag.getRoomId());
            uploadFormatEntity.setUnCompleteReason(getUnCompleteReason(totalTime, totalStep, sportRecordByFlag.getSelMinRunTime(), sportRecordByFlag.getLimitStep()));
            uploadFormatEntity.setSelRunTime(sportRecordByFlag.getSelMinRunTime());
            uploadFormatEntity.setMinSteps(sportRecordByFlag.getLimitStep());
            uploadFormatEntity.setMaxRunTime(sportRecordByFlag.getMaxRunTime());
            uploadFormatEntity.setAllLocJson("");
            uploadFormatEntity.setFivePointJson("");
            uploadFormatEntity.setSpeed(0.0d);
            uploadFormatEntity.setTotalDis(0);
            uploadFormatEntity.setSpeedPerTenSec(CollectionsKt.emptyList());
            uploadFormatEntity.setCalorie(0);
            uploadFormatEntity.setValidDis(0);
            uploadFormatEntity.setValidTime(totalTime);
            uploadFormatEntity.setLatitude(sportRecordByFlag.getLatitude());
            uploadFormatEntity.setLongitude(sportRecordByFlag.getLongitude());
        }
        return this.mUploadFormatEntity;
    }
}
