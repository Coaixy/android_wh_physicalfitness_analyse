package com.zjwh.android_wh_physicalfitness.mvi.sport;

import android.content.Context;
import android.os.Bundle;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.ViewModelKt;
import com.huawei.hms.framework.common.BundleUtil;
import com.xbeaconLibrary.XBeacon;
import com.xbeaconLibrary.XBeaconManager;
import com.xbeaconLibrary.XBeaconScanerListener;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.common.BasePImpl;
import com.zjwh.android_wh_physicalfitness.config.Constant;
import com.zjwh.android_wh_physicalfitness.config.MyKey;
import com.zjwh.android_wh_physicalfitness.entity.BlueToothUploadMsg;
import com.zjwh.android_wh_physicalfitness.entity.GetDrawChanceBean;
import com.zjwh.android_wh_physicalfitness.entity.PointJsonEntity;
import com.zjwh.android_wh_physicalfitness.entity.RunFaceCheckConfigDTO;
import com.zjwh.android_wh_physicalfitness.entity.RunRuleModel;
import com.zjwh.android_wh_physicalfitness.entity.UploadFormatEntity;
import com.zjwh.android_wh_physicalfitness.entity.database.AnalysisStateDB;
import com.zjwh.android_wh_physicalfitness.entity.database.RunBlueToothBean;
import com.zjwh.android_wh_physicalfitness.entity.database.SportRecord;
import com.zjwh.android_wh_physicalfitness.entity.sport.TargetItemBean;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.mvi.run.CreditRunContract;
import com.zjwh.android_wh_physicalfitness.mvi.run.CreditRunContract.IView;
import com.zjwh.android_wh_physicalfitness.mvi.sport.CreditRunPIml;
import com.zjwh.android_wh_physicalfitness.net.CommonApiManager;
import com.zjwh.android_wh_physicalfitness.service.RunLocationService;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.CacheDataUtils;
import com.zjwh.android_wh_physicalfitness.utils.DateUtil;
import com.zjwh.android_wh_physicalfitness.utils.GsonUtil;
import com.zjwh.android_wh_physicalfitness.utils.HttpUtil;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import com.zjwh.android_wh_physicalfitness.utils.log.Log;
import com.zjwh.android_wh_physicalfitness.utils.sport.SportRecordManager;
import com.zjwh.sw.map.entity.SWLatLng;
import com.zjwh.sw.sport.SWAesUtils;
import com.zjwh.sw.sport.SportJniUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.xutils.ex.DbException;

