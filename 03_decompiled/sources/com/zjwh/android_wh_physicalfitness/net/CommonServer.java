package com.zjwh.android_wh_physicalfitness.net;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.huawei.hms.ads.jsb.constant.Constant;
import com.huawei.openalliance.ad.constant.ba;
import com.huawei.openalliance.ad.constant.br;
import com.zjwh.android_wh_physicalfitness.baiduFace.enetiy.FaceResultBean;
import com.zjwh.android_wh_physicalfitness.config.MyKey;
import com.zjwh.android_wh_physicalfitness.entity.AllSemesterRunInfo;
import com.zjwh.android_wh_physicalfitness.entity.AntCheatingDetailsEntity;
import com.zjwh.android_wh_physicalfitness.entity.AppealInfoBean;
import com.zjwh.android_wh_physicalfitness.entity.AppealResultBean;
import com.zjwh.android_wh_physicalfitness.entity.AttendanceListBean;
import com.zjwh.android_wh_physicalfitness.entity.BSignBean;
import com.zjwh.android_wh_physicalfitness.entity.BluetoothTabBean;
import com.zjwh.android_wh_physicalfitness.entity.ClassInfoBean;
import com.zjwh.android_wh_physicalfitness.entity.DianaReportEntity;
import com.zjwh.android_wh_physicalfitness.entity.GeoFenceBean2;
import com.zjwh.android_wh_physicalfitness.entity.GetDrawChanceBean;
import com.zjwh.android_wh_physicalfitness.entity.HomePageHeadInfoBean;
import com.zjwh.android_wh_physicalfitness.entity.HomePageInfo;
import com.zjwh.android_wh_physicalfitness.entity.LoginPreEntity;
import com.zjwh.android_wh_physicalfitness.entity.MachineDetailEntity;
import com.zjwh.android_wh_physicalfitness.entity.MachineListBean;
import com.zjwh.android_wh_physicalfitness.entity.MyCampusBean;
import com.zjwh.android_wh_physicalfitness.entity.MyDepartBean;
import com.zjwh.android_wh_physicalfitness.entity.NoticeDetailBean;
import com.zjwh.android_wh_physicalfitness.entity.NoticeListBean;
import com.zjwh.android_wh_physicalfitness.entity.PrizeListBean;
import com.zjwh.android_wh_physicalfitness.entity.RandomConfigBean;
import com.zjwh.android_wh_physicalfitness.entity.School;
import com.zjwh.android_wh_physicalfitness.entity.SchoolsAndSemeBean;
import com.zjwh.android_wh_physicalfitness.entity.SignInIndexInfoBean;
import com.zjwh.android_wh_physicalfitness.entity.SignInIndexUploadEntity;
import com.zjwh.android_wh_physicalfitness.entity.SignResModel;
import com.zjwh.android_wh_physicalfitness.entity.SingleSemesterRunInfo;
import com.zjwh.android_wh_physicalfitness.entity.SportHomeNoticeBean;
import com.zjwh.android_wh_physicalfitness.entity.TeaClassResModel;
import com.zjwh.android_wh_physicalfitness.entity.VideoListBean;
import com.zjwh.android_wh_physicalfitness.entity.ai.AISportEntity;
import com.zjwh.android_wh_physicalfitness.entity.ai.AiConfig;
import com.zjwh.android_wh_physicalfitness.entity.ai.AiTaskParent;
import com.zjwh.android_wh_physicalfitness.entity.ai.CertificateEntity;
import com.zjwh.android_wh_physicalfitness.entity.ai.HomeAiStatus;
import com.zjwh.android_wh_physicalfitness.entity.ai.SportDetailEntity;
import com.zjwh.android_wh_physicalfitness.entity.ai.SportDongleMovement;
import com.zjwh.android_wh_physicalfitness.entity.ai.SportEntity;
import com.zjwh.android_wh_physicalfitness.entity.ai.SportRecord;
import com.zjwh.android_wh_physicalfitness.entity.ai.SportRecordPageParent;
import com.zjwh.android_wh_physicalfitness.entity.ai.SportUploadRecordEntity;
import com.zjwh.android_wh_physicalfitness.entity.config.RunHistoryConfig;
import com.zjwh.android_wh_physicalfitness.entity.database.NearBySchoolBean;
import com.zjwh.android_wh_physicalfitness.entity.database.UserInfo;
import com.zjwh.android_wh_physicalfitness.entity.exam.ExamBean;
import com.zjwh.android_wh_physicalfitness.entity.exam.ExamListBean;
import com.zjwh.android_wh_physicalfitness.entity.exam.ExamModuleBean;
import com.zjwh.android_wh_physicalfitness.entity.exam.ExamReadySimulateHistoryBean;
import com.zjwh.android_wh_physicalfitness.entity.homepage.ActivityBean;
import com.zjwh.android_wh_physicalfitness.entity.homepage.HomeDataIndexBean;
import com.zjwh.android_wh_physicalfitness.entity.homepage.HomeRemind;
import com.zjwh.android_wh_physicalfitness.entity.homepage.RunModeModel;
import com.zjwh.android_wh_physicalfitness.entity.mine.BaseUserInfoEntity;
import com.zjwh.android_wh_physicalfitness.entity.mine.ChangeCampusBean;
import com.zjwh.android_wh_physicalfitness.entity.mine.ClassBean;
import com.zjwh.android_wh_physicalfitness.entity.mine.NoticeSemesterBean;
import com.zjwh.android_wh_physicalfitness.entity.mine.SemesterRunRecordBean;
import com.zjwh.android_wh_physicalfitness.entity.mine.StudentBean;
import com.zjwh.android_wh_physicalfitness.entity.mine.UserModuleTypeEntity;
import com.zjwh.android_wh_physicalfitness.entity.mine.teachplan.TeachPlanClassBean;
import com.zjwh.android_wh_physicalfitness.entity.mine.teachplan.TeachPlanDetailBean;
import com.zjwh.android_wh_physicalfitness.entity.pay.VipPayEntity;
import com.zjwh.android_wh_physicalfitness.entity.reduction.CommitRecorderList;
import com.zjwh.android_wh_physicalfitness.entity.reduction.PhysicalFreeTestApplyDetailModel;
import com.zjwh.android_wh_physicalfitness.entity.reduction.PhysicalFreeTestApplyList;
import com.zjwh.android_wh_physicalfitness.entity.reduction.ReduceBtnStatus;
import com.zjwh.android_wh_physicalfitness.entity.reduction.ReductionApplyEntity;
import com.zjwh.android_wh_physicalfitness.entity.reduction.ReductionDetail;
import com.zjwh.android_wh_physicalfitness.entity.response.PointAndPrize;
import com.zjwh.android_wh_physicalfitness.entity.rollcall.RollCallClassInfoBean;
import com.zjwh.android_wh_physicalfitness.entity.rollcall.RollCallRankInfoBean;
import com.zjwh.android_wh_physicalfitness.entity.run.AlipayIdentityAuthEntity;
import com.zjwh.android_wh_physicalfitness.entity.run.CertifyResultModel;
import com.zjwh.android_wh_physicalfitness.entity.run.RunGoalsQueryResModel;
import com.zjwh.android_wh_physicalfitness.entity.sport.ExercisePunchBean;
import com.zjwh.android_wh_physicalfitness.entity.sport.ExerciseRecordBean;
import com.zjwh.android_wh_physicalfitness.entity.sport.RunCompleteInfoBean;
import com.zjwh.android_wh_physicalfitness.entity.sport.RunHistoryBean;
import com.zjwh.android_wh_physicalfitness.entity.sport.RunHistoryDetailBean;
import com.zjwh.android_wh_physicalfitness.entity.sport.SemesterInfoModelV2;
import com.zjwh.android_wh_physicalfitness.entity.thirdlogin.ThirdLoginBean;
import com.zjwh.android_wh_physicalfitness.entity.tice.PhysicalCurrentModel;
import com.zjwh.android_wh_physicalfitness.entity.tice.TiCeBookedList;
import com.zjwh.android_wh_physicalfitness.entity.tice.TiCeBooking;
import com.zjwh.android_wh_physicalfitness.entity.tice.TiCeList;
import com.zjwh.android_wh_physicalfitness.entity.tice.TiCeRoot;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.BasicBean;
import com.zjwh.android_wh_physicalfitness.mvi.WebViewActivity;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.Part;
import retrofit2.http.PartMap;
import retrofit2.http.Path;
import retrofit2.http.Query;
import retrofit2.http.Url;

