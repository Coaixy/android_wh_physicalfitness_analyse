package com.zjwh.android_wh_physicalfitness.net;

import com.google.gson.JsonObject;
import com.zjwh.android_wh_physicalfitness.baiduFace.enetiy.BaiDuToken;
import com.zjwh.android_wh_physicalfitness.baiduFace.enetiy.BodyDetect;
import com.zjwh.android_wh_physicalfitness.baiduFace.enetiy.FaceEntity;
import com.zjwh.android_wh_physicalfitness.entity.AppVersion;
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
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.BasicBean;
import com.zjwh.android_wh_physicalfitness.model.RunCalendarDetailModel;
import com.zjwh.android_wh_physicalfitness.model.RunCalendarModel;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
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
import retrofit2.http.Headers;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.Part;
import retrofit2.http.PartMap;
import retrofit2.http.Query;
import retrofit2.http.QueryMap;
import retrofit2.http.Url;

@Metadata(d1 = {"\u0000ø\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J \u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J \u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J \u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J \u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J\u0016\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0003H§@¢\u0006\u0002\u0010\u000eJ\u001c\u0010\u000f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00100\u0003H§@¢\u0006\u0002\u0010\u000eJ \u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J,\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u00032\b\b\u0001\u0010\u0015\u001a\u00020\u00162\n\b\u0003\u0010\u0017\u001a\u0004\u0018\u00010\u0016H§@¢\u0006\u0002\u0010\u0018J\u0016\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0003H§@¢\u0006\u0002\u0010\u000eJ \u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u00032\b\b\u0001\u0010\u001d\u001a\u00020\u0016H§@¢\u0006\u0002\u0010\u001eJ \u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J&\u0010!\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\"\u0018\u00010\u00100\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J \u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J*\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010%\u001a\u00020\u0004H§@¢\u0006\u0002\u0010&J \u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010(0\u00032\b\b\u0001\u0010)\u001a\u00020\u0016H§@¢\u0006\u0002\u0010\u001eJ \u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010+0\u00032\b\b\u0001\u0010,\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J \u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010.0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J\u0016\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001000\u0003H§@¢\u0006\u0002\u0010\u000eJ&\u00101\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u000202\u0018\u00010\u00100\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J$\u00103\u001a\u0004\u0018\u0001042\b\b\u0001\u00105\u001a\u00020\u00042\b\b\u0001\u00106\u001a\u000207H§@¢\u0006\u0002\u00108J \u00109\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010:0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J \u0010;\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001020\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J&\u0010<\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u000202\u0018\u00010\u00100\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J \u0010=\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010>0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J \u0010?\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J\u0016\u0010@\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010A0\u0003H§@¢\u0006\u0002\u0010\u000eJ \u0010B\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010C0\u00032\b\b\u0001\u0010D\u001a\u00020\u0016H§@¢\u0006\u0002\u0010\u001eJ \u0010E\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010F0\u00032\b\b\u0001\u0010G\u001a\u00020\u0016H§@¢\u0006\u0002\u0010\u001eJ,\u0010H\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010I0\u00032\b\b\u0001\u0010G\u001a\u00020\u00162\n\b\u0001\u0010J\u001a\u0004\u0018\u00010\u0004H§@¢\u0006\u0002\u0010KJ\u0016\u0010L\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010M0\u0003H§@¢\u0006\u0002\u0010\u000eJ\u0016\u0010N\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010O0\u0003H§@¢\u0006\u0002\u0010\u000eJ&\u0010P\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020Q\u0018\u00010\u00100\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J&\u0010R\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020S\u0018\u00010\u00100\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J\u001c\u0010T\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020U\u0018\u00010\u00100\u0003H§@¢\u0006\u0002\u0010\u000eJ\u0016\u0010V\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010W0\u0003H§@¢\u0006\u0002\u0010\u000eJ\u001c\u0010X\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020Y\u0018\u00010\u00100\u0003H§@¢\u0006\u0002\u0010\u000eJ \u0010Z\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010[0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J&\u0010\\\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020]\u0018\u00010\u00100\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J\u001c\u0010^\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020_\u0018\u00010\u00100\u0003H§@¢\u0006\u0002\u0010\u000eJ*\u0010`\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010%\u001a\u00020\u0004H§@¢\u0006\u0002\u0010&J*\u0010a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010%\u001a\u00020\u0004H§@¢\u0006\u0002\u0010&J \u0010b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010c0\u00032\b\b\u0001\u0010D\u001a\u00020\u0016H§@¢\u0006\u0002\u0010\u001eJ \u0010d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010e0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J&\u0010f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020g\u0018\u00010\u00100\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J&\u0010h\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020i\u0018\u00010\u00100\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J \u0010j\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\b\b\u0001\u0010k\u001a\u00020lH§@¢\u0006\u0002\u0010mJ\u0016\u0010n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010o0\u0003H§@¢\u0006\u0002\u0010\u000eJ&\u0010p\u001a\u0006\u0012\u0002\b\u00030\u00032\b\b\u0001\u0010q\u001a\u00020\u00042\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010rJ \u0010s\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010t0\u00032\b\b\u0001\u0010G\u001a\u00020\u0016H§@¢\u0006\u0002\u0010\u001eJ6\u0010u\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010v0\u00032\b\b\u0001\u0010w\u001a\u00020\u00162\b\b\u0001\u0010\u0015\u001a\u00020\u00162\n\b\u0003\u0010\u0017\u001a\u0004\u0018\u00010\u0016H§@¢\u0006\u0002\u0010xJ\u001c\u0010y\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020z\u0018\u00010\u00100\u0003H§@¢\u0006\u0002\u0010\u000eJ\u0016\u0010{\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010|0\u0003H§@¢\u0006\u0002\u0010\u000eJ \u0010}\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010|0\u00032\b\b\u0001\u0010G\u001a\u00020lH§@¢\u0006\u0002\u0010mJ3\u0010~\u001a\u0004\u0018\u00010\u007f2\b\b\u0001\u0010q\u001a\u00020\u00042\u0016\b\u0001\u0010\u0080\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0081\u0001H§@¢\u0006\u0003\u0010\u0082\u0001JN\u0010\u0083\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00100\u00032\u0010\b\u0001\u0010\u0084\u0001\u001a\t\u0012\u0005\u0012\u00030\u0085\u00010\u00102\u001c\b\u0001\u0010\u0086\u0001\u001a\u0015\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b0\u0006¢\u0006\u0003\b\u0087\u00010\u0081\u0001H§@¢\u0006\u0003\u0010\u0088\u0001JI\u0010\u0089\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u008a\u00010\u00032\u0010\b\u0001\u0010\u0084\u0001\u001a\t\u0012\u0005\u0012\u00030\u0085\u00010\u00102\u001c\b\u0001\u0010\u0086\u0001\u001a\u0015\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b0\u0006¢\u0006\u0003\b\u0087\u00010\u0081\u0001H§@¢\u0006\u0003\u0010\u0088\u0001J\"\u0010\u008b\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00032\b\b\u0003\u0010D\u001a\u00020\u0004H§@¢\u0006\u0003\u0010\u008c\u0001J#\u0010\u008d\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u008e\u00010\u00032\t\b\u0001\u0010\u008f\u0001\u001a\u00020\u0016H§@¢\u0006\u0002\u0010\u001eJ(\u0010\u0090\u0001\u001a\u0011\u0012\r\u0012\u000b\u0012\u0005\u0012\u00030\u0091\u0001\u0018\u00010\u00100\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J+\u0010\u0092\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\b\b\u0001\u0010q\u001a\u00020\u00042\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010rJ+\u0010\u0093\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\b\b\u0001\u0010q\u001a\u00020\u00042\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010rJ+\u0010\u0094\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\b\b\u0001\u0010q\u001a\u00020\u00042\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010rJ!\u0010\u0095\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J!\u0010\u0096\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J!\u0010\u0097\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J#\u0010\u0098\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\t\b\u0001\u0010\u0099\u0001\u001a\u00020oH§@¢\u0006\u0003\u0010\u009a\u0001¨\u0006\u009b\u0001"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/net/DiscoveryServer;", "", "addHeadImage", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/BasicBean;", "", "requestBody", "Lokhttp3/RequestBody;", "(Lokhttp3/RequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addHomeBottomImage", "commitInterestTag", "deleteHeadImage", "deleteHomeBottomImage", "getAczkHelpOpen", "Lcom/zjwh/android_wh_physicalfitness/entity/sport/BarrierFreeBean;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAdMatchConfig", "", "Lcom/zjwh/android_wh_physicalfitness/entity/ad/AdUserMatchDTO;", "getAddPoint", "getAddPointList", "Lcom/zjwh/android_wh_physicalfitness/entity/extraPoint/ExtraPointListEntity;", "pageNum", "", "pageSize", "(ILjava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAddPointMessage", "Lcom/zjwh/android_wh_physicalfitness/entity/extraPoint/ExtraPointAddInfoEntity;", "getAppUpdate", "Lcom/zjwh/android_wh_physicalfitness/entity/AppVersion;", "unid", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAuth", "Lcom/zjwh/android_wh_physicalfitness/entity/authorize/AuthorizeBean;", "getBannerList", "Lcom/zjwh/android_wh_physicalfitness/entity/BannerBean;", "getBindingDevice", "Lcom/zjwh/android_wh_physicalfitness/entity/database/UserInfo;", "headerLogin", "(Lokhttp3/RequestBody;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCalendarDetail", "Lcom/zjwh/android_wh_physicalfitness/model/RunCalendarDetailModel;", "sid", "getCalendarList", "Lcom/zjwh/android_wh_physicalfitness/model/RunCalendarModel;", "request", "getCheatList", "Lcom/zjwh/android_wh_physicalfitness/entity/rank/RankCheatListBean;", "getCloseEntry", "Lcom/zjwh/android_wh_physicalfitness/entity/homepage/EntryCloseBean;", "getCollectionDynamicList", "Lcom/zjwh/android_wh_physicalfitness/entity/dynamic/DynamicBean;", "getDetect", "Lcom/zjwh/android_wh_physicalfitness/baiduFace/enetiy/FaceEntity;", "access_token", "bodyDetect", "Lcom/zjwh/android_wh_physicalfitness/baiduFace/enetiy/BodyDetect;", "(Ljava/lang/String;Lcom/zjwh/android_wh_physicalfitness/baiduFace/enetiy/BodyDetect;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDianaErrorReport", "Lcom/zjwh/android_wh_physicalfitness/entity/tice/DianaErrorReportResModel;", "getDynamicDetail", "getDynamicList", "getExperienceCard", "Lcom/zjwh/android_wh_physicalfitness/entity/pay/UserExperienceEntity;", "getExperienceCardGift", "getExperienceCardNumber", "Lcom/zjwh/android_wh_physicalfitness/entity/pay/UserExperienceNumberEntity;", "getExperienceCardUse", "Lcom/zjwh/android_wh_physicalfitness/entity/pay/UserExperienceCardListEntity;", "uid", "getExtraPointDetail", "Lcom/zjwh/android_wh_physicalfitness/entity/extraPoint/ExtraPointDetailEntity;", "id", "getGymTraining", "Lcom/zjwh/android_wh_physicalfitness/entity/GymTrainingData;", "chooseDate", "(ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getHeadImageList", "Lcom/zjwh/android_wh_physicalfitness/entity/mine/ImgViewerBoxBean;", "getHeadImageSelect", "Lcom/zjwh/android_wh_physicalfitness/entity/mine/SelectedComponentsBean;", "getHistoryRankList", "Lcom/zjwh/android_wh_physicalfitness/entity/rank/RankHistoryBean;", "getHistorySurveyList", "Lcom/zjwh/android_wh_physicalfitness/entity/HistorySurveyEntity;", "getHomeBottomImageList", "Lcom/zjwh/android_wh_physicalfitness/entity/mine/IndividuationBottomBean;", "getHomeBottomImageSelect", "Lcom/zjwh/android_wh_physicalfitness/entity/mine/HomeIconAndSkin;", "getHomePageBounce", "Lcom/zjwh/android_wh_physicalfitness/entity/homepage/HomepageBounceBean;", "getHomeResource", "Lcom/google/gson/JsonObject;", "getIndoorExerciseRank", "Lcom/zjwh/android_wh_physicalfitness/entity/rank/IndoorExerciseRankBean;", "getInterestTagList", "Lcom/zjwh/android_wh_physicalfitness/entity/InterestLabelBean;", "getLoginSwitchApply", "getLoginSwitchConfirm", "getMeBaseExtendedUserInfo", "Lcom/zjwh/android_wh_physicalfitness/entity/mine/BaseExtendedInfoEntity;", "getPreAuth", "Lcom/zjwh/android_wh_physicalfitness/entity/authorize/AuthorizePreBean;", "getRankList", "Lcom/zjwh/android_wh_physicalfitness/entity/rank/RankBean;", "getRollCallRecordList", "Lcom/zjwh/android_wh_physicalfitness/entity/rollcall/RollCallRecordBean;", "getRunWeeklyReport", "week", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSmsSwitch", "", "getSplashPv", "url", "(Ljava/lang/String;Lokhttp3/RequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSportCourseDetail", "Lcom/zjwh/android_wh_physicalfitness/entity/course/CourseEntity;", "getSportCourseList", "Lcom/zjwh/android_wh_physicalfitness/entity/course/ResModel;", "typeId", "(IILjava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSportCourseTypeList", "Lcom/zjwh/android_wh_physicalfitness/entity/course/SportCourseTypeClientModel;", "getSurveyDetail", "Lcom/zjwh/android_wh_physicalfitness/entity/UserResearchLatestEntity;", "getSurveyDetailById", "getToken", "Lcom/zjwh/android_wh_physicalfitness/baiduFace/enetiy/BaiDuToken;", "data", "", "(Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUploadFile", "files", "Lokhttp3/MultipartBody$Part;", "map", "Lkotlin/jvm/JvmSuppressWildcards;", "(Ljava/util/List;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUploadVideoFile", "Lcom/zjwh/android_wh_physicalfitness/entity/response/UploadVideoBean;", "getUsePointValue", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUserWeekShield", "Lcom/zjwh/android_wh_physicalfitness/entity/UserWeekShieldEntity;", "type", "getWinnerList", "Lcom/zjwh/android_wh_physicalfitness/entity/WinnerEntity;", "pvDataAd", "pvDataShare", "pvDataV51", "requestFeedback", "setUserWeekShield", "submitGymTrainingAppeal", "updateSmsSwitch", "isOpen", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public interface DiscoveryServer {

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ Object getAddPointList$default(DiscoveryServer discoveryServer, int i, Integer num, Continuation continuation, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getAddPointList");
            }
            if ((i2 & 2) != 0) {
                num = 20;
            }
            return discoveryServer.getAddPointList(i, num, continuation);
        }

        public static /* synthetic */ Object getSportCourseList$default(DiscoveryServer discoveryServer, int i, int i2, Integer num, Continuation continuation, int i3, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getSportCourseList");
            }
            if ((i3 & 4) != 0) {
                num = 20;
            }
            return discoveryServer.getSportCourseList(i, i2, num, continuation);
        }

        public static /* synthetic */ Object getUsePointValue$default(DiscoveryServer discoveryServer, String str, Continuation continuation, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getUsePointValue");
            }
            if ((i & 1) != 0) {
                str = String.valueOf(UserManager.getInstance().getUId());
            }
            return discoveryServer.getUsePointValue(str, continuation);
        }
    }

    @POST("api/user/addProfilePhotoPendant")
    @Nullable
    Object addHeadImage(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<String>> continuation);

    @POST("api/home/addIcon")
    @Nullable
    Object addHomeBottomImage(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<String>> continuation);

    @POST("api/v50/interesttag/commit")
    @Nullable
    Object commitInterestTag(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<String>> continuation);

    @POST("api/user/delProfilePhotoPendant")
    @Nullable
    Object deleteHeadImage(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<String>> continuation);

    @POST("api/home/delIcon")
    @Nullable
    Object deleteHomeBottomImage(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<String>> continuation);

    @GET("api/v1/barrierFree/getBarrierFree")
    @Nullable
    Object getAczkHelpOpen(@NotNull Continuation<? super BasicBean<BarrierFreeBean>> continuation);

    @GET("api/v70260/ad/config")
    @Nullable
    Object getAdMatchConfig(@NotNull Continuation<? super BasicBean<List<AdUserMatchDTO>>> continuation);

    @POST("api/v1/addPoint/apply")
    @Nullable
    Object getAddPoint(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<String>> continuation);

    @GET("api/v1/addPoint/list")
    @Nullable
    Object getAddPointList(@Query("pageNum") int i, @Nullable @Query("pageSize") Integer num, @NotNull Continuation<? super BasicBean<ExtraPointListEntity>> continuation);

    @GET("api/v1/addPoint/apply/message")
    @Nullable
    Object getAddPointMessage(@NotNull Continuation<? super BasicBean<ExtraPointAddInfoEntity>> continuation);

    @GET("api/v560/app/update/get_next")
    @Nullable
    Object getAppUpdate(@Query("unid") int i, @NotNull Continuation<? super BasicBean<AppVersion>> continuation);

    @POST("api/v39/auth/auth")
    @Nullable
    Object getAuth(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<AuthorizeBean>> continuation);

    @POST("api/v50/banner/list")
    @Nullable
    Object getBannerList(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<List<BannerBean>>> continuation);

    @POST("api/v30/binding")
    @Nullable
    Object getBindingDevice(@Body @NotNull RequestBody requestBody, @Header("Authorization") @NotNull String str, @NotNull Continuation<? super BasicBean<UserInfo>> continuation);

    @POST("api/v30/binding")
    @Nullable
    Object getBindingDevice(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<UserInfo>> continuation);

    @GET("/api/v70100/run/calendar/remain")
    @Nullable
    Object getCalendarDetail(@Query("sid") int i, @NotNull Continuation<? super BasicBean<RunCalendarDetailModel>> continuation);

    @POST("api/v70100/run/calendar/list")
    @Nullable
    Object getCalendarList(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<RunCalendarModel>> continuation);

    @POST("api/v78/cheat/cheatlist")
    @Nullable
    Object getCheatList(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<RankCheatListBean>> continuation);

    @GET("api/v70250/home/config")
    @Nullable
    Object getCloseEntry(@NotNull Continuation<? super BasicBean<EntryCloseBean>> continuation);

    @POST("api/v70/collection/view/dynamic")
    @Nullable
    Object getCollectionDynamicList(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<List<DynamicBean>>> continuation);

    @Headers({"Content-Type: application/json;charset=UTF-8"})
    @POST
    @Nullable
    Object getDetect(@Url @NotNull String str, @Body @NotNull BodyDetect bodyDetect, @NotNull Continuation<? super FaceEntity> continuation);

    @POST("api/v1/physical/diana/error/report")
    @Nullable
    Object getDianaErrorReport(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<DianaErrorReportResModel>> continuation);

    @POST("api/v74/dynamic/details")
    @Nullable
    Object getDynamicDetail(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<DynamicBean>> continuation);

    @POST("api/v70/dynamic/list")
    @Nullable
    Object getDynamicList(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<List<DynamicBean>>> continuation);

    @POST("api/v1/experienceCard/list")
    @Nullable
    Object getExperienceCard(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<UserExperienceEntity>> continuation);

    @POST("api/v1/experienceCard/use")
    @Nullable
    Object getExperienceCardGift(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<String>> continuation);

    @GET("api/v1/get/card/list")
    @Nullable
    Object getExperienceCardNumber(@NotNull Continuation<? super BasicBean<UserExperienceNumberEntity>> continuation);

    @GET("api/v1/experienceCard/use/list")
    @Nullable
    Object getExperienceCardUse(@Query("uid") int i, @NotNull Continuation<? super BasicBean<UserExperienceCardListEntity>> continuation);

    @GET("api/v1/addPoint/detail")
    @Nullable
    Object getExtraPointDetail(@Query("id") int i, @NotNull Continuation<? super BasicBean<ExtraPointDetailEntity>> continuation);

    @GET("api/monitorduration/task/v690/complete/detail")
    @Nullable
    Object getGymTraining(@Query("sid") int i, @Nullable @Query("chooseDate") String str, @NotNull Continuation<? super BasicBean<GymTrainingData>> continuation);

    @GET("api/v660/user/profilePhotoPendantList")
    @Nullable
    Object getHeadImageList(@NotNull Continuation<? super BasicBean<ImgViewerBoxBean>> continuation);

    @GET("api/v660/user/profilePhotoPendant")
    @Nullable
    Object getHeadImageSelect(@NotNull Continuation<? super BasicBean<SelectedComponentsBean>> continuation);

    @POST("api/v41/historyRank")
    @Nullable
    Object getHistoryRankList(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<List<RankHistoryBean>>> continuation);

    @POST("api/user-research/history")
    @Nullable
    Object getHistorySurveyList(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<List<HistorySurveyEntity>>> continuation);

    @GET("api/v660/home/iconList")
    @Nullable
    Object getHomeBottomImageList(@NotNull Continuation<? super BasicBean<List<IndividuationBottomBean>>> continuation);

    @GET("api/v660/home/icon")
    @Nullable
    Object getHomeBottomImageSelect(@NotNull Continuation<? super BasicBean<HomeIconAndSkin>> continuation);

    @POST("api/v25/homepage/bounce")
    @Nullable
    Object getHomePageBounce(@NotNull Continuation<? super BasicBean<List<HomepageBounceBean>>> continuation);

    @POST("api/v61101/resource/slot/list")
    @Nullable
    Object getHomeResource(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<JsonObject>> continuation);

    @POST("api/v43/runnings/indoor/studentRank")
    @Nullable
    Object getIndoorExerciseRank(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<List<IndoorExerciseRankBean>>> continuation);

    @POST("api/v50/interesttag/list")
    @Nullable
    Object getInterestTagList(@NotNull Continuation<? super BasicBean<List<InterestLabelBean>>> continuation);

    @POST("api/v30/switch/apply")
    @Nullable
    Object getLoginSwitchApply(@Body @NotNull RequestBody requestBody, @Header("Authorization") @NotNull String str, @NotNull Continuation<? super BasicBean<UserInfo>> continuation);

    @POST("api/v30/switch/confirm")
    @Nullable
    Object getLoginSwitchConfirm(@Body @NotNull RequestBody requestBody, @Header("Authorization") @NotNull String str, @NotNull Continuation<? super BasicBean<UserInfo>> continuation);

    @GET("api/v660/user/homePageExtendedInfo")
    @Nullable
    Object getMeBaseExtendedUserInfo(@Query("uid") int i, @NotNull Continuation<? super BasicBean<BaseExtendedInfoEntity>> continuation);

    @POST("api/v75/auth/preAuth")
    @Nullable
    Object getPreAuth(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<AuthorizePreBean>> continuation);

    @POST("api/v41/rank")
    @Nullable
    Object getRankList(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<List<RankBean>>> continuation);

    @POST("api/v41/rollcall/recordlist")
    @Nullable
    Object getRollCallRecordList(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<List<RollCallRecordBean>>> continuation);

    @GET("api/v70101/runnings/report/share")
    @Nullable
    Object getRunWeeklyReport(@Query("week") long j, @NotNull Continuation<? super BasicBean<String>> continuation);

    @GET("api/v61200/getSwitchTextMessage")
    @Nullable
    Object getSmsSwitch(@NotNull Continuation<? super BasicBean<Boolean>> continuation);

    @POST
    @Nullable
    Object getSplashPv(@Url @NotNull String str, @Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<?>> continuation);

    @GET("api/v70103/course/detail")
    @Nullable
    Object getSportCourseDetail(@Query("id") int i, @NotNull Continuation<? super BasicBean<CourseEntity>> continuation);

    @GET("api/v70103/course/list")
    @Nullable
    Object getSportCourseList(@Query("typeId") int i, @Query("pageNumber") int i2, @Nullable @Query("pageSize") Integer num, @NotNull Continuation<? super BasicBean<ResModel>> continuation);

    @GET("api/v70103/courseType/list")
    @Nullable
    Object getSportCourseTypeList(@NotNull Continuation<? super BasicBean<List<SportCourseTypeClientModel>>> continuation);

    @GET("api/user-research/latest")
    @Nullable
    Object getSurveyDetail(@NotNull Continuation<? super BasicBean<UserResearchLatestEntity>> continuation);

    @GET("api/user-research/details")
    @Nullable
    Object getSurveyDetailById(@Query("id") long j, @NotNull Continuation<? super BasicBean<UserResearchLatestEntity>> continuation);

    @GET
    @Nullable
    Object getToken(@Url @NotNull String str, @QueryMap @NotNull Map<String, String> map, @NotNull Continuation<? super BaiDuToken> continuation);

    @POST("api/v27/file/upload")
    @Nullable
    @Multipart
    Object getUploadFile(@NotNull @Part List<MultipartBody.Part> list, @NotNull @PartMap Map<String, RequestBody> map, @NotNull Continuation<? super BasicBean<List<Integer>>> continuation);

    @POST("api/v45/file/videoUpload")
    @Nullable
    @Multipart
    Object getUploadVideoFile(@NotNull @Part List<MultipartBody.Part> list, @NotNull @PartMap Map<String, RequestBody> map, @NotNull Continuation<? super BasicBean<UploadVideoBean>> continuation);

    @GET("api/v1/user/userPoint")
    @Nullable
    Object getUsePointValue(@NotNull @Query("uid") String str, @NotNull Continuation<? super BasicBean<Integer>> continuation);

    @GET("api/v70101/user/getShield")
    @Nullable
    Object getUserWeekShield(@Query("type") int i, @NotNull Continuation<? super BasicBean<UserWeekShieldEntity>> continuation);

    @POST("api/user-research/reward-list")
    @Nullable
    Object getWinnerList(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<List<WinnerEntity>>> continuation);

    @POST
    @Nullable
    Object pvDataAd(@Url @NotNull String str, @Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<String>> continuation);

    @POST
    @Nullable
    Object pvDataShare(@Url @NotNull String str, @Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<String>> continuation);

    @POST
    @Nullable
    Object pvDataV51(@Url @NotNull String str, @Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<String>> continuation);

    @POST("api/v40/user/suggestion")
    @Nullable
    Object requestFeedback(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<String>> continuation);

    @POST("api/v70101/user/addShield")
    @Nullable
    Object setUserWeekShield(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<String>> continuation);

    @POST("api/v690/venue/task/complete/appeal")
    @Nullable
    Object submitGymTrainingAppeal(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<String>> continuation);

    @GET("api/v61200/updateTextMessageByUid")
    @Nullable
    Object updateSmsSwitch(@Query("isOpen") boolean z, @NotNull Continuation<? super BasicBean<String>> continuation);
}
