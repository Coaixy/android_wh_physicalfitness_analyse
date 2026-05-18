package com.zjwh.android_wh_physicalfitness.mvi.sport;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import androidx.core.content.ContextCompat;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.config.Constant;
import com.zjwh.android_wh_physicalfitness.entity.database.FivePoint;
import com.zjwh.android_wh_physicalfitness.entity.sport.TargetItemBean;
import com.zjwh.android_wh_physicalfitness.mvi.sport.RunRandomContract;
import com.zjwh.android_wh_physicalfitness.utils.DeepKnowUtils;
import com.zjwh.android_wh_physicalfitness.utils.SportLogUtils;
import com.zjwh.android_wh_physicalfitness.utils.sport.SportRecordManager;
import java.lang.ref.WeakReference;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class RunSequencePImpl extends RunRandomPImpl {
    private static final String SAVE_SEQUENCE_FINISH = "save_sequence_finish";
    private static final String SAVE_SEQUENCE_POINT_SIZE = "save_sequence_point_size";
    private int mPointSize;
    private boolean mSequenceFinish;

    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.Object] */
    public RunSequencePImpl(RunRandomContract.IView view, Context context) {
        super(view, context);
        this.mPointSize = 0;
        this.mView = new WeakReference(view).get();
        this.mServiceType = 4;
        this.mPolicy = 1;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.RunRandomPImpl, com.zjwh.android_wh_physicalfitness.mvi.sport.CreditRunPIml, com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunPImpl
    public boolean drawOldLocus() {
        T t;
        if (super.drawOldLocus()) {
            try {
                if (this.mFivePoints == null) {
                    this.mFivePoints = SportRecordManager.getInstance().getFivePoint();
                }
                int size = this.mFivePoints.size() - 1;
                while (true) {
                    if (size < 0) {
                        break;
                    }
                    FivePoint fivePoint = this.mFivePoints.get(size);
                    if (fivePoint.getPosition() == 999) {
                        size--;
                    } else {
                        if (fivePoint.getIsPass()) {
                            this.mSequenceFinish = true;
                        }
                        this.mPointSize = fivePoint.getPosition() + 1;
                    }
                }
                int i = -1;
                for (int i2 = 0; i2 < this.mFivePoints.size(); i2++) {
                    if (this.mFivePoints.get(i2).getIsPass()) {
                        i = i2;
                    }
                }
                if (this.mIsReStart && (t = this.mView) != 0 && i > -1) {
                    ((RunRandomContract.IView) t).updatePassIcon(i, i == this.mPointSize - 1, this.mFivePoints.get(i).getPointName());
                }
                return true;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return false;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.RunRandomPImpl, com.zjwh.android_wh_physicalfitness.mvi.run.CreditRunContract.IPresenter
    public void getFivePoint(final double latitude, final double longitude) {
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.RunRandomPImpl, com.zjwh.android_wh_physicalfitness.mvi.sport.CreditRunPIml, com.zjwh.android_wh_physicalfitness.mvi.run.CreditRunContract.IPresenter
    public List<TargetItemBean> getTargetData() {
        List<TargetItemBean> targetData = super.getTargetData();
        targetData.remove(targetData.size() - 1);
        targetData.add(new TargetItemBean(R.drawable.ic_warning, "按顺序通过点位"));
        return targetData;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.RunRandomPImpl, com.zjwh.android_wh_physicalfitness.mvi.run.CreditRunContract.IPresenter
    public SpannableString getTipMsgAndSetStatus() {
        int i;
        String string;
        if (getRunLocationService() != null) {
            getRunLocationService().analysisDataSync();
        }
        int i2 = 4;
        if (this.mTotalTime <= Constant.getMinRunTime()) {
            this.mStatus = 2;
            string = getContext().getString(R.string.msg_finish_invalid);
            i = 8;
        } else if (this.mDisEnough && this.mSequenceFinish && this.mTotalTime >= this.mSelMinRunTime) {
            this.mStatus = 1;
            string = getContext().getString(R.string.msg_finish_complete);
            i2 = 0;
            i = 0;
        } else {
            i = 9;
            if (!this.mSequenceFinish) {
                this.mStatus = 9;
                string = getContext().getString(R.string.msg_finish_sequence_unfinished);
                i = 12;
            } else if (this.mTotalTime < this.mSelMinRunTime) {
                this.mStatus = 10;
                string = getContext().getString(R.string.msg_finish_uncomplete_time);
            } else {
                this.mStatus = 6;
                string = getContext().getString(R.string.msg_finish_uncomplete_dis);
                i = 10;
            }
        }
        SpannableString spannableString = new SpannableString(string + "上传后的数据我们将会存储，并提供给校方。");
        if (i2 > 0) {
            spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(getContext(), R.color.color_warning)), i2, i, 34);
        }
        return spannableString;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunPImpl, com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    public BroadcastReceiver initBroadcast() {
        BroadcastReceiver initBroadcast = super.initBroadcast();
        T t = this.mView;
        if (t != 0) {
            ((RunRandomContract.IView) t).setMapPopView(true);
        }
        return initBroadcast;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.CreditRunPIml, com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunPImpl, com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    public void initExtra(Bundle bundle) {
        super.initExtra(bundle);
        if (bundle != null && bundle.containsKey(SAVE_SEQUENCE_FINISH)) {
            this.mSequenceFinish = bundle.getBoolean(SAVE_SEQUENCE_FINISH);
        }
        if (bundle == null || !bundle.containsKey(SAVE_SEQUENCE_POINT_SIZE)) {
            return;
        }
        this.mPointSize = bundle.getInt(SAVE_SEQUENCE_POINT_SIZE);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.RunRandomPImpl, com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    public boolean isFreeSportType() {
        return false;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.RunRandomPImpl, com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    public boolean isSportComplete() {
        return this.mDisEnough && this.mSequenceFinish && this.mTotalTime >= ((long) this.mSelMinRunTime);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.CreditRunPIml, com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunPImpl, com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    public void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putBoolean(SAVE_SEQUENCE_FINISH, this.mSequenceFinish);
        outState.putInt(SAVE_SEQUENCE_POINT_SIZE, this.mPointSize);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.RunRandomPImpl, com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunPImpl, com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback
    public void passFivePoint(int position) {
        DeepKnowUtils.INSTANCE.emitSenseData(6, this.mUId, SportRecordManager.getInstance().getUUID());
        if (this.mFivePoints == null) {
            this.mFivePoints = SportRecordManager.getInstance().getFivePoint();
        }
        List<FivePoint> list = this.mFivePoints;
        if (list == null || list.size() <= position) {
            SportLogUtils.getInstanceLog().writeLogToSDCard("经过点位 五个点数据异常");
            return;
        }
        FivePoint fivePoint = this.mFivePoints.get(position);
        if (fivePoint != null) {
            if (fivePoint.getIsFixed() == 1 && !this.mAssesPass) {
                this.mAssesPass = true;
            }
            String pointName = position <= this.mFivePoints.size() - 1 ? this.mFivePoints.get(position).getPointName() : null;
            if (!this.mPassEnough) {
                this.mPassEnough = true;
            }
            if (!this.mSequenceFinish) {
                this.mSequenceFinish = position == this.mPointSize - 1;
            }
            T t = this.mView;
            if (t != 0) {
                ((RunRandomContract.IView) t).updatePassIcon(position, this.mSequenceFinish, pointName);
            }
            T t2 = this.mView;
            if (t2 != 0) {
                ((RunRandomContract.IView) t2).passPoint(false, position + 1);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001c, code lost:
    
        r0 = new com.zjwh.sw.map.entity.SWLatLng(r3.getGlat(), r3.getGlon(), r3.getLat(), r3.getLon());
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0046, code lost:
    
        if (com.zjwh.map.gaode.GaoDeUtils.getDistance(r23, r25, r0.getGLat(), r0.getGLon()) > 25.0d) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x004e, code lost:
    
        if (r3.getPosition() != 999) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0050, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0051, code lost:
    
        r3.setIsPass(true);
        r22.mDbManager.saveOrUpdate(r3);
        passFivePoint(r3.getPosition());
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0061, code lost:
    
        return 2;
     */
    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.RunRandomPImpl, com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunPImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int passPointAndBackType(double r23, double r25) {
        /*
            r22 = this;
            r1 = r22
            r2 = 0
            java.util.List<com.zjwh.android_wh_physicalfitness.entity.database.FivePoint> r0 = r1.mFivePoints     // Catch: org.xutils.ex.DbException -> L63
            java.util.Iterator r0 = r0.iterator()     // Catch: org.xutils.ex.DbException -> L63
        L9:
            boolean r3 = r0.hasNext()     // Catch: org.xutils.ex.DbException -> L63
            if (r3 == 0) goto L6c
            java.lang.Object r3 = r0.next()     // Catch: org.xutils.ex.DbException -> L63
            com.zjwh.android_wh_physicalfitness.entity.database.FivePoint r3 = (com.zjwh.android_wh_physicalfitness.entity.database.FivePoint) r3     // Catch: org.xutils.ex.DbException -> L63
            boolean r4 = r3.getIsPass()     // Catch: org.xutils.ex.DbException -> L63
            if (r4 == 0) goto L1c
            goto L9
        L1c:
            com.zjwh.sw.map.entity.SWLatLng r0 = new com.zjwh.sw.map.entity.SWLatLng     // Catch: org.xutils.ex.DbException -> L63
            double r6 = r3.getGlat()     // Catch: org.xutils.ex.DbException -> L63
            double r8 = r3.getGlon()     // Catch: org.xutils.ex.DbException -> L63
            double r10 = r3.getLat()     // Catch: org.xutils.ex.DbException -> L63
            double r12 = r3.getLon()     // Catch: org.xutils.ex.DbException -> L63
            r5 = r0
            r5.<init>(r6, r8, r10, r12)     // Catch: org.xutils.ex.DbException -> L63
            double r18 = r0.getGLat()     // Catch: org.xutils.ex.DbException -> L63
            double r20 = r0.getGLon()     // Catch: org.xutils.ex.DbException -> L63
            r14 = r23
            r16 = r25
            double r4 = com.zjwh.map.gaode.GaoDeUtils.getDistance(r14, r16, r18, r20)     // Catch: org.xutils.ex.DbException -> L63
            r6 = 4627730092099895296(0x4039000000000000, double:25.0)
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r0 > 0) goto L6c
            int r0 = r3.getPosition()     // Catch: org.xutils.ex.DbException -> L63
            r4 = 999(0x3e7, float:1.4E-42)
            if (r0 != r4) goto L51
            return r2
        L51:
            r0 = 1
            r3.setIsPass(r0)     // Catch: org.xutils.ex.DbException -> L63
            org.xutils.DbManager r0 = r1.mDbManager     // Catch: org.xutils.ex.DbException -> L63
            r0.saveOrUpdate(r3)     // Catch: org.xutils.ex.DbException -> L63
            int r0 = r3.getPosition()     // Catch: org.xutils.ex.DbException -> L63
            r1.passFivePoint(r0)     // Catch: org.xutils.ex.DbException -> L63
            r0 = 2
            return r0
        L63:
            r0 = move-exception
            r0.printStackTrace()
            java.lang.String r0 = "顺序跑更新五个点出现异常"
            com.zjwh.android_wh_physicalfitness.utils.Utils.reportError(r0)
        L6c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.mvi.sport.RunSequencePImpl.passPointAndBackType(double, double):int");
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.CreditRunPIml, com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunPImpl, com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    public void setStartAndFivePoint() {
        super.setStartAndFivePoint();
        for (int size = this.mFivePoints.size() - 1; size >= 0; size--) {
            int position = this.mFivePoints.get(size).getPosition();
            if (position != 999) {
                this.mPointSize = position + 1;
                return;
            }
        }
    }
}
