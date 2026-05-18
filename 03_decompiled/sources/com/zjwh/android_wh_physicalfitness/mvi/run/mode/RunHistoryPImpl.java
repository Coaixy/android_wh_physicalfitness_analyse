package com.zjwh.android_wh_physicalfitness.mvi.run.mode;

import android.content.Context;
import androidx.lifecycle.ViewModelKt;
import com.zjwh.android_wh_physicalfitness.common.BasePImpl;
import com.zjwh.android_wh_physicalfitness.entity.AllSemesterRunInfo;
import com.zjwh.android_wh_physicalfitness.entity.HomePageInfo;
import com.zjwh.android_wh_physicalfitness.entity.SingleSemesterRunInfo;
import com.zjwh.android_wh_physicalfitness.entity.UploadFormatEntity;
import com.zjwh.android_wh_physicalfitness.entity.homepage.SemesterInfo;
import com.zjwh.android_wh_physicalfitness.entity.rundata.RunDataEntity;
import com.zjwh.android_wh_physicalfitness.entity.sport.RunHistoryBean;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryContract;
import com.zjwh.android_wh_physicalfitness.net.CommonApiManager;
import com.zjwh.android_wh_physicalfitness.utils.CacheDataUtils;
import com.zjwh.android_wh_physicalfitness.utils.SafeAsyncTask;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\u0018\u0000 ;2\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\u00020\u0003:\u0001;B\u000f\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0002\u0010\u0005J\b\u0010\u001e\u001a\u00020\u001fH\u0016J\u0018\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020#H\u0016J\b\u0010$\u001a\u00020\u001fH\u0002J\b\u0010%\u001a\u00020\tH\u0016J\b\u0010&\u001a\u00020\u0007H\u0016J\u000e\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00120(H\u0016J2\u0010)\u001a$\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0+\u0012\u0004\u0012\u00020\u0007\u0018\u00010*2\u0006\u0010,\u001a\u00020\u0007H\u0016J\b\u0010-\u001a\u00020\u0007H\u0016J\b\u0010.\u001a\u00020/H\u0016J\b\u00100\u001a\u00020\u000bH\u0016J\u0018\u00101\u001a\u00020\u001f2\u0006\u00102\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020#H\u0016J\u0018\u00103\u001a\u00020\u001f2\u0006\u00102\u001a\u00020\u000b2\u0006\u00104\u001a\u00020#H\u0016J\b\u00105\u001a\u00020\u001fH\u0002J\u0010\u00106\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020#H\u0016J\b\u00107\u001a\u00020\u001fH\u0002J\u0010\u00108\u001a\u00020\u001f2\u0006\u00109\u001a\u00020\u0007H\u0016J\b\u0010:\u001a\u00020\u000bH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0016\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006<"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/run/mode/RunHistoryPImpl;", "Lcom/zjwh/android_wh_physicalfitness/common/BasePImpl;", "Lcom/zjwh/android_wh_physicalfitness/mvi/run/mode/RunHistoryContract$IView;", "Lcom/zjwh/android_wh_physicalfitness/mvi/run/mode/RunHistoryContract$IPresenter;", "view", "(Lcom/zjwh/android_wh_physicalfitness/mvi/run/mode/RunHistoryContract$IView;)V", "mCurSid", "", "mFlag", "", "mHasMore", "", "mPageNum", "mRequestType", "mSemesterBeginTime", "mSemesterEndTime", "mSemesterList", "", "Lcom/zjwh/android_wh_physicalfitness/entity/homepage/SemesterInfo;", "mSid", "mUploadFormatEntity", "Lcom/zjwh/android_wh_physicalfitness/entity/UploadFormatEntity;", "runHistoryDataEntity", "Lcom/zjwh/android_wh_physicalfitness/entity/rundata/RunDataEntity;", "getRunHistoryDataEntity", "()Lcom/zjwh/android_wh_physicalfitness/entity/rundata/RunDataEntity;", "setRunHistoryDataEntity", "(Lcom/zjwh/android_wh_physicalfitness/entity/rundata/RunDataEntity;)V", "temp", "Lcom/zjwh/android_wh_physicalfitness/entity/sport/RunHistoryBean;", "addSemesterData", "", "clickSingleSemester", "bean", "weakReference", "Landroid/content/Context;", "distinctData", "getFlag", "getPageNum", "getSemesterList", "", "getSportRecord", "Lkotlin/Triple;", "Lkotlin/Pair;", "recordId", "getSportType", "getUuId", "", "isHasMore", "loadData", "needLoading", "refreshData", "context", "requestAllSemesterHeadInfo", "requestHistoryList", "requestSingleSemesterHeadInfo", "setRequestType", "requestType", "showMoreType", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRunHistoryPImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RunHistoryPImpl.kt\ncom/zjwh/android_wh_physicalfitness/mvi/run/mode/RunHistoryPImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,773:1\n766#2:774\n857#2,2:775\n1747#2,3:777\n1747#2,3:780\n1747#2,3:783\n766#2:786\n857#2,2:787\n1855#2,2:789\n*S KotlinDebug\n*F\n+ 1 RunHistoryPImpl.kt\ncom/zjwh/android_wh_physicalfitness/mvi/run/mode/RunHistoryPImpl\n*L\n369#1:774\n369#1:775,2\n370#1:777,3\n379#1:780,3\n395#1:783,3\n550#1:786\n550#1:787,2\n555#1:789,2\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunHistoryPImpl extends BasePImpl<RunHistoryContract.IView> implements RunHistoryContract.IPresenter {
    public static final int REQUEST_TYPE_ALL = 1;
    public static final int REQUEST_TYPE_MONTH = 2;
    public static final int REQUEST_TYPE_WEEK = 3;
    private int mCurSid;
    private boolean mHasMore;
    private long mSemesterBeginTime;
    private long mSemesterEndTime;
    private int mSid;

    @Nullable
    private UploadFormatEntity mUploadFormatEntity;

    @Nullable
    private final List<RunHistoryBean> temp = new ArrayList();

    @NotNull
    private final List<SemesterInfo> mSemesterList = new ArrayList();
    private int mPageNum = 1;
    private long mFlag = -1;
    private int mRequestType = 1;

    @NotNull
    private RunDataEntity runHistoryDataEntity = new RunDataEntity("0", "", "", "", "", "", "", "", "", "", false, 0, null, "", 0);

    /* JADX WARN: Multi-variable type inference failed */
    public RunHistoryPImpl(@Nullable RunHistoryContract.IView iView) {
        this.mView = iView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void distinctData() {
        List<RunHistoryBean> list = this.temp;
        if (list != null) {
            CollectionsKt.sort(list);
        }
        ArrayList arrayList = new ArrayList();
        List<RunHistoryBean> list2 = this.temp;
        Intrinsics.checkNotNull(list2);
        if (list2.size() > 1) {
            int size = this.temp.size() - 1;
            int i = 0;
            while (i < size) {
                RunHistoryBean runHistoryBean = this.temp.get(i);
                i++;
                RunHistoryBean runHistoryBean2 = this.temp.get(i);
                if ((runHistoryBean.getStartTime() == runHistoryBean2.getStartTime() && runHistoryBean.getStopTime() == runHistoryBean2.getStopTime()) || (runHistoryBean.getUuid() != null && runHistoryBean2.getUuid() != null && Intrinsics.areEqual(runHistoryBean.getUuid(), runHistoryBean2.getUuid()))) {
                    if (!runHistoryBean.getIsUpload()) {
                        arrayList.add(runHistoryBean);
                    } else if (!runHistoryBean2.getIsUpload()) {
                        arrayList.add(runHistoryBean2);
                    }
                }
            }
            if (arrayList.size() > 0) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    this.temp.remove((RunHistoryBean) it.next());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void requestAllSemesterHeadInfo() {
        FlowKt.launchIn(CommonApiManager.INSTANCE.getAllSemesterHeadInfo(new HttpCallback<AllSemesterRunInfo>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryPImpl$requestAllSemesterHeadInfo$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                Object obj;
                Object obj2;
                obj = ((BasePImpl) RunHistoryPImpl.this).mView;
                if (obj == null) {
                    return;
                }
                obj2 = ((BasePImpl) RunHistoryPImpl.this).mView;
                Intrinsics.checkNotNull(obj2);
                ((RunHistoryContract.IView) obj2).changeHeadInfoState(false);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable AllSemesterRunInfo result) {
                int i;
                Object obj;
                if (result != null) {
                    i = RunHistoryPImpl.this.mSid;
                    if (i == 0) {
                        obj = ((BasePImpl) RunHistoryPImpl.this).mView;
                        RunHistoryContract.IView iView = (RunHistoryContract.IView) obj;
                        if (iView != null) {
                            iView.showAllHeadInfo(result);
                        }
                    }
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void requestSingleSemesterHeadInfo() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("sid", UserManager.getInstance().isTourist() ? 0 : this.mSid);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        CommonApiManager commonApiManager = CommonApiManager.INSTANCE;
        String jSONObject2 = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
        FlowKt.launchIn(commonApiManager.getSingleSemesterHeadInfo(jSONObject2, new HttpCallback<SingleSemesterRunInfo>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryPImpl$requestSingleSemesterHeadInfo$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                Object obj;
                Object obj2;
                obj = ((BasePImpl) RunHistoryPImpl.this).mView;
                if (obj == null) {
                    return;
                }
                obj2 = ((BasePImpl) RunHistoryPImpl.this).mView;
                RunHistoryContract.IView iView = (RunHistoryContract.IView) obj2;
                if (iView != null) {
                    iView.changeHeadInfoState(false);
                }
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable SingleSemesterRunInfo result) {
                int i;
                Object obj;
                if (result != null) {
                    i = RunHistoryPImpl.this.mSid;
                    if (i != 0) {
                        obj = ((BasePImpl) RunHistoryPImpl.this).mView;
                        RunHistoryContract.IView iView = (RunHistoryContract.IView) obj;
                        if (iView != null) {
                            iView.showSingleHeadInfo(result);
                        }
                    }
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryContract.IPresenter
    public void addSemesterData() {
        List<SemesterInfo> semesterInfo;
        SemesterInfo semesterInfo2 = new SemesterInfo();
        semesterInfo2.setSname("当前选择");
        semesterInfo2.setViewType(1);
        this.mSemesterList.add(semesterInfo2);
        SemesterInfo semesterInfo3 = new SemesterInfo();
        semesterInfo3.setSname("更多选择");
        semesterInfo3.setViewType(1);
        this.mSemesterList.add(semesterInfo3);
        SemesterInfo semesterInfo4 = new SemesterInfo();
        semesterInfo4.setSid(0);
        semesterInfo4.setSname("累计汇总");
        semesterInfo4.setViewType(2);
        this.mSemesterList.add(semesterInfo4);
        SemesterInfo semesterInfo5 = new SemesterInfo();
        semesterInfo5.setSid(0);
        semesterInfo5.setSname("累计汇总");
        semesterInfo5.setViewType(2);
        HomePageInfo cacheHomePageInfo = CacheDataUtils.getCacheHomePageInfo();
        if (cacheHomePageInfo != null && (semesterInfo = cacheHomePageInfo.getSemesterInfo()) != null && semesterInfo.size() > 0) {
            SemesterInfo semesterInfo6 = semesterInfo.get(0);
            Intrinsics.checkNotNullExpressionValue(semesterInfo6, "get(...)");
            semesterInfo5 = semesterInfo6;
            this.mSid = semesterInfo5.getSid();
            this.mCurSid = semesterInfo5.getSid();
            this.mSemesterBeginTime = semesterInfo5.getStartDate();
            this.mSemesterEndTime = semesterInfo5.getEndDate();
            this.mSemesterList.addAll(semesterInfo);
        }
        this.mSemesterList.add(1, semesterInfo5);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryContract.IPresenter
    public void clickSingleSemester(@NotNull SemesterInfo bean, @NotNull Context weakReference) {
        Intrinsics.checkNotNullParameter(bean, "bean");
        Intrinsics.checkNotNullParameter(weakReference, "weakReference");
        Context context = (Context) new WeakReference(weakReference).get();
        if (context == null) {
            return;
        }
        this.mSemesterBeginTime = bean.getStartDate();
        this.mSemesterEndTime = bean.getEndDate();
        this.mSid = UserManager.getInstance().isTourist() ? 0 : bean.getSid();
        this.mSemesterList.set(1, bean);
        T t = this.mView;
        Intrinsics.checkNotNull(t);
        ((RunHistoryContract.IView) t).clickSingleSemester();
        T t2 = this.mView;
        Intrinsics.checkNotNull(t2);
        ((RunHistoryContract.IView) t2).refreshDrawerData(this.mSemesterList);
        refreshData(true, context);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryContract.IPresenter
    /* renamed from: getFlag, reason: from getter */
    public long getMFlag() {
        return this.mFlag;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryContract.IPresenter
    /* renamed from: getPageNum, reason: from getter */
    public int getMPageNum() {
        return this.mPageNum;
    }

    @NotNull
    public final RunDataEntity getRunHistoryDataEntity() {
        return this.runHistoryDataEntity;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryContract.IPresenter
    @NotNull
    public List<SemesterInfo> getSemesterList() {
        return this.mSemesterList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:241:0x053a, code lost:
    
        if (r7 <= r4.getStepTop()) goto L259;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0294 A[Catch: Exception -> 0x0059, TryCatch #3 {Exception -> 0x0059, blocks: (B:3:0x0004, B:5:0x004d, B:8:0x0054, B:9:0x005f, B:11:0x009a, B:12:0x00a4, B:14:0x00d2, B:16:0x00d8, B:19:0x00e0, B:21:0x00fa, B:22:0x00ff, B:23:0x010a, B:25:0x0110, B:27:0x011e, B:32:0x0123, B:35:0x015a, B:40:0x016b, B:42:0x0170, B:45:0x0177, B:47:0x017e, B:50:0x0188, B:51:0x018c, B:53:0x0192, B:60:0x01a4, B:62:0x01aa, B:64:0x01b0, B:67:0x01bd, B:69:0x01db, B:72:0x01f6, B:74:0x01fc, B:77:0x0206, B:78:0x020a, B:80:0x0210, B:83:0x021c, B:91:0x0225, B:92:0x023e, B:94:0x025f, B:96:0x0265, B:97:0x026a, B:99:0x0270, B:102:0x027c, B:107:0x0282, B:108:0x0287, B:110:0x0294, B:111:0x02a1, B:114:0x02b3, B:117:0x02ca, B:119:0x02d7, B:120:0x02e1, B:124:0x037c, B:324:0x02e6, B:326:0x02ec, B:328:0x031a, B:330:0x0322, B:337:0x0332, B:339:0x0344, B:340:0x034a, B:342:0x0350, B:345:0x035c, B:348:0x0365, B:358:0x036b, B:364:0x029d, B:371:0x012b, B:372:0x012f, B:374:0x0135), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02b3 A[Catch: Exception -> 0x0059, TRY_ENTER, TryCatch #3 {Exception -> 0x0059, blocks: (B:3:0x0004, B:5:0x004d, B:8:0x0054, B:9:0x005f, B:11:0x009a, B:12:0x00a4, B:14:0x00d2, B:16:0x00d8, B:19:0x00e0, B:21:0x00fa, B:22:0x00ff, B:23:0x010a, B:25:0x0110, B:27:0x011e, B:32:0x0123, B:35:0x015a, B:40:0x016b, B:42:0x0170, B:45:0x0177, B:47:0x017e, B:50:0x0188, B:51:0x018c, B:53:0x0192, B:60:0x01a4, B:62:0x01aa, B:64:0x01b0, B:67:0x01bd, B:69:0x01db, B:72:0x01f6, B:74:0x01fc, B:77:0x0206, B:78:0x020a, B:80:0x0210, B:83:0x021c, B:91:0x0225, B:92:0x023e, B:94:0x025f, B:96:0x0265, B:97:0x026a, B:99:0x0270, B:102:0x027c, B:107:0x0282, B:108:0x0287, B:110:0x0294, B:111:0x02a1, B:114:0x02b3, B:117:0x02ca, B:119:0x02d7, B:120:0x02e1, B:124:0x037c, B:324:0x02e6, B:326:0x02ec, B:328:0x031a, B:330:0x0322, B:337:0x0332, B:339:0x0344, B:340:0x034a, B:342:0x0350, B:345:0x035c, B:348:0x0365, B:358:0x036b, B:364:0x029d, B:371:0x012b, B:372:0x012f, B:374:0x0135), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:11:0x009a A[Catch: Exception -> 0x0059, TryCatch #3 {Exception -> 0x0059, blocks: (B:3:0x0004, B:5:0x004d, B:8:0x0054, B:9:0x005f, B:11:0x009a, B:12:0x00a4, B:14:0x00d2, B:16:0x00d8, B:19:0x00e0, B:21:0x00fa, B:22:0x00ff, B:23:0x010a, B:25:0x0110, B:27:0x011e, B:32:0x0123, B:35:0x015a, B:40:0x016b, B:42:0x0170, B:45:0x0177, B:47:0x017e, B:50:0x0188, B:51:0x018c, B:53:0x0192, B:60:0x01a4, B:62:0x01aa, B:64:0x01b0, B:67:0x01bd, B:69:0x01db, B:72:0x01f6, B:74:0x01fc, B:77:0x0206, B:78:0x020a, B:80:0x0210, B:83:0x021c, B:91:0x0225, B:92:0x023e, B:94:0x025f, B:96:0x0265, B:97:0x026a, B:99:0x0270, B:102:0x027c, B:107:0x0282, B:108:0x0287, B:110:0x0294, B:111:0x02a1, B:114:0x02b3, B:117:0x02ca, B:119:0x02d7, B:120:0x02e1, B:124:0x037c, B:324:0x02e6, B:326:0x02ec, B:328:0x031a, B:330:0x0322, B:337:0x0332, B:339:0x0344, B:340:0x034a, B:342:0x0350, B:345:0x035c, B:348:0x0365, B:358:0x036b, B:364:0x029d, B:371:0x012b, B:372:0x012f, B:374:0x0135), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0573 A[Catch: Exception -> 0x04f8, TryCatch #4 {Exception -> 0x04f8, blocks: (B:227:0x04b1, B:229:0x04e0, B:230:0x04fe, B:232:0x0503, B:234:0x050b, B:238:0x052b, B:240:0x0534, B:247:0x055b, B:141:0x05bf, B:143:0x05c6, B:144:0x05cd, B:146:0x05e1, B:147:0x05e6, B:150:0x05f1, B:155:0x05ff, B:157:0x060c, B:158:0x0618, B:160:0x061e, B:163:0x062b, B:168:0x0630, B:170:0x0636, B:173:0x0642, B:175:0x064a, B:176:0x0654, B:178:0x065a, B:185:0x066d, B:190:0x0688, B:201:0x0680, B:249:0x053c, B:252:0x0547, B:255:0x0513, B:258:0x051e, B:128:0x0562, B:130:0x0573, B:134:0x057e, B:136:0x0596, B:140:0x05a1), top: B:126:0x0381 }] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0596 A[Catch: Exception -> 0x04f8, TryCatch #4 {Exception -> 0x04f8, blocks: (B:227:0x04b1, B:229:0x04e0, B:230:0x04fe, B:232:0x0503, B:234:0x050b, B:238:0x052b, B:240:0x0534, B:247:0x055b, B:141:0x05bf, B:143:0x05c6, B:144:0x05cd, B:146:0x05e1, B:147:0x05e6, B:150:0x05f1, B:155:0x05ff, B:157:0x060c, B:158:0x0618, B:160:0x061e, B:163:0x062b, B:168:0x0630, B:170:0x0636, B:173:0x0642, B:175:0x064a, B:176:0x0654, B:178:0x065a, B:185:0x066d, B:190:0x0688, B:201:0x0680, B:249:0x053c, B:252:0x0547, B:255:0x0513, B:258:0x051e, B:128:0x0562, B:130:0x0573, B:134:0x057e, B:136:0x0596, B:140:0x05a1), top: B:126:0x0381 }] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x05c6 A[Catch: Exception -> 0x04f8, TryCatch #4 {Exception -> 0x04f8, blocks: (B:227:0x04b1, B:229:0x04e0, B:230:0x04fe, B:232:0x0503, B:234:0x050b, B:238:0x052b, B:240:0x0534, B:247:0x055b, B:141:0x05bf, B:143:0x05c6, B:144:0x05cd, B:146:0x05e1, B:147:0x05e6, B:150:0x05f1, B:155:0x05ff, B:157:0x060c, B:158:0x0618, B:160:0x061e, B:163:0x062b, B:168:0x0630, B:170:0x0636, B:173:0x0642, B:175:0x064a, B:176:0x0654, B:178:0x065a, B:185:0x066d, B:190:0x0688, B:201:0x0680, B:249:0x053c, B:252:0x0547, B:255:0x0513, B:258:0x051e, B:128:0x0562, B:130:0x0573, B:134:0x057e, B:136:0x0596, B:140:0x05a1), top: B:126:0x0381 }] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x05e1 A[Catch: Exception -> 0x04f8, TryCatch #4 {Exception -> 0x04f8, blocks: (B:227:0x04b1, B:229:0x04e0, B:230:0x04fe, B:232:0x0503, B:234:0x050b, B:238:0x052b, B:240:0x0534, B:247:0x055b, B:141:0x05bf, B:143:0x05c6, B:144:0x05cd, B:146:0x05e1, B:147:0x05e6, B:150:0x05f1, B:155:0x05ff, B:157:0x060c, B:158:0x0618, B:160:0x061e, B:163:0x062b, B:168:0x0630, B:170:0x0636, B:173:0x0642, B:175:0x064a, B:176:0x0654, B:178:0x065a, B:185:0x066d, B:190:0x0688, B:201:0x0680, B:249:0x053c, B:252:0x0547, B:255:0x0513, B:258:0x051e, B:128:0x0562, B:130:0x0573, B:134:0x057e, B:136:0x0596, B:140:0x05a1), top: B:126:0x0381 }] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x05ef  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x05f6  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x060c A[Catch: Exception -> 0x04f8, TryCatch #4 {Exception -> 0x04f8, blocks: (B:227:0x04b1, B:229:0x04e0, B:230:0x04fe, B:232:0x0503, B:234:0x050b, B:238:0x052b, B:240:0x0534, B:247:0x055b, B:141:0x05bf, B:143:0x05c6, B:144:0x05cd, B:146:0x05e1, B:147:0x05e6, B:150:0x05f1, B:155:0x05ff, B:157:0x060c, B:158:0x0618, B:160:0x061e, B:163:0x062b, B:168:0x0630, B:170:0x0636, B:173:0x0642, B:175:0x064a, B:176:0x0654, B:178:0x065a, B:185:0x066d, B:190:0x0688, B:201:0x0680, B:249:0x053c, B:252:0x0547, B:255:0x0513, B:258:0x051e, B:128:0x0562, B:130:0x0573, B:134:0x057e, B:136:0x0596, B:140:0x05a1), top: B:126:0x0381 }] */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0636 A[Catch: Exception -> 0x04f8, TryCatch #4 {Exception -> 0x04f8, blocks: (B:227:0x04b1, B:229:0x04e0, B:230:0x04fe, B:232:0x0503, B:234:0x050b, B:238:0x052b, B:240:0x0534, B:247:0x055b, B:141:0x05bf, B:143:0x05c6, B:144:0x05cd, B:146:0x05e1, B:147:0x05e6, B:150:0x05f1, B:155:0x05ff, B:157:0x060c, B:158:0x0618, B:160:0x061e, B:163:0x062b, B:168:0x0630, B:170:0x0636, B:173:0x0642, B:175:0x064a, B:176:0x0654, B:178:0x065a, B:185:0x066d, B:190:0x0688, B:201:0x0680, B:249:0x053c, B:252:0x0547, B:255:0x0513, B:258:0x051e, B:128:0x0562, B:130:0x0573, B:134:0x057e, B:136:0x0596, B:140:0x05a1), top: B:126:0x0381 }] */
    /* JADX WARN: Removed duplicated region for block: B:178:0x065a A[Catch: Exception -> 0x04f8, TryCatch #4 {Exception -> 0x04f8, blocks: (B:227:0x04b1, B:229:0x04e0, B:230:0x04fe, B:232:0x0503, B:234:0x050b, B:238:0x052b, B:240:0x0534, B:247:0x055b, B:141:0x05bf, B:143:0x05c6, B:144:0x05cd, B:146:0x05e1, B:147:0x05e6, B:150:0x05f1, B:155:0x05ff, B:157:0x060c, B:158:0x0618, B:160:0x061e, B:163:0x062b, B:168:0x0630, B:170:0x0636, B:173:0x0642, B:175:0x064a, B:176:0x0654, B:178:0x065a, B:185:0x066d, B:190:0x0688, B:201:0x0680, B:249:0x053c, B:252:0x0547, B:255:0x0513, B:258:0x051e, B:128:0x0562, B:130:0x0573, B:134:0x057e, B:136:0x0596, B:140:0x05a1), top: B:126:0x0381 }] */
    /* JADX WARN: Removed duplicated region for block: B:189:0x067e  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0680 A[Catch: Exception -> 0x04f8, TryCatch #4 {Exception -> 0x04f8, blocks: (B:227:0x04b1, B:229:0x04e0, B:230:0x04fe, B:232:0x0503, B:234:0x050b, B:238:0x052b, B:240:0x0534, B:247:0x055b, B:141:0x05bf, B:143:0x05c6, B:144:0x05cd, B:146:0x05e1, B:147:0x05e6, B:150:0x05f1, B:155:0x05ff, B:157:0x060c, B:158:0x0618, B:160:0x061e, B:163:0x062b, B:168:0x0630, B:170:0x0636, B:173:0x0642, B:175:0x064a, B:176:0x0654, B:178:0x065a, B:185:0x066d, B:190:0x0688, B:201:0x0680, B:249:0x053c, B:252:0x0547, B:255:0x0513, B:258:0x051e, B:128:0x0562, B:130:0x0573, B:134:0x057e, B:136:0x0596, B:140:0x05a1), top: B:126:0x0381 }] */
    /* JADX WARN: Removed duplicated region for block: B:202:0x062f  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x05fe  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x05f0  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0383 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00fa A[Catch: Exception -> 0x0059, TryCatch #3 {Exception -> 0x0059, blocks: (B:3:0x0004, B:5:0x004d, B:8:0x0054, B:9:0x005f, B:11:0x009a, B:12:0x00a4, B:14:0x00d2, B:16:0x00d8, B:19:0x00e0, B:21:0x00fa, B:22:0x00ff, B:23:0x010a, B:25:0x0110, B:27:0x011e, B:32:0x0123, B:35:0x015a, B:40:0x016b, B:42:0x0170, B:45:0x0177, B:47:0x017e, B:50:0x0188, B:51:0x018c, B:53:0x0192, B:60:0x01a4, B:62:0x01aa, B:64:0x01b0, B:67:0x01bd, B:69:0x01db, B:72:0x01f6, B:74:0x01fc, B:77:0x0206, B:78:0x020a, B:80:0x0210, B:83:0x021c, B:91:0x0225, B:92:0x023e, B:94:0x025f, B:96:0x0265, B:97:0x026a, B:99:0x0270, B:102:0x027c, B:107:0x0282, B:108:0x0287, B:110:0x0294, B:111:0x02a1, B:114:0x02b3, B:117:0x02ca, B:119:0x02d7, B:120:0x02e1, B:124:0x037c, B:324:0x02e6, B:326:0x02ec, B:328:0x031a, B:330:0x0322, B:337:0x0332, B:339:0x0344, B:340:0x034a, B:342:0x0350, B:345:0x035c, B:348:0x0365, B:358:0x036b, B:364:0x029d, B:371:0x012b, B:372:0x012f, B:374:0x0135), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:224:0x049b  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x04e0 A[Catch: Exception -> 0x04f8, TryCatch #4 {Exception -> 0x04f8, blocks: (B:227:0x04b1, B:229:0x04e0, B:230:0x04fe, B:232:0x0503, B:234:0x050b, B:238:0x052b, B:240:0x0534, B:247:0x055b, B:141:0x05bf, B:143:0x05c6, B:144:0x05cd, B:146:0x05e1, B:147:0x05e6, B:150:0x05f1, B:155:0x05ff, B:157:0x060c, B:158:0x0618, B:160:0x061e, B:163:0x062b, B:168:0x0630, B:170:0x0636, B:173:0x0642, B:175:0x064a, B:176:0x0654, B:178:0x065a, B:185:0x066d, B:190:0x0688, B:201:0x0680, B:249:0x053c, B:252:0x0547, B:255:0x0513, B:258:0x051e, B:128:0x0562, B:130:0x0573, B:134:0x057e, B:136:0x0596, B:140:0x05a1), top: B:126:0x0381 }] */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0503 A[Catch: Exception -> 0x04f8, TryCatch #4 {Exception -> 0x04f8, blocks: (B:227:0x04b1, B:229:0x04e0, B:230:0x04fe, B:232:0x0503, B:234:0x050b, B:238:0x052b, B:240:0x0534, B:247:0x055b, B:141:0x05bf, B:143:0x05c6, B:144:0x05cd, B:146:0x05e1, B:147:0x05e6, B:150:0x05f1, B:155:0x05ff, B:157:0x060c, B:158:0x0618, B:160:0x061e, B:163:0x062b, B:168:0x0630, B:170:0x0636, B:173:0x0642, B:175:0x064a, B:176:0x0654, B:178:0x065a, B:185:0x066d, B:190:0x0688, B:201:0x0680, B:249:0x053c, B:252:0x0547, B:255:0x0513, B:258:0x051e, B:128:0x0562, B:130:0x0573, B:134:0x057e, B:136:0x0596, B:140:0x05a1), top: B:126:0x0381 }] */
    /* JADX WARN: Removed duplicated region for block: B:238:0x052b A[Catch: Exception -> 0x04f8, TryCatch #4 {Exception -> 0x04f8, blocks: (B:227:0x04b1, B:229:0x04e0, B:230:0x04fe, B:232:0x0503, B:234:0x050b, B:238:0x052b, B:240:0x0534, B:247:0x055b, B:141:0x05bf, B:143:0x05c6, B:144:0x05cd, B:146:0x05e1, B:147:0x05e6, B:150:0x05f1, B:155:0x05ff, B:157:0x060c, B:158:0x0618, B:160:0x061e, B:163:0x062b, B:168:0x0630, B:170:0x0636, B:173:0x0642, B:175:0x064a, B:176:0x0654, B:178:0x065a, B:185:0x066d, B:190:0x0688, B:201:0x0680, B:249:0x053c, B:252:0x0547, B:255:0x0513, B:258:0x051e, B:128:0x0562, B:130:0x0573, B:134:0x057e, B:136:0x0596, B:140:0x05a1), top: B:126:0x0381 }] */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0554 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0546 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0547 A[Catch: Exception -> 0x04f8, TryCatch #4 {Exception -> 0x04f8, blocks: (B:227:0x04b1, B:229:0x04e0, B:230:0x04fe, B:232:0x0503, B:234:0x050b, B:238:0x052b, B:240:0x0534, B:247:0x055b, B:141:0x05bf, B:143:0x05c6, B:144:0x05cd, B:146:0x05e1, B:147:0x05e6, B:150:0x05f1, B:155:0x05ff, B:157:0x060c, B:158:0x0618, B:160:0x061e, B:163:0x062b, B:168:0x0630, B:170:0x0636, B:173:0x0642, B:175:0x064a, B:176:0x0654, B:178:0x065a, B:185:0x066d, B:190:0x0688, B:201:0x0680, B:249:0x053c, B:252:0x0547, B:255:0x0513, B:258:0x051e, B:128:0x0562, B:130:0x0573, B:134:0x057e, B:136:0x0596, B:140:0x05a1), top: B:126:0x0381 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0110 A[Catch: Exception -> 0x0059, TryCatch #3 {Exception -> 0x0059, blocks: (B:3:0x0004, B:5:0x004d, B:8:0x0054, B:9:0x005f, B:11:0x009a, B:12:0x00a4, B:14:0x00d2, B:16:0x00d8, B:19:0x00e0, B:21:0x00fa, B:22:0x00ff, B:23:0x010a, B:25:0x0110, B:27:0x011e, B:32:0x0123, B:35:0x015a, B:40:0x016b, B:42:0x0170, B:45:0x0177, B:47:0x017e, B:50:0x0188, B:51:0x018c, B:53:0x0192, B:60:0x01a4, B:62:0x01aa, B:64:0x01b0, B:67:0x01bd, B:69:0x01db, B:72:0x01f6, B:74:0x01fc, B:77:0x0206, B:78:0x020a, B:80:0x0210, B:83:0x021c, B:91:0x0225, B:92:0x023e, B:94:0x025f, B:96:0x0265, B:97:0x026a, B:99:0x0270, B:102:0x027c, B:107:0x0282, B:108:0x0287, B:110:0x0294, B:111:0x02a1, B:114:0x02b3, B:117:0x02ca, B:119:0x02d7, B:120:0x02e1, B:124:0x037c, B:324:0x02e6, B:326:0x02ec, B:328:0x031a, B:330:0x0322, B:337:0x0332, B:339:0x0344, B:340:0x034a, B:342:0x0350, B:345:0x035c, B:348:0x0365, B:358:0x036b, B:364:0x029d, B:371:0x012b, B:372:0x012f, B:374:0x0135), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:261:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x049f A[Catch: Exception -> 0x055f, TryCatch #0 {Exception -> 0x055f, blocks: (B:209:0x0383, B:211:0x0389, B:213:0x03ae, B:214:0x03ca, B:217:0x03da, B:221:0x047d, B:222:0x0480, B:225:0x04ab, B:263:0x049f), top: B:208:0x0383 }] */
    /* JADX WARN: Removed duplicated region for block: B:324:0x02e6 A[Catch: Exception -> 0x0059, TryCatch #3 {Exception -> 0x0059, blocks: (B:3:0x0004, B:5:0x004d, B:8:0x0054, B:9:0x005f, B:11:0x009a, B:12:0x00a4, B:14:0x00d2, B:16:0x00d8, B:19:0x00e0, B:21:0x00fa, B:22:0x00ff, B:23:0x010a, B:25:0x0110, B:27:0x011e, B:32:0x0123, B:35:0x015a, B:40:0x016b, B:42:0x0170, B:45:0x0177, B:47:0x017e, B:50:0x0188, B:51:0x018c, B:53:0x0192, B:60:0x01a4, B:62:0x01aa, B:64:0x01b0, B:67:0x01bd, B:69:0x01db, B:72:0x01f6, B:74:0x01fc, B:77:0x0206, B:78:0x020a, B:80:0x0210, B:83:0x021c, B:91:0x0225, B:92:0x023e, B:94:0x025f, B:96:0x0265, B:97:0x026a, B:99:0x0270, B:102:0x027c, B:107:0x0282, B:108:0x0287, B:110:0x0294, B:111:0x02a1, B:114:0x02b3, B:117:0x02ca, B:119:0x02d7, B:120:0x02e1, B:124:0x037c, B:324:0x02e6, B:326:0x02ec, B:328:0x031a, B:330:0x0322, B:337:0x0332, B:339:0x0344, B:340:0x034a, B:342:0x0350, B:345:0x035c, B:348:0x0365, B:358:0x036b, B:364:0x029d, B:371:0x012b, B:372:0x012f, B:374:0x0135), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:364:0x029d A[Catch: Exception -> 0x0059, TryCatch #3 {Exception -> 0x0059, blocks: (B:3:0x0004, B:5:0x004d, B:8:0x0054, B:9:0x005f, B:11:0x009a, B:12:0x00a4, B:14:0x00d2, B:16:0x00d8, B:19:0x00e0, B:21:0x00fa, B:22:0x00ff, B:23:0x010a, B:25:0x0110, B:27:0x011e, B:32:0x0123, B:35:0x015a, B:40:0x016b, B:42:0x0170, B:45:0x0177, B:47:0x017e, B:50:0x0188, B:51:0x018c, B:53:0x0192, B:60:0x01a4, B:62:0x01aa, B:64:0x01b0, B:67:0x01bd, B:69:0x01db, B:72:0x01f6, B:74:0x01fc, B:77:0x0206, B:78:0x020a, B:80:0x0210, B:83:0x021c, B:91:0x0225, B:92:0x023e, B:94:0x025f, B:96:0x0265, B:97:0x026a, B:99:0x0270, B:102:0x027c, B:107:0x0282, B:108:0x0287, B:110:0x0294, B:111:0x02a1, B:114:0x02b3, B:117:0x02ca, B:119:0x02d7, B:120:0x02e1, B:124:0x037c, B:324:0x02e6, B:326:0x02ec, B:328:0x031a, B:330:0x0322, B:337:0x0332, B:339:0x0344, B:340:0x034a, B:342:0x0350, B:345:0x035c, B:348:0x0365, B:358:0x036b, B:364:0x029d, B:371:0x012b, B:372:0x012f, B:374:0x0135), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:367:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x012b A[Catch: Exception -> 0x0059, TryCatch #3 {Exception -> 0x0059, blocks: (B:3:0x0004, B:5:0x004d, B:8:0x0054, B:9:0x005f, B:11:0x009a, B:12:0x00a4, B:14:0x00d2, B:16:0x00d8, B:19:0x00e0, B:21:0x00fa, B:22:0x00ff, B:23:0x010a, B:25:0x0110, B:27:0x011e, B:32:0x0123, B:35:0x015a, B:40:0x016b, B:42:0x0170, B:45:0x0177, B:47:0x017e, B:50:0x0188, B:51:0x018c, B:53:0x0192, B:60:0x01a4, B:62:0x01aa, B:64:0x01b0, B:67:0x01bd, B:69:0x01db, B:72:0x01f6, B:74:0x01fc, B:77:0x0206, B:78:0x020a, B:80:0x0210, B:83:0x021c, B:91:0x0225, B:92:0x023e, B:94:0x025f, B:96:0x0265, B:97:0x026a, B:99:0x0270, B:102:0x027c, B:107:0x0282, B:108:0x0287, B:110:0x0294, B:111:0x02a1, B:114:0x02b3, B:117:0x02ca, B:119:0x02d7, B:120:0x02e1, B:124:0x037c, B:324:0x02e6, B:326:0x02ec, B:328:0x031a, B:330:0x0322, B:337:0x0332, B:339:0x0344, B:340:0x034a, B:342:0x0350, B:345:0x035c, B:348:0x0365, B:358:0x036b, B:364:0x029d, B:371:0x012b, B:372:0x012f, B:374:0x0135), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x016b A[Catch: Exception -> 0x0059, TryCatch #3 {Exception -> 0x0059, blocks: (B:3:0x0004, B:5:0x004d, B:8:0x0054, B:9:0x005f, B:11:0x009a, B:12:0x00a4, B:14:0x00d2, B:16:0x00d8, B:19:0x00e0, B:21:0x00fa, B:22:0x00ff, B:23:0x010a, B:25:0x0110, B:27:0x011e, B:32:0x0123, B:35:0x015a, B:40:0x016b, B:42:0x0170, B:45:0x0177, B:47:0x017e, B:50:0x0188, B:51:0x018c, B:53:0x0192, B:60:0x01a4, B:62:0x01aa, B:64:0x01b0, B:67:0x01bd, B:69:0x01db, B:72:0x01f6, B:74:0x01fc, B:77:0x0206, B:78:0x020a, B:80:0x0210, B:83:0x021c, B:91:0x0225, B:92:0x023e, B:94:0x025f, B:96:0x0265, B:97:0x026a, B:99:0x0270, B:102:0x027c, B:107:0x0282, B:108:0x0287, B:110:0x0294, B:111:0x02a1, B:114:0x02b3, B:117:0x02ca, B:119:0x02d7, B:120:0x02e1, B:124:0x037c, B:324:0x02e6, B:326:0x02ec, B:328:0x031a, B:330:0x0322, B:337:0x0332, B:339:0x0344, B:340:0x034a, B:342:0x0350, B:345:0x035c, B:348:0x0365, B:358:0x036b, B:364:0x029d, B:371:0x012b, B:372:0x012f, B:374:0x0135), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01a4 A[Catch: Exception -> 0x0059, TryCatch #3 {Exception -> 0x0059, blocks: (B:3:0x0004, B:5:0x004d, B:8:0x0054, B:9:0x005f, B:11:0x009a, B:12:0x00a4, B:14:0x00d2, B:16:0x00d8, B:19:0x00e0, B:21:0x00fa, B:22:0x00ff, B:23:0x010a, B:25:0x0110, B:27:0x011e, B:32:0x0123, B:35:0x015a, B:40:0x016b, B:42:0x0170, B:45:0x0177, B:47:0x017e, B:50:0x0188, B:51:0x018c, B:53:0x0192, B:60:0x01a4, B:62:0x01aa, B:64:0x01b0, B:67:0x01bd, B:69:0x01db, B:72:0x01f6, B:74:0x01fc, B:77:0x0206, B:78:0x020a, B:80:0x0210, B:83:0x021c, B:91:0x0225, B:92:0x023e, B:94:0x025f, B:96:0x0265, B:97:0x026a, B:99:0x0270, B:102:0x027c, B:107:0x0282, B:108:0x0287, B:110:0x0294, B:111:0x02a1, B:114:0x02b3, B:117:0x02ca, B:119:0x02d7, B:120:0x02e1, B:124:0x037c, B:324:0x02e6, B:326:0x02ec, B:328:0x031a, B:330:0x0322, B:337:0x0332, B:339:0x0344, B:340:0x034a, B:342:0x0350, B:345:0x035c, B:348:0x0365, B:358:0x036b, B:364:0x029d, B:371:0x012b, B:372:0x012f, B:374:0x0135), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01db A[Catch: Exception -> 0x0059, TryCatch #3 {Exception -> 0x0059, blocks: (B:3:0x0004, B:5:0x004d, B:8:0x0054, B:9:0x005f, B:11:0x009a, B:12:0x00a4, B:14:0x00d2, B:16:0x00d8, B:19:0x00e0, B:21:0x00fa, B:22:0x00ff, B:23:0x010a, B:25:0x0110, B:27:0x011e, B:32:0x0123, B:35:0x015a, B:40:0x016b, B:42:0x0170, B:45:0x0177, B:47:0x017e, B:50:0x0188, B:51:0x018c, B:53:0x0192, B:60:0x01a4, B:62:0x01aa, B:64:0x01b0, B:67:0x01bd, B:69:0x01db, B:72:0x01f6, B:74:0x01fc, B:77:0x0206, B:78:0x020a, B:80:0x0210, B:83:0x021c, B:91:0x0225, B:92:0x023e, B:94:0x025f, B:96:0x0265, B:97:0x026a, B:99:0x0270, B:102:0x027c, B:107:0x0282, B:108:0x0287, B:110:0x0294, B:111:0x02a1, B:114:0x02b3, B:117:0x02ca, B:119:0x02d7, B:120:0x02e1, B:124:0x037c, B:324:0x02e6, B:326:0x02ec, B:328:0x031a, B:330:0x0322, B:337:0x0332, B:339:0x0344, B:340:0x034a, B:342:0x0350, B:345:0x035c, B:348:0x0365, B:358:0x036b, B:364:0x029d, B:371:0x012b, B:372:0x012f, B:374:0x0135), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x025f A[Catch: Exception -> 0x0059, TryCatch #3 {Exception -> 0x0059, blocks: (B:3:0x0004, B:5:0x004d, B:8:0x0054, B:9:0x005f, B:11:0x009a, B:12:0x00a4, B:14:0x00d2, B:16:0x00d8, B:19:0x00e0, B:21:0x00fa, B:22:0x00ff, B:23:0x010a, B:25:0x0110, B:27:0x011e, B:32:0x0123, B:35:0x015a, B:40:0x016b, B:42:0x0170, B:45:0x0177, B:47:0x017e, B:50:0x0188, B:51:0x018c, B:53:0x0192, B:60:0x01a4, B:62:0x01aa, B:64:0x01b0, B:67:0x01bd, B:69:0x01db, B:72:0x01f6, B:74:0x01fc, B:77:0x0206, B:78:0x020a, B:80:0x0210, B:83:0x021c, B:91:0x0225, B:92:0x023e, B:94:0x025f, B:96:0x0265, B:97:0x026a, B:99:0x0270, B:102:0x027c, B:107:0x0282, B:108:0x0287, B:110:0x0294, B:111:0x02a1, B:114:0x02b3, B:117:0x02ca, B:119:0x02d7, B:120:0x02e1, B:124:0x037c, B:324:0x02e6, B:326:0x02ec, B:328:0x031a, B:330:0x0322, B:337:0x0332, B:339:0x0344, B:340:0x034a, B:342:0x0350, B:345:0x035c, B:348:0x0365, B:358:0x036b, B:364:0x029d, B:371:0x012b, B:372:0x012f, B:374:0x0135), top: B:2:0x0004 }] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r3v0, types: [org.xutils.DbManager] */
    /* JADX WARN: Type inference failed for: r4v2, types: [com.zjwh.android_wh_physicalfitness.entity.database.SportRecord, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v37 */
    /* JADX WARN: Type inference failed for: r6v41 */
    /* JADX WARN: Type inference failed for: r6v42 */
    /* JADX WARN: Type inference failed for: r6v51 */
    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryContract.IPresenter
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public kotlin.Triple<com.zjwh.android_wh_physicalfitness.entity.UploadFormatEntity, kotlin.Pair<java.lang.Boolean, java.lang.Boolean>, java.lang.Integer> getSportRecord(int r34) {
        /*
            Method dump skipped, instructions count: 1728
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryPImpl.getSportRecord(int):kotlin.Triple");
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryContract.IPresenter
    public int getSportType() {
        UploadFormatEntity uploadFormatEntity = this.mUploadFormatEntity;
        Intrinsics.checkNotNull(uploadFormatEntity);
        return uploadFormatEntity.getSportType();
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryContract.IPresenter
    @NotNull
    public String getUuId() {
        UploadFormatEntity uploadFormatEntity = this.mUploadFormatEntity;
        Intrinsics.checkNotNull(uploadFormatEntity);
        String uuid = uploadFormatEntity.getUuid();
        Intrinsics.checkNotNullExpressionValue(uuid, "getUuid(...)");
        return uuid;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryContract.IPresenter
    /* renamed from: isHasMore, reason: from getter */
    public boolean getMHasMore() {
        return this.mHasMore;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryContract.IPresenter
    public void loadData(final boolean needLoading, @NotNull Context weakReference) {
        Intrinsics.checkNotNullParameter(weakReference, "weakReference");
        final Context context = (Context) new WeakReference(weakReference).get();
        if (context == null) {
            return;
        }
        new SafeAsyncTask<Void>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryPImpl$loadData$1
            @Override // com.zjwh.android_wh_physicalfitness.utils.SafeAsyncTask
            public void onPreExecute() throws Exception {
                Object obj;
                super.onPreExecute();
                if (needLoading) {
                    obj = ((BasePImpl) this).mView;
                    Intrinsics.checkNotNull(obj);
                    ((RunHistoryContract.IView) obj).showLoading();
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:32:0x00d6 A[SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:85:0x0082 A[SYNTHETIC] */
            /* JADX WARN: Type inference failed for: r11v3 */
            /* JADX WARN: Type inference failed for: r11v4, types: [int] */
            /* JADX WARN: Type inference failed for: r11v5 */
            /* JADX WARN: Type inference failed for: r11v8 */
            /* JADX WARN: Type inference failed for: r11v9 */
            /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Void] */
            @Override // java.util.concurrent.Callable
            @org.jetbrains.annotations.Nullable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public java.lang.Void call() {
                /*
                    Method dump skipped, instructions count: 570
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryPImpl$loadData$1.call():java.lang.Void");
            }

            @Override // com.zjwh.android_wh_physicalfitness.utils.SafeAsyncTask
            public void onSuccess(@Nullable Void aVoid) throws Exception {
                int i;
                super.onSuccess((RunHistoryPImpl$loadData$1) aVoid);
                this.requestHistoryList(context);
                i = this.mSid;
                if (i > 0) {
                    this.requestSingleSemesterHeadInfo();
                } else {
                    this.requestAllSemesterHeadInfo();
                }
            }
        }.execute();
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryContract.IPresenter
    public void refreshData(boolean needLoading, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.mPageNum = 1;
        loadData(needLoading, context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryContract.IPresenter
    public void requestHistoryList(@NotNull Context weakReference) {
        Intrinsics.checkNotNullParameter(weakReference, "weakReference");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("pageNum", this.mPageNum);
            jSONObject.put("pageSize", 20);
            jSONObject.put("sid", UserManager.getInstance().isTourist() ? 0 : this.mSid);
            jSONObject.put("type", this.mRequestType);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        CommonApiManager commonApiManager = CommonApiManager.INSTANCE;
        String jSONObject2 = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
        FlowKt.launchIn(commonApiManager.getRunHistory(jSONObject2, new HttpCallback<List<? extends RunHistoryBean>>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryPImpl$requestHistoryList$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                Object obj;
                Object obj2;
                int i;
                Object obj3;
                Object obj4;
                Object obj5;
                obj = ((BasePImpl) RunHistoryPImpl.this).mView;
                if (obj == null) {
                    return;
                }
                obj2 = ((BasePImpl) RunHistoryPImpl.this).mView;
                Intrinsics.checkNotNull(obj2);
                ((RunHistoryContract.IView) obj2).dismissLoading();
                i = RunHistoryPImpl.this.mPageNum;
                if (i != 1) {
                    obj3 = ((BasePImpl) RunHistoryPImpl.this).mView;
                    Intrinsics.checkNotNull(obj3);
                    ((RunHistoryContract.IView) obj3).showLoadMoreFail();
                    return;
                }
                obj4 = ((BasePImpl) RunHistoryPImpl.this).mView;
                Intrinsics.checkNotNull(obj4);
                RunHistoryContract.IView iView = (RunHistoryContract.IView) obj4;
                if (message == null) {
                    message = "";
                }
                iView.showError(message);
                obj5 = ((BasePImpl) RunHistoryPImpl.this).mView;
                Intrinsics.checkNotNull(obj5);
                ((RunHistoryContract.IView) obj5).changeHeadInfoState(false);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                Object obj;
                Object obj2;
                Object obj3;
                int i;
                Object obj4;
                obj = ((BasePImpl) RunHistoryPImpl.this).mView;
                if (obj == null) {
                    return;
                }
                obj2 = ((BasePImpl) RunHistoryPImpl.this).mView;
                Intrinsics.checkNotNull(obj2);
                ((RunHistoryContract.IView) obj2).dismissLoading();
                obj3 = ((BasePImpl) RunHistoryPImpl.this).mView;
                Intrinsics.checkNotNull(obj3);
                ((RunHistoryContract.IView) obj3).setRefresh(false);
                i = RunHistoryPImpl.this.mPageNum;
                if (i == 1) {
                    obj4 = ((BasePImpl) RunHistoryPImpl.this).mView;
                    Intrinsics.checkNotNull(obj4);
                    ((RunHistoryContract.IView) obj4).expandBanner();
                }
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable List<? extends RunHistoryBean> result) {
                int i;
                Object obj;
                List list;
                Object obj2;
                Object obj3;
                List list2;
                Object obj4;
                Object obj5;
                List<? extends RunHistoryBean> list3;
                boolean z;
                List list4;
                boolean z2;
                List list5;
                List list6;
                List<? extends RunHistoryBean> list7 = result;
                if (list7 != null && !list7.isEmpty()) {
                    Iterator<? extends RunHistoryBean> it = result.iterator();
                    while (it.hasNext()) {
                        it.next().setIsUpload(true);
                    }
                    list6 = RunHistoryPImpl.this.temp;
                    if (list6 != null) {
                        list6.addAll(result);
                    }
                }
                RunHistoryPImpl.this.mHasMore = result != null && result.size() >= 20;
                RunHistoryPImpl runHistoryPImpl = RunHistoryPImpl.this;
                i = runHistoryPImpl.mPageNum;
                runHistoryPImpl.mPageNum = i + 1;
                obj = ((BasePImpl) RunHistoryPImpl.this).mView;
                RunHistoryContract.IView iView = (RunHistoryContract.IView) obj;
                if (iView != null) {
                    list4 = RunHistoryPImpl.this.temp;
                    if (list4 != null) {
                        list5 = RunHistoryPImpl.this.temp;
                        if (list5.size() > 0) {
                            z2 = true;
                            iView.showVerticalLine(z2);
                        }
                    }
                    z2 = false;
                    iView.showVerticalLine(z2);
                }
                RunHistoryPImpl.this.distinctData();
                list = RunHistoryPImpl.this.temp;
                if (list != null) {
                    list2 = RunHistoryPImpl.this.temp;
                    if (list2.size() > 0) {
                        obj4 = ((BasePImpl) RunHistoryPImpl.this).mView;
                        RunHistoryContract.IView iView2 = (RunHistoryContract.IView) obj4;
                        if (iView2 != null) {
                            iView2.changeHeadInfoState(true);
                        }
                        obj5 = ((BasePImpl) RunHistoryPImpl.this).mView;
                        RunHistoryContract.IView iView3 = (RunHistoryContract.IView) obj5;
                        if (iView3 != null) {
                            list3 = RunHistoryPImpl.this.temp;
                            z = RunHistoryPImpl.this.mHasMore;
                            iView3.showRunHistoryList(list3, z);
                            return;
                        }
                        return;
                    }
                }
                obj2 = ((BasePImpl) RunHistoryPImpl.this).mView;
                RunHistoryContract.IView iView4 = (RunHistoryContract.IView) obj2;
                if (iView4 != null) {
                    iView4.showEmpty();
                }
                obj3 = ((BasePImpl) RunHistoryPImpl.this).mView;
                RunHistoryContract.IView iView5 = (RunHistoryContract.IView) obj3;
                if (iView5 != null) {
                    iView5.changeHeadInfoState(false);
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryContract.IPresenter
    public void setRequestType(int requestType) {
        this.mRequestType = requestType;
    }

    public final void setRunHistoryDataEntity(@NotNull RunDataEntity runDataEntity) {
        Intrinsics.checkNotNullParameter(runDataEntity, "<set-?>");
        this.runHistoryDataEntity = runDataEntity;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryContract.IPresenter
    public boolean showMoreType() {
        int i = this.mSid;
        int i2 = this.mCurSid;
        return (i == i2 && i2 != 0) || i == 0;
    }
}
