package com.zjwh.android_wh_physicalfitness.mvi.exam.viewmode;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.google.gson.reflect.TypeToken;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.zjwh.android_wh_physicalfitness.entity.exam.ExamBean;
import com.zjwh.android_wh_physicalfitness.entity.exam.ExamUserAnswerBean;
import com.zjwh.android_wh_physicalfitness.entity.exam.UploadAnswerBean;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.net.CommonApiManager;
import com.zjwh.android_wh_physicalfitness.utils.GsonUtil;
import com.zjwh.android_wh_physicalfitness.utils.SPUtils;
import com.zjwh.android_wh_physicalfitness.utils.ToastUtil;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import com.zjwh.android_wh_physicalfitness.view.dialog.ExamUploadDialog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowKt;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001PB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010)\u001a\u00020*H\u0002J\u0006\u0010+\u001a\u00020*J\u0016\u0010,\u001a\u00020*2\u0006\u0010-\u001a\u00020\u001b2\u0006\u0010.\u001a\u00020\u0004J\u000e\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020\u001bJ\u0012\u00102\u001a\u0004\u0018\u0001032\u0006\u0010\n\u001a\u00020\u0004H\u0002J0\u00104\u001a\"\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013j\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0014\u0018\u0001`\u00152\u0006\u0010\n\u001a\u00020\u0004H\u0002J\u0012\u00105\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\u0004H\u0002Jw\u00106\u001a\u00020*2\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020*082S\b\u0002\u00109\u001aM\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b;\u0012\b\b<\u0012\u0004\b\b(=\u0012\u0015\u0012\u0013\u0018\u00010\u001e¢\u0006\f\b;\u0012\b\b<\u0012\u0004\b\b(>\u0012\u0015\u0012\u0013\u0018\u00010\u001e¢\u0006\f\b;\u0012\b\b<\u0012\u0004\b\b(?\u0012\u0004\u0012\u00020*\u0018\u00010:H\u0082@¢\u0006\u0002\u0010@J\u000e\u0010A\u001a\u00020*2\u0006\u0010B\u001a\u00020CJ\u0006\u0010D\u001a\u00020\u001bJo\u0010E\u001a\u00020*2\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020*082S\b\u0002\u00109\u001aM\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b;\u0012\b\b<\u0012\u0004\b\b(=\u0012\u0015\u0012\u0013\u0018\u00010\u001e¢\u0006\f\b;\u0012\b\b<\u0012\u0004\b\b(>\u0012\u0015\u0012\u0013\u0018\u00010\u001e¢\u0006\f\b;\u0012\b\b<\u0012\u0004\b\b(?\u0012\u0004\u0012\u00020*\u0018\u00010:J\u0010\u0010F\u001a\u00020*2\u0006\u0010\n\u001a\u00020\u0004H\u0002J\u0018\u0010G\u001a\u00020*2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010H\u001a\u000203H\u0002J\u0018\u0010I\u001a\u00020*2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010J\u001a\u00020KH\u0002J\u0010\u0010L\u001a\u00020*2\u0006\u0010\n\u001a\u00020\u0004H\u0002J\u0010\u0010M\u001a\u00020\u001e2\u0006\u0010N\u001a\u00020CH\u0002J\u0006\u0010O\u001a\u00020*R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR6\u0010\u0012\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00140\u0013j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0014`\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00040\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0006¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\tR\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0006¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\tR\u000e\u0010&\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010'\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0006¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\t¨\u0006Q"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/exam/viewmode/ExamViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "errorNum", "", "examAnswerProcessStatus", "Landroidx/lifecycle/MutableLiveData;", "Lcom/zjwh/android_wh_physicalfitness/mvi/exam/viewmode/ExamViewModel$AnswerProcessStatus;", "getExamAnswerProcessStatus", "()Landroidx/lifecycle/MutableLiveData;", "examId", "getExamId", "()I", "setExamId", "(I)V", "examType", "getExamType", "setExamType", "examUserAnswerMap", "Ljava/util/HashMap;", "Lcom/zjwh/android_wh_physicalfitness/entity/exam/ExamUserAnswerBean;", "Lkotlin/collections/HashMap;", "getExamUserAnswerMap", "()Ljava/util/HashMap;", "setExamUserAnswerMap", "(Ljava/util/HashMap;)V", "isExamUploading", "", "levelMap", "", "", "questionNum", "rightNum", "score", "showUploadAnswerDialogStatue", "getShowUploadAnswerDialogStatue", "timeDown", "getTimeDown", "totalScore", "uploadAnswerStatus", "getUploadAnswerStatus", "applyLocalCache", "", "cleanCache", "doAnswer", "isRight", "currentScore", "getExamUploadDialogParam", "Lcom/zjwh/android_wh_physicalfitness/view/dialog/ExamUploadDialog$ExamUploadDialogParam;", "isFinish", "getLocalExamDetail", "Lcom/zjwh/android_wh_physicalfitness/entity/exam/ExamBean;", "getLocalExamUserAnswer", "getLocalExamUserProcessStatus", "getNetExamDetail", "onSuccess", "Lkotlin/Function1;", "onError", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "code", "message", "data", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "injectDownTime", CrashHianalyticsData.TIME, "", "isRealExam", "requestExamDetail", "saveAnswerProcessStatus", "saveExamDetail", "examBean", "saveUploadExamAnswer", "uploadAnswerBean", "Lcom/zjwh/android_wh_physicalfitness/entity/exam/UploadAnswerBean;", "saveUserAnswer", "timeDataFormat", "s", "uploadExamAnswer", "AnswerProcessStatus", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExamViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExamViewModel.kt\ncom/zjwh/android_wh_physicalfitness/mvi/exam/viewmode/ExamViewModel\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,297:1\n215#2,2:298\n1#3:300\n*S KotlinDebug\n*F\n+ 1 ExamViewModel.kt\ncom/zjwh/android_wh_physicalfitness/mvi/exam/viewmode/ExamViewModel\n*L\n156#1:298,2\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ExamViewModel extends ViewModel {
    private int errorNum;
    private int examId;
    private boolean isExamUploading;
    private int questionNum;
    private int rightNum;
    private int score;
    private int totalScore;
    private int examType = 1;

    @NotNull
    private Map<String, Integer> levelMap = MapsKt.emptyMap();

    @NotNull
    private HashMap<Integer, ExamUserAnswerBean> examUserAnswerMap = new HashMap<>();

    @NotNull
    private final MutableLiveData<AnswerProcessStatus> examAnswerProcessStatus = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<Boolean> uploadAnswerStatus = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<String> timeDown = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<Boolean> showUploadAnswerDialogStatue = new MutableLiveData<>();

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/exam/viewmode/ExamViewModel$AnswerProcessStatus;", "", "rightNum", "", "errorNum", "score", "(III)V", "getErrorNum", "()I", "getRightNum", "getScore", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class AnswerProcessStatus {
        private final int errorNum;
        private final int rightNum;
        private final int score;

        public AnswerProcessStatus(int i, int i2, int i3) {
            this.rightNum = i;
            this.errorNum = i2;
            this.score = i3;
        }

        public static /* synthetic */ AnswerProcessStatus copy$default(AnswerProcessStatus answerProcessStatus, int i, int i2, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i = answerProcessStatus.rightNum;
            }
            if ((i4 & 2) != 0) {
                i2 = answerProcessStatus.errorNum;
            }
            if ((i4 & 4) != 0) {
                i3 = answerProcessStatus.score;
            }
            return answerProcessStatus.copy(i, i2, i3);
        }

        /* renamed from: component1, reason: from getter */
        public final int getRightNum() {
            return this.rightNum;
        }

        /* renamed from: component2, reason: from getter */
        public final int getErrorNum() {
            return this.errorNum;
        }

        /* renamed from: component3, reason: from getter */
        public final int getScore() {
            return this.score;
        }

        @NotNull
        public final AnswerProcessStatus copy(int rightNum, int errorNum, int score) {
            return new AnswerProcessStatus(rightNum, errorNum, score);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AnswerProcessStatus)) {
                return false;
            }
            AnswerProcessStatus answerProcessStatus = (AnswerProcessStatus) other;
            return this.rightNum == answerProcessStatus.rightNum && this.errorNum == answerProcessStatus.errorNum && this.score == answerProcessStatus.score;
        }

        public final int getErrorNum() {
            return this.errorNum;
        }

        public final int getRightNum() {
            return this.rightNum;
        }

        public final int getScore() {
            return this.score;
        }

        public int hashCode() {
            return (((Integer.hashCode(this.rightNum) * 31) + Integer.hashCode(this.errorNum)) * 31) + Integer.hashCode(this.score);
        }

        @NotNull
        public String toString() {
            return "AnswerProcessStatus(rightNum=" + this.rightNum + ", errorNum=" + this.errorNum + ", score=" + this.score + ")";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyLocalCache() {
        HashMap<Integer, ExamUserAnswerBean> localExamUserAnswer = getLocalExamUserAnswer(this.examId);
        if (localExamUserAnswer != null) {
            this.examUserAnswerMap = localExamUserAnswer;
        }
        AnswerProcessStatus localExamUserProcessStatus = getLocalExamUserProcessStatus(this.examId);
        if (localExamUserProcessStatus != null) {
            this.errorNum = localExamUserProcessStatus.getErrorNum();
            this.rightNum = localExamUserProcessStatus.getRightNum();
            this.score = localExamUserProcessStatus.getScore();
            this.examAnswerProcessStatus.postValue(localExamUserProcessStatus);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ExamBean getLocalExamDetail(int examId) {
        String obj = SPUtils.getParam(UserManager.getInstance().getUId() + "examDetail" + examId, "").toString();
        if (obj.length() > 0) {
            return (ExamBean) GsonUtil.getInstance().fromJson(obj, ExamBean.class);
        }
        return null;
    }

    private final HashMap<Integer, ExamUserAnswerBean> getLocalExamUserAnswer(int examId) {
        String obj = SPUtils.getParam(UserManager.getInstance().getUId() + "examUserAnswer" + examId, "").toString();
        if (obj.length() > 0) {
            return (HashMap) GsonUtil.getInstance().fromJson(obj, new TypeToken<HashMap<Integer, ExamUserAnswerBean>>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.exam.viewmode.ExamViewModel$getLocalExamUserAnswer$1
            }.getType());
        }
        return null;
    }

    private final AnswerProcessStatus getLocalExamUserProcessStatus(int examId) {
        String obj = SPUtils.getParam(UserManager.getInstance().getUId() + "examAnswerProcess" + examId, "").toString();
        if (obj.length() > 0) {
            return (AnswerProcessStatus) GsonUtil.getInstance().fromJson(obj, AnswerProcessStatus.class);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getNetExamDetail(Function1<? super ExamBean, Unit> function1, Function3<? super Integer, ? super String, ? super String, Unit> function3, Continuation<? super Unit> continuation) {
        Object withContext = BuildersKt.withContext(Dispatchers.getMain(), new ExamViewModel$getNetExamDetail$2(this, function1, function3, null), continuation);
        return withContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? withContext : Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object getNetExamDetail$default(ExamViewModel examViewModel, Function1 function1, Function3 function3, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            function3 = null;
        }
        return examViewModel.getNetExamDetail(function1, function3, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void requestExamDetail$default(ExamViewModel examViewModel, Function1 function1, Function3 function3, int i, Object obj) {
        if ((i & 2) != 0) {
            function3 = null;
        }
        examViewModel.requestExamDetail(function1, function3);
    }

    private final void saveAnswerProcessStatus(int examId) {
        SPUtils.setParam(UserManager.getInstance().getUId() + "examAnswerProcess" + examId, GsonUtil.getInstance().toJson(this.examAnswerProcessStatus.getValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void saveExamDetail(int examId, ExamBean examBean) {
        SPUtils.setParam(UserManager.getInstance().getUId() + "examDetail" + examId, GsonUtil.getInstance().toJson(examBean));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void saveUploadExamAnswer(int examId, UploadAnswerBean uploadAnswerBean) {
        SPUtils.setParam(UserManager.getInstance().getUId() + "examUploadAnswer" + examId, GsonUtil.getInstance().toJson(uploadAnswerBean));
    }

    private final void saveUserAnswer(int examId) {
        SPUtils.setParam(UserManager.getInstance().getUId() + "examUserAnswer" + examId, GsonUtil.getInstance().toJson(this.examUserAnswerMap));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String timeDataFormat(long s) {
        String valueOf;
        String valueOf2;
        long j = 60;
        long j2 = s / j;
        long j3 = s - (j * j2);
        if (String.valueOf(j2).length() == 1) {
            valueOf = "0" + j2;
        } else {
            valueOf = String.valueOf(j2);
        }
        if (String.valueOf(j3).length() == 1) {
            valueOf2 = "0" + j3;
        } else {
            valueOf2 = String.valueOf(j3);
        }
        return valueOf + ":" + valueOf2;
    }

    public final void cleanCache() {
        SPUtils.removeParam(UserManager.getInstance().getUId() + "examDetail" + this.examId);
        SPUtils.removeParam(UserManager.getInstance().getUId() + "examUserAnswer" + this.examId);
        SPUtils.removeParam(UserManager.getInstance().getUId() + "examAnswerProcess" + this.examId);
    }

    public final void doAnswer(boolean isRight, int currentScore) {
        if (isRight) {
            this.rightNum++;
            this.score += currentScore;
        } else {
            this.errorNum++;
        }
        this.examAnswerProcessStatus.setValue(new AnswerProcessStatus(this.rightNum, this.errorNum, this.score));
        if (isRealExam()) {
            saveUserAnswer(this.examId);
            saveAnswerProcessStatus(this.examId);
        }
    }

    @NotNull
    public final MutableLiveData<AnswerProcessStatus> getExamAnswerProcessStatus() {
        return this.examAnswerProcessStatus;
    }

    public final int getExamId() {
        return this.examId;
    }

    public final int getExamType() {
        return this.examType;
    }

    @NotNull
    public final ExamUploadDialog.ExamUploadDialogParam getExamUploadDialogParam(boolean isFinish) {
        AnswerProcessStatus value = this.examAnswerProcessStatus.getValue();
        if (value == null) {
            value = new AnswerProcessStatus(this.rightNum, this.errorNum, this.score);
        }
        return new ExamUploadDialog.ExamUploadDialogParam(this.totalScore, value.getScore(), this.questionNum - (value.getErrorNum() + value.getRightNum()), this.levelMap, isFinish);
    }

    @NotNull
    public final HashMap<Integer, ExamUserAnswerBean> getExamUserAnswerMap() {
        return this.examUserAnswerMap;
    }

    @NotNull
    public final MutableLiveData<Boolean> getShowUploadAnswerDialogStatue() {
        return this.showUploadAnswerDialogStatue;
    }

    @NotNull
    public final MutableLiveData<String> getTimeDown() {
        return this.timeDown;
    }

    @NotNull
    public final MutableLiveData<Boolean> getUploadAnswerStatus() {
        return this.uploadAnswerStatus;
    }

    public final void injectDownTime(long time) {
        if (time <= 0) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getMain(), null, new ExamViewModel$injectDownTime$1(time, this, null), 2, null);
    }

    public final boolean isRealExam() {
        return this.examType == 2;
    }

    public final void requestExamDetail(@NotNull Function1<? super ExamBean, Unit> onSuccess, @Nullable Function3<? super Integer, ? super String, ? super String, Unit> onError) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getDefault(), null, new ExamViewModel$requestExamDetail$1(this, onSuccess, onError, null), 2, null);
    }

    public final void setExamId(int i) {
        this.examId = i;
    }

    public final void setExamType(int i) {
        this.examType = i;
    }

    public final void setExamUserAnswerMap(@NotNull HashMap<Integer, ExamUserAnswerBean> hashMap) {
        Intrinsics.checkNotNullParameter(hashMap, "<set-?>");
        this.examUserAnswerMap = hashMap;
    }

    public final void uploadExamAnswer() {
        if (this.isExamUploading) {
            return;
        }
        this.isExamUploading = true;
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<Integer, ExamUserAnswerBean>> it = this.examUserAnswerMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getValue());
        }
        final UploadAnswerBean uploadAnswerBean = new UploadAnswerBean(this.examId, this.score, this.examType, arrayList);
        this.uploadAnswerStatus.setValue(Boolean.FALSE);
        CommonApiManager commonApiManager = CommonApiManager.INSTANCE;
        RequestBody.Companion companion = RequestBody.INSTANCE;
        String json = GsonUtil.getInstance().toJson(uploadAnswerBean);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        FlowKt.launchIn(commonApiManager.getUpLoadExamAnswer(companion.create(json, MediaType.INSTANCE.get("application/json;charset=utf-8")), new HttpCallback<String>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.exam.viewmode.ExamViewModel$uploadExamAnswer$2
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                ExamViewModel.this.getShowUploadAnswerDialogStatue().setValue(Boolean.FALSE);
                if (!ExamViewModel.this.isRealExam()) {
                    ToastUtil.showSuccessToast(message, false);
                } else {
                    ExamViewModel examViewModel = ExamViewModel.this;
                    examViewModel.saveUploadExamAnswer(examViewModel.getExamId(), uploadAnswerBean);
                }
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                ExamViewModel.this.isExamUploading = false;
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable String result) {
                MutableLiveData<Boolean> uploadAnswerStatus = ExamViewModel.this.getUploadAnswerStatus();
                Boolean bool = Boolean.TRUE;
                uploadAnswerStatus.setValue(bool);
                ExamViewModel.this.getShowUploadAnswerDialogStatue().setValue(bool);
            }
        }), ViewModelKt.getViewModelScope(this));
    }
}