@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u0000 >*\n\b\u0000\u0010\u0001*\u0004\u0018\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u00032\u00020\u0004:\u0001>B\u000f\b\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0006\u0010\u0016\u001a\u00020\u0017J<\u0010\u0018\u001a\u00020\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u000f2\b\u0010\u001e\u001a\u0004\u0018\u00010\fH\u0016J\b\u0010\u001f\u001a\u00020\u000fH\u0014J\n\u0010 \u001a\u0004\u0018\u00010\fH\u0014J\u000e\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u000bH\u0016J\b\u0010#\u001a\u00020\u0011H$J\b\u0010$\u001a\u00020%H\u0016J\b\u0010&\u001a\u00020\u0017H\u0016J\b\u0010'\u001a\u00020\u0017H\u0014J\u0012\u0010(\u001a\u00020\u00172\b\u0010)\u001a\u0004\u0018\u00010*H\u0016J\b\u0010+\u001a\u00020\u000fH\u0016J\b\u0010,\u001a\u00020\u0017H\u0016J\b\u0010-\u001a\u00020\u000fH\u0016J\b\u0010.\u001a\u00020\u0017H\u0016J\u0010\u0010/\u001a\u00020\u00172\u0006\u00100\u001a\u00020*H\u0016J\u001a\u00101\u001a\u00020\u00172\b\u00102\u001a\u0004\u0018\u00010\f2\u0006\u00103\u001a\u00020\fH\u0002J\b\u00104\u001a\u00020\u0017H\u0002J\b\u00105\u001a\u00020\u0017H\u0016J\u0010\u00106\u001a\u00020\u00172\u0006\u00107\u001a\u00020\u000fH\u0014J\b\u00108\u001a\u00020\u0017H\u0002J\b\u00109\u001a\u00020\u0017H\u0014J\b\u0010:\u001a\u00020\u0017H\u0016J\u0012\u0010;\u001a\u00020\u00172\b\u0010<\u001a\u0004\u0018\u00010=H\u0014R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0010\u001a\u00020\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0015\u001a\u00020\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006?"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/sport/CreditRunPIml;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/zjwh/android_wh_physicalfitness/mvi/run/CreditRunContract$IView;", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/BaseRunPImpl;", "Lcom/zjwh/android_wh_physicalfitness/mvi/run/CreditRunContract$IPresenter;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "mBeaconManager", "Lcom/xbeaconLibrary/XBeaconManager;", "mBlueToothDeviceList", "", "", "mHasNotUploadList", "mIsBluetoothVerify", "", "mPolicy", "", "mRunes", "mScannerListener", "Lcom/xbeaconLibrary/XBeaconScanerListener;", "mStatus", "addEntity", "", "addRunFaceCheckData", "imageUrl", "checkStatus", "failureReason", "serverCheckStatus", "isAlipayFaceVerify", "alipayUuid", "drawOldLocus", "getSportRecord", "getTargetData", "Lcom/zjwh/android_wh_physicalfitness/entity/sport/TargetItemBean;", "getUnCompleteReason", "getValidDistance", "", "giveUpSportRecord", "gtCheckFailed", "initExtra", "bundle", "Landroid/os/Bundle;", "initSportData", "initXBeacon", "isRunFace", "onDestroy", "onSaveInstanceState", "outState", "requestUploadBluetooth", "message", CacheDataUtils.DEVICE_KEY_DEVICE_NAME, "scanXBeacon", "setStartAndFivePoint", "showUploadFailed", "isNetworkDisConnected", "stopScanXBeacon", "uploadFailed", "uploadScore", "uploadSuccess", "bean", "Lcom/zjwh/android_wh_physicalfitness/entity/GetDrawChanceBean;", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCreditRunPIml.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CreditRunPIml.kt\ncom/zjwh/android_wh_physicalfitness/mvi/sport/CreditRunPIml\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,542:1\n766#2:543\n857#2,2:544\n1855#2,2:546\n766#2:548\n857#2,2:549\n1855#2,2:551\n1#3:553\n*S KotlinDebug\n*F\n+ 1 CreditRunPIml.kt\ncom/zjwh/android_wh_physicalfitness/mvi/sport/CreditRunPIml\n*L\n285#1:543\n285#1:544,2\n289#1:546,2\n327#1:548\n327#1:549,2\n334#1:551,2\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public abstract class CreditRunPIml<T extends CreditRunContract.IView> extends BaseRunPImpl<T> implements CreditRunContract.IPresenter {

    @NotNull
    public static final String EXTRA_FIVE_POINTS = "extra_five_points";

    @NotNull
    public static final String EXTRA_START_FLAG = "extra_start_flag";

    @Nullable
    private XBeaconManager mBeaconManager;

    @NotNull
    private List<String> mBlueToothDeviceList;

    @Nullable
    private List<String> mHasNotUploadList;
    private final boolean mIsBluetoothVerify;

    @JvmField
    public int mPolicy;

    @Nullable
    private String mRunes;

    @Nullable
    private XBeaconScanerListener mScannerListener;

    @JvmField
    public int mStatus;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreditRunPIml(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mRunes = "";
        this.mHasNotUploadList = new ArrayList();
        this.mBlueToothDeviceList = new ArrayList();
        this.mScannerListener = new XBeaconScanerListener() { // from class: b9
            @Override // com.xbeaconLibrary.XBeaconScanerListener
            public final void onxBeaconFound(XBeacon xBeacon) {
                CreditRunPIml.mScannerListener$lambda$4(CreditRunPIml.this, xBeacon);
            }
        };
        this.mSportType = 1;
        RunRuleModel runRuleModel = CacheDataUtils.getRunRuleModel();
        this.mIsBluetoothVerify = runRuleModel != null && runRuleModel.isBluetoothVerify();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mScannerListener$lambda$4(CreditRunPIml this$0, XBeacon xBeacon) {
        Object valueOf;
        Object valueOf2;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (xBeacon != null && UserManager.getInstance().getUnId() / 100 == xBeacon.getMajor()) {
            String str = xBeacon.getMajor() + BundleUtil.UNDERLINE_TAG + xBeacon.getMinor();
            if (this$0.mBlueToothDeviceList.contains(str)) {
                return;
            }
            this$0.mBlueToothDeviceList.add(str);
            if (this$0.getRunLocationService() != null) {
                String valueOf3 = String.valueOf(xBeacon.getMajor());
                String valueOf4 = String.valueOf(xBeacon.getMinor());
                String str2 = CacheDataUtils.getDeviceInfo().get(CacheDataUtils.DEVICE_KEY_WIFI_MAC);
                String uuid = SportRecordManager.getInstance().getUUID();
                RunLocationService runLocationService = this$0.getRunLocationService();
                Intrinsics.checkNotNull(runLocationService);
                if (runLocationService.getLastLatLng() == null) {
                    valueOf = -1;
                } else {
                    RunLocationService runLocationService2 = this$0.getRunLocationService();
                    Intrinsics.checkNotNull(runLocationService2);
                    SWLatLng lastLatLng = runLocationService2.getLastLatLng();
                    Intrinsics.checkNotNull(lastLatLng);
                    valueOf = Double.valueOf(lastLatLng.getGLat());
                }
                String obj = valueOf.toString();
                RunLocationService runLocationService3 = this$0.getRunLocationService();
                Intrinsics.checkNotNull(runLocationService3);
                if (runLocationService3.getLastLatLng() == null) {
                    valueOf2 = -1;
                } else {
                    RunLocationService runLocationService4 = this$0.getRunLocationService();
                    Intrinsics.checkNotNull(runLocationService4);
                    SWLatLng lastLatLng2 = runLocationService4.getLastLatLng();
                    Intrinsics.checkNotNull(lastLatLng2);
                    valueOf2 = Double.valueOf(lastLatLng2.getGLon());
                }
                this$0.requestUploadBluetooth(SWAesUtils.encrtpyByJni(SportJniUtils.getBluetoothInfo(valueOf3, valueOf4, str2, uuid, obj, valueOf2.toString()), SportJniUtils.getSecretKey(2)), str);
            }
        }
    }

    private final synchronized void requestUploadBluetooth(final String message, final String deviceName) {
        List<String> listOf;
        if (message != null) {
            try {
                listOf = CollectionsKt.listOf(message);
                if (listOf == null) {
                }
                BlueToothUploadMsg blueToothUploadMsg = new BlueToothUploadMsg(listOf);
                CommonApiManager commonApiManager = CommonApiManager.INSTANCE;
                String json = GsonUtil.getInstance().toJson(blueToothUploadMsg);
                Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                FlowKt.launchIn(commonApiManager.getUploadBlueToothMsg(json, new HttpCallback<String>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.CreditRunPIml$requestUploadBluetooth$1
                    private int mUploadStatus = -1;

                    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
                    public void onError(int code, @Nullable String message2, @Nullable String data) {
                        Object obj;
                        Object obj2;
                        List list;
                        if (message2 != null) {
                            this.mUploadStatus = 0;
                            list = ((CreditRunPIml) this).mHasNotUploadList;
                            Intrinsics.checkNotNull(list);
                            list.add(message2);
                            return;
                        }
                        obj = ((BasePImpl) this).mView;
                        if (obj != null) {
                            obj2 = ((BasePImpl) this).mView;
                            Intrinsics.checkNotNull(obj2);
                            ((CreditRunContract.IView) obj2).dismissLoadingDialog();
                        }
                        this.showUploadFailed(false);
                    }

                    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
                    public void onFinished() {
                        String str = message;
                        if (str != null) {
                            try {
                                this.mDbManager.saveBindingId(new RunBlueToothBean(str, this.mUploadStatus, SportRecordManager.getInstance().getTimestamp(), deviceName));
                            } catch (DbException e) {
                                e.printStackTrace();
                            }
                        }
                    }

                    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
                    public void onSuccess(@Nullable String result) {
                        List list;
                        if (message != null) {
                            this.mUploadStatus = 1;
                            return;
                        }
                        RunBlueToothBean.deleteMsg(this.mDbManager, SportRecordManager.getInstance().getTimestamp());
                        list = ((CreditRunPIml) this).mHasNotUploadList;
                        Intrinsics.checkNotNull(list);
                        list.clear();
                        this.emitSenseData();
                    }
                }), ViewModelKt.getViewModelScope(this));
            } catch (Throwable th) {
                throw th;
            }
        }
        listOf = this.mHasNotUploadList;
        BlueToothUploadMsg blueToothUploadMsg2 = new BlueToothUploadMsg(listOf);
        CommonApiManager commonApiManager2 = CommonApiManager.INSTANCE;
        String json2 = GsonUtil.getInstance().toJson(blueToothUploadMsg2);
        Intrinsics.checkNotNullExpressionValue(json2, "toJson(...)");
        FlowKt.launchIn(commonApiManager2.getUploadBlueToothMsg(json2, new HttpCallback<String>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.CreditRunPIml$requestUploadBluetooth$1
            private int mUploadStatus = -1;

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message2, @Nullable String data) {
                Object obj;
                Object obj2;
                List list;
                if (message2 != null) {
                    this.mUploadStatus = 0;
                    list = ((CreditRunPIml) this).mHasNotUploadList;
                    Intrinsics.checkNotNull(list);
                    list.add(message2);
                    return;
                }
                obj = ((BasePImpl) this).mView;
                if (obj != null) {
                    obj2 = ((BasePImpl) this).mView;
                    Intrinsics.checkNotNull(obj2);
                    ((CreditRunContract.IView) obj2).dismissLoadingDialog();
                }
                this.showUploadFailed(false);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                String str = message;
                if (str != null) {
                    try {
                        this.mDbManager.saveBindingId(new RunBlueToothBean(str, this.mUploadStatus, SportRecordManager.getInstance().getTimestamp(), deviceName));
                    } catch (DbException e) {
                        e.printStackTrace();
                    }
                }
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable String result) {
                List list;
                if (message != null) {
                    this.mUploadStatus = 1;
                    return;
                }
                RunBlueToothBean.deleteMsg(this.mDbManager, SportRecordManager.getInstance().getTimestamp());
                list = ((CreditRunPIml) this).mHasNotUploadList;
                Intrinsics.checkNotNull(list);
                list.clear();
                this.emitSenseData();
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    private final void scanXBeacon() {
        XBeaconManager xBeaconManager = this.mBeaconManager;
        if (xBeaconManager != null) {
            Intrinsics.checkNotNull(xBeaconManager);
            if (xBeaconManager.isScan()) {
                return;
            }
            XBeaconManager xBeaconManager2 = this.mBeaconManager;
            Intrinsics.checkNotNull(xBeaconManager2);
            xBeaconManager2.startScan(this.mScannerListener, "xBeacon");
        }
    }

    private final void stopScanXBeacon() {
        XBeaconManager xBeaconManager = this.mBeaconManager;
        if (xBeaconManager != null) {
            Intrinsics.checkNotNull(xBeaconManager);
            xBeaconManager.stopScan();
        }
    }

    public final void addEntity() {
        ArrayList arrayList;
        getUploadEntity();
        String json = GsonUtil.getInstance().toJson(SportRecordManager.getInstance().getFivePoint());
        AppExtendKt.log(json.toString());
        PointJsonEntity pointJsonEntity = new PointJsonEntity(false, json, SportRecordManager.getInstance().getRunAreaId(), SportRecordManager.getInstance().getGeoFencesJson());
        List<AnalysisStateDB> analysisList = AnalysisStateDB.getAnalysisList(SportRecordManager.getInstance().getTimestamp());
        if (analysisList != null) {
            arrayList = new ArrayList();
            for (Object obj : analysisList) {
                if (((AnalysisStateDB) obj).getAvgStep() > 0) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        SportRecord sportRecord = SportRecordManager.getInstance().getSportRecord(this.mSportType, SportRecordManager.getInstance().getRoomId());
        if (sportRecord.isOpenTimeInterval() && sportRecord.getStepBottom() > 0.0d && arrayList != null && (!arrayList.isEmpty())) {
            Intrinsics.checkNotNull(analysisList);
            for (AnalysisStateDB analysisStateDB : analysisList) {
                analysisStateDB.setOriginAvgStep(analysisStateDB.getAvgStep());
                if (analysisStateDB.getAvgStep() <= 0) {
                    analysisStateDB.setAvgStep((int) sportRecord.getStepBottom());
                    analysisStateDB.setState(0);
                }
            }
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new CreditRunPIml$addEntity$2(this, pointJsonEntity, analysisList, sportRecord, null), 2, null);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    public void addRunFaceCheckData(@Nullable String imageUrl, boolean checkStatus, int failureReason, boolean serverCheckStatus, boolean isAlipayFaceVerify, @Nullable String alipayUuid) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new CreditRunPIml$addRunFaceCheckData$1(this, imageUrl, checkStatus, failureReason, serverCheckStatus, isAlipayFaceVerify, alipayUuid, null), 2, null);
        if (this.checkStatus == 1) {
            if (checkStatus && this.faceCheckState) {
                this.checkStatus = 1;
            } else {
                this.checkStatus = 2;
            }
            SportRecordManager.getInstance().setFaceCheck(this.checkStatus);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunPImpl
    public boolean drawOldLocus() {
        boolean drawOldLocus = super.drawOldLocus();
        if (drawOldLocus) {
            try {
                if (this.mIsBluetoothVerify) {
                    this.mHasNotUploadList = RunBlueToothBean.getUploadMsgByType(this.mDbManager, SportRecordManager.getInstance().getTimestamp(), 0);
                    List<String> deviceName = RunBlueToothBean.getDeviceName(this.mDbManager, SportRecordManager.getInstance().getTimestamp());
                    Intrinsics.checkNotNullExpressionValue(deviceName, "getDeviceName(...)");
                    this.mBlueToothDeviceList = deviceName;
                }
            } catch (DbException e) {
                e.printStackTrace();
            }
        }
        return drawOldLocus;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunPImpl
    @Nullable
    public String getSportRecord() throws DbException {
        int i;
        boolean z;
        ArrayList arrayList;
        UploadFormatEntity uploadEntity = getUploadEntity();
        if (this.mStatus != 1) {
            i = getUnCompleteReason();
            z = false;
        } else {
            i = 0;
            z = true;
        }
        String json = GsonUtil.getInstance().toJson(SportRecordManager.getInstance().getFivePoint());
        AppExtendKt.log(json.toString());
        PointJsonEntity pointJsonEntity = new PointJsonEntity(false, json, SportRecordManager.getInstance().getRunAreaId(), SportRecordManager.getInstance().getGeoFencesJson());
        List<AnalysisStateDB> analysisList = AnalysisStateDB.getAnalysisList(SportRecordManager.getInstance().getTimestamp());
        uploadEntity.setStatus(Constant.getRecordNormal());
        SportRecord sportRecord = SportRecordManager.getInstance().getSportRecord(this.mSportType, SportRecordManager.getInstance().getRoomId());
        if (analysisList != null) {
            arrayList = new ArrayList();
            for (Object obj : analysisList) {
                if (((AnalysisStateDB) obj).getAvgStep() > 0) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        if (sportRecord.isOpenTimeInterval() && sportRecord.getStepBottom() > 0.0d && arrayList != null && (!arrayList.isEmpty()) && analysisList != null) {
            for (AnalysisStateDB analysisStateDB : analysisList) {
                analysisStateDB.setOriginAvgStep(analysisStateDB.getAvgStep());
                if (analysisStateDB.getAvgStep() <= 0) {
                    analysisStateDB.setAvgStep((int) sportRecord.getStepBottom());
                    analysisStateDB.setState(0);
                }
            }
        }
        uploadEntity.setSegmentJson(analysisList != null ? GsonUtil.getInstance().toJson(analysisList) : null, sportRecord.getUnqualifiedRate(), sportRecord.isOpenTimeInterval());
        uploadEntity.setFivePointJson(GsonUtil.getInstance().toJson(pointJsonEntity));
        uploadEntity.setComplete(z);
        uploadEntity.setUnCompleteReason(i);
        uploadEntity.setUnauthorized(SportRecordManager.getInstance().getUnauthorized());
        uploadEntity.setThemeId(SportRecordManager.getInstance().getThemeId());
        uploadEntity.setFaceCheck(this.checkStatus);
        Log.d("日志", "计分跑---上传的数据---CreditRunPImpl " + analysisList);
        return HttpUtil.signRunRecord(uploadEntity, false);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.CreditRunContract.IPresenter
    @NotNull
    public List<TargetItemBean> getTargetData() {
        ArrayList arrayList = new ArrayList();
        if (arrayList.isEmpty()) {
            arrayList.add(new TargetItemBean(R.drawable.ic_warning, "最少要跑" + Utils.convertDouble4(this.mSelDistance / 1000.0d) + "公里"));
            int i = this.mSelMinRunTime;
            if (i > 0) {
                arrayList.add(new TargetItemBean(R.drawable.ic_warning, "跑" + DateUtil.INSTANCE.formatDate2HourMinSen(i) + "以上"));
            }
            arrayList.add(new TargetItemBean(R.drawable.ic_warning, "配速控制在" + Utils.formatSpeed(this.mSpeedTop) + "分钟/公里-" + Utils.formatSpeed(this.mSpeedBottom) + "分钟/公里"));
            int i2 = this.mStepTop;
            if (i2 > 0) {
                arrayList.add(new TargetItemBean(R.drawable.ic_warning, "步频控制在" + this.mStepBottom + "步/分钟-" + i2 + "步/分钟之间"));
            }
        }
        return arrayList;
    }

    public abstract int getUnCompleteReason();

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.CreditRunContract.IPresenter
    public double getValidDistance() {
        return this.mTotalDis;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunPImpl, com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    public void giveUpSportRecord() {
        this.mStatus = 2;
        super.giveUpSportRecord();
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunPImpl
    public void gtCheckFailed() {
        T t = this.mView;
        if (t != 0) {
            Intrinsics.checkNotNull(t);
            ((CreditRunContract.IView) t).dismissLoadingDialog();
        }
        this.mOnUpload = false;
        T t2 = this.mView;
        if (t2 != 0) {
            Intrinsics.checkNotNull(t2);
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            String string = context.getString(R.string.title_due_run_failure);
            Context context2 = getContext();
            Intrinsics.checkNotNull(context2);
            ((CreditRunContract.IView) t2).showUploadFailed(string, context2.getString(R.string.msg_record_gt_check_exception), SportRecordManager.getInstance().getId());
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunPImpl, com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    public void initExtra(@Nullable Bundle bundle) {
        super.initExtra(bundle);
        if (bundle == null) {
            T t = this.mView;
            if (t != 0) {
                Intrinsics.checkNotNull(t);
                ((CreditRunContract.IView) t).showExtraError();
                return;
            }
            return;
        }
        if (bundle.containsKey("distance")) {
            this.mSelDistance = bundle.getInt("distance", 0);
        }
        if (bundle.containsKey(MyKey.Sel_MinRunTime)) {
            this.mSelMinRunTime = bundle.getInt(MyKey.Sel_MinRunTime, 0);
        }
        if (bundle.containsKey(EXTRA_START_FLAG)) {
            this.mRunes = bundle.getString(EXTRA_START_FLAG);
        }
        if (bundle.containsKey(Constant.EXTRA_START_POINT)) {
            this.mStartPointStr = bundle.getString(Constant.EXTRA_START_POINT);
        }
        if (bundle.containsKey(EXTRA_FIVE_POINTS)) {
            this.mFivePointsStr = bundle.getString(EXTRA_FIVE_POINTS);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    public boolean initSportData() {
        T t;
        int init = SportRecordManager.getInstance().init(this.mSportType, 0, this.mUnId, this.mSelDistance, this.mSelMinRunTime, this.mPolicy, this.mRunes);
        if (init == 2 && (t = this.mView) != 0) {
            Intrinsics.checkNotNull(t);
            ((CreditRunContract.IView) t).showTimeDown();
        }
        this.mIsReStart = init == 1;
        return init != 3;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.CreditRunContract.IPresenter
    public void initXBeacon() {
        if (this.mIsBluetoothVerify) {
            XBeaconManager xBeaconManager = XBeaconManager.get(getContext());
            this.mBeaconManager = xBeaconManager;
            Intrinsics.checkNotNull(xBeaconManager);
            xBeaconManager.bindService(getContext());
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    public boolean isRunFace() {
        RunFaceCheckConfigDTO runFaceCheckConfigDTO = getRunFaceCheckConfigDTO();
        if (runFaceCheckConfigDTO == null) {
            return false;
        }
        List<Integer> type = runFaceCheckConfigDTO.getType();
        return runFaceCheckConfigDTO.getEnable() && (type != null && type.contains(3));
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunPImpl, com.zjwh.android_wh_physicalfitness.common.BasePImpl, com.zjwh.android_wh_physicalfitness.common.IBasePresenter
    public void onDestroy() {
        super.onDestroy();
        if (this.mBeaconManager != null) {
            stopScanXBeacon();
            XBeaconManager xBeaconManager = this.mBeaconManager;
            Intrinsics.checkNotNull(xBeaconManager);
            xBeaconManager.unbindService(getContext());
            this.mScannerListener = null;
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunPImpl, com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putInt("distance", this.mSelDistance);
        outState.putInt(MyKey.Sel_MinRunTime, this.mSelMinRunTime);
        outState.putString(EXTRA_FIVE_POINTS, this.mFivePointsStr);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunPImpl, com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    public void setStartAndFivePoint() {
        super.setStartAndFivePoint();
        RunFaceCheckConfigDTO runFaceCheckConfigDTO = getRunFaceCheckConfigDTO();
        if (runFaceCheckConfigDTO != null) {
            List<Integer> type = runFaceCheckConfigDTO.getType();
            boolean z = false;
            if (type != null && type.contains(1)) {
                z = true;
            }
            if (runFaceCheckConfigDTO.getEnable() && z) {
                BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new CreditRunPIml$setStartAndFivePoint$1(this, null), 2, null);
                boolean z2 = this.faceCheckState;
                this.checkStatus = z2 ? 1 : 2;
                CreditRunContract.IView iView = (CreditRunContract.IView) this.mView;
                if (iView != null) {
                    iView.setFaceVisible(z2);
                }
            }
        }
        scanXBeacon();
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunPImpl
    public void showUploadFailed(boolean isNetworkDisConnected) {
        T t = this.mView;
        if (t != 0) {
            Intrinsics.checkNotNull(t);
            CreditRunContract.IView iView = (CreditRunContract.IView) t;
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            String string = context.getString(isNetworkDisConnected ? R.string.title_run_network_failure : R.string.title_due_run_failure);
            Context context2 = getContext();
            Intrinsics.checkNotNull(context2);
            iView.showUploadFailed(string, context2.getString(isNetworkDisConnected ? R.string.msg_save_local : R.string.txt_upload_fail), SportRecordManager.getInstance().getId());
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunPImpl
    public void uploadFailed() {
        T t = this.mView;
        if (t != 0) {
            Intrinsics.checkNotNull(t);
            ((CreditRunContract.IView) t).dismissLoadingDialog();
        }
        this.mOnUpload = false;
        T t2 = this.mView;
        if (t2 != 0) {
            Intrinsics.checkNotNull(t2);
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            String string = context.getString(R.string.title_due_run_failure);
            Context context2 = getContext();
            Intrinsics.checkNotNull(context2);
            ((CreditRunContract.IView) t2).showUploadFailed(string, context2.getString(R.string.msg_record_exception), SportRecordManager.getInstance().getId());
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunPImpl
    public void uploadScore() {
        this.mOnUpload = true;
        T t = this.mView;
        if (t != 0) {
            Intrinsics.checkNotNull(t);
            ((CreditRunContract.IView) t).showUploadDialog(0);
        }
        List<String> list = this.mHasNotUploadList;
        if (list != null) {
            Intrinsics.checkNotNull(list);
            if (list.size() > 0) {
                requestUploadBluetooth(null, "");
                return;
            }
        }
        emitSenseData();
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunPImpl
    public void uploadSuccess(@Nullable GetDrawChanceBean bean) {
        super.uploadSuccess(bean);
        T t = this.mView;
        if (t != 0) {
            Intrinsics.checkNotNull(t);
            ((CreditRunContract.IView) t).uploadSuccess(SportRecordManager.getInstance().getId(), bean, SportRecordManager.getInstance().getUUID());
        }
    }
}
