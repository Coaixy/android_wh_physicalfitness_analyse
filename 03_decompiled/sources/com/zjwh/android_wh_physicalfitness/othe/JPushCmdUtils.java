package com.zjwh.android_wh_physicalfitness.othe;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import androidx.collection.ArrayMap;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.gson.Gson;
import com.huawei.hms.framework.common.BundleUtil;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.igexin.sdk.Tag;
import com.tencent.mm.opensdk.modelbiz.WXLaunchMiniProgram;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;
import com.zjwh.android_wh_physicalfitness.BuildConfig;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.application.MyApplication;
import com.zjwh.android_wh_physicalfitness.config.SpKey;
import com.zjwh.android_wh_physicalfitness.entity.database.UserInfo;
import com.zjwh.android_wh_physicalfitness.entity.dynamic.DynamicListTO;
import com.zjwh.android_wh_physicalfitness.entity.message.MessageBodyBean;
import com.zjwh.android_wh_physicalfitness.httpmanager.CommonLiveBus;
import com.zjwh.android_wh_physicalfitness.mvi.WebViewActivity;
import com.zjwh.android_wh_physicalfitness.mvi.ai.AiTaskListActivity;
import com.zjwh.android_wh_physicalfitness.mvi.dynamic.DynamicDetailActivityKt;
import com.zjwh.android_wh_physicalfitness.mvi.exam.ExamListActivity;
import com.zjwh.android_wh_physicalfitness.mvi.extra.ExtraPointRecordListActivity;
import com.zjwh.android_wh_physicalfitness.mvi.home.HomeActivity;
import com.zjwh.android_wh_physicalfitness.mvi.home.RankingListActivity;
import com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseDetailActivityKt;
import com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRecordActivityKt;
import com.zjwh.android_wh_physicalfitness.mvi.me.AttendanceActivity;
import com.zjwh.android_wh_physicalfitness.mvi.me.FeedbackActivityKt;
import com.zjwh.android_wh_physicalfitness.mvi.me.GiftCouponActivity;
import com.zjwh.android_wh_physicalfitness.mvi.me.GymTrainingActivity;
import com.zjwh.android_wh_physicalfitness.mvi.me.MyCourseActivity;
import com.zjwh.android_wh_physicalfitness.mvi.me.MyWalletActivityKt;
import com.zjwh.android_wh_physicalfitness.mvi.me.PersonalInfoActivity;
import com.zjwh.android_wh_physicalfitness.mvi.me.PrizeListActivity;
import com.zjwh.android_wh_physicalfitness.mvi.me.reduction.ReductionApplyActivity;
import com.zjwh.android_wh_physicalfitness.mvi.me.reduction.ReductionApplyTiceActivity;
import com.zjwh.android_wh_physicalfitness.mvi.me.student.MyStudentActivity;
import com.zjwh.android_wh_physicalfitness.mvi.notice.NoticeDetailActivity;
import com.zjwh.android_wh_physicalfitness.mvi.notice.NoticeListActivity;
import com.zjwh.android_wh_physicalfitness.mvi.roll.RollCallActivity;
import com.zjwh.android_wh_physicalfitness.mvi.run.ExerciseLogActivity;
import com.zjwh.android_wh_physicalfitness.mvi.run.RunHistoryDetailActivity;
import com.zjwh.android_wh_physicalfitness.mvi.sport.SportRankActivityKt;
import com.zjwh.android_wh_physicalfitness.mvi.survey.SurveyActivity;
import com.zjwh.android_wh_physicalfitness.mvi.teachplan.TeachPlanActivityKt;
import com.zjwh.android_wh_physicalfitness.mvi.tice.TiCeYuYueActivity;
import com.zjwh.android_wh_physicalfitness.utils.ActivityStack;
import com.zjwh.android_wh_physicalfitness.utils.SPUtils;
import com.zjwh.android_wh_physicalfitness.utils.ToastUtil;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import com.zjwh.android_wh_physicalfitness.utils.log.Log;
import com.zjwh.sw.push.um.UMPushManger;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class JPushCmdUtils {
    private static final String ACTION_AI_LIST = "aiList";
    private static final String ACTION_ANNOUNCEMENT_DETAIL = "announcementDetail";
    private static final String ACTION_ARTICLE_DETAIL = "articleDetail";
    public static final String ACTION_ARTICLE_LIST = "articleList";
    private static final String ACTION_AUTHORIZATION_WEB = "authorizationWeb";
    private static final String ACTION_CHEAT_SPORT_LIST = "cheatSportList";
    private static final String ACTION_COURSE = "course";
    private static final String ACTION_DYNAMIC_DETAIL = "dynamicDetail";
    private static final String ACTION_EXAM_RECORD = "theoryExamPlan";
    public static final String ACTION_EXERCISE_RECORD = "exerciseRecord";
    private static final String ACTION_FEEDBACK = "feedback";
    public static final String ACTION_HOT_DYNAMIC = "hotDynamic";
    public static final String ACTION_INDEX = "index";
    private static final String ACTION_MUSIC_DETAIL = "musicAlbumDetail";
    private static final String ACTION_MUSIC_INDEX = "musicIndex";
    private static final String ACTION_NOTICE_LIST = "noticeList";
    private static final String ACTION_PERSONAL_DATA = "personalData";
    private static final String ACTION_PRIZE_LIST = "prizeList";
    private static final String ACTION_RANK_HISTORY = "rankHistory";
    private static final String ACTION_RANK_LIST = "rankList";
    private static final String ACTION_ROLL_CALL = "rollCall";
    private static final String ACTION_RUN_DETAIL = "runDetail";
    private static final String ACTION_RUN_HISTORY = "runHistory";
    private static final String ACTION_RUN_PRIZE = "runPrize";
    private static final String ACTION_RUN_REDUCE = "runReduce";
    private static final String ACTION_SCORE = "score";
    private static final String ACTION_SHOPPING_WEB = "shoppingWeb";
    private static final String ACTION_SMART_ATTENDANCE = "smartAttendance";
    private static final String ACTION_START_RUNNING = "startRunning";
    private static final String ACTION_STUDENT = "student";
    private static final String ACTION_TEACH_PLAN = "teachPlan";
    private static final String ACTION_TOPIC_DETAIL = "topicDetail";
    private static final String ACTION_WECHAT_PROGRAM = "weChatProgram";
    private static final String ACTION_WELFARE_CLUB = "welfareClub";
    private static final String EXTRAS_APPLY = "extrasApply";
    public static final int PUSH_TYPE_ARTICLE_DETAIL = 1;
    public static final int PUSH_TYPE_DYNAMIC_DETAIL = 2;
    private static final int PUSH_TYPE_H5 = 5;
    private static final int PUSH_TYPE_MESSAGE = 8;
    private static final int PUSH_TYPE_MESSAGE_COMMENT = 3;
    private static final int PUSH_TYPE_MESSAGE_CONCERN = 7;
    private static final int PUSH_TYPE_MESSAGE_LIKE = 4;
    public static final int PUSH_TYPE_TOPIC_DETAIL = 6;
    private static final String QUESTIONNAIRE = "questionnaire";
    private static final String SCHOOL_RED_RANK = "schoolRedRank";
    private static final String SPORT_COURSES = "sportsCourses";
    private static final String SPORT_TIME_MONITORING = "sportTimeMonitoring";
    private static final String STUDENT_INFO = "studentInfo";
    private static final String TI_CE_EXEMPTION = "testExemption";
    private static final String TI_CE_YU_YUE = "ticeyuyue";
    private static final String U_BOX_HOST = "http://v.ubox.cn/qr/c";
    public static final String ZJWH_OVERRIDE_SCHEMA = "zjwh://";
    public static boolean isArticleList = false;

    public static void clearAliasAndTags() {
        UserInfo userInfo = UserManager.getInstance().getUserInfo();
        if (!TextUtils.isEmpty(userInfo.getUserTag())) {
            UMPushManger.INSTANCE.deleteTags(MyApplication.getMInstance(), userInfo.getUserTag().split(","));
        }
        if (TextUtils.isEmpty(userInfo.getAlias())) {
            return;
        }
        UMPushManger.INSTANCE.deleteAlias(MyApplication.getMInstance(), userInfo.getAlias());
    }

    public static String getScanUrl(String originalScanUrl) {
        if (!originalScanUrl.startsWith(U_BOX_HOST)) {
            return originalScanUrl;
        }
        String[] split = originalScanUrl.replace(U_BOX_HOST, "").split(BundleUtil.UNDERLINE_TAG);
        if (split.length <= 1) {
            return originalScanUrl;
        }
        Log.d("TAG", "getScanUrl: " + split[0] + " --- " + split[1]);
        return getUBoxUrl(split[0], split[1], UserManager.getInstance().getUserInfo().getUsername());
    }

    private static String getUBoxUrl(String vmCode, String pId, String flag) {
        StringBuilder sb = new StringBuilder("alipays://platformapi/startapp?appId=2018090761294700&page=page/vm/pages/index/index&query=");
        try {
            sb.append(URLEncoder.encode("type=2&vmcode=" + vmCode + "&pid=" + pId + "&channe=1&topay=0&flag=" + flag, "UTF-8"));
            return sb.toString();
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void handleMessage(Activity activity, String message) {
        if (TextUtils.isEmpty(message)) {
            return;
        }
        try {
            UserInfo userInfo = UserManager.getInstance().getUserInfo();
            if (userInfo == null || userInfo.isLogout() || !userInfo.isRegisted()) {
                return;
            }
            JSONObject jSONObject = new JSONObject(message);
            MessageBodyBean messageBodyBean = (MessageBodyBean) new Gson().fromJson(jSONObject.optString(TtmlNode.TAG_BODY), MessageBodyBean.class);
            if (messageBodyBean == null) {
                return;
            }
            jSONObject.optInt("type");
            messageBodyBean.getId();
            messageBodyBean.getUrl();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static boolean jumpAppActivity(Activity activity, String shortLink) {
        try {
            if (!shortLinkJump(activity, shortLink)) {
                return true;
            }
            if (!shortLink.startsWith("http")) {
                return false;
            }
            WebViewActivity.INSTANCE.start(activity, shortLink);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    private static void jumpOtherApp(Activity activity, Uri uri) {
        Intent intent = new Intent();
        intent.setAction(CommonConstant.ACTION.HWID_SCHEME_URL);
        intent.setData(uri);
        try {
            if (activity.getPackageManager().resolveActivity(intent, 65536) != null) {
                activity.startActivity(intent);
            } else {
                ToastUtil.INSTANCE.show("未安装相应客户端");
            }
        } catch (Exception e) {
            e.printStackTrace();
            ToastUtil.INSTANCE.show("跳转被拒绝，无法正常跳转");
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private static boolean jumpWithParam(Activity activity, String action, Map<String, String> qm) {
        String str;
        action.hashCode();
        switch (action) {
            case "extrasApply":
                ExtraPointRecordListActivity.INSTANCE.start(activity);
                break;
            case "studentInfo":
                String str2 = qm.get("type");
                Objects.requireNonNull(str2);
                if (Integer.parseInt(str2) != 1) {
                    String str3 = qm.get("id");
                    if (!TextUtils.isEmpty(str3)) {
                        GiftCouponActivity.INSTANCE.start(activity, Integer.parseInt(str3));
                        break;
                    }
                } else {
                    ToastUtil.INSTANCE.showToast("暂不支持该跳转！");
                    break;
                }
                break;
            case "student":
                MyStudentActivity.start(activity);
                break;
            case "rankHistory":
                SportRankActivityKt.startSportRankActivity(activity);
                break;
            case "cheatSportList":
                ExerciseLogActivity.INSTANCE.start(activity);
                break;
            case "exerciseRecord":
                ExerciseRecordActivityKt.startExerciseRecordActivity(activity);
                break;
            case "prizeList":
                PrizeListActivity.start(activity);
                break;
            case "aiList":
                AiTaskListActivity.INSTANCE.start(activity);
                break;
            case "weChatProgram":
                IWXAPI createWXAPI = WXAPIFactory.createWXAPI(activity, activity.getString(R.string.wechat_app_id));
                if (!createWXAPI.isWXAppInstalled()) {
                    ToastUtil toastUtil = ToastUtil.INSTANCE;
                    ToastUtil.show(R.string.umeng_socialize_text_wechat_no_install);
                    break;
                } else {
                    String str4 = qm.get("id");
                    String str5 = qm.get("path");
                    try {
                        str5 = URLDecoder.decode(str5, "UTF-8");
                    } catch (UnsupportedEncodingException e) {
                        e.printStackTrace();
                    }
                    if (!TextUtils.isEmpty(str4)) {
                        WXLaunchMiniProgram.Req req = new WXLaunchMiniProgram.Req();
                        req.userName = str4;
                        if (!TextUtils.isEmpty(str5)) {
                            req.path = str5;
                        }
                        req.miniprogramType = 0;
                        Log.d("lyl", "jumpAppActivity: id: " + req.userName + " path: " + req.path);
                        createWXAPI.sendReq(req);
                    }
                    str = qm.get("rrid");
                    String str6 = qm.get("type");
                    if (TextUtils.isEmpty(str) && !TextUtils.isEmpty(str6)) {
                        int parseInt = Integer.parseInt(str6);
                        int parseInt2 = Integer.parseInt(str);
                        if (parseInt != 5) {
                            RunHistoryDetailActivity.start(activity, -1, null, false, parseInt, null, parseInt2, false);
                            break;
                        } else {
                            ExerciseDetailActivityKt.startExerciseDetailActivity(activity, parseInt2);
                            break;
                        }
                    }
                }
                break;
            case "course":
                MyCourseActivity.INSTANCE.start(activity);
                break;
            case "noticeList":
                NoticeListActivity.INSTANCE.start(activity);
                break;
            case "runDetail":
                str = qm.get("rrid");
                String str62 = qm.get("type");
                if (TextUtils.isEmpty(str)) {
                    break;
                }
                break;
            case "smartAttendance":
                AttendanceActivity.INSTANCE.start(activity);
                break;
            case "questionnaire":
                SurveyActivity.INSTANCE.start(activity);
                break;
            case "runHistory":
                ExerciseLogActivity.INSTANCE.start(activity);
                break;
            case "runReduce":
                ReductionApplyActivity.INSTANCE.start(activity);
                break;
            case "teachPlan":
                TeachPlanActivityKt.startTeachPlanActivity(activity);
                break;
            case "rollCall":
                RollCallActivity.start(activity);
                break;
            case "personalData":
                PersonalInfoActivity.start(activity);
                break;
            case "ticeyuyue":
                TiCeYuYueActivity.INSTANCE.start(activity);
                break;
            case "feedback":
                FeedbackActivityKt.startFeedbackActivity(activity);
                break;
            case "testExemption":
                ReductionApplyTiceActivity.INSTANCE.start(activity);
                break;
            case "dynamicDetail":
                String str7 = qm.get("id");
                if (!TextUtils.isEmpty(str7)) {
                    String str8 = qm.get("type");
                    int parseInt3 = !TextUtils.isEmpty(str8) ? Integer.parseInt(str8) : 0;
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new DynamicListTO(Integer.parseInt(str7), parseInt3));
                    DynamicDetailActivityKt.startDynamicDetailActivity(activity, arrayList, 0);
                    break;
                }
                break;
            case "index":
                SPUtils.setParam(SpKey.EXTRA_MODULE_ID, 10001);
                ActivityStack.INSTANCE.moveFirst(HomeActivity.class);
                break;
            case "score":
                WebViewActivity.INSTANCE.start(activity, BuildConfig.MY_SCORE);
                break;
            case "announcementDetail":
                String str9 = qm.get("id");
                if (!TextUtils.isEmpty(str9)) {
                    NoticeDetailActivity.INSTANCE.start(activity, Integer.parseInt(str9));
                    break;
                }
                break;
            case "rankList":
                String str10 = qm.get("index");
                if (!TextUtils.isEmpty(str10)) {
                    RankingListActivity.start(activity, "", Integer.parseInt(str10), false);
                    break;
                }
                break;
            case "theoryExamPlan":
                ExamListActivity.INSTANCE.start(activity);
                break;
            case "runPrize":
                MyWalletActivityKt.startMyWalletActivity(activity);
                break;
            case "schoolRedRank":
                CommonLiveBus.INSTANCE.getSelectHomeTab().postValue(10001);
                break;
            case "sportsCourses":
                WebViewActivity.INSTANCE.start(activity, activity.getString(R.string.sport_course));
                break;
            case "sportTimeMonitoring":
                GymTrainingActivity.INSTANCE.start(activity);
                break;
            default:
                ToastUtil.INSTANCE.showToast("暂不支持该跳转！");
                break;
        }
        return false;
    }

    private static Map<String, String> parseQuery(Uri uri) {
        if (uri == null) {
            return null;
        }
        String encodedQuery = uri.getEncodedQuery();
        if (TextUtils.isEmpty(encodedQuery)) {
            return null;
        }
        String[] split = encodedQuery.split("&");
        ArrayMap arrayMap = new ArrayMap();
        for (String str : split) {
            int indexOf = str.indexOf(ContainerUtils.KEY_VALUE_DELIMITER);
            if (indexOf != -1) {
                arrayMap.put(str.substring(0, indexOf), str.substring(indexOf + 1));
            } else {
                arrayMap.put(str, null);
            }
        }
        return arrayMap;
    }

    public static void setAliasAndTags() {
        UserInfo userInfo = UserManager.getInstance().getUserInfo();
        UMPushManger.INSTANCE.setAlias(MyApplication.getMInstance(), userInfo.getAlias());
        if (TextUtils.isEmpty(userInfo.getUserTag())) {
            return;
        }
        String[] split = userInfo.getUserTag().split(",");
        if (split.length > 0) {
            Tag[] tagArr = new Tag[split.length];
            for (int i = 0; i < split.length; i++) {
                Tag tag = new Tag();
                tag.setName(split[i]);
                tagArr[i] = tag;
            }
            UMPushManger uMPushManger = UMPushManger.INSTANCE;
            uMPushManger.deleteTags(MyApplication.getMInstance(), split);
            uMPushManger.setTags(MyApplication.getMInstance(), tagArr);
        }
    }

    public static boolean shortLinkJump(Activity activity, String shortLink) {
        if (shortLink.startsWith("zjwh://musicAlbumDetail")) {
            try {
                shortLink = URLDecoder.decode(shortLink, "UTF-8");
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
        }
        Uri parse = Uri.parse(shortLink);
        if (parse == null || !parse.isHierarchical() || !parse.isAbsolute()) {
            return true;
        }
        if (shortLink.startsWith(ZJWH_OVERRIDE_SCHEMA)) {
            int indexOf = shortLink.indexOf("?");
            if (TextUtils.isEmpty(indexOf > 0 ? shortLink.substring(7, indexOf) : shortLink.substring(7))) {
                return true;
            }
            return !jumpWithParam(activity, r5, parseQuery(parse));
        }
        if (!shortLink.startsWith("taobao://") && !shortLink.startsWith("tmall://") && !shortLink.startsWith("tbopen://") && !shortLink.startsWith("weixin://wap/pay?") && !shortLink.startsWith("openapp.jdmobile://") && !shortLink.startsWith("alipays://") && !shortLink.startsWith("sinaweibo://")) {
            return true;
        }
        jumpOtherApp(activity, parse);
        return false;
    }

    public static void webShortLinkJump(Activity activity, String shortLink) {
        Uri parse = Uri.parse(shortLink);
        if (parse != null && parse.isHierarchical() && parse.isAbsolute()) {
            if (shortLink.startsWith(ZJWH_OVERRIDE_SCHEMA)) {
                Log.d("日志", shortLink);
                int indexOf = shortLink.indexOf("?");
                String substring = indexOf > 0 ? shortLink.substring(7, indexOf) : shortLink.substring(7);
                if (TextUtils.isEmpty(substring)) {
                    return;
                }
                jumpWithParam(activity, substring, parseQuery(parse));
                return;
            }
            Log.d("日志", parse + "shortLink" + shortLink);
            jumpOtherApp(activity, parse);
        }
    }
}