@Metadata(d1 = {"\u0000°\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u0000 ±\u00022\u00020\u0001:\u0002±\u0002J \u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J \u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J\u0016\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0003H§@¢\u0006\u0002\u0010\rJ \u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J \u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J \u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J \u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J \u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J \u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J\u0016\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H§@¢\u0006\u0002\u0010\rJ \u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J \u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J*\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u00032\b\b\u0001\u0010\u001c\u001a\u00020\u001d2\b\b\u0001\u0010\u001e\u001a\u00020\u0004H§@¢\u0006\u0002\u0010\u001fJ\u0016\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010!0\u0003H§@¢\u0006\u0002\u0010\rJ \u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010#0\u00032\b\b\u0001\u0010$\u001a\u00020%H§@¢\u0006\u0002\u0010&J\u0016\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H§@¢\u0006\u0002\u0010\rJ \u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010)0\u00032\b\b\u0001\u0010*\u001a\u00020%H§@¢\u0006\u0002\u0010&J \u0010+\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010,0\u00032\b\b\u0001\u0010*\u001a\u00020%H§@¢\u0006\u0002\u0010&J\u0016\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010.0\u0003H§@¢\u0006\u0002\u0010\rJ \u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010%0\u00032\b\b\u0001\u0010*\u001a\u00020%H§@¢\u0006\u0002\u0010&J4\u00100\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001010\u00032\b\b\u0001\u0010*\u001a\u00020%2\b\b\u0001\u00102\u001a\u00020%2\b\b\u0001\u00103\u001a\u00020%H§@¢\u0006\u0002\u00104J \u00105\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001060\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J \u00107\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001080\u00032\b\b\u0001\u00109\u001a\u00020\u001dH§@¢\u0006\u0002\u0010:J\u0016\u0010;\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010<0\u0003H§@¢\u0006\u0002\u0010\rJ\u0014\u0010=\u001a\b\u0012\u0004\u0012\u00020\t0\u0003H§@¢\u0006\u0002\u0010\rJ\u0016\u0010>\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010?0\u0003H§@¢\u0006\u0002\u0010\rJ \u0010@\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010A0\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J&\u0010B\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020D\u0018\u00010C0\u00032\b\b\u0001\u0010E\u001a\u00020%H§@¢\u0006\u0002\u0010&J \u0010F\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J \u0010G\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010H0\u00032\b\b\u0001\u0010I\u001a\u00020\u001dH§@¢\u0006\u0002\u0010:J&\u0010J\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020K\u0018\u00010C0\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J \u0010L\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J \u0010M\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J*\u0010M\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00032\b\b\u0001\u0010\n\u001a\u00020\u00062\b\b\u0001\u0010N\u001a\u00020\u0004H§@¢\u0006\u0002\u0010OJ\u001e\u0010P\u001a\b\u0012\u0004\u0012\u00020\t0\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J \u0010Q\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J \u0010R\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J\u0016\u0010S\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0003H§@¢\u0006\u0002\u0010\rJ \u0010T\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J*\u0010U\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010V0\u00032\b\b\u0001\u0010W\u001a\u00020%2\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010XJ*\u0010Y\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010Z0\u00032\b\b\u0001\u0010[\u001a\u00020%2\b\b\u0001\u0010\\\u001a\u00020%H§@¢\u0006\u0002\u0010]J$\u0010^\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020_0C0\u00032\b\b\u0001\u0010`\u001a\u00020%H§@¢\u0006\u0002\u0010&J\u0016\u0010a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010b0\u0003H§@¢\u0006\u0002\u0010\rJ\u001e\u0010c\u001a\b\u0012\u0004\u0012\u00020d0\u00032\b\b\u0001\u0010`\u001a\u00020\u0004H§@¢\u0006\u0002\u0010eJ \u0010f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J \u0010g\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010V0\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J \u0010h\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010i0\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J&\u0010j\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020k\u0018\u00010C0\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J&\u0010l\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020m\u0018\u00010C0\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J&\u0010n\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020o\u0018\u00010C0\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J \u0010p\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010q0\u00032\b\b\u0001\u00109\u001a\u00020%H§@¢\u0006\u0002\u0010&J\u0016\u0010r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010s0\u0003H§@¢\u0006\u0002\u0010\rJ \u0010t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010u0\u00032\b\b\u0001\u0010v\u001a\u00020%H§@¢\u0006\u0002\u0010&J\u0016\u0010w\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010x0\u0003H§@¢\u0006\u0002\u0010\rJ \u0010y\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010z0\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J \u0010{\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010|0\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J&\u0010}\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020|\u0018\u00010C0\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J \u0010~\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u007f0\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J\u001e\u0010\u0080\u0001\u001a\u0011\u0012\r\u0012\u000b\u0012\u0005\u0012\u00030\u0081\u0001\u0018\u00010C0\u0003H§@¢\u0006\u0002\u0010\rJ\u0017\u0010\u0082\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0003H§@¢\u0006\u0002\u0010\rJ\u0018\u0010\u0083\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u0084\u00010\u0003H§@¢\u0006\u0002\u0010\rJ+\u0010\u0085\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\t\b\u0001\u0010\u0086\u0001\u001a\u00020\u00042\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0003\u0010\u0087\u0001J!\u0010\u0088\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J+\u0010\u0088\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00032\b\b\u0001\u0010\n\u001a\u00020\u00062\b\b\u0001\u0010N\u001a\u00020\u0004H§@¢\u0006\u0002\u0010OJ\u0018\u0010\u0089\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u008a\u00010\u0003H§@¢\u0006\u0002\u0010\rJ\u0017\u0010\u008b\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H§@¢\u0006\u0002\u0010\rJ!\u0010\u008c\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010q0\u00032\b\b\u0001\u00109\u001a\u00020%H§@¢\u0006\u0002\u0010&J\"\u0010\u008d\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u008e\u00010\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J!\u0010\u008f\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J\"\u0010\u0090\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u0091\u00010\u00032\b\b\u0001\u0010v\u001a\u00020%H§@¢\u0006\u0002\u0010&J\u0018\u0010\u0092\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u0093\u00010\u0003H§@¢\u0006\u0002\u0010\rJ)\u0010\u0094\u0001\u001a\u0011\u0012\r\u0012\u000b\u0012\u0005\u0012\u00030\u0095\u0001\u0018\u00010C0\u00032\t\b\u0001\u0010\u0096\u0001\u001a\u00020\u0004H§@¢\u0006\u0002\u0010eJ#\u0010\u0097\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u0098\u00010\u00032\t\b\u0001\u0010\u0099\u0001\u001a\u00020\u0004H§@¢\u0006\u0002\u0010eJ\"\u0010\u009a\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u009b\u00010\u00032\b\b\u0001\u00109\u001a\u00020%H§@¢\u0006\u0002\u0010&J)\u0010\u009c\u0001\u001a\u0011\u0012\r\u0012\u000b\u0012\u0005\u0012\u00030\u009d\u0001\u0018\u00010C0\u00032\t\b\u0001\u0010\u009e\u0001\u001a\u00020%H§@¢\u0006\u0002\u0010&J!\u0010\u009f\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J\"\u0010 \u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010¡\u00010\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J\"\u0010¢\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010£\u00010\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J!\u0010¤\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J!\u0010¥\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J3\u0010¦\u0001\u001a\u0011\u0012\r\u0012\u000b\u0012\u0005\u0012\u00030§\u0001\u0018\u00010C0\u00032\b\b\u0001\u0010I\u001a\u00020\u001d2\t\b\u0001\u0010¨\u0001\u001a\u00020\u0004H§@¢\u0006\u0002\u0010\u001fJ\"\u0010©\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010ª\u00010\u00032\b\b\u0001\u0010I\u001a\u00020\u001dH§@¢\u0006\u0002\u0010:J\"\u0010«\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010¬\u00010\u00032\b\b\u0001\u00109\u001a\u00020\u001dH§@¢\u0006\u0002\u0010:J\u0018\u0010\u00ad\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010®\u00010\u0003H§@¢\u0006\u0002\u0010\rJ/\u0010¯\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010°\u00010\u00032\b\b\u0001\u00103\u001a\u00020%2\n\b\u0003\u00102\u001a\u0004\u0018\u00010%H§@¢\u0006\u0003\u0010±\u0001J\u001e\u0010²\u0001\u001a\u0011\u0012\r\u0012\u000b\u0012\u0005\u0012\u00030³\u0001\u0018\u00010C0\u0003H§@¢\u0006\u0002\u0010\rJ\"\u0010´\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\t\b\u0001\u0010µ\u0001\u001a\u00020%H§@¢\u0006\u0002\u0010&J#\u0010¶\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010·\u00010\u00032\t\b\u0001\u0010¸\u0001\u001a\u00020\u0004H§@¢\u0006\u0002\u0010eJ!\u0010¹\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J\"\u0010º\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010»\u00010\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J\"\u0010¼\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010½\u00010\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J\u0018\u0010¾\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010¿\u00010\u0003H§@¢\u0006\u0002\u0010\rJ\u0018\u0010À\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010Á\u00010\u0003H§@¢\u0006\u0002\u0010\rJ\u0018\u0010Â\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010Ã\u00010\u0003H§@¢\u0006\u0002\u0010\rJ\"\u0010Ä\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00032\t\b\u0001\u0010Å\u0001\u001a\u00020\u0004H§@¢\u0006\u0002\u0010eJ!\u0010Æ\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J\u0018\u0010Ç\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010È\u00010\u0003H§@¢\u0006\u0002\u0010\rJ\"\u0010É\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010Ê\u00010\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J!\u0010Ë\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J\"\u0010Ì\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010Í\u00010\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J#\u0010Î\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010Ï\u00010\u00032\t\b\u0001\u0010µ\u0001\u001a\u00020%H§@¢\u0006\u0002\u0010&J(\u0010Ð\u0001\u001a\u0011\u0012\r\u0012\u000b\u0012\u0005\u0012\u00030Ñ\u0001\u0018\u00010C0\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007JF\u0010Ò\u0001\u001a\u0011\u0012\r\u0012\u000b\u0012\u0005\u0012\u00030Ó\u0001\u0018\u00010C0\u00032\u000b\b\u0001\u0010Ô\u0001\u001a\u0004\u0018\u00010\u00042\u000b\b\u0001\u0010Õ\u0001\u001a\u0004\u0018\u00010\u00042\u000b\b\u0001\u0010\u0099\u0001\u001a\u0004\u0018\u00010%H§@¢\u0006\u0003\u0010Ö\u0001J!\u0010×\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u007f0\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J-\u0010Ø\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\t\b\u0001\u0010\u0086\u0001\u001a\u00020\u00042\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0003\u0010\u0087\u0001J!\u0010Ù\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J$\u0010Ú\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010Û\u00010\u00032\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u0006H§@¢\u0006\u0002\u0010\u0007J$\u0010Ü\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010Û\u00010\u00032\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u0006H§@¢\u0006\u0002\u0010\u0007J)\u0010Ý\u0001\u001a\u0011\u0012\r\u0012\u000b\u0012\u0005\u0012\u00030Þ\u0001\u0018\u00010C0\u00032\t\b\u0001\u0010\u0096\u0001\u001a\u00020\u0004H§@¢\u0006\u0002\u0010eJ\u001e\u0010ß\u0001\u001a\u0011\u0012\r\u0012\u000b\u0012\u0005\u0012\u00030à\u0001\u0018\u00010C0\u0003H§@¢\u0006\u0002\u0010\rJ\u001e\u0010á\u0001\u001a\u0011\u0012\r\u0012\u000b\u0012\u0005\u0012\u00030â\u0001\u0018\u00010C0\u0003H§@¢\u0006\u0002\u0010\rJ\"\u0010ã\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010ä\u00010\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J!\u0010å\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J\u0018\u0010æ\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010ç\u00010\u0003H§@¢\u0006\u0002\u0010\rJ\"\u0010è\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010é\u00010\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J!\u0010ê\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J\"\u0010ë\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010ì\u00010\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J(\u0010í\u0001\u001a\u0011\u0012\r\u0012\u000b\u0012\u0005\u0012\u00030î\u0001\u0018\u00010C0\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J#\u0010ï\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010ð\u00010\u00032\t\b\u0001\u0010\u0099\u0001\u001a\u00020\u0004H§@¢\u0006\u0002\u0010eJ\"\u0010ñ\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010ò\u00010\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J\u0017\u0010ó\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0003H§@¢\u0006\u0002\u0010\rJ\u0018\u0010ô\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010õ\u00010\u0003H§@¢\u0006\u0002\u0010\rJ\"\u0010ö\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010÷\u00010\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J\"\u0010ø\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010ù\u00010\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J\"\u0010ú\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\t\b\u0001\u0010\u0086\u0001\u001a\u00020\u0004H§@¢\u0006\u0002\u0010eJ\u0015\u0010û\u0001\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0003H§@¢\u0006\u0002\u0010\rJ\u001e\u0010ü\u0001\u001a\u0011\u0012\r\u0012\u000b\u0012\u0005\u0012\u00030ý\u0001\u0018\u00010C0\u0003H§@¢\u0006\u0002\u0010\rJ.\u0010þ\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010ÿ\u00010\u00032\t\b\u0001\u0010\u0080\u0002\u001a\u00020%2\t\b\u0001\u0010\u0081\u0002\u001a\u00020%H§@¢\u0006\u0002\u0010]J!\u0010\u0082\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J!\u0010\u0083\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J!\u0010\u0084\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J!\u0010\u0085\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J!\u0010\u0086\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007JN\u0010\u0087\u0002\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020%\u0018\u00010C0\u00032\u0010\b\u0001\u0010\u0088\u0002\u001a\t\u0012\u0005\u0012\u00030\u0089\u00020C2\u001c\b\u0001\u0010\u008a\u0002\u001a\u0015\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b0\u0006¢\u0006\u0003\b\u008c\u00020\u008b\u0002H§@¢\u0006\u0003\u0010\u008d\u0002J/\u0010\u008e\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\n\b\u0001\u0010\u008f\u0002\u001a\u00030\u0089\u00022\t\b\u0001\u0010\u0090\u0002\u001a\u00020\u0006H§@¢\u0006\u0003\u0010\u0091\u0002J!\u0010\u0092\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J!\u0010\u0093\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J#\u0010\u0094\u0002\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u0095\u00020\u00032\t\b\u0001\u0010\u0099\u0001\u001a\u00020\u0004H§@¢\u0006\u0002\u0010eJ\"\u0010\u0096\u0002\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u0097\u00020\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J!\u0010\u0098\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J\"\u0010\u0099\u0002\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u009a\u00020\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J7\u0010\u009b\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010V0\u00032\b\b\u0001\u0010E\u001a\u00020%2\t\b\u0001\u0010\u009c\u0002\u001a\u00020%2\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0003\u0010\u009d\u0002J\"\u0010\u009e\u0002\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u009f\u00020\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J!\u0010 \u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010%0\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J!\u0010¡\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J\u0018\u0010¢\u0002\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010£\u00020\u0003H§@¢\u0006\u0002\u0010\rJ\"\u0010¤\u0002\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010¥\u00020\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J!\u0010¦\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J!\u0010§\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J!\u0010¨\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J\"\u0010©\u0002\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010ª\u00020\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J/\u0010«\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\n\b\u0001\u0010\u008f\u0002\u001a\u00030\u0089\u00022\t\b\u0001\u0010µ\u0001\u001a\u00020%H§@¢\u0006\u0003\u0010¬\u0002J!\u0010\u00ad\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J\"\u0010®\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\t\b\u0001\u0010¯\u0002\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J!\u0010°\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00032\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007¨\u0006²\u0002"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/net/CommonServer;", "", "addRunCalendar", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/BasicBean;", "", "requestModel", "Lokhttp3/RequestBody;", "(Lokhttp3/RequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "applyPhysicalFreeTest", "", "requestBody", "applyPhysicalFreeTestProcessing", "Lcom/zjwh/android_wh_physicalfitness/entity/tice/PhysicalCurrentModel;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "applyReduction", "backReduce", "bindLogin", "Lcom/zjwh/android_wh_physicalfitness/entity/thirdlogin/ThirdLoginBean;", "bindMailAccount", "bindThirdAccount", "bindUserAndRegister", "Lcom/zjwh/android_wh_physicalfitness/entity/database/UserInfo;", "cancelChooseTeacher", "deleteAISportScore", "getAISportConfig", "Lcom/zjwh/android_wh_physicalfitness/entity/ai/AiConfig;", "getAISportScoreInfo", "Lcom/zjwh/android_wh_physicalfitness/entity/ai/SportRecord;", "taskId", "", "scoreDate", "(JLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAISportSelect", "Lcom/zjwh/android_wh_physicalfitness/entity/ai/HomeAiStatus;", "getActivityConfig", "Lcom/zjwh/android_wh_physicalfitness/entity/homepage/ActivityBean;", WebViewActivity.SPORT_TYPE, "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAgreementSign", "getAiExplain", "Lcom/zjwh/android_wh_physicalfitness/entity/ai/SportDongleMovement;", "sportId", "getAiSportDetail", "Lcom/zjwh/android_wh_physicalfitness/entity/ai/SportDetailEntity;", "getAiSportList", "Lcom/zjwh/android_wh_physicalfitness/entity/ai/SportEntity;", "getAiSportPermissions", "getAiSportRecorderList", "Lcom/zjwh/android_wh_physicalfitness/entity/ai/SportRecordPageParent;", "pageSize", "pageNum", "(IIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAiTaskList", "Lcom/zjwh/android_wh_physicalfitness/entity/ai/AiTaskParent;", "getAiUpLoadSportServiceData", "Lcom/zjwh/android_wh_physicalfitness/entity/ai/AISportEntity;", "id", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAlipayGetIdentityInfo", "Lcom/zjwh/android_wh_physicalfitness/entity/run/AlipayIdentityAuthEntity;", "getAlipayUnBind", "getAllSemesterHeadInfo", "Lcom/zjwh/android_wh_physicalfitness/entity/AllSemesterRunInfo;", "getAppealInfo", "Lcom/zjwh/android_wh_physicalfitness/entity/AppealInfoBean;", "getAttendanceList", "", "Lcom/zjwh/android_wh_physicalfitness/entity/SignResModel;", ba.r, "getBindPhone", "getBookingDate", "Lcom/zjwh/android_wh_physicalfitness/entity/tice/TiCeBooking;", "physicalId", "getCampusZoneList", "Lcom/zjwh/android_wh_physicalfitness/entity/database/NearBySchoolBean;", "getCheckInterface", "getCheckVerCode", "headerLogin", "(Lokhttp3/RequestBody;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCodeDialog", "getCompleteUserInfo", "getConfirmPwd", "getCurrentPhysical", "getDeleteUserInfo", "getDueRunFivePoint", "Lcom/zjwh/android_wh_physicalfitness/entity/response/PointAndPrize;", MyKey.ROOM_ID, "(ILokhttp3/RequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getExamInfoPaper", "Lcom/zjwh/android_wh_physicalfitness/entity/exam/ExamBean;", "examId", "examType", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getExamMockRecordList", "Lcom/zjwh/android_wh_physicalfitness/entity/exam/ExamReadySimulateHistoryBean;", "theoryExamId", "getExamPlanConfigList", "Lcom/zjwh/android_wh_physicalfitness/entity/exam/ExamListBean;", "getExamPlanConfigTime", "Lcom/zjwh/android_wh_physicalfitness/entity/exam/ExamModuleBean;", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFeedBackRun", "getFileEndPoint", "getGeoFenceForRun", "Lcom/zjwh/android_wh_physicalfitness/entity/GeoFenceBean2;", "getGiftList", "Lcom/zjwh/android_wh_physicalfitness/entity/PrizeListBean;", "getGradeClass", "Lcom/zjwh/android_wh_physicalfitness/entity/mine/ClassBean;", "getHisPhysical", "Lcom/zjwh/android_wh_physicalfitness/entity/DianaReportEntity;", "getHisPhysicalDetail", "Lcom/zjwh/android_wh_physicalfitness/entity/MachineDetailEntity;", "getHomePage", "Lcom/zjwh/android_wh_physicalfitness/entity/HomePageInfo;", "getHomePageHeadInfo", "Lcom/zjwh/android_wh_physicalfitness/entity/HomePageHeadInfoBean;", "uid", "getHomeRemind", "Lcom/zjwh/android_wh_physicalfitness/entity/homepage/HomeRemind;", "getIndoorCheckRecord", "Lcom/zjwh/android_wh_physicalfitness/entity/sport/ExercisePunchBean;", "getIndoorDetail", "Lcom/zjwh/android_wh_physicalfitness/entity/sport/ExerciseRecordBean;", "getIndoorRecordList", "getIndoorRunPolicy", "Lcom/zjwh/android_wh_physicalfitness/entity/RandomConfigBean;", "getIndoorVideoList", "Lcom/zjwh/android_wh_physicalfitness/entity/VideoListBean;", "getIsShowQRCode", "getIsSwitchSchool", "Lcom/zjwh/android_wh_physicalfitness/entity/mine/ChangeCampusBean;", "getKeepKnowVerify", "url", "(Ljava/lang/String;Lokhttp3/RequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLogin", "getLoginPre", "Lcom/zjwh/android_wh_physicalfitness/entity/LoginPreEntity;", "getLogout", "getMachineDetail", "getMachineList", "Lcom/zjwh/android_wh_physicalfitness/entity/MachineListBean;", "getMailCode", "getMeBaseUserInfo", "Lcom/zjwh/android_wh_physicalfitness/entity/mine/BaseUserInfoEntity;", "getMineList", "Lcom/zjwh/android_wh_physicalfitness/entity/mine/UserModuleTypeEntity;", "getMyCampusList", "Lcom/zjwh/android_wh_physicalfitness/entity/MyCampusBean;", "unid", "getMyClass", "Lcom/zjwh/android_wh_physicalfitness/entity/ClassInfoBean;", "sid", "getNoticeDetail", "Lcom/zjwh/android_wh_physicalfitness/entity/NoticeDetailBean;", "getNoticeList", "Lcom/zjwh/android_wh_physicalfitness/entity/NoticeListBean;", "isTop", "getObsTemporaryUrl", "getOneRecord", "Lcom/zjwh/android_wh_physicalfitness/entity/sport/RunHistoryDetailBean;", "getOpenRunModes", "Lcom/zjwh/android_wh_physicalfitness/entity/homepage/RunModeModel;", "getPhysicalBookingCancel", "getPhysicalBookingClick", "getPhysicalBookingItem", "Lcom/zjwh/android_wh_physicalfitness/entity/tice/TiCeRoot;", "date", "getPhysicalBookingStudent", "Lcom/zjwh/android_wh_physicalfitness/entity/tice/TiCeBookedList;", "getPhysicalFreeTestDetail", "Lcom/zjwh/android_wh_physicalfitness/entity/reduction/PhysicalFreeTestApplyDetailModel;", "getPhysicalFreeTestList", "Lcom/zjwh/android_wh_physicalfitness/entity/reduction/PhysicalFreeTestApplyList;", "getPhysicalList", "Lcom/zjwh/android_wh_physicalfitness/entity/tice/TiCeList;", "(ILjava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPhysicalNotice", "Lcom/zjwh/android_wh_physicalfitness/entity/SportHomeNoticeBean;", "getPhysicalNoticeClick", "type", "getQueryCertifyResultApi", "Lcom/zjwh/android_wh_physicalfitness/entity/run/CertifyResultModel;", Constant.MAP_KEY_UUID, "getRebackCampusId", "getReduceDetail", "Lcom/zjwh/android_wh_physicalfitness/entity/reduction/ReductionDetail;", "getReduceList", "Lcom/zjwh/android_wh_physicalfitness/entity/reduction/CommitRecorderList;", "getReductionBtnStatus", "Lcom/zjwh/android_wh_physicalfitness/entity/reduction/ReduceBtnStatus;", "getReductionSemesterPreview", "Lcom/zjwh/android_wh_physicalfitness/entity/reduction/ReductionApplyEntity;", "getRefreshRecord", "Lcom/zjwh/android_wh_physicalfitness/entity/mine/SemesterRunRecordBean;", "getRegisterConfig", "source", "getResetPsw", "getRollCallClassList", "Lcom/zjwh/android_wh_physicalfitness/entity/rollcall/RollCallClassInfoBean;", "getRollCallDiligentList", "Lcom/zjwh/android_wh_physicalfitness/entity/rollcall/RollCallRankInfoBean;", "getRollCallStuAttendanct", "getRunCompleteInfo", "Lcom/zjwh/android_wh_physicalfitness/entity/sport/RunCompleteInfoBean;", "getRunDataIndex", "Lcom/zjwh/android_wh_physicalfitness/entity/homepage/HomeDataIndexBean;", "getRunHistory", "Lcom/zjwh/android_wh_physicalfitness/entity/sport/RunHistoryBean;", "getRunHistoryConfig", "Lcom/zjwh/android_wh_physicalfitness/entity/config/RunHistoryConfig;", "startTime", br.f.h, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRunPolicy", "getRunPv", "getSaveAttendance", "getSaveRecord", "Lcom/zjwh/android_wh_physicalfitness/entity/GetDrawChanceBean;", "getSaveSportRecord", "getSchoolCampus", "Lcom/zjwh/android_wh_physicalfitness/entity/MyDepartBean;", "getSchoolList", "Lcom/zjwh/android_wh_physicalfitness/entity/School;", "getSchoolsAndSeme", "Lcom/zjwh/android_wh_physicalfitness/entity/SchoolsAndSemeBean;", "getSemesterInfo", "Lcom/zjwh/android_wh_physicalfitness/entity/sport/SemesterInfoModelV2;", "getSendCode", "getSignInIndexInfo", "Lcom/zjwh/android_wh_physicalfitness/entity/SignInIndexInfoBean;", "getSignInIndexSignIn", "Lcom/zjwh/android_wh_physicalfitness/entity/BSignBean;", "getSignInIndexSignOut", "getSignInIndexUpload", "Lcom/zjwh/android_wh_physicalfitness/entity/SignInIndexUploadEntity;", "getSignInRecordList", "Lcom/zjwh/android_wh_physicalfitness/entity/AttendanceListBean;", "getSignInRecordTab", "Lcom/zjwh/android_wh_physicalfitness/entity/BluetoothTabBean;", "getSingleSemesterHeadInfo", "Lcom/zjwh/android_wh_physicalfitness/entity/SingleSemesterRunInfo;", "getSplashUserInfo", "getStudentClass", "Lcom/zjwh/android_wh_physicalfitness/entity/TeaClassResModel;", "getStudentList", "Lcom/zjwh/android_wh_physicalfitness/entity/mine/StudentBean;", "getSubmitAppeal", "Lcom/zjwh/android_wh_physicalfitness/entity/AppealResultBean;", "getSystemMessage", "getSystemTime", "getTeachPlanClassList", "Lcom/zjwh/android_wh_physicalfitness/entity/mine/teachplan/TeachPlanClassBean;", "getTeachPlanDetail", "Lcom/zjwh/android_wh_physicalfitness/entity/mine/teachplan/TeachPlanDetailBean;", ba.D, "classIndex", "getUpdateCampus", "getUpdateClass", "getUpdateDepart", "getUpdateMyPhone", "getUploadBlueToothMsg", "getUploadFile", "files", "Lokhttp3/MultipartBody$Part;", "map", "", "Lkotlin/jvm/JvmSuppressWildcards;", "(Ljava/util/List;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUploadImage", "filePart", "uploadImageType", "(Lokhttp3/MultipartBody$Part;Lokhttp3/RequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUploadObsError", "getUploadSing", "getUserScore", "Lcom/zjwh/android_wh_physicalfitness/entity/mine/NoticeSemesterBean;", "getVipPay", "Lcom/zjwh/android_wh_physicalfitness/entity/pay/VipPayEntity;", "getVisitorUserinfo", "queryRunGoals", "Lcom/zjwh/android_wh_physicalfitness/entity/run/RunGoalsQueryResModel;", "requestFivePoint", "distance", "(IILokhttp3/RequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runCheatingDetails", "Lcom/zjwh/android_wh_physicalfitness/entity/AntCheatingDetailsEntity;", "saveRunGoals", "unBindThird", "upDateAiCertificate", "Lcom/zjwh/android_wh_physicalfitness/entity/ai/CertificateEntity;", "upLoadAiSportData", "Lcom/zjwh/android_wh_physicalfitness/entity/ai/SportUploadRecordEntity;", "upLoadAiSportDataUrl", "upLoadExamAnswer", "updateUserInfo", "uploadFaceImage", "Lcom/zjwh/android_wh_physicalfitness/baiduFace/enetiy/FaceResultBean;", "uploadHeadImg", "(Lokhttp3/MultipartBody$Part;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uploadStudentClass", "verifyGeeTest4", TtmlNode.TAG_BODY, "withdrawPhysicalFreeTest", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public interface CommonServer {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @NotNull
    public static final String DueRunFivePoint = "/api/v560/";

    @NotNull
    public static final String FivePoint3 = "/api/v560/get/";

    @NotNull
    public static final String GetEndPoint = "/api/v560/get/destinationRun/points";

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/net/CommonServer$Companion;", "", "()V", "DueRunFivePoint", "", "FivePoint3", "GetEndPoint", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        public static final String DueRunFivePoint = "/api/v560/";

        @NotNull
        public static final String FivePoint3 = "/api/v560/get/";

        @NotNull
        public static final String GetEndPoint = "/api/v560/get/destinationRun/points";

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ Object getPhysicalList$default(CommonServer commonServer, int i, Integer num, Continuation continuation, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPhysicalList");
            }
            if ((i2 & 2) != 0) {
                num = 20;
            }
            return commonServer.getPhysicalList(i, num, continuation);
        }
    }

    @POST("api/v70100/run/calendar/add")
    @Nullable
    Object addRunCalendar(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<String>> continuation);

    @POST("api/physical/freetest/apply")
    @Nullable
    Object applyPhysicalFreeTest(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<Boolean>> continuation);

    @POST("api/physical/freetest/applyProcessing")
    @Nullable
    Object applyPhysicalFreeTestProcessing(@NotNull Continuation<? super BasicBean<PhysicalCurrentModel>> continuation);

    @POST("api/v1/sportReduce/apply")
    @Nullable
    Object applyReduction(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<String>> continuation);

    @POST("api/v1/sportReduce/back")
    @Nullable
    Object backReduce(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<String>> continuation);

    @POST("api/v660/thirdparty/login")
    @Nullable
    Object bindLogin(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<ThirdLoginBean>> continuation);

    @POST("api/v47/email/sendCode")
    @Nullable
    Object bindMailAccount(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<String>> continuation);

    @POST("api/v47/thirdparty/auth/bind")
    @Nullable
    Object bindThirdAccount(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<String>> continuation);

    @POST("api/v640/thirdparty/bindUserRegister")
    @Nullable
    Object bindUserAndRegister(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<UserInfo>> continuation);

    @POST("api/v43/student/cancel/class")
    @Nullable
    Object cancelChooseTeacher(@NotNull Continuation<? super BasicBean<String>> continuation);

    @POST("api/sport/ai/record/del")
    @Nullable
    Object deleteAISportScore(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<String>> continuation);

    @POST("api/v1/sport/ai/config")
    @Nullable
    Object getAISportConfig(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<AiConfig>> continuation);

    @GET("api/v1/ai/sport/score/info")
    @Nullable
    Object getAISportScoreInfo(@Query("taskId") long j, @NotNull @Query("scoreDate") String str, @NotNull Continuation<? super BasicBean<SportRecord>> continuation);

    @GET("api/v592/sport/ai/aiTask")
    @Nullable
    Object getAISportSelect(@NotNull Continuation<? super BasicBean<HomeAiStatus>> continuation);

    @GET("api/v53/activity/rundetail/config")
    @Nullable
    Object getActivityConfig(@Query("sportType") int i, @NotNull Continuation<? super BasicBean<ActivityBean>> continuation);

    @POST("api/v40/agreementSign")
    @Nullable
    Object getAgreementSign(@NotNull Continuation<? super BasicBean<String>> continuation);

    @GET("api/v1/ai/sport/start/info")
    @Nullable
    Object getAiExplain(@Query("sportId") int i, @NotNull Continuation<? super BasicBean<SportDongleMovement>> continuation);

    @GET("api/v1/sport/ai/info")
    @Nullable
    Object getAiSportDetail(@Query("id") int i, @NotNull Continuation<? super BasicBean<SportDetailEntity>> continuation);

    @GET("api/v1/sport/ai/list")
    @Nullable
    Object getAiSportList(@NotNull Continuation<? super BasicBean<SportEntity>> continuation);

    @GET("api/v1/ai/sport/video/auth")
    @Nullable
    Object getAiSportPermissions(@Query("sportId") int i, @NotNull Continuation<? super BasicBean<Integer>> continuation);

    @GET("api/v66/sport/ai/record/infos")
    @Nullable
    Object getAiSportRecorderList(@Query("sportId") int i, @Query("pageSize") int i2, @Query("pageNum") int i3, @NotNull Continuation<? super BasicBean<SportRecordPageParent>> continuation);

    @POST("api/v592/sport/ai/aiTask/list")
    @Nullable
    Object getAiTaskList(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<AiTaskParent>> continuation);

    @GET("api/v66/sport/ai/record/info")
    @Nullable
    Object getAiUpLoadSportServiceData(@Query("id") long j, @NotNull Continuation<? super BasicBean<AISportEntity>> continuation);

    @GET("api/alipay/v70260/getIdentityInfo")
    @Nullable
    Object getAlipayGetIdentityInfo(@NotNull Continuation<? super BasicBean<AlipayIdentityAuthEntity>> continuation);

    @POST("api/alipay/v70240/unbindCertify")
    @Nullable
    Object getAlipayUnBind(@NotNull Continuation<? super BasicBean<Boolean>> continuation);

    @POST("api/v37/runnings/recordssummary/all")
    @Nullable
    Object getAllSemesterHeadInfo(@NotNull Continuation<? super BasicBean<AllSemesterRunInfo>> continuation);

    @POST("api/v8/runnings/appeal/info")
    @Nullable
    Object getAppealInfo(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<AppealInfoBean>> continuation);

    @GET("api/v4/{cid}/get/today/attendance")
    @Nullable
    Object getAttendanceList(@Path("cid") int i, @NotNull Continuation<? super BasicBean<List<SignResModel>>> continuation);

    @POST("api/v1/user/bindphone")
    @Nullable
    Object getBindPhone(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<String>> continuation);

    @GET("api/v1/physicaltest/physicalBook")
    @Nullable
    Object getBookingDate(@Query("physicalId") long j, @NotNull Continuation<? super BasicBean<TiCeBooking>> continuation);

    @POST("api/v560/running/campusZoneList")
    @Nullable
    Object getCampusZoneList(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<List<NearBySchoolBean>>> continuation);

    @POST("api/v55/university/campusid")
    @Nullable
    Object getCheckInterface(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<UserInfo>> continuation);

    @POST("api/v41/users")
    @Nullable
    Object getCheckVerCode(@Body @NotNull RequestBody requestBody, @Header("Authorization") @NotNull String str, @NotNull Continuation<? super BasicBean<UserInfo>> continuation);

    @POST("api/v41/users")
    @Nullable
    Object getCheckVerCode(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<UserInfo>> continuation);

    @POST("api/v65/security/checkGeeUse")
    @Nullable
    Object getCodeDialog(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<Boolean>> continuation);

    @POST("api/v590/complete/all/userinfo")
    @Nullable
    Object getCompleteUserInfo(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<String>> continuation);

    @POST("api/v19/user/confirmpwd")
    @Nullable
    Object getConfirmPwd(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<String>> continuation);

    @POST("/api/v70210/currentPhysical")
    @Nullable
    Object getCurrentPhysical(@NotNull Continuation<? super BasicBean<PhysicalCurrentModel>> continuation);

    @POST("api/v61300/user/userLogout")
    @Nullable
    Object getDeleteUserInfo(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<String>> continuation);

    @POST("api/v560/{roomId}/get/five/points")
    @Nullable
    Object getDueRunFivePoint(@Path("roomId") int i, @Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<PointAndPrize>> continuation);

    @GET("api/v630/exam/info/paper")
    @Nullable
    Object getExamInfoPaper(@Query("examId") int i, @Query("examType") int i2, @NotNull Continuation<? super BasicBean<ExamBean>> continuation);

    @GET("api/v54/exam/result/mock/list")
    @Nullable
    Object getExamMockRecordList(@Query("theoryExamId") int i, @NotNull Continuation<? super BasicBean<List<ExamReadySimulateHistoryBean>>> continuation);

    @GET("api/v54/exam/planconfig/list")
    @Nullable
    Object getExamPlanConfigList(@NotNull Continuation<? super BasicBean<ExamListBean>> continuation);

    @GET("api/v54/exam/planconfig/time")
    @Nullable
    Object getExamPlanConfigTime(@NotNull @Query("theoryExamId") String str, @NotNull Continuation<? super BasicBean<ExamModuleBean>> continuation);

    @POST("api/v36/feedback/run")
    @Nullable
    Object getFeedBackRun(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<String>> continuation);

    @POST("api/v560/get/destinationRun/points")
    @Nullable
    Object getFileEndPoint(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<PointAndPrize>> continuation);

    @POST("api/v1/getGeoFenceForRun")
    @Nullable
    Object getGeoFenceForRun(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<GeoFenceBean2>> continuation);

    @POST("api/v45/get/prize/list")
    @Nullable
    Object getGiftList(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<List<PrizeListBean>>> continuation);

    @POST("api/v23/university/getgradeclass")
    @Nullable
    Object getGradeClass(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<List<ClassBean>>> continuation);

    @POST("api/v1/physical/physicalReport/list")
    @Nullable
    Object getHisPhysical(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<List<DianaReportEntity>>> continuation);

    @GET("api/v1/physical/physicalReport/detail")
    @Nullable
    Object getHisPhysicalDetail(@Query("recordId") int i, @NotNull Continuation<? super BasicBean<MachineDetailEntity>> continuation);

    @POST("api/v77/home/page")
    @Nullable
    Object getHomePage(@NotNull Continuation<? super BasicBean<HomePageInfo>> continuation);

    @GET("api/v70/user/homePageHead")
    @Nullable
    Object getHomePageHeadInfo(@Query("uid") int i, @NotNull Continuation<? super BasicBean<HomePageHeadInfoBean>> continuation);

    @GET("api/v592/home/remind")
    @Nullable
    Object getHomeRemind(@NotNull Continuation<? super BasicBean<HomeRemind>> continuation);

    @POST("api/v53/runnings/indoor/checkRecord")
    @Nullable
    Object getIndoorCheckRecord(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<ExercisePunchBean>> continuation);

    @POST("api/v74/runnings/indoor/detail")
    @Nullable
    Object getIndoorDetail(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<ExerciseRecordBean>> continuation);

    @POST("api/v74/runnings/indoor/findForPage")
    @Nullable
    Object getIndoorRecordList(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<List<ExerciseRecordBean>>> continuation);

    @POST("api/v59/indoorRunModePolicy")
    @Nullable
    Object getIndoorRunPolicy(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<RandomConfigBean>> continuation);

    @POST("api/v41/runnings/indoor/video")
    @Nullable
    Object getIndoorVideoList(@NotNull Continuation<? super BasicBean<List<VideoListBean>>> continuation);

    @GET("api/v66/physicaltest/getAllowPhysicalCode")
    @Nullable
    Object getIsShowQRCode(@NotNull Continuation<? super BasicBean<Boolean>> continuation);

    @GET("api/v70103/university/getUserInformation")
    @Nullable
    Object getIsSwitchSchool(@NotNull Continuation<? super BasicBean<ChangeCampusBean>> continuation);

    @POST
    @Nullable
    Object getKeepKnowVerify(@Url @NotNull String str, @Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<String>> continuation);

    @POST("api/v70100/login")
    @Nullable
    Object getLogin(@Body @NotNull RequestBody requestBody, @Header("Authorization") @NotNull String str, @NotNull Continuation<? super BasicBean<UserInfo>> continuation);

    @POST("api/v70100/login")
    @Nullable
    Object getLogin(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<UserInfo>> continuation);

    @POST("api/config/preLogin")
    @Nullable
    Object getLoginPre(@NotNull Continuation<? super BasicBean<LoginPreEntity>> continuation);

    @POST("api/v6/user/logout")
    @Nullable
    Object getLogout(@NotNull Continuation<? super BasicBean<String>> continuation);

    @POST("api/v1/physical/diana/detail")
    @Nullable
    Object getMachineDetail(@Query("id") int i, @NotNull Continuation<? super BasicBean<MachineDetailEntity>> continuation);

    @POST("api/v1/physical/diana/report")
    @Nullable
    Object getMachineList(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<MachineListBean>> continuation);

    @POST("api/v47/email/sendCode")
    @Nullable
    Object getMailCode(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<String>> continuation);

    @GET("api/v76/user/homePageBaseUserInfo")
    @Nullable
    Object getMeBaseUserInfo(@Query("uid") int i, @NotNull Continuation<? super BasicBean<BaseUserInfoEntity>> continuation);

    @POST("api/v650/module")
    @Nullable
    Object getMineList(@NotNull Continuation<? super BasicBean<UserModuleTypeEntity>> continuation);

    @GET("api/v61101/campus/zonelist")
    @Nullable
    Object getMyCampusList(@NotNull @Query("unid") String str, @NotNull Continuation<? super BasicBean<List<MyCampusBean>>> continuation);

    @GET("api/v18/teacher/get/class")
    @Nullable
    Object getMyClass(@NotNull @Query("sid") String str, @NotNull Continuation<? super BasicBean<ClassInfoBean>> continuation);

    @GET("api/v630/announcement/detail")
    @Nullable
    Object getNoticeDetail(@Query("id") int i, @NotNull Continuation<? super BasicBean<NoticeDetailBean>> continuation);

    @GET("api/v630/announcement/list")
    @Nullable
    Object getNoticeList(@Query("isTop") int i, @NotNull Continuation<? super BasicBean<List<NoticeListBean>>> continuation);

    @POST("api/obs/temporary/url")
    @Nullable
    Object getObsTemporaryUrl(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<String>> continuation);

    @POST("api/v70260/runnings/get_one_record")
    @Nullable
    Object getOneRecord(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<RunHistoryDetailBean>> continuation);

    @POST("api/v14/home/openRunModes")
    @Nullable
    Object getOpenRunModes(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<RunModeModel>> continuation);

    @POST("api/v67/physical/cancelReservation")
    @Nullable
    Object getPhysicalBookingCancel(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<String>> continuation);

    @POST("api/v67/physical/reservation")
    @Nullable
    Object getPhysicalBookingClick(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<String>> continuation);

    @GET("api/v1/physicaltest/physicalBookItem")
    @Nullable
    Object getPhysicalBookingItem(@Query("physicalId") long j, @NotNull @Query("date") String str, @NotNull Continuation<? super BasicBean<List<TiCeRoot>>> continuation);

    @GET("api/v1/physicaltest/studentPhysicalBook")
    @Nullable
    Object getPhysicalBookingStudent(@Query("physicalId") long j, @NotNull Continuation<? super BasicBean<TiCeBookedList>> continuation);

    @GET("api/physical/freetest/detail")
    @Nullable
    Object getPhysicalFreeTestDetail(@Query("id") long j, @NotNull Continuation<? super BasicBean<PhysicalFreeTestApplyDetailModel>> continuation);

    @GET("api/physical/freetest/list")
    @Nullable
    Object getPhysicalFreeTestList(@NotNull Continuation<? super BasicBean<PhysicalFreeTestApplyList>> continuation);

    @GET("api/v1/physicaltest/getPhysicalList")
    @Nullable
    Object getPhysicalList(@Query("pageNum") int i, @Nullable @Query("pageSize") Integer num, @NotNull Continuation<? super BasicBean<TiCeList>> continuation);

    @GET("api/v70101/physicaltest/physicalResultInform")
    @Nullable
    Object getPhysicalNotice(@NotNull Continuation<? super BasicBean<List<SportHomeNoticeBean>>> continuation);

    @GET("api/v70101/physicaltest/physicalResultInform/click")
    @Nullable
    Object getPhysicalNoticeClick(@Query("type") int i, @NotNull Continuation<? super BasicBean<String>> continuation);

    @GET("api/alipay/v70240/queryCertifyResult")
    @Nullable
    Object getQueryCertifyResultApi(@NotNull @Query("uuid") String str, @NotNull Continuation<? super BasicBean<CertifyResultModel>> continuation);

    @POST("api/v19/user/retrievecampusid")
    @Nullable
    Object getRebackCampusId(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<String>> continuation);

    @POST("api/v692/sportReduce/detail")
    @Nullable
    Object getReduceDetail(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<ReductionDetail>> continuation);

    @POST("api/v1/sportReduce/list")
    @Nullable
    Object getReduceList(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<CommitRecorderList>> continuation);

    @POST("api/v1/sportReduce/status")
    @Nullable
    Object getReductionBtnStatus(@NotNull Continuation<? super BasicBean<ReduceBtnStatus>> continuation);

    @POST("api/v692/sportReduce/goalAndReduced")
    @Nullable
    Object getReductionSemesterPreview(@NotNull Continuation<? super BasicBean<ReductionApplyEntity>> continuation);

    @GET("api/v68/runnings/refreshRecord")
    @Nullable
    Object getRefreshRecord(@NotNull Continuation<? super BasicBean<SemesterRunRecordBean>> continuation);

    @GET("api/v1/user/register/config")
    @Nullable
    Object getRegisterConfig(@NotNull @Query("source") String str, @NotNull Continuation<? super BasicBean<Boolean>> continuation);

    @POST("api/v690/users/reset/pass")
    @Nullable
    Object getResetPsw(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<String>> continuation);

    @POST("api/v26/rollcall/classlist")
    @Nullable
    Object getRollCallClassList(@NotNull Continuation<? super BasicBean<RollCallClassInfoBean>> continuation);

    @POST("api/v26/rollcall/diligentlist")
    @Nullable
    Object getRollCallDiligentList(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<RollCallRankInfoBean>> continuation);

    @POST("api/v26/rollcall/stuattendace")
    @Nullable
    Object getRollCallStuAttendanct(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<String>> continuation);

    @POST("api/v44/runnings/personalSemesterCompleted")
    @Nullable
    Object getRunCompleteInfo(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<RunCompleteInfoBean>> continuation);

    @GET("api/v70100/run/data/index")
    @Nullable
    Object getRunDataIndex(@Query("type") int i, @NotNull Continuation<? super BasicBean<HomeDataIndexBean>> continuation);

    @POST("api/v70230/runnings/records")
    @Nullable
    Object getRunHistory(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<List<RunHistoryBean>>> continuation);

    @GET("api/v70100/run/getHistoryConfig")
    @Nullable
    Object getRunHistoryConfig(@Nullable @Query("startTime") String str, @Nullable @Query("endTime") String str2, @Nullable @Query("sid") Integer num, @NotNull Continuation<? super BasicBean<List<RunHistoryConfig>>> continuation);

    @POST("api/v70103/runModePolicy")
    @Nullable
    Object getRunPolicy(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<RandomConfigBean>> continuation);

    @POST
    @Nullable
    Object getRunPv(@Url @NotNull String str, @Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<String>> continuation);

    @POST("api/v4/save/attendance")
    @Nullable
    Object getSaveAttendance(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<String>> continuation);

    @POST("api/v68/indoor/save/record")
    @Nullable
    Object getSaveRecord(@Body @Nullable RequestBody requestBody, @NotNull Continuation<? super BasicBean<GetDrawChanceBean>> continuation);

    @POST("api/v70260/runnings/save/record")
    @Nullable
    Object getSaveSportRecord(@Body @Nullable RequestBody requestBody, @NotNull Continuation<? super BasicBean<GetDrawChanceBean>> continuation);

    @GET("api/v23/university/get/department")
    @Nullable
    Object getSchoolCampus(@NotNull @Query("unid") String str, @NotNull Continuation<? super BasicBean<List<MyDepartBean>>> continuation);

    @POST("api/v3/university/get/list")
    @Nullable
    Object getSchoolList(@NotNull Continuation<? super BasicBean<List<School>>> continuation);

    @GET("api/v18/teacher/schoolsemester")
    @Nullable
    Object getSchoolsAndSeme(@NotNull Continuation<? super BasicBean<List<SchoolsAndSemeBean>>> continuation);

    @POST("api/v41/running/getPersonalSemesterInfo")
    @Nullable
    Object getSemesterInfo(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<SemesterInfoModelV2>> continuation);

    @POST("api/v75/users/check/code")
    @Nullable
    Object getSendCode(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<String>> continuation);

    @GET("api/v26/signin/index/info")
    @Nullable
    Object getSignInIndexInfo(@NotNull Continuation<? super BasicBean<SignInIndexInfoBean>> continuation);

    @POST("api/v20/signin/index/signin")
    @Nullable
    Object getSignInIndexSignIn(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<BSignBean>> continuation);

    @POST("api/v20/signin/index/signout")
    @Nullable
    Object getSignInIndexSignOut(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<String>> continuation);

    @POST("api/v20/signin/index/upload")
    @Nullable
    Object getSignInIndexUpload(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<SignInIndexUploadEntity>> continuation);

    @POST("api/v20/signin/record/list")
    @Nullable
    Object getSignInRecordList(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<List<AttendanceListBean>>> continuation);

    @GET("api/v20/signin/record/tab")
    @Nullable
    Object getSignInRecordTab(@NotNull @Query("sid") String str, @NotNull Continuation<? super BasicBean<BluetoothTabBean>> continuation);

    @POST("api/v55/runnings/recordssummary/semester")
    @Nullable
    Object getSingleSemesterHeadInfo(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<SingleSemesterRunInfo>> continuation);

    @GET("api/v70100/user/info")
    @Nullable
    Object getSplashUserInfo(@NotNull Continuation<? super BasicBean<UserInfo>> continuation);

    @GET("api/v69/student/get/class")
    @Nullable
    Object getStudentClass(@NotNull Continuation<? super BasicBean<TeaClassResModel>> continuation);

    @POST("api/v43/teacher/get/student")
    @Nullable
    Object getStudentList(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<StudentBean>> continuation);

    @POST("api/v70106/runnings/appeal/submit")
    @Nullable
    Object getSubmitAppeal(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<AppealResultBean>> continuation);

    @GET
    @Nullable
    Object getSystemMessage(@Url @NotNull String str, @NotNull Continuation<? super BasicBean<String>> continuation);

    @GET("api/v3/getserver/gmttime")
    @Nullable
    Object getSystemTime(@NotNull Continuation<? super BasicBean<Long>> continuation);

    @GET("api/v48/peclass/getClassList")
    @Nullable
    Object getTeachPlanClassList(@NotNull Continuation<? super BasicBean<List<TeachPlanClassBean>>> continuation);

    @GET("api/v48/peclass/getProgramDetail")
    @Nullable
    Object getTeachPlanDetail(@Query("cid") int i, @Query("classIndex") int i2, @NotNull Continuation<? super BasicBean<TeachPlanDetailBean>> continuation);

    @POST("api/v61101/user/updatezone")
    @Nullable
    Object getUpdateCampus(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<String>> continuation);

    @POST("api/v23/gradeclass/updateclass")
    @Nullable
    Object getUpdateClass(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<String>> continuation);

    @POST("api/v19/user/updatedepartment")
    @Nullable
    Object getUpdateDepart(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<String>> continuation);

    @POST("api/v73/user/updatephone")
    @Nullable
    Object getUpdateMyPhone(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<String>> continuation);

    @POST("api/v37/run/bluetooth")
    @Nullable
    Object getUploadBlueToothMsg(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<String>> continuation);

    @POST("api/v27/file/upload")
    @Nullable
    @Multipart
    Object getUploadFile(@NotNull @Part List<MultipartBody.Part> list, @NotNull @PartMap Map<String, RequestBody> map, @NotNull Continuation<? super BasicBean<List<Integer>>> continuation);

    @POST("api/v7/image/upload")
    @Nullable
    @Multipart
    Object getUploadImage(@NotNull @Part MultipartBody.Part part, @NotNull @Part("uploadImageType") RequestBody requestBody, @NotNull Continuation<? super BasicBean<String>> continuation);

    @POST("api/v1/obs/error")
    @Nullable
    Object getUploadObsError(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<String>> continuation);

    @POST("api/runnings/upload/originalSign")
    @Nullable
    Object getUploadSing(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<String>> continuation);

    @GET("api/v1/runnings/getUserScore")
    @Nullable
    Object getUserScore(@NotNull @Query("sid") String str, @NotNull Continuation<? super BasicBean<NoticeSemesterBean>> continuation);

    @POST("api/pay/v70250/app")
    @Nullable
    Object getVipPay(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<VipPayEntity>> continuation);

    @POST("api/v1/complete/visitor/userinfo")
    @Nullable
    Object getVisitorUserinfo(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<String>> continuation);

    @POST("api/run/goals/v70260/query")
    @Nullable
    Object queryRunGoals(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<RunGoalsQueryResModel>> continuation);

    @POST("/api/v560/get/{key}/distance/{distance}")
    @Nullable
    Object requestFivePoint(@Path("key") int i, @Path("distance") int i2, @Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<PointAndPrize>> continuation);

    @POST("api/v670/runnings/hardware/antCheating/details")
    @Nullable
    Object runCheatingDetails(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<AntCheatingDetailsEntity>> continuation);

    @POST("api/run/goals/v70250/save")
    @Nullable
    Object saveRunGoals(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<Integer>> continuation);

    @POST("api/v47/thirdparty/auth/unbind")
    @Nullable
    Object unBindThird(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<String>> continuation);

    @GET("api/sport/ai/file/authorize")
    @Nullable
    Object upDateAiCertificate(@NotNull Continuation<? super BasicBean<CertificateEntity>> continuation);

    @POST("api/v65/sport/ai/record/upload")
    @Nullable
    Object upLoadAiSportData(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<SportUploadRecordEntity>> continuation);

    @POST("api/v1/sport/ai/record/uploadUrl")
    @Nullable
    Object upLoadAiSportDataUrl(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<String>> continuation);

    @POST("api/v54/exam/result/student/upload")
    @Nullable
    Object upLoadExamAnswer(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<String>> continuation);

    @POST("api/v74/update/all/userinfo")
    @Nullable
    Object updateUserInfo(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<String>> continuation);

    @POST("api/v70103/user/face/upload")
    @Nullable
    Object uploadFaceImage(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<FaceResultBean>> continuation);

    @POST("api/v4/upload/image/{type}")
    @Nullable
    @Multipart
    Object uploadHeadImg(@NotNull @Part MultipartBody.Part part, @Path("type") int i, @NotNull Continuation<? super BasicBean<String>> continuation);

    @POST("api/v67/student/choose/class")
    @Nullable
    Object uploadStudentClass(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<String>> continuation);

    @POST("api/v70270/security/geevalidate")
    @Nullable
    Object verifyGeeTest4(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<String>> continuation);

    @POST("api/physical/freetest/withdraw")
    @Nullable
    Object withdrawPhysicalFreeTest(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<Boolean>> continuation);
}
