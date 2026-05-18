package com.zjwh.android_wh_physicalfitness.net;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.gson.JsonObject;
import com.heytap.mcssdk.constant.b;
import com.huawei.hms.support.feature.result.CommonConstant;
import com.huawei.openalliance.ad.constant.br;
import com.opos.acs.st.STManager;
import com.tencent.connect.share.QzonePublish;
import com.zjwh.android_wh_physicalfitness.entity.BannerBean;
import com.zjwh.android_wh_physicalfitness.entity.GymTrainingData;
import com.zjwh.android_wh_physicalfitness.entity.HistorySurveyEntity;
import com.zjwh.android_wh_physicalfitness.entity.InterestLabelBean;
import com.zjwh.android_wh_physicalfitness.entity.UserResearchLatestEntity;
import com.zjwh.android_wh_physicalfitness.entity.UserWeekShieldEntity;
import com.zjwh.android_wh_physicalfitness.entity.WinnerEntity;
import com.zjwh.android_wh_physicalfitness.entity.ad.AdUserMatchDTO;
import com.zjwh.android_wh_physicalfitness.entity.authorize.AuthorizeBean;
import com.zjwh.android_wh_physicalfitness.entity.authorize.AuthorizePreBean;
import com.zjwh.android_wh_physicalfitness.entity.course.CourseEntity;
import com.zjwh.android_wh_physicalfitness.entity.course.ResModel;
import com.zjwh.android_wh_physicalfitness.entity.course.SportCourseTypeClientModel;
import com.zjwh.android_wh_physicalfitness.entity.database.UserInfo;
import com.zjwh.android_wh_physicalfitness.entity.dynamic.DynamicBean;
import com.zjwh.android_wh_physicalfitness.entity.extraPoint.ExtraPointAddInfoEntity;
import com.zjwh.android_wh_physicalfitness.entity.extraPoint.ExtraPointDetailEntity;
import com.zjwh.android_wh_physicalfitness.entity.extraPoint.ExtraPointListEntity;
import com.zjwh.android_wh_physicalfitness.entity.homepage.EntryCloseBean;
import com.zjwh.android_wh_physicalfitness.entity.homepage.HomepageBounceBean;
import com.zjwh.android_wh_physicalfitness.entity.mine.BaseExtendedInfoEntity;
import com.zjwh.android_wh_physicalfitness.entity.mine.HomeIconAndSkin;
import com.zjwh.android_wh_physicalfitness.entity.mine.ImgViewerBoxBean;
import com.zjwh.android_wh_physicalfitness.entity.mine.IndividuationBottomBean;
import com.zjwh.android_wh_physicalfitness.entity.mine.SelectedComponentsBean;
import com.zjwh.android_wh_physicalfitness.entity.pay.UserExperienceCardListEntity;
import com.zjwh.android_wh_physicalfitness.entity.pay.UserExperienceEntity;
import com.zjwh.android_wh_physicalfitness.entity.pay.UserExperienceNumberEntity;
import com.zjwh.android_wh_physicalfitness.entity.rank.IndoorExerciseRankBean;
import com.zjwh.android_wh_physicalfitness.entity.rank.RankBean;
import com.zjwh.android_wh_physicalfitness.entity.rank.RankCheatListBean;
import com.zjwh.android_wh_physicalfitness.entity.rank.RankHistoryBean;
import com.zjwh.android_wh_physicalfitness.entity.response.UploadVideoBean;
import com.zjwh.android_wh_physicalfitness.entity.rollcall.RollCallRecordBean;
import com.zjwh.android_wh_physicalfitness.entity.sport.BarrierFreeBean;
import com.zjwh.android_wh_physicalfitness.entity.tice.DianaErrorReportResModel;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.RequestManager;
import com.zjwh.android_wh_physicalfitness.model.RunCalendarDetailModel;
import com.zjwh.android_wh_physicalfitness.model.RunCalendarModel;
import com.zjwh.android_wh_physicalfitness.statistics.ADTrackingModel;
import com.zjwh.android_wh_physicalfitness.statistics.TrackingModel;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000ü\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J0\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00070\u00062\u0006\u0010\t\u001a\u00020\n2\u0012\b\u0002\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\fJ0\u0010\r\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00070\u00062\u0006\u0010\t\u001a\u00020\n2\u0012\b\u0002\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\fJ0\u0010\u000e\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00070\u00062\u0006\u0010\u000f\u001a\u00020\b2\u0012\b\u0002\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\fJ0\u0010\u0010\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00070\u00062\u0006\u0010\t\u001a\u00020\n2\u0012\b\u0002\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\fJ0\u0010\u0011\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00070\u00062\u0006\u0010\t\u001a\u00020\n2\u0012\b\u0002\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\fJ(\u0010\u0012\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00070\u00062\u0012\b\u0002\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\fJ4\u0010\u0014\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00150\u00070\u00062\u0018\b\u0002\u0010\u000b\u001a\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015\u0018\u00010\fJH\u0010\u0017\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00070\u00062\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\n2\u0012\b\u0002\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\fJ0\u0010\u001c\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u00070\u00062\u0006\u0010\u001e\u001a\u00020\n2\u0012\b\u0002\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001d\u0018\u00010\fJ(\u0010\u001f\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010 0\u00070\u00062\u0012\b\u0002\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010 \u0018\u00010\fJ8\u0010!\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\"0\u00070\u00062\u0006\u0010#\u001a\u00020\b2\u0006\u0010$\u001a\u00020\b2\u0012\b\u0002\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\"\u0018\u00010\fJ<\u0010%\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020&\u0018\u00010\u00150\u00070\u00062\u0006\u0010'\u001a\u00020\n2\u0018\b\u0002\u0010\u000b\u001a\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020&\u0018\u00010\u0015\u0018\u00010\fJ0\u0010(\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010)0\u00070\u00062\u0006\u0010*\u001a\u00020\b2\u0012\b\u0002\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010)\u0018\u00010\fJ0\u0010+\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010,0\u00070\u00062\u0006\u0010\u001b\u001a\u00020\n2\u0012\b\u0002\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010,\u0018\u00010\fJB\u0010-\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010.0\u00070\u00062\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u0002002\b\b\u0002\u00102\u001a\u00020\n2\u0012\b\u0002\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010.\u0018\u00010\fJ8\u00103\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u0001040\u00070\u00062\u0006\u00105\u001a\u00020\n2\u0006\u00106\u001a\u00020\n2\u0012\b\u0002\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u000104\u0018\u00010\fJ(\u00107\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u0001080\u00070\u00062\u0012\b\u0002\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u000108\u0018\u00010\fJ<\u00109\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020:\u0018\u00010\u00150\u00070\u00062\u0006\u0010;\u001a\u0002002\u0018\b\u0002\u0010\u000b\u001a\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020:\u0018\u00010\u0015\u0018\u00010\fJ@\u0010<\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010=0\u00070\u00062\u0006\u0010>\u001a\u00020\n2\u0006\u00105\u001a\u00020\n2\u0006\u0010?\u001a\u00020\n2\u0012\b\u0002\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010=\u0018\u00010\fJ0\u0010@\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010:0\u00070\u00062\u0006\u0010A\u001a\u00020\n2\u0012\b\u0002\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010:\u0018\u00010\fJp\u0010B\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020:\u0018\u00010\u00150\u00070\u00062\u0006\u00105\u001a\u00020\n2\u0006\u00102\u001a\u00020\n2\u0006\u0010C\u001a\u00020\n2\u0006\u0010D\u001a\u00020\n2\u0006\u0010E\u001a\u00020\n2\b\b\u0002\u0010F\u001a\u00020\n2\b\b\u0002\u0010?\u001a\u00020\n2\u0018\b\u0002\u0010\u000b\u001a\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020:\u0018\u00010\u0015\u0018\u00010\fJB\u0010G\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010H0\u00070\u00062\u0006\u00105\u001a\u00020\n2\u0006\u00102\u001a\u00020\n2\b\b\u0002\u0010?\u001a\u00020\n2\u0012\b\u0002\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010H\u0018\u00010\fJ@\u0010I\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00070\u00062\u0006\u0010D\u001a\u00020\n2\u0006\u0010J\u001a\u00020\n2\u0006\u0010K\u001a\u00020\n2\u0012\b\u0002\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\fJ(\u0010L\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010M0\u00070\u00062\u0012\b\u0002\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010M\u0018\u00010\fJ0\u0010N\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010O0\u00070\u00062\u0006\u0010D\u001a\u00020\n2\u0012\b\u0002\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010O\u0018\u00010\fJ0\u0010P\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010Q0\u00070\u00062\u0006\u0010K\u001a\u00020\n2\u0012\b\u0002\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010Q\u0018\u00010\fJ<\u0010R\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010S0\u00070\u00062\u0006\u0010\u001b\u001a\u00020\n2\n\b\u0002\u0010T\u001a\u0004\u0018\u00010\b2\u0012\b\u0002\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010S\u0018\u00010\fJ(\u0010U\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010V0\u00070\u00062\u0012\b\u0002\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010V\u0018\u00010\fJ(\u0010W\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010X0\u00070\u00062\u0012\b\u0002\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010X\u0018\u00010\fJL\u0010Y\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020Z\u0018\u00010\u00150\u00070\u00062\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010[\u001a\u00020\n2\u0006\u0010\\\u001a\u00020\n2\u0018\b\u0002\u0010\u000b\u001a\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020Z\u0018\u00010\u0015\u0018\u00010\fJH\u0010]\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020^\u0018\u00010\u00150\u00070\u00062\b\b\u0002\u00105\u001a\u00020\n2\b\b\u0002\u0010?\u001a\u00020\n2\u0018\b\u0002\u0010\u000b\u001a\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020^\u0018\u00010\u0015\u0018\u00010\fJ4\u0010_\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020`\u0018\u00010\u00150\u00070\u00062\u0018\b\u0002\u0010\u000b\u001a\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020`\u0018\u00010\u0015\u0018\u00010\fJ(\u0010a\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010b0\u00070\u00062\u0012\b\u0002\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010b\u0018\u00010\fJ4\u0010c\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020d\u0018\u00010\u00150\u00070\u00062\u0018\b\u0002\u0010\u000b\u001a\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020d\u0018\u00010\u0015\u0018\u00010\fJ6\u0010e\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010f0\u00070\u00062\u0012\b\u0002\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010f\u0018\u00010\f2\f\u0010g\u001a\b\u0012\u0004\u0012\u00020\n0\u0015JL\u0010h\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020i\u0018\u00010\u00150\u00070\u00062\u0006\u00105\u001a\u00020\n2\u0006\u0010\\\u001a\u00020\n2\u0006\u0010j\u001a\u00020\n2\u0018\b\u0002\u0010\u000b\u001a\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020i\u0018\u00010\u0015\u0018\u00010\fJ4\u0010k\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020l\u0018\u00010\u00150\u00070\u00062\u0018\b\u0002\u0010\u000b\u001a\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020l\u0018\u00010\u0015\u0018\u00010\fJ0\u0010m\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010n0\u00070\u00062\u0006\u0010D\u001a\u00020\n2\u0012\b\u0002\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010n\u0018\u00010\fJ0\u0010o\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010p0\u00070\u00062\u0006\u0010#\u001a\u00020\b2\u0012\b\u0002\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010p\u0018\u00010\fJ]\u0010q\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020r\u0018\u00010\u00150\u00070\u00062\u0006\u00102\u001a\u00020\n2\u0006\u0010[\u001a\u00020\n2\b\u0010s\u001a\u0004\u0018\u00010\b2\b\u0010\\\u001a\u0004\u0018\u00010\n2\u0018\b\u0002\u0010\u000b\u001a\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020r\u0018\u00010\u0015\u0018\u00010\f¢\u0006\u0002\u0010tJ<\u0010u\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020v\u0018\u00010\u00150\u00070\u00062\u0006\u00105\u001a\u00020\n2\u0018\b\u0002\u0010\u000b\u001a\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020v\u0018\u00010\u0015\u0018\u00010\fJ(\u0010w\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00070\u00062\u0012\b\u0002\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\fJ(\u0010x\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010y0\u00070\u00062\u0012\b\u0002\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010y\u0018\u00010\fJ&\u0010z\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00070\u00062\u0006\u0010{\u001a\u00020\b2\b\u0010|\u001a\u0004\u0018\u00010)J0\u0010}\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010~0\u00070\u00062\u0006\u0010\u007f\u001a\u00020\n2\u0012\b\u0002\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010~\u0018\u00010\fJ<\u0010\u0080\u0001\u001a\u0011\u0012\r\u0012\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u0081\u00010\u00070\u00062\u0006\u0010\u007f\u001a\u00020\n2\u0007\u0010\u0082\u0001\u001a\u00020\n2\u0013\b\u0002\u0010\u000b\u001a\r\u0012\u0007\u0012\u0005\u0018\u00010\u0081\u0001\u0018\u00010\fJ7\u0010\u0083\u0001\u001a\u0017\u0012\u0013\u0012\u0011\u0012\r\u0012\u000b\u0012\u0005\u0012\u00030\u0084\u0001\u0018\u00010\u00150\u00070\u00062\u0019\b\u0002\u0010\u000b\u001a\u0013\u0012\r\u0012\u000b\u0012\u0005\u0012\u00030\u0084\u0001\u0018\u00010\u0015\u0018\u00010\fJ+\u0010\u0085\u0001\u001a\u0011\u0012\r\u0012\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u0086\u00010\u00070\u00062\u0013\b\u0002\u0010\u000b\u001a\r\u0012\u0007\u0012\u0005\u0018\u00010\u0086\u0001\u0018\u00010\fJ3\u0010\u0087\u0001\u001a\u0011\u0012\r\u0012\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u0086\u00010\u00070\u00062\u0006\u0010K\u001a\u0002002\u0013\b\u0002\u0010\u000b\u001a\r\u0012\u0007\u0012\u0005\u0018\u00010\u0086\u0001\u0018\u00010\fJY\u0010\u0088\u0001\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00150\u00070\u00062\u0010\u0010\u0089\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u008a\u00010\u00152\u0007\u0010\u008b\u0001\u001a\u00020\b2\u0007\u0010\u008c\u0001\u001a\u00020\b2\u0018\b\u0002\u0010\u000b\u001a\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0015\u0018\u00010\fJS\u0010\u008d\u0001\u001a\u0011\u0012\r\u0012\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u008e\u00010\u00070\u00062\b\u0010\u008f\u0001\u001a\u00030\u008a\u00012\u0007\u0010\u008b\u0001\u001a\u00020\b2\n\u0010\u0090\u0001\u001a\u0005\u0018\u00010\u008a\u00012\u0007\u0010\u0091\u0001\u001a\u00020\b2\u0013\b\u0002\u0010\u000b\u001a\r\u0012\u0007\u0012\u0005\u0018\u00010\u008e\u0001\u0018\u00010\fJ)\u0010\u0092\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00070\u00062\u0012\b\u0002\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\fJ3\u0010\u0093\u0001\u001a\u0011\u0012\r\u0012\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u0094\u00010\u00070\u00062\u0006\u00102\u001a\u00020\n2\u0013\b\u0002\u0010\u000b\u001a\r\u0012\u0007\u0012\u0005\u0018\u00010\u0094\u0001\u0018\u00010\fJ:\u0010\u0093\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00070\u00062\u0006\u00102\u001a\u00020\n2\u0007\u0010\u0095\u0001\u001a\u00020\n2\u0012\b\u0002\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\fJT\u0010\u0096\u0001\u001a\u0017\u0012\u0013\u0012\u0011\u0012\r\u0012\u000b\u0012\u0005\u0012\u00030\u0097\u0001\u0018\u00010\u00150\u00070\u00062\u0007\u0010\u0098\u0001\u001a\u0002002\b\b\u0002\u00105\u001a\u00020\n2\b\b\u0002\u0010?\u001a\u00020\n2\u0019\b\u0002\u0010\u000b\u001a\u0013\u0012\r\u0012\u000b\u0012\u0005\u0012\u00030\u0097\u0001\u0018\u00010\u0015\u0018\u00010\fJ3\u0010\u0099\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00070\u00062\b\u0010\u009a\u0001\u001a\u00030\u009b\u00012\u0012\b\u0002\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\fJ7\u0010\u009c\u0001\u001a\u00030\u009d\u00012\u0007\u0010\u009e\u0001\u001a\u00020\n2\u0007\u0010\u009f\u0001\u001a\u00020\n2\u0007\u0010 \u0001\u001a\u00020\n2\u0012\b\u0002\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\fJ9\u0010¡\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00070\u00062\u000e\u0010\u009a\u0001\u001a\t\u0012\u0005\u0012\u00030¢\u00010\u00152\u0012\b\u0002\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\fJ=\u0010£\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010)0\u00070\u00062\n\u0010¤\u0001\u001a\u0005\u0018\u00010¥\u00012\b\u0010$\u001a\u0004\u0018\u00010\b2\u0007\u0010¦\u0001\u001a\u00020\b2\u0007\u0010§\u0001\u001a\u00020\bJ:\u0010¨\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00070\u00062\u0007\u0010©\u0001\u001a\u00020\b2\u0006\u00102\u001a\u00020\n2\u0012\b\u0002\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\fJJ\u0010ª\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00070\u00062\u0007\u0010«\u0001\u001a\u00020\n2\u0007\u0010¬\u0001\u001a\u00020\b2\r\u0010\u00ad\u0001\u001a\b\u0012\u0004\u0012\u00020\b0\u00152\u0012\b\u0002\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\fJ2\u0010®\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00070\u00062\u0007\u0010¯\u0001\u001a\u00020y2\u0012\b\u0002\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006°\u0001"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/net/DiscoveryApiManager;", "", "()V", "scope", "Lkotlinx/coroutines/CoroutineScope;", "addHeadImage", "Lkotlinx/coroutines/flow/Flow;", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/HttpResult;", "", "componentsId", "", br.f.s, "Lcom/zjwh/android_wh_physicalfitness/httpmanager/net/HttpCallback;", "addHomeBottomImage", "commitInterestTag", "interestId", "deleteHeadImage", "deleteHomeBottomImage", "getAczkHelpOpen", "Lcom/zjwh/android_wh_physicalfitness/entity/sport/BarrierFreeBean;", "getAdMatchConfig", "", "Lcom/zjwh/android_wh_physicalfitness/entity/ad/AdUserMatchDTO;", "getAddPoint", STManager.KEY_CATEGORY_ID, "applyContent", "images", "sid", "getAddPointList", "Lcom/zjwh/android_wh_physicalfitness/entity/extraPoint/ExtraPointListEntity;", "pageNo", "getAddPointMessage", "Lcom/zjwh/android_wh_physicalfitness/entity/extraPoint/ExtraPointAddInfoEntity;", "getAuth", "Lcom/zjwh/android_wh_physicalfitness/entity/authorize/AuthorizeBean;", b.z, "code", "getBannerList", "Lcom/zjwh/android_wh_physicalfitness/entity/BannerBean;", "positionType", "getBindingDevice", "Lcom/zjwh/android_wh_physicalfitness/entity/database/UserInfo;", TtmlNode.TAG_BODY, "getCalendarDetail", "Lcom/zjwh/android_wh_physicalfitness/model/RunCalendarDetailModel;", "getCalendarList", "Lcom/zjwh/android_wh_physicalfitness/model/RunCalendarModel;", "startTime", "", br.f.h, "type", "getCheatList", "Lcom/zjwh/android_wh_physicalfitness/entity/rank/RankCheatListBean;", "pageNum", "unid", "getCloseEntry", "Lcom/zjwh/android_wh_physicalfitness/entity/homepage/EntryCloseBean;", "getCollectionDynamicList", "Lcom/zjwh/android_wh_physicalfitness/entity/dynamic/DynamicBean;", "lastTimestamp", "getDianaErrorReport", "Lcom/zjwh/android_wh_physicalfitness/entity/tice/DianaErrorReportResModel;", "physicalId", "pageSize", "getDynamicDetail", "dynamicId", "getDynamicList", "lastDynamicId", "uid", "topicId", "offset", "getExperienceCard", "Lcom/zjwh/android_wh_physicalfitness/entity/pay/UserExperienceEntity;", "getExperienceCardGift", "cardId", "id", "getExperienceCardNumber", "Lcom/zjwh/android_wh_physicalfitness/entity/pay/UserExperienceNumberEntity;", "getExperienceCardUse", "Lcom/zjwh/android_wh_physicalfitness/entity/pay/UserExperienceCardListEntity;", "getExtraPointDetail", "Lcom/zjwh/android_wh_physicalfitness/entity/extraPoint/ExtraPointDetailEntity;", "getGymTraining", "Lcom/zjwh/android_wh_physicalfitness/entity/GymTrainingData;", "chooseDate", "getHeadImageList", "Lcom/zjwh/android_wh_physicalfitness/entity/mine/ImgViewerBoxBean;", "getHeadImageSelect", "Lcom/zjwh/android_wh_physicalfitness/entity/mine/SelectedComponentsBean;", "getHistoryRankList", "Lcom/zjwh/android_wh_physicalfitness/entity/rank/RankHistoryBean;", "sortType", CommonConstant.KEY_GENDER, "getHistorySurveyList", "Lcom/zjwh/android_wh_physicalfitness/entity/HistorySurveyEntity;", "getHomeBottomImageList", "Lcom/zjwh/android_wh_physicalfitness/entity/mine/IndividuationBottomBean;", "getHomeBottomImageSelect", "Lcom/zjwh/android_wh_physicalfitness/entity/mine/HomeIconAndSkin;", "getHomePageBounce", "Lcom/zjwh/android_wh_physicalfitness/entity/homepage/HomepageBounceBean;", "getHomeResource", "Lcom/google/gson/JsonObject;", "positionTypes", "getIndoorExerciseRank", "Lcom/zjwh/android_wh_physicalfitness/entity/rank/IndoorExerciseRankBean;", "dateRange", "getInterestTagList", "Lcom/zjwh/android_wh_physicalfitness/entity/InterestLabelBean;", "getMeBaseExtendedUserInfo", "Lcom/zjwh/android_wh_physicalfitness/entity/mine/BaseExtendedInfoEntity;", "getPreAuth", "Lcom/zjwh/android_wh_physicalfitness/entity/authorize/AuthorizePreBean;", "getRankList", "Lcom/zjwh/android_wh_physicalfitness/entity/rank/RankBean;", "date", "(IILjava/lang/String;Ljava/lang/Integer;Lcom/zjwh/android_wh_physicalfitness/httpmanager/net/HttpCallback;)Lkotlinx/coroutines/flow/Flow;", "getRollCallRecordList", "Lcom/zjwh/android_wh_physicalfitness/entity/rollcall/RollCallRecordBean;", "getRunWeeklyReport", "getSmsSwitch", "", "getSplashPv", "deviceId", "userInfo", "getSportCourseDetail", "Lcom/zjwh/android_wh_physicalfitness/entity/course/CourseEntity;", "typeId", "getSportCourseList", "Lcom/zjwh/android_wh_physicalfitness/entity/course/ResModel;", "pageNumber", "getSportCourseTypeList", "Lcom/zjwh/android_wh_physicalfitness/entity/course/SportCourseTypeClientModel;", "getSurveyDetail", "Lcom/zjwh/android_wh_physicalfitness/entity/UserResearchLatestEntity;", "getSurveyDetailById", "getUploadFile", "fileList", "Ljava/io/File;", "uploadBusinessType", "uploadFileType", "getUploadVideoFile", "Lcom/zjwh/android_wh_physicalfitness/entity/response/UploadVideoBean;", "videoFile", "thumbnailFile", QzonePublish.PUBLISH_TO_QZONE_VIDEO_DURATION, "getUsePointValue", "getUserWeekShield", "Lcom/zjwh/android_wh_physicalfitness/entity/UserWeekShieldEntity;", "status", "getWinnerList", "Lcom/zjwh/android_wh_physicalfitness/entity/WinnerEntity;", "researchId", "pvDataAd", "uploadList", "Lcom/zjwh/android_wh_physicalfitness/statistics/ADTrackingModel;", "pvDataShare", "Lkotlinx/coroutines/Job;", "shareType", "itemId", "shareChannel", "pvDataV51", "Lcom/zjwh/android_wh_physicalfitness/statistics/TrackingModel;", "requestDeviceOperate", "errorCode", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/HttpResult$Error;", "userName", "password", "requestFeedback", "content", "submitGymTrainingAppeal", "recordId", "reason", "files", "updateSmsSwitch", "isOpen", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class DiscoveryApiManager {

    @NotNull
    public static final DiscoveryApiManager INSTANCE = new DiscoveryApiManager();

    @NotNull
    private static final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO());

    private DiscoveryApiManager() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Flow addHeadImage$default(DiscoveryApiManager discoveryApiManager, int i, HttpCallback httpCallback, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            httpCallback = null;
        }
        return discoveryApiManager.addHeadImage(i, httpCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Flow addHomeBottomImage$default(DiscoveryApiManager discoveryApiManager, int i, HttpCallback httpCallback, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            httpCallback = null;
        }
        return discoveryApiManager.addHomeBottomImage(i, httpCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Flow commitInterestTag$default(DiscoveryApiManager discoveryApiManager, String str, HttpCallback httpCallback, int i, Object obj) {
        if ((i & 2) != 0) {
            httpCallback = null;
        }
        return discoveryApiManager.commitInterestTag(str, httpCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Flow deleteHeadImage$default(DiscoveryApiManager discoveryApiManager, int i, HttpCallback httpCallback, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            httpCallback = null;
        }
        return discoveryApiManager.deleteHeadImage(i, httpCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Flow deleteHomeBottomImage$default(DiscoveryApiManager discoveryApiManager, int i, HttpCallback httpCallback, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            httpCallback = null;
        }
        return discoveryApiManager.deleteHomeBottomImage(i, httpCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Flow getAczkHelpOpen$default(DiscoveryApiManager discoveryApiManager, HttpCallback httpCallback, int i, Object obj) {
        if ((i & 1) != 0) {
            httpCallback = null;
        }
        return discoveryApiManager.getAczkHelpOpen(httpCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Flow getAdMatchConfig$default(DiscoveryApiManager discoveryApiManager, HttpCallback httpCallback, int i, Object obj) {
        if ((i & 1) != 0) {
            httpCallback = null;
        }
        return discoveryApiManager.getAdMatchConfig(httpCallback);
    }

    public static /* synthetic */ Flow getAddPoint$default(DiscoveryApiManager discoveryApiManager, int i, String str, String str2, int i2, HttpCallback httpCallback, int i3, Object obj) {
        if ((i3 & 16) != 0) {
            httpCallback = null;
        }
        return discoveryApiManager.getAddPoint(i, str, str2, i2, httpCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Flow getAddPointList$default(DiscoveryApiManager discoveryApiManager, int i, HttpCallback httpCallback, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            httpCallback = null;
        }
        return discoveryApiManager.getAddPointList(i, httpCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Flow getAddPointMessage$default(DiscoveryApiManager discoveryApiManager, HttpCallback httpCallback, int i, Object obj) {
        if ((i & 1) != 0) {
            httpCallback = null;
        }
        return discoveryApiManager.getAddPointMessage(httpCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Flow getAuth$default(DiscoveryApiManager discoveryApiManager, String str, String str2, HttpCallback httpCallback, int i, Object obj) {
        if ((i & 4) != 0) {
            httpCallback = null;
        }
        return discoveryApiManager.getAuth(str, str2, httpCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Flow getBannerList$default(DiscoveryApiManager discoveryApiManager, int i, HttpCallback httpCallback, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            httpCallback = null;
        }
        return discoveryApiManager.getBannerList(i, httpCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Flow getBindingDevice$default(DiscoveryApiManager discoveryApiManager, String str, HttpCallback httpCallback, int i, Object obj) {
        if ((i & 2) != 0) {
            httpCallback = null;
        }
        return discoveryApiManager.getBindingDevice(str, httpCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Flow getCalendarDetail$default(DiscoveryApiManager discoveryApiManager, int i, HttpCallback httpCallback, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            httpCallback = null;
        }
        return discoveryApiManager.getCalendarDetail(i, httpCallback);
    }

    public static /* synthetic */ Flow getCalendarList$default(DiscoveryApiManager discoveryApiManager, long j, long j2, int i, HttpCallback httpCallback, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 0;
        }
        int i3 = i;
        if ((i2 & 8) != 0) {
            httpCallback = null;
        }
        return discoveryApiManager.getCalendarList(j, j2, i3, httpCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Flow getCheatList$default(DiscoveryApiManager discoveryApiManager, int i, int i2, HttpCallback httpCallback, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            httpCallback = null;
        }
        return discoveryApiManager.getCheatList(i, i2, httpCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Flow getCloseEntry$default(DiscoveryApiManager discoveryApiManager, HttpCallback httpCallback, int i, Object obj) {
        if ((i & 1) != 0) {
            httpCallback = null;
        }
        return discoveryApiManager.getCloseEntry(httpCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Flow getCollectionDynamicList$default(DiscoveryApiManager discoveryApiManager, long j, HttpCallback httpCallback, int i, Object obj) {
        if ((i & 2) != 0) {
            httpCallback = null;
        }
        return discoveryApiManager.getCollectionDynamicList(j, httpCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Flow getDianaErrorReport$default(DiscoveryApiManager discoveryApiManager, int i, int i2, int i3, HttpCallback httpCallback, int i4, Object obj) {
        if ((i4 & 8) != 0) {
            httpCallback = null;
        }
        return discoveryApiManager.getDianaErrorReport(i, i2, i3, httpCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Flow getDynamicDetail$default(DiscoveryApiManager discoveryApiManager, int i, HttpCallback httpCallback, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            httpCallback = null;
        }
        return discoveryApiManager.getDynamicDetail(i, httpCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Flow getExperienceCard$default(DiscoveryApiManager discoveryApiManager, int i, int i2, int i3, HttpCallback httpCallback, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            i3 = 20;
        }
        if ((i4 & 8) != 0) {
            httpCallback = null;
        }
        return discoveryApiManager.getExperienceCard(i, i2, i3, httpCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Flow getExperienceCardGift$default(DiscoveryApiManager discoveryApiManager, int i, int i2, int i3, HttpCallback httpCallback, int i4, Object obj) {
        if ((i4 & 8) != 0) {
            httpCallback = null;
        }
        return discoveryApiManager.getExperienceCardGift(i, i2, i3, httpCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Flow getExperienceCardNumber$default(DiscoveryApiManager discoveryApiManager, HttpCallback httpCallback, int i, Object obj) {
        if ((i & 1) != 0) {
            httpCallback = null;
        }
        return discoveryApiManager.getExperienceCardNumber(httpCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Flow getExperienceCardUse$default(DiscoveryApiManager discoveryApiManager, int i, HttpCallback httpCallback, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            httpCallback = null;
        }
        return discoveryApiManager.getExperienceCardUse(i, httpCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Flow getExtraPointDetail$default(DiscoveryApiManager discoveryApiManager, int i, HttpCallback httpCallback, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            httpCallback = null;
        }
        return discoveryApiManager.getExtraPointDetail(i, httpCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Flow getGymTraining$default(DiscoveryApiManager discoveryApiManager, int i, String str, HttpCallback httpCallback, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str = "";
        }
        if ((i2 & 4) != 0) {
            httpCallback = null;
        }
        return discoveryApiManager.getGymTraining(i, str, httpCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Flow getHeadImageList$default(DiscoveryApiManager discoveryApiManager, HttpCallback httpCallback, int i, Object obj) {
        if ((i & 1) != 0) {
            httpCallback = null;
        }
        return discoveryApiManager.getHeadImageList(httpCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Flow getHeadImageSelect$default(DiscoveryApiManager discoveryApiManager, HttpCallback httpCallback, int i, Object obj) {
        if ((i & 1) != 0) {
            httpCallback = null;
        }
        return discoveryApiManager.getHeadImageSelect(httpCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Flow getHistoryRankList$default(DiscoveryApiManager discoveryApiManager, int i, int i2, int i3, HttpCallback httpCallback, int i4, Object obj) {
        if ((i4 & 8) != 0) {
            httpCallback = null;
        }
        return discoveryApiManager.getHistoryRankList(i, i2, i3, httpCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Flow getHistorySurveyList$default(DiscoveryApiManager discoveryApiManager, int i, int i2, HttpCallback httpCallback, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 1;
        }
        if ((i3 & 2) != 0) {
            i2 = 20;
        }
        if ((i3 & 4) != 0) {
            httpCallback = null;
        }
        return discoveryApiManager.getHistorySurveyList(i, i2, httpCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Flow getHomeBottomImageList$default(DiscoveryApiManager discoveryApiManager, HttpCallback httpCallback, int i, Object obj) {
        if ((i & 1) != 0) {
            httpCallback = null;
        }
        return discoveryApiManager.getHomeBottomImageList(httpCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Flow getHomeBottomImageSelect$default(DiscoveryApiManager discoveryApiManager, HttpCallback httpCallback, int i, Object obj) {
        if ((i & 1) != 0) {
            httpCallback = null;
        }
        return discoveryApiManager.getHomeBottomImageSelect(httpCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Flow getHomePageBounce$default(DiscoveryApiManager discoveryApiManager, HttpCallback httpCallback, int i, Object obj) {
        if ((i & 1) != 0) {
            httpCallback = null;
        }
        return discoveryApiManager.getHomePageBounce(httpCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Flow getHomeResource$default(DiscoveryApiManager discoveryApiManager, HttpCallback httpCallback, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            httpCallback = null;
        }
        return discoveryApiManager.getHomeResource(httpCallback, list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Flow getIndoorExerciseRank$default(DiscoveryApiManager discoveryApiManager, int i, int i2, int i3, HttpCallback httpCallback, int i4, Object obj) {
        if ((i4 & 8) != 0) {
            httpCallback = null;
        }
        return discoveryApiManager.getIndoorExerciseRank(i, i2, i3, httpCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Flow getInterestTagList$default(DiscoveryApiManager discoveryApiManager, HttpCallback httpCallback, int i, Object obj) {
        if ((i & 1) != 0) {
            httpCallback = null;
        }
        return discoveryApiManager.getInterestTagList(httpCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Flow getMeBaseExtendedUserInfo$default(DiscoveryApiManager discoveryApiManager, int i, HttpCallback httpCallback, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            httpCallback = null;
        }
        return discoveryApiManager.getMeBaseExtendedUserInfo(i, httpCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Flow getPreAuth$default(DiscoveryApiManager discoveryApiManager, String str, HttpCallback httpCallback, int i, Object obj) {
        if ((i & 2) != 0) {
            httpCallback = null;
        }
        return discoveryApiManager.getPreAuth(str, httpCallback);
    }

    public static /* synthetic */ Flow getRankList$default(DiscoveryApiManager discoveryApiManager, int i, int i2, String str, Integer num, HttpCallback httpCallback, int i3, Object obj) {
        if ((i3 & 16) != 0) {
            httpCallback = null;
        }
        return discoveryApiManager.getRankList(i, i2, str, num, httpCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Flow getRollCallRecordList$default(DiscoveryApiManager discoveryApiManager, int i, HttpCallback httpCallback, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            httpCallback = null;
        }
        return discoveryApiManager.getRollCallRecordList(i, httpCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Flow getRunWeeklyReport$default(DiscoveryApiManager discoveryApiManager, HttpCallback httpCallback, int i, Object obj) {
        if ((i & 1) != 0) {
            httpCallback = null;
        }
        return discoveryApiManager.getRunWeeklyReport(httpCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Flow getSmsSwitch$default(DiscoveryApiManager discoveryApiManager, HttpCallback httpCallback, int i, Object obj) {
        if ((i & 1) != 0) {
            httpCallback = null;
        }
        return discoveryApiManager.getSmsSwitch(httpCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Flow getSportCourseDetail$default(DiscoveryApiManager discoveryApiManager, int i, HttpCallback httpCallback, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            httpCallback = null;
        }
        return discoveryApiManager.getSportCourseDetail(i, httpCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Flow getSportCourseList$default(DiscoveryApiManager discoveryApiManager, int i, int i2, HttpCallback httpCallback, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            httpCallback = null;
        }
        return discoveryApiManager.getSportCourseList(i, i2, httpCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Flow getSportCourseTypeList$default(DiscoveryApiManager discoveryApiManager, HttpCallback httpCallback, int i, Object obj) {
        if ((i & 1) != 0) {
            httpCallback = null;
        }
        return discoveryApiManager.getSportCourseTypeList(httpCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Flow getSurveyDetail$default(DiscoveryApiManager discoveryApiManager, HttpCallback httpCallback, int i, Object obj) {
        if ((i & 1) != 0) {
            httpCallback = null;
        }
        return discoveryApiManager.getSurveyDetail(httpCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Flow getSurveyDetailById$default(DiscoveryApiManager discoveryApiManager, long j, HttpCallback httpCallback, int i, Object obj) {
        if ((i & 2) != 0) {
            httpCallback = null;
        }
        return discoveryApiManager.getSurveyDetailById(j, httpCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Flow getUploadFile$default(DiscoveryApiManager discoveryApiManager, List list, String str, String str2, HttpCallback httpCallback, int i, Object obj) {
        if ((i & 8) != 0) {
            httpCallback = null;
        }
        return discoveryApiManager.getUploadFile(list, str, str2, httpCallback);
    }

    public static /* synthetic */ Flow getUploadVideoFile$default(DiscoveryApiManager discoveryApiManager, File file, String str, File file2, String str2, HttpCallback httpCallback, int i, Object obj) {
        if ((i & 16) != 0) {
            httpCallback = null;
        }
        return discoveryApiManager.getUploadVideoFile(file, str, file2, str2, httpCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Flow getUsePointValue$default(DiscoveryApiManager discoveryApiManager, HttpCallback httpCallback, int i, Object obj) {
        if ((i & 1) != 0) {
            httpCallback = null;
        }
        return discoveryApiManager.getUsePointValue(httpCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Flow getUserWeekShield$default(DiscoveryApiManager discoveryApiManager, int i, HttpCallback httpCallback, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            httpCallback = null;
        }
        return discoveryApiManager.getUserWeekShield(i, httpCallback);
    }

    public static /* synthetic */ Flow getWinnerList$default(DiscoveryApiManager discoveryApiManager, long j, int i, int i2, HttpCallback httpCallback, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 1;
        }
        int i4 = i;
        if ((i3 & 4) != 0) {
            i2 = 20;
        }
        int i5 = i2;
        if ((i3 & 8) != 0) {
            httpCallback = null;
        }
        return discoveryApiManager.getWinnerList(j, i4, i5, httpCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Flow pvDataAd$default(DiscoveryApiManager discoveryApiManager, ADTrackingModel aDTrackingModel, HttpCallback httpCallback, int i, Object obj) {
        if ((i & 2) != 0) {
            httpCallback = null;
        }
        return discoveryApiManager.pvDataAd(aDTrackingModel, httpCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Job pvDataShare$default(DiscoveryApiManager discoveryApiManager, int i, int i2, int i3, HttpCallback httpCallback, int i4, Object obj) {
        if ((i4 & 8) != 0) {
            httpCallback = null;
        }
        return discoveryApiManager.pvDataShare(i, i2, i3, httpCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Flow pvDataV51$default(DiscoveryApiManager discoveryApiManager, List list, HttpCallback httpCallback, int i, Object obj) {
        if ((i & 2) != 0) {
            httpCallback = null;
        }
        return discoveryApiManager.pvDataV51(list, httpCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Flow requestFeedback$default(DiscoveryApiManager discoveryApiManager, String str, int i, HttpCallback httpCallback, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            httpCallback = null;
        }
        return discoveryApiManager.requestFeedback(str, i, httpCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Flow submitGymTrainingAppeal$default(DiscoveryApiManager discoveryApiManager, int i, String str, List list, HttpCallback httpCallback, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            httpCallback = null;
        }
        return discoveryApiManager.submitGymTrainingAppeal(i, str, list, httpCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Flow updateSmsSwitch$default(DiscoveryApiManager discoveryApiManager, boolean z, HttpCallback httpCallback, int i, Object obj) {
        if ((i & 2) != 0) {
            httpCallback = null;
        }
        return discoveryApiManager.updateSmsSwitch(z, httpCallback);
    }

    @NotNull
    public final Flow<HttpResult<String>> addHeadImage(int componentsId, @Nullable HttpCallback<String> listener) {
        return RequestManager.sendRequest$default(RequestManager.INSTANCE, new DiscoveryApiManager$addHeadImage$1(componentsId, null), listener, 0, 4, null);
    }

    @NotNull
    public final Flow<HttpResult<String>> addHomeBottomImage(int componentsId, @Nullable HttpCallback<String> listener) {
        return RequestManager.sendRequest$default(RequestManager.INSTANCE, new DiscoveryApiManager$addHomeBottomImage$1(componentsId, null), listener, 0, 4, null);
    }

    @NotNull
    public final Flow<HttpResult<String>> commitInterestTag(@NotNull String interestId, @Nullable HttpCallback<String> listener) {
        Intrinsics.checkNotNullParameter(interestId, "interestId");
        return RequestManager.sendRequest$default(RequestManager.INSTANCE, new DiscoveryApiManager$commitInterestTag$1(interestId, null), listener, 0, 4, null);
    }

    @NotNull
    public final Flow<HttpResult<String>> deleteHeadImage(int componentsId, @Nullable HttpCallback<String> listener) {
        return RequestManager.sendRequest$default(RequestManager.INSTANCE, new DiscoveryApiManager$deleteHeadImage$1(componentsId, null), listener, 0, 4, null);
    }

    @NotNull
    public final Flow<HttpResult<String>> deleteHomeBottomImage(int componentsId, @Nullable HttpCallback<String> listener) {
        return RequestManager.sendRequest$default(RequestManager.INSTANCE, new DiscoveryApiManager$deleteHomeBottomImage$1(componentsId, null), listener, 0, 4, null);
    }

    @NotNull
    public final Flow<HttpResult<BarrierFreeBean>> getAczkHelpOpen(@Nullable HttpCallback<BarrierFreeBean> listener) {
        return RequestManager.sendRequest$default(RequestManager.INSTANCE, new DiscoveryApiManager$getAczkHelpOpen$1(null), listener, 0, 4, null);
    }

    @NotNull
    public final Flow<HttpResult<List<AdUserMatchDTO>>> getAdMatchConfig(@Nullable HttpCallback<List<AdUserMatchDTO>> listener) {
        return RequestManager.sendRequest$default(RequestManager.INSTANCE, new DiscoveryApiManager$getAdMatchConfig$1(null), listener, 0, 4, null);
    }

    @NotNull
    public final Flow<HttpResult<String>> getAddPoint(int categoryId, @NotNull String applyContent, @NotNull String images, int sid, @Nullable HttpCallback<String> listener) {
        Intrinsics.checkNotNullParameter(applyContent, "applyContent");
        Intrinsics.checkNotNullParameter(images, "images");
        return RequestManager.sendRequest$default(RequestManager.INSTANCE, new DiscoveryApiManager$getAddPoint$1(categoryId, applyContent, images, sid, null), listener, 0, 4, null);
    }

    @NotNull
    public final Flow<HttpResult<ExtraPointListEntity>> getAddPointList(int pageNo, @Nullable HttpCallback<ExtraPointListEntity> listener) {
        return RequestManager.sendRequest$default(RequestManager.INSTANCE, new DiscoveryApiManager$getAddPointList$1(pageNo, null), listener, 0, 4, null);
    }

    @NotNull
    public final Flow<HttpResult<ExtraPointAddInfoEntity>> getAddPointMessage(@Nullable HttpCallback<ExtraPointAddInfoEntity> listener) {
        return RequestManager.sendRequest$default(RequestManager.INSTANCE, new DiscoveryApiManager$getAddPointMessage$1(null), listener, 0, 4, null);
    }

    @NotNull
    public final Flow<HttpResult<AuthorizeBean>> getAuth(@NotNull String appKey, @NotNull String code, @Nullable HttpCallback<AuthorizeBean> listener) {
        Intrinsics.checkNotNullParameter(appKey, "appKey");
        Intrinsics.checkNotNullParameter(code, "code");
        return RequestManager.sendRequest$default(RequestManager.INSTANCE, new DiscoveryApiManager$getAuth$1(appKey, code, null), listener, 0, 4, null);
    }

    @NotNull
    public final Flow<HttpResult<List<BannerBean>>> getBannerList(int positionType, @Nullable HttpCallback<List<BannerBean>> listener) {
        return RequestManager.sendRequest$default(RequestManager.INSTANCE, new DiscoveryApiManager$getBannerList$1(positionType, null), listener, 0, 4, null);
    }

    @NotNull
    public final Flow<HttpResult<UserInfo>> getBindingDevice(@NotNull String body, @Nullable HttpCallback<UserInfo> listener) {
        Intrinsics.checkNotNullParameter(body, "body");
        return RequestManager.sendRequest$default(RequestManager.INSTANCE, new DiscoveryApiManager$getBindingDevice$1(body, null), listener, 0, 4, null);
    }

    @NotNull
    public final Flow<HttpResult<RunCalendarDetailModel>> getCalendarDetail(int sid, @Nullable HttpCallback<RunCalendarDetailModel> listener) {
        return RequestManager.sendRequest$default(RequestManager.INSTANCE, new DiscoveryApiManager$getCalendarDetail$1(sid, null), listener, 0, 4, null);
    }

    @NotNull
    public final Flow<HttpResult<RunCalendarModel>> getCalendarList(long startTime, long endTime, int type, @Nullable HttpCallback<RunCalendarModel> listener) {
        return RequestManager.sendRequest$default(RequestManager.INSTANCE, new DiscoveryApiManager$getCalendarList$1(startTime, endTime, type, null), listener, 0, 4, null);
    }

    @NotNull
    public final Flow<HttpResult<RankCheatListBean>> getCheatList(int pageNum, int unid, @Nullable HttpCallback<RankCheatListBean> listener) {
        return RequestManager.sendRequest$default(RequestManager.INSTANCE, new DiscoveryApiManager$getCheatList$1(pageNum, unid, null), listener, 0, 4, null);
    }

    @NotNull
    public final Flow<HttpResult<EntryCloseBean>> getCloseEntry(@Nullable HttpCallback<EntryCloseBean> listener) {
        return RequestManager.sendRequest$default(RequestManager.INSTANCE, new DiscoveryApiManager$getCloseEntry$1(null), listener, 0, 4, null);
    }

    @NotNull
    public final Flow<HttpResult<List<DynamicBean>>> getCollectionDynamicList(long lastTimestamp, @Nullable HttpCallback<List<DynamicBean>> listener) {
        return RequestManager.sendRequest$default(RequestManager.INSTANCE, new DiscoveryApiManager$getCollectionDynamicList$1(lastTimestamp, null), listener, 0, 4, null);
    }

    @NotNull
    public final Flow<HttpResult<DianaErrorReportResModel>> getDianaErrorReport(int physicalId, int pageNum, int pageSize, @Nullable HttpCallback<DianaErrorReportResModel> listener) {
        return RequestManager.sendRequest$default(RequestManager.INSTANCE, new DiscoveryApiManager$getDianaErrorReport$1(pageSize, pageNum, physicalId, null), listener, 0, 4, null);
    }

    @NotNull
    public final Flow<HttpResult<DynamicBean>> getDynamicDetail(int dynamicId, @Nullable HttpCallback<DynamicBean> listener) {
        return RequestManager.sendRequest$default(RequestManager.INSTANCE, new DiscoveryApiManager$getDynamicDetail$1(dynamicId, null), listener, 0, 4, null);
    }

    @NotNull
    public final Flow<HttpResult<List<DynamicBean>>> getDynamicList(int pageNum, int type, int lastDynamicId, int uid, int topicId, int offset, int pageSize, @Nullable HttpCallback<List<DynamicBean>> listener) {
        return RequestManager.sendRequest$default(RequestManager.INSTANCE, new DiscoveryApiManager$getDynamicList$1(pageNum, pageSize, type, lastDynamicId, uid, topicId, offset, null), listener, 0, 4, null);
    }

    @NotNull
    public final Flow<HttpResult<UserExperienceEntity>> getExperienceCard(int pageNum, int type, int pageSize, @Nullable HttpCallback<UserExperienceEntity> listener) {
        return RequestManager.sendRequest$default(RequestManager.INSTANCE, new DiscoveryApiManager$getExperienceCard$1(pageNum, pageSize, type, null), listener, 0, 4, null);
    }

    @NotNull
    public final Flow<HttpResult<String>> getExperienceCardGift(int uid, int cardId, int id, @Nullable HttpCallback<String> listener) {
        return RequestManager.sendRequest$default(RequestManager.INSTANCE, new DiscoveryApiManager$getExperienceCardGift$1(uid, cardId, id, null), listener, 0, 4, null);
    }

    @NotNull
    public final Flow<HttpResult<UserExperienceNumberEntity>> getExperienceCardNumber(@Nullable HttpCallback<UserExperienceNumberEntity> listener) {
        return RequestManager.sendRequest$default(RequestManager.INSTANCE, new DiscoveryApiManager$getExperienceCardNumber$1(null), listener, 0, 4, null);
    }

    @NotNull
    public final Flow<HttpResult<UserExperienceCardListEntity>> getExperienceCardUse(int uid, @Nullable HttpCallback<UserExperienceCardListEntity> listener) {
        return RequestManager.sendRequest$default(RequestManager.INSTANCE, new DiscoveryApiManager$getExperienceCardUse$1(uid, null), listener, 0, 4, null);
    }

    @NotNull
    public final Flow<HttpResult<ExtraPointDetailEntity>> getExtraPointDetail(int id, @Nullable HttpCallback<ExtraPointDetailEntity> listener) {
        return RequestManager.sendRequest$default(RequestManager.INSTANCE, new DiscoveryApiManager$getExtraPointDetail$1(id, null), listener, 0, 4, null);
    }

    @NotNull
    public final Flow<HttpResult<GymTrainingData>> getGymTraining(int sid, @Nullable String chooseDate, @Nullable HttpCallback<GymTrainingData> listener) {
        return RequestManager.sendRequest$default(RequestManager.INSTANCE, new DiscoveryApiManager$getGymTraining$1(sid, chooseDate, null), listener, 0, 4, null);
    }

    @NotNull
    public final Flow<HttpResult<ImgViewerBoxBean>> getHeadImageList(@Nullable HttpCallback<ImgViewerBoxBean> listener) {
        return RequestManager.sendRequest$default(RequestManager.INSTANCE, new DiscoveryApiManager$getHeadImageList$1(null), listener, 0, 4, null);
    }

    @NotNull
    public final Flow<HttpResult<SelectedComponentsBean>> getHeadImageSelect(@Nullable HttpCallback<SelectedComponentsBean> listener) {
        return RequestManager.sendRequest$default(RequestManager.INSTANCE, new DiscoveryApiManager$getHeadImageSelect$1(null), listener, 0, 4, null);
    }

    @NotNull
    public final Flow<HttpResult<List<RankHistoryBean>>> getHistoryRankList(int pageNo, int sortType, int gender, @Nullable HttpCallback<List<RankHistoryBean>> listener) {
        return RequestManager.sendRequest$default(RequestManager.INSTANCE, new DiscoveryApiManager$getHistoryRankList$1(sortType, gender, pageNo, null), listener, 0, 4, null);
    }

    @NotNull
    public final Flow<HttpResult<List<HistorySurveyEntity>>> getHistorySurveyList(int pageNum, int pageSize, @Nullable HttpCallback<List<HistorySurveyEntity>> listener) {
        return RequestManager.sendRequest$default(RequestManager.INSTANCE, new DiscoveryApiManager$getHistorySurveyList$1(pageNum, pageSize, null), listener, 0, 4, null);
    }

    @NotNull
    public final Flow<HttpResult<List<IndividuationBottomBean>>> getHomeBottomImageList(@Nullable HttpCallback<List<IndividuationBottomBean>> listener) {
        return RequestManager.sendRequest$default(RequestManager.INSTANCE, new DiscoveryApiManager$getHomeBottomImageList$1(null), listener, 0, 4, null);
    }

    @NotNull
    public final Flow<HttpResult<HomeIconAndSkin>> getHomeBottomImageSelect(@Nullable HttpCallback<HomeIconAndSkin> listener) {
        return RequestManager.sendRequest$default(RequestManager.INSTANCE, new DiscoveryApiManager$getHomeBottomImageSelect$1(null), listener, 0, 4, null);
    }

    @NotNull
    public final Flow<HttpResult<List<HomepageBounceBean>>> getHomePageBounce(@Nullable HttpCallback<List<HomepageBounceBean>> listener) {
        return RequestManager.sendRequest$default(RequestManager.INSTANCE, new DiscoveryApiManager$getHomePageBounce$1(null), listener, 0, 4, null);
    }

    @NotNull
    public final Flow<HttpResult<JsonObject>> getHomeResource(@Nullable HttpCallback<JsonObject> listener, @NotNull List<Integer> positionTypes) {
        Intrinsics.checkNotNullParameter(positionTypes, "positionTypes");
        return RequestManager.sendRequest$default(RequestManager.INSTANCE, new DiscoveryApiManager$getHomeResource$1(positionTypes, null), listener, 0, 4, null);
    }

    @NotNull
    public final Flow<HttpResult<List<IndoorExerciseRankBean>>> getIndoorExerciseRank(int pageNum, int gender, int dateRange, @Nullable HttpCallback<List<IndoorExerciseRankBean>> listener) {
        return RequestManager.sendRequest$default(RequestManager.INSTANCE, new DiscoveryApiManager$getIndoorExerciseRank$1(pageNum, gender, dateRange, null), listener, 0, 4, null);
    }

    @NotNull
    public final Flow<HttpResult<List<InterestLabelBean>>> getInterestTagList(@Nullable HttpCallback<List<InterestLabelBean>> listener) {
        return RequestManager.sendRequest$default(RequestManager.INSTANCE, new DiscoveryApiManager$getInterestTagList$1(null), listener, 0, 4, null);
    }

    @NotNull
    public final Flow<HttpResult<BaseExtendedInfoEntity>> getMeBaseExtendedUserInfo(int uid, @Nullable HttpCallback<BaseExtendedInfoEntity> listener) {
        return RequestManager.sendRequest$default(RequestManager.INSTANCE, new DiscoveryApiManager$getMeBaseExtendedUserInfo$1(uid, null), listener, 0, 4, null);
    }

    @NotNull
    public final Flow<HttpResult<AuthorizePreBean>> getPreAuth(@NotNull String appKey, @Nullable HttpCallback<AuthorizePreBean> listener) {
        Intrinsics.checkNotNullParameter(appKey, "appKey");
        return RequestManager.sendRequest$default(RequestManager.INSTANCE, new DiscoveryApiManager$getPreAuth$1(appKey, null), listener, 0, 4, null);
    }

    @NotNull
    public final Flow<HttpResult<List<RankBean>>> getRankList(int type, int sortType, @Nullable String date, @Nullable Integer gender, @Nullable HttpCallback<List<RankBean>> listener) {
        return RequestManager.sendRequest$default(RequestManager.INSTANCE, new DiscoveryApiManager$getRankList$1(type, sortType, date, gender, null), listener, 0, 4, null);
    }

    @NotNull
    public final Flow<HttpResult<List<RollCallRecordBean>>> getRollCallRecordList(int pageNum, @Nullable HttpCallback<List<RollCallRecordBean>> listener) {
        return RequestManager.sendRequest$default(RequestManager.INSTANCE, new DiscoveryApiManager$getRollCallRecordList$1(pageNum, null), listener, 0, 4, null);
    }

    @NotNull
    public final Flow<HttpResult<String>> getRunWeeklyReport(@Nullable HttpCallback<String> listener) {
        return RequestManager.sendRequest$default(RequestManager.INSTANCE, new DiscoveryApiManager$getRunWeeklyReport$1(null), listener, 0, 4, null);
    }

    @NotNull
    public final Flow<HttpResult<Boolean>> getSmsSwitch(@Nullable HttpCallback<Boolean> listener) {
        return RequestManager.sendRequest$default(RequestManager.INSTANCE, new DiscoveryApiManager$getSmsSwitch$1(null), listener, 0, 4, null);
    }

    @NotNull
    public final Flow<HttpResult<Object>> getSplashPv(@NotNull String deviceId, @Nullable UserInfo userInfo) {
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        return RequestManager.INSTANCE.sendRequest(new DiscoveryApiManager$getSplashPv$1(userInfo, null));
    }

    @NotNull
    public final Flow<HttpResult<CourseEntity>> getSportCourseDetail(int typeId, @Nullable HttpCallback<CourseEntity> listener) {
        return RequestManager.sendRequest$default(RequestManager.INSTANCE, new DiscoveryApiManager$getSportCourseDetail$1(typeId, null), listener, 0, 4, null);
    }

    @NotNull
    public final Flow<HttpResult<ResModel>> getSportCourseList(int typeId, int pageNumber, @Nullable HttpCallback<ResModel> listener) {
        return RequestManager.sendRequest$default(RequestManager.INSTANCE, new DiscoveryApiManager$getSportCourseList$1(typeId, pageNumber, null), listener, 0, 4, null);
    }

    @NotNull
    public final Flow<HttpResult<List<SportCourseTypeClientModel>>> getSportCourseTypeList(@Nullable HttpCallback<List<SportCourseTypeClientModel>> listener) {
        return RequestManager.sendRequest$default(RequestManager.INSTANCE, new DiscoveryApiManager$getSportCourseTypeList$1(null), listener, 0, 4, null);
    }

    @NotNull
    public final Flow<HttpResult<UserResearchLatestEntity>> getSurveyDetail(@Nullable HttpCallback<UserResearchLatestEntity> listener) {
        return RequestManager.sendRequest$default(RequestManager.INSTANCE, new DiscoveryApiManager$getSurveyDetail$1(null), listener, 0, 4, null);
    }

    @NotNull
    public final Flow<HttpResult<UserResearchLatestEntity>> getSurveyDetailById(long id, @Nullable HttpCallback<UserResearchLatestEntity> listener) {
        return RequestManager.sendRequest$default(RequestManager.INSTANCE, new DiscoveryApiManager$getSurveyDetailById$1(id, null), listener, 0, 4, null);
    }

    @NotNull
    public final Flow<HttpResult<List<Integer>>> getUploadFile(@NotNull List<? extends File> fileList, @NotNull String uploadBusinessType, @NotNull String uploadFileType, @Nullable HttpCallback<List<Integer>> listener) {
        Intrinsics.checkNotNullParameter(fileList, "fileList");
        Intrinsics.checkNotNullParameter(uploadBusinessType, "uploadBusinessType");
        Intrinsics.checkNotNullParameter(uploadFileType, "uploadFileType");
        return RequestManager.sendRequest$default(RequestManager.INSTANCE, new DiscoveryApiManager$getUploadFile$1(fileList, uploadBusinessType, uploadFileType, null), listener, 0, 4, null);
    }

    @NotNull
    public final Flow<HttpResult<UploadVideoBean>> getUploadVideoFile(@NotNull File videoFile, @NotNull String uploadBusinessType, @Nullable File thumbnailFile, @NotNull String videoDuration, @Nullable HttpCallback<UploadVideoBean> listener) {
        Intrinsics.checkNotNullParameter(videoFile, "videoFile");
        Intrinsics.checkNotNullParameter(uploadBusinessType, "uploadBusinessType");
        Intrinsics.checkNotNullParameter(videoDuration, "videoDuration");
        return RequestManager.sendRequest$default(RequestManager.INSTANCE, new DiscoveryApiManager$getUploadVideoFile$1(videoFile, uploadBusinessType, thumbnailFile, videoDuration, null), listener, 0, 4, null);
    }

    @NotNull
    public final Flow<HttpResult<Integer>> getUsePointValue(@Nullable HttpCallback<Integer> listener) {
        return RequestManager.sendRequest$default(RequestManager.INSTANCE, new DiscoveryApiManager$getUsePointValue$1(null), listener, 0, 4, null);
    }

    @NotNull
    public final Flow<HttpResult<UserWeekShieldEntity>> getUserWeekShield(int type, @Nullable HttpCallback<UserWeekShieldEntity> listener) {
        return RequestManager.sendRequest$default(RequestManager.INSTANCE, new DiscoveryApiManager$getUserWeekShield$1(type, null), listener, 0, 4, null);
    }

    @NotNull
    public final Flow<HttpResult<List<WinnerEntity>>> getWinnerList(long researchId, int pageNum, int pageSize, @Nullable HttpCallback<List<WinnerEntity>> listener) {
        return RequestManager.sendRequest$default(RequestManager.INSTANCE, new DiscoveryApiManager$getWinnerList$1(researchId, pageNum, pageSize, null), listener, 0, 4, null);
    }

    @NotNull
    public final Flow<HttpResult<String>> pvDataAd(@NotNull ADTrackingModel uploadList, @Nullable HttpCallback<String> listener) {
        Intrinsics.checkNotNullParameter(uploadList, "uploadList");
        return RequestManager.sendRequest$default(RequestManager.INSTANCE, new DiscoveryApiManager$pvDataAd$1(uploadList, null), listener, 0, 4, null);
    }

    @NotNull
    public final Job pvDataShare(int shareType, int itemId, int shareChannel, @Nullable HttpCallback<String> listener) {
        return FlowKt.launchIn(RequestManager.sendRequest$default(RequestManager.INSTANCE, new DiscoveryApiManager$pvDataShare$1(shareType, itemId, shareChannel, null), listener, 0, 4, null), scope);
    }

    @NotNull
    public final Flow<HttpResult<String>> pvDataV51(@NotNull List<TrackingModel> uploadList, @Nullable HttpCallback<String> listener) {
        Intrinsics.checkNotNullParameter(uploadList, "uploadList");
        return RequestManager.sendRequest$default(RequestManager.INSTANCE, new DiscoveryApiManager$pvDataV51$1(uploadList, null), listener, 0, 4, null);
    }

    @NotNull
    public final Flow<HttpResult<UserInfo>> requestDeviceOperate(@Nullable HttpResult.Error errorCode, @Nullable String code, @NotNull String userName, @NotNull String password) {
        Intrinsics.checkNotNullParameter(userName, "userName");
        Intrinsics.checkNotNullParameter(password, "password");
        return RequestManager.INSTANCE.sendRequest(new DiscoveryApiManager$requestDeviceOperate$1(errorCode, code, userName, password, null));
    }

    @NotNull
    public final Flow<HttpResult<String>> requestFeedback(@NotNull String content, int type, @Nullable HttpCallback<String> listener) {
        Intrinsics.checkNotNullParameter(content, "content");
        return RequestManager.sendRequest$default(RequestManager.INSTANCE, new DiscoveryApiManager$requestFeedback$1(content, type, null), listener, 0, 4, null);
    }

    @NotNull
    public final Flow<HttpResult<String>> submitGymTrainingAppeal(int recordId, @NotNull String reason, @NotNull List<String> files, @Nullable HttpCallback<String> listener) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(files, "files");
        return RequestManager.sendRequest$default(RequestManager.INSTANCE, new DiscoveryApiManager$submitGymTrainingAppeal$1(recordId, reason, files, null), listener, 0, 4, null);
    }

    @NotNull
    public final Flow<HttpResult<String>> updateSmsSwitch(boolean isOpen, @Nullable HttpCallback<String> listener) {
        return RequestManager.sendRequest$default(RequestManager.INSTANCE, new DiscoveryApiManager$updateSmsSwitch$1(isOpen, null), listener, 0, 4, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Flow getUserWeekShield$default(DiscoveryApiManager discoveryApiManager, int i, int i2, HttpCallback httpCallback, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            httpCallback = null;
        }
        return discoveryApiManager.getUserWeekShield(i, i2, httpCallback);
    }

    @NotNull
    public final Flow<HttpResult<String>> getUserWeekShield(int type, int status, @Nullable HttpCallback<String> listener) {
        return RequestManager.sendRequest$default(RequestManager.INSTANCE, new DiscoveryApiManager$getUserWeekShield$2(status, type, null), listener, 0, 4, null);
    }
}
