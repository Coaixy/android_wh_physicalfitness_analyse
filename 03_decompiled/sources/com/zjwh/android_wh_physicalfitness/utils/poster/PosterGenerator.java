package com.zjwh.android_wh_physicalfitness.utils.poster;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.ColorRes;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import com.huawei.openalliance.ad.constant.br;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.databinding.LayoutPosterTemplate1Binding;
import com.zjwh.android_wh_physicalfitness.databinding.LayoutPosterTemplate2Binding;
import com.zjwh.android_wh_physicalfitness.databinding.LayoutPosterTemplate4Binding;
import com.zjwh.android_wh_physicalfitness.databinding.LayoutPosterTemplate5Binding;
import com.zjwh.android_wh_physicalfitness.entity.database.LapsBean;
import com.zjwh.android_wh_physicalfitness.entity.database.UserInfo;
import com.zjwh.android_wh_physicalfitness.utils.DateUtil;
import com.zjwh.android_wh_physicalfitness.utils.MyRunningGoalStore;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 E2\u00020\u0001:\u0002EFB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J \u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\"\u0010\u001d\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u001cH\u0002J\"\u0010!\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u001cH\u0002J\u001a\u0010\"\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u001cH\u0002J\u0018\u0010#\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u001cH\u0002J\u001a\u0010$\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u001cH\u0002J\u001a\u0010%\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u001cH\u0002J\u001a\u0010&\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u001cH\u0002J\u001a\u0010'\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u001cH\u0002J\u001a\u0010(\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u001cH\u0002J\"\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020,2\b\b\u0003\u0010.\u001a\u00020/H\u0002J\u0010\u00100\u001a\u00020,2\u0006\u00101\u001a\u000202H\u0002J\u0010\u00103\u001a\u00020,2\u0006\u00104\u001a\u000205H\u0002J\u0010\u00106\u001a\u0002072\u0006\u00108\u001a\u00020/H\u0002JD\u00109\u001a\u00020\u00172\u0006\u0010:\u001a\u00020/2\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u001c2\u0014\u0010;\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0004\u0012\u00020\u00170<H\u0086@¢\u0006\u0002\u0010=J\u000e\u0010>\u001a\u00020/2\u0006\u0010?\u001a\u00020/J0\u0010@\u001a\u0004\u0018\u00010\f2\u0006\u0010:\u001a\u00020/2\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u001cH\u0086@¢\u0006\u0002\u0010AJ\u0006\u0010B\u001a\u00020/J\u0016\u0010C\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u001cJ\u0018\u0010D\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020,H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006G"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/poster/PosterGenerator;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "posterData", "Lcom/zjwh/android_wh_physicalfitness/utils/poster/PosterGenerator$PosterData;", "getPosterData", "()Lcom/zjwh/android_wh_physicalfitness/utils/poster/PosterGenerator$PosterData;", "setPosterData", "(Lcom/zjwh/android_wh_physicalfitness/utils/poster/PosterGenerator$PosterData;)V", "rootView", "Landroid/view/View;", "getRootView", "()Landroid/view/View;", "setRootView", "(Landroid/view/View;)V", "addRoundedCorners", "Landroid/graphics/Bitmap;", "bitmap", "radius", "", "bindLapRowForPoster", "", "row", "item", "Lcom/zjwh/android_wh_physicalfitness/entity/database/LapsBean;", "highlight", "", "createTemplate1", "data", "isShowCity", "isShowCode", "createTemplate2", "createTemplate3", "createTemplate4", "createTemplate5", "createTemplate6", "createTemplate7", "createTemplate8", "createTemplate9", "distanceWithUnitSpannable", "Landroid/text/SpannableStringBuilder;", "valueStr", "", "unitStr", "color", "", "formatLapDurationMmSs", "seconds", "", "formatLapPace", "paceSecPerKm", "", "formatTotalStepsForDisplay", "", "totalSteps", "generatePoster", "templateType", br.f.L, "Lkotlin/Function1;", "(ILcom/zjwh/android_wh_physicalfitness/utils/poster/PosterGenerator$PosterData;ZZLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getNextTemplateType", "currentType", "getPosterView", "(ILcom/zjwh/android_wh_physicalfitness/utils/poster/PosterGenerator$PosterData;ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRandomTemplateType", "setView", "valueWithUnitSpannable", "Companion", "PosterData", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPosterGenerator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PosterGenerator.kt\ncom/zjwh/android_wh_physicalfitness/utils/poster/PosterGenerator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Bitmap.kt\nandroidx/core/graphics/BitmapKt\n*L\n1#1,750:1\n1#2:751\n90#3,6:752\n*S KotlinDebug\n*F\n+ 1 PosterGenerator.kt\ncom/zjwh/android_wh_physicalfitness/utils/poster/PosterGenerator\n*L\n736#1:752,6\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class PosterGenerator {
    public static final int TEMPLATE_TYPE_1 = 1;
    public static final int TEMPLATE_TYPE_2 = 2;
    public static final int TEMPLATE_TYPE_3 = 3;
    public static final int TEMPLATE_TYPE_4 = 4;
    public static final int TEMPLATE_TYPE_5 = 5;
    public static final int TEMPLATE_TYPE_6 = 6;
    public static final int TEMPLATE_TYPE_7 = 7;
    public static final int TEMPLATE_TYPE_8 = 8;
    public static final int TEMPLATE_TYPE_9 = 9;

    @NotNull
    private final Context context;

    @Nullable
    private PosterData posterData;

    @Nullable
    private View rootView;

    @NotNull
    private static final List<String> RANDOM_TEXTS = CollectionsKt.listOf((Object[]) new String[]{"等待助阵倒不如先由自己上阵", "每一步都在充值健康", "用奔跑延伸世界 听回响说慢一点"});

    @NotNull
    private static final List<Integer> RANDOM_BACKGROUND_COLORS = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.drawable.poster_template_bg1), Integer.valueOf(R.drawable.poster_template_bg2), Integer.valueOf(R.drawable.poster_template_bg3), Integer.valueOf(R.drawable.poster_template_bg4), Integer.valueOf(R.drawable.poster_template_bg5), Integer.valueOf(R.drawable.poster_template_bg6)});

    public PosterGenerator(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Bitmap addRoundedCorners(Bitmap bitmap, float radius) {
        if (bitmap.isRecycled()) {
            return bitmap;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new BitmapShader(bitmap, tileMode, tileMode));
        canvas.drawRoundRect(new RectF(0.0f, 0.0f, width, height), radius, radius, paint);
        return createBitmap;
    }

    private final void bindLapRowForPoster(View row, LapsBean item, boolean highlight) {
        String valueOf;
        TextView textView = (TextView) row.findViewById(R.id.tv_lap_index);
        TextView textView2 = (TextView) row.findViewById(R.id.tv_lap_km);
        TextView textView3 = (TextView) row.findViewById(R.id.tv_lap_duration);
        TextView textView4 = (TextView) row.findViewById(R.id.tv_lap_cumulative);
        TextView textView5 = (TextView) row.findViewById(R.id.tv_lap_pace);
        int lapIndex = item.getLapIndex();
        if (highlight) {
            valueOf = lapIndex + " 🚀";
        } else {
            valueOf = String.valueOf(lapIndex);
        }
        textView.setText(valueOf);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String format = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(item.getDistance() / 1000.0d)}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        textView2.setText(format);
        textView3.setText(formatLapDurationMmSs(item.getDuration()));
        textView4.setText(formatLapDurationMmSs(item.getCumulativeDuration()));
        textView5.setText(formatLapPace(item.getAvgPace()));
        int parseColor = Color.parseColor(highlight ? "#98B53D" : "#040507");
        textView.setTextColor(parseColor);
        textView2.setTextColor(parseColor);
        textView3.setTextColor(parseColor);
        textView4.setTextColor(parseColor);
        textView5.setTextColor(parseColor);
        row.setBackgroundColor(highlight ? Color.parseColor("#EAF4CF") : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final View createTemplate1(PosterData data, boolean isShowCity, boolean isShowCode) {
        int sex;
        String obj;
        LayoutPosterTemplate1Binding inflate = LayoutPosterTemplate1Binding.inflate(LayoutInflater.from(this.context).cloneInContext(this.context));
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        ConstraintLayout root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        this.rootView = root;
        this.posterData = data;
        String userName = data.getUserName();
        String str = "";
        Integer num = null;
        if (userName.length() == 0) {
            UserInfo userInfo = UserManager.getInstance().getUserInfo();
            if (userInfo != null) {
                Intrinsics.checkNotNull(userInfo);
                String nickname = userInfo.getNickname();
                userName = (nickname == null || nickname.length() == 0) ? userInfo.getName() : userInfo.getNickname();
            } else {
                userName = null;
            }
            if (userName == null) {
                userName = "";
            }
        }
        inflate.tvName.setText(userName);
        if (data.getUserIcon() != null || UserManager.getInstance().getUserInfo() != null) {
            Context context = this.context;
            String userIcon = data.getUserIcon();
            if (userIcon == null) {
                UserInfo userInfo2 = UserManager.getInstance().getUserInfo();
                userIcon = userInfo2 != null ? userInfo2.getIcon() : null;
            }
            ImageView imageView = inflate.ivHead;
            Integer valueOf = Integer.valueOf(data.getUserSex());
            if (valueOf.intValue() == 0) {
                valueOf = null;
            }
            if (valueOf != null) {
                sex = valueOf.intValue();
            } else {
                UserInfo userInfo3 = UserManager.getInstance().getUserInfo();
                sex = userInfo3 != null ? userInfo3.getSex() : 0;
            }
            Utils.setIcon(context, userIcon, imageView, sex);
        }
        DateUtil dateUtil = DateUtil.INSTANCE;
        String dateFormat = dateUtil.dateFormat("yyyy/M/d", data.getStartTime());
        String dateFormat2 = dateUtil.dateFormat(DateUtil.FORMAT_TYPE_HM, data.getStartTime());
        String dateFormat3 = data.getStopTime() > 0 ? dateUtil.dateFormat(DateUtil.FORMAT_TYPE_HM, data.getStopTime()) : "";
        if (dateFormat3.length() > 0) {
            dateFormat2 = dateFormat2 + "-" + dateFormat3;
        }
        String location = data.getLocation();
        if (location != null) {
            if (!(!StringsKt.isBlank(location))) {
                location = null;
            }
            if (location != null && (obj = StringsKt.trim((CharSequence) location).toString()) != null) {
                str = obj;
            }
        }
        TextView textView = inflate.tvDate;
        StringBuilder sb = new StringBuilder();
        sb.append(dateFormat);
        sb.append(PPSLabelView.Code);
        sb.append(dateFormat2);
        if (isShowCity && str.length() > 0) {
            sb.append(PPSLabelView.Code);
            sb.append(str);
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        textView.setText(sb2);
        inflate.ivQrCode.setVisibility(isShowCode ? 0 : 8);
        inflate.tvCode.setVisibility(isShowCode ? 0 : 8);
        TextView textView2 = inflate.tvDistance;
        String convertKmDouble2 = Utils.convertKmDouble2(data.getTotalDis());
        Intrinsics.checkNotNullExpressionValue(convertKmDouble2, "convertKmDouble2(...)");
        textView2.setText(distanceWithUnitSpannable(convertKmDouble2, "km", R.color.color_text_bright));
        if (data.getMapBitmap() != null) {
            inflate.ivMap.setImageBitmap(data.getMapBitmap());
            inflate.ivMap.setVisibility(0);
        } else {
            inflate.ivMap.setVisibility(8);
        }
        inflate.llDataContainer.setVisibility(0);
        inflate.tvValidDistance.setText(Utils.formatTime(data.getTotalTime()));
        inflate.tvSpeed.setText(Utils.formatSpeed(data.getSpeed()));
        TextView textView3 = inflate.tvCalorie;
        String valueOf2 = String.valueOf(data.getCalorie());
        String string = this.context.getString(R.string.run_detail_calorie_format);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        textView3.setText(valueWithUnitSpannable(valueOf2, StringsKt.replace$default(string, "%d ", "", false, 4, (Object) null)));
        inflate.tvStepAvg.setText(String.valueOf(data.getAvgStep()));
        if (data.getTotalSteps() > 0 && data.getTotalDis() > 0.0d) {
            num = Integer.valueOf((int) ((data.getTotalDis() * 100) / data.getTotalSteps()));
        }
        inflate.tvStep.setText(formatTotalStepsForDisplay(data.getTotalSteps()));
        inflate.tvStride.setText(num != null ? valueWithUnitSpannable(num.toString(), "厘米") : "--");
        TextView textView4 = inflate.tvAscent;
        String valueOf3 = String.valueOf(data.getTotalAscent());
        String string2 = this.context.getString(R.string.run_detail_ascent_format);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        textView4.setText(valueWithUnitSpannable(valueOf3, StringsKt.replace$default(string2, "%d ", "", false, 4, (Object) null)));
        TextView textView5 = inflate.tvPower;
        String valueOf4 = String.valueOf(data.getAvgPower());
        String string3 = this.context.getString(R.string.run_detail_power_format);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        textView5.setText(valueWithUnitSpannable(valueOf4, StringsKt.replace$default(string3, "%d ", "", false, 4, (Object) null)));
        if (data.getChartBitmap() == null || data.getChartBitmap().isRecycled()) {
            inflate.ivChartFlutter.setVisibility(8);
        } else {
            inflate.ivChartFlutter.setImageBitmap(data.getChartBitmap());
            inflate.ivChartFlutter.setVisibility(0);
        }
        inflate.llLapsPosterRows.removeAllViews();
        if (!data.getLapRows().isEmpty()) {
            inflate.llLapsPoster.setVisibility(0);
            LayoutInflater from = LayoutInflater.from(this.context);
            int i = 0;
            for (LapsBean lapsBean : data.getLapRows()) {
                int i2 = i + 1;
                View inflate2 = from.inflate(R.layout.item_run_lap_summary, (ViewGroup) inflate.llLapsPosterRows, false);
                Intrinsics.checkNotNull(inflate2);
                bindLapRowForPoster(inflate2, lapsBean, i == 0);
                inflate.llLapsPosterRows.addView(inflate2);
                i = i2;
            }
        } else {
            inflate.llLapsPoster.setVisibility(8);
        }
        return root;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final View createTemplate2(PosterData data, boolean isShowCity, boolean isShowCode) {
        int sex;
        String obj;
        LayoutPosterTemplate1Binding inflate = LayoutPosterTemplate1Binding.inflate(LayoutInflater.from(this.context).cloneInContext(this.context));
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        ConstraintLayout root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        this.rootView = root;
        this.posterData = data;
        String userName = data.getUserName();
        String str = "";
        Integer num = null;
        if (userName.length() == 0) {
            UserInfo userInfo = UserManager.getInstance().getUserInfo();
            if (userInfo != null) {
                Intrinsics.checkNotNull(userInfo);
                String nickname = userInfo.getNickname();
                userName = (nickname == null || nickname.length() == 0) ? userInfo.getName() : userInfo.getNickname();
            } else {
                userName = null;
            }
            if (userName == null) {
                userName = "";
            }
        }
        inflate.tvName.setText(userName);
        if (data.getUserIcon() != null || UserManager.getInstance().getUserInfo() != null) {
            Context context = this.context;
            String userIcon = data.getUserIcon();
            if (userIcon == null) {
                UserInfo userInfo2 = UserManager.getInstance().getUserInfo();
                userIcon = userInfo2 != null ? userInfo2.getIcon() : null;
            }
            ImageView imageView = inflate.ivHead;
            Integer valueOf = Integer.valueOf(data.getUserSex());
            if (valueOf.intValue() == 0) {
                valueOf = null;
            }
            if (valueOf != null) {
                sex = valueOf.intValue();
            } else {
                UserInfo userInfo3 = UserManager.getInstance().getUserInfo();
                sex = userInfo3 != null ? userInfo3.getSex() : 0;
            }
            Utils.setIcon(context, userIcon, imageView, sex);
        }
        DateUtil dateUtil = DateUtil.INSTANCE;
        String dateFormat = dateUtil.dateFormat("yyyy/M/d", data.getStartTime());
        String dateFormat2 = dateUtil.dateFormat(DateUtil.FORMAT_TYPE_HM, data.getStartTime());
        String dateFormat3 = data.getStopTime() > 0 ? dateUtil.dateFormat(DateUtil.FORMAT_TYPE_HM, data.getStopTime()) : "";
        if (dateFormat3.length() > 0) {
            dateFormat2 = dateFormat2 + "-" + dateFormat3;
        }
        String location = data.getLocation();
        if (location != null) {
            if (!(!StringsKt.isBlank(location))) {
                location = null;
            }
            if (location != null && (obj = StringsKt.trim((CharSequence) location).toString()) != null) {
                str = obj;
            }
        }
        TextView textView = inflate.tvDate;
        StringBuilder sb = new StringBuilder();
        sb.append(dateFormat);
        sb.append(PPSLabelView.Code);
        sb.append(dateFormat2);
        if (isShowCity && str.length() > 0) {
            sb.append(PPSLabelView.Code);
            sb.append(str);
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        textView.setText(sb2);
        inflate.ivQrCode.setVisibility(isShowCode ? 0 : 8);
        inflate.tvCode.setVisibility(isShowCode ? 0 : 8);
        TextView textView2 = inflate.tvDistance;
        String convertKmDouble2 = Utils.convertKmDouble2(data.getTotalDis());
        Intrinsics.checkNotNullExpressionValue(convertKmDouble2, "convertKmDouble2(...)");
        textView2.setText(distanceWithUnitSpannable(convertKmDouble2, "km", R.color.color_text_bright));
        if (data.getMapBitmap() != null) {
            inflate.ivMap.setImageBitmap(data.getMapBitmap());
            inflate.ivMap.setVisibility(0);
        } else {
            inflate.ivMap.setVisibility(8);
        }
        inflate.llDataContainer.setVisibility(0);
        inflate.tvValidDistance.setText(Utils.formatTime(data.getTotalTime()));
        inflate.tvSpeed.setText(Utils.formatSpeed(data.getSpeed()));
        TextView textView3 = inflate.tvCalorie;
        String valueOf2 = String.valueOf(data.getCalorie());
        String string = this.context.getString(R.string.run_detail_calorie_format);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        textView3.setText(valueWithUnitSpannable(valueOf2, StringsKt.replace$default(string, "%d ", "", false, 4, (Object) null)));
        inflate.tvStepAvg.setText(String.valueOf(data.getAvgStep()));
        if (data.getTotalSteps() > 0 && data.getTotalDis() > 0.0d) {
            num = Integer.valueOf((int) ((data.getTotalDis() * 100) / data.getTotalSteps()));
        }
        inflate.tvStep.setText(formatTotalStepsForDisplay(data.getTotalSteps()));
        inflate.tvStride.setText(num != null ? valueWithUnitSpannable(num.toString(), "厘米") : "--");
        TextView textView4 = inflate.tvAscent;
        String valueOf3 = String.valueOf(data.getTotalAscent());
        String string2 = this.context.getString(R.string.run_detail_ascent_format);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        textView4.setText(valueWithUnitSpannable(valueOf3, StringsKt.replace$default(string2, "%d ", "", false, 4, (Object) null)));
        TextView textView5 = inflate.tvPower;
        String valueOf4 = String.valueOf(data.getAvgPower());
        String string3 = this.context.getString(R.string.run_detail_power_format);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        textView5.setText(valueWithUnitSpannable(valueOf4, StringsKt.replace$default(string3, "%d ", "", false, 4, (Object) null)));
        inflate.llLapsPoster.setVisibility(8);
        inflate.ivChartFlutter.setVisibility(8);
        return root;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final View createTemplate3(PosterData data, boolean isShowCode) {
        LayoutPosterTemplate4Binding inflate = LayoutPosterTemplate4Binding.inflate(LayoutInflater.from(this.context));
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        ConstraintLayout root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        this.rootView = root;
        this.posterData = data;
        root.setBackgroundResource(R.drawable.poster_template_bg6);
        inflate.tvDistance.setText(Utils.convertKmDouble2(data.getTotalDis()));
        inflate.tvTime.setText(Utils.formatTime(data.getTotalTime()));
        inflate.tvSpeed.setText(Utils.formatSpeed(data.getSpeed()));
        inflate.tvStepFreq.setText(String.valueOf(data.getAvgStep()));
        Integer valueOf = (data.getTotalSteps() <= 0 || data.getTotalDis() <= 0.0d) ? null : Integer.valueOf((int) ((data.getTotalDis() * 100) / data.getTotalSteps()));
        inflate.tvStep.setText(formatTotalStepsForDisplay(data.getTotalSteps()));
        inflate.tvStride.setText(valueOf != null ? valueWithUnitSpannable(valueOf.toString(), "厘米") : "--");
        TextView textView = inflate.tvCalorie;
        String valueOf2 = String.valueOf(data.getCalorie());
        String string = this.context.getString(R.string.run_detail_calorie_format);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        textView.setText(valueWithUnitSpannable(valueOf2, StringsKt.replace$default(string, "%d ", "", false, 4, (Object) null)));
        TextView textView2 = inflate.tvAscent;
        String valueOf3 = String.valueOf(data.getTotalAscent());
        String string2 = this.context.getString(R.string.run_detail_ascent_format);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        textView2.setText(valueWithUnitSpannable(valueOf3, StringsKt.replace$default(string2, "%d ", "", false, 4, (Object) null)));
        TextView textView3 = inflate.tvPower;
        String valueOf4 = String.valueOf(data.getAvgPower());
        String string3 = this.context.getString(R.string.run_detail_power_format);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        textView3.setText(valueWithUnitSpannable(valueOf4, StringsKt.replace$default(string3, "%d ", "", false, 4, (Object) null)));
        List<String> list = RANDOM_TEXTS;
        inflate.tvRandomText.setText(list.get(new Random().nextInt(list.size())));
        inflate.ivQrCode.setVisibility(isShowCode ? 0 : 8);
        inflate.tvCode.setVisibility(isShowCode ? 0 : 8);
        return root;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final View createTemplate4(PosterData data, boolean isShowCode) {
        LayoutPosterTemplate2Binding inflate = LayoutPosterTemplate2Binding.inflate(LayoutInflater.from(this.context));
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        LinearLayout root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        this.rootView = root;
        this.posterData = data;
        inflate.tvDistance.setText(Utils.convertKmDouble2(data.getTotalDis()));
        inflate.tvTime.setText(Utils.formatTime(data.getTotalTime()));
        inflate.tvSpeed.setText(Utils.formatSpeed(data.getSpeed()));
        inflate.tvStepAvg.setText(String.valueOf(data.getAvgStep()));
        inflate.ivQrCode.setVisibility(isShowCode ? 0 : 8);
        inflate.tvCode.setVisibility(isShowCode ? 0 : 8);
        return root;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final View createTemplate5(PosterData data, boolean isShowCode) {
        LayoutPosterTemplate5Binding inflate = LayoutPosterTemplate5Binding.inflate(LayoutInflater.from(this.context));
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        ConstraintLayout root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        this.rootView = root;
        this.posterData = data;
        root.setBackgroundResource(R.drawable.poster_template_bg4);
        inflate.tvUserName.setText("@" + data.getUserName());
        inflate.tvDistance.setText(Utils.convertKmDouble2(data.getTotalDis()));
        inflate.tvValidDistance.setText(Utils.formatTime(data.getTotalTime()));
        inflate.tvSpeed.setText(Utils.formatSpeed(data.getSpeed()));
        inflate.tvStepAvg.setText(String.valueOf(data.getAvgStep()));
        Integer valueOf = (data.getTotalSteps() <= 0 || data.getTotalDis() <= 0.0d) ? null : Integer.valueOf((int) ((data.getTotalDis() * 100) / data.getTotalSteps()));
        inflate.tvStep.setText(formatTotalStepsForDisplay(data.getTotalSteps()));
        inflate.tvStride.setText(valueOf != null ? valueWithUnitSpannable(valueOf.toString(), "厘米") : "--");
        TextView textView = inflate.tvCalorie;
        String valueOf2 = String.valueOf(data.getCalorie());
        String string = this.context.getString(R.string.run_detail_calorie_format);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        textView.setText(valueWithUnitSpannable(valueOf2, StringsKt.replace$default(string, "%d ", "", false, 4, (Object) null)));
        TextView textView2 = inflate.tvAscent;
        String valueOf3 = String.valueOf(data.getTotalAscent());
        String string2 = this.context.getString(R.string.run_detail_ascent_format);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        textView2.setText(valueWithUnitSpannable(valueOf3, StringsKt.replace$default(string2, "%d ", "", false, 4, (Object) null)));
        TextView textView3 = inflate.tvPower;
        String valueOf4 = String.valueOf(data.getAvgPower());
        String string3 = this.context.getString(R.string.run_detail_power_format);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        textView3.setText(valueWithUnitSpannable(valueOf4, StringsKt.replace$default(string3, "%d ", "", false, 4, (Object) null)));
        List<String> list = RANDOM_TEXTS;
        inflate.tvRandomText.setText(list.get(new Random().nextInt(list.size())));
        inflate.ivQrCode.setVisibility(isShowCode ? 0 : 8);
        inflate.tvCode.setVisibility(isShowCode ? 0 : 8);
        return root;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final View createTemplate6(PosterData data, boolean isShowCode) {
        View createTemplate3 = createTemplate3(data, isShowCode);
        if (createTemplate3 == null) {
            return null;
        }
        createTemplate3.setBackgroundResource(R.drawable.poster_template_bg1);
        return createTemplate3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final View createTemplate7(PosterData data, boolean isShowCode) {
        View createTemplate3 = createTemplate3(data, isShowCode);
        if (createTemplate3 == null) {
            return null;
        }
        createTemplate3.setBackgroundResource(R.drawable.poster_template_bg2);
        return createTemplate3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final View createTemplate8(PosterData data, boolean isShowCode) {
        View createTemplate3 = createTemplate3(data, isShowCode);
        if (createTemplate3 == null) {
            return null;
        }
        createTemplate3.setBackgroundResource(R.drawable.poster_template_bg3);
        return createTemplate3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final View createTemplate9(PosterData data, boolean isShowCode) {
        View createTemplate5 = createTemplate5(data, isShowCode);
        if (createTemplate5 == null) {
            return null;
        }
        createTemplate5.setBackgroundResource(R.drawable.poster_template_bg5);
        return createTemplate5;
    }

    private final SpannableStringBuilder distanceWithUnitSpannable(String valueStr, String unitStr, @ColorRes int color) {
        String str = valueStr + unitStr;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        int color2 = ContextCompat.getColor(this.context, color);
        int applyDimension = (int) TypedValue.applyDimension(2, 30.0f, this.context.getResources().getDisplayMetrics());
        int applyDimension2 = (int) TypedValue.applyDimension(2, 14.0f, this.context.getResources().getDisplayMetrics());
        spannableStringBuilder.setSpan(new AbsoluteSizeSpan(applyDimension), 0, valueStr.length(), 33);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(color2), 0, valueStr.length(), 33);
        if (valueStr.length() < str.length()) {
            spannableStringBuilder.setSpan(new AbsoluteSizeSpan(applyDimension2), valueStr.length(), str.length(), 33);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(color2), valueStr.length(), str.length(), 33);
        }
        return spannableStringBuilder;
    }

    public static /* synthetic */ SpannableStringBuilder distanceWithUnitSpannable$default(PosterGenerator posterGenerator, String str, String str2, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = R.color.color_primary;
        }
        return posterGenerator.distanceWithUnitSpannable(str, str2, i);
    }

    private final String formatLapDurationMmSs(long seconds) {
        long coerceAtLeast = RangesKt.coerceAtLeast(seconds, 0L);
        long j = 60;
        long j2 = coerceAtLeast / j;
        long j3 = coerceAtLeast % j;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String format = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j2), Long.valueOf(j3)}, 2));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    private final String formatLapPace(double paceSecPerKm) {
        if (paceSecPerKm <= 0.0d) {
            return "--";
        }
        int i = (int) (paceSecPerKm * 60);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String format = String.format("%02d'%02d''", Arrays.copyOf(new Object[]{Integer.valueOf(i / 60), Integer.valueOf(i % 60)}, 2));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    private final CharSequence formatTotalStepsForDisplay(int totalSteps) {
        if (totalSteps <= 99999) {
            return String.valueOf(totalSteps);
        }
        double floor = Math.floor(totalSteps / 100.0d) / 100.0d;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String format = String.format(Locale.CHINA, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(floor)}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return valueWithUnitSpannable(format, "W");
    }

    private final SpannableStringBuilder valueWithUnitSpannable(String valueStr, String unitStr) {
        String str = valueStr + PPSLabelView.Code + unitStr;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        int length = valueStr.length() + 1;
        if (length < str.length()) {
            spannableStringBuilder.setSpan(new AbsoluteSizeSpan((int) TypedValue.applyDimension(2, 12.0f, this.context.getResources().getDisplayMetrics())), length, str.length(), 33);
        }
        return spannableStringBuilder;
    }

    @Nullable
    public final Object generatePoster(int i, @NotNull PosterData posterData, boolean z, boolean z2, @NotNull Function1<? super Bitmap, Unit> function1, @NotNull Continuation<? super Unit> continuation) {
        Object withContext = BuildersKt.withContext(Dispatchers.getMain(), new PosterGenerator$generatePoster$2(i, this, posterData, z, z2, function1, null), continuation);
        return withContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? withContext : Unit.INSTANCE;
    }

    public final int getNextTemplateType(int currentType) {
        if (currentType >= 5) {
            return 1;
        }
        return 1 + currentType;
    }

    @Nullable
    public final PosterData getPosterData() {
        return this.posterData;
    }

    @Nullable
    public final Object getPosterView(int i, @NotNull PosterData posterData, boolean z, boolean z2, @NotNull Continuation<? super View> continuation) {
        return BuildersKt.withContext(Dispatchers.getMain(), new PosterGenerator$getPosterView$2(i, this, posterData, z, z2, null), continuation);
    }

    public final int getRandomTemplateType() {
        return RangesKt.random(new IntRange(1, 5), kotlin.random.Random.INSTANCE);
    }

    @Nullable
    public final View getRootView() {
        return this.rootView;
    }

    public final void setPosterData(@Nullable PosterData posterData) {
        this.posterData = posterData;
    }

    public final void setRootView(@Nullable View view) {
        this.rootView = view;
    }

    public final void setView(boolean isShowCity, boolean isShowCode) {
        String obj;
        View view = this.rootView;
        if (view != null) {
            View findViewById = view.findViewById(R.id.iv_qr_code);
            if (findViewById != null) {
                Intrinsics.checkNotNull(findViewById);
                findViewById.setVisibility(isShowCode ? 0 : 8);
            }
            View findViewById2 = view.findViewById(R.id.tv_code);
            if (findViewById2 != null) {
                Intrinsics.checkNotNull(findViewById2);
                findViewById2.setVisibility(isShowCode ? 0 : 8);
            }
            View findViewById3 = view.findViewById(R.id.tv_date);
            if (findViewById3 != null) {
                Intrinsics.checkNotNull(findViewById3);
                TextView textView = (TextView) findViewById3.findViewById(R.id.tv_date);
                PosterData posterData = this.posterData;
                if (posterData != null) {
                    DateUtil dateUtil = DateUtil.INSTANCE;
                    String dateFormat = dateUtil.dateFormat("yyyy/M/d", posterData.getStartTime());
                    String dateFormat2 = dateUtil.dateFormat(DateUtil.FORMAT_TYPE_HM, posterData.getStartTime());
                    String str = "";
                    String dateFormat3 = posterData.getStopTime() > 0 ? dateUtil.dateFormat(DateUtil.FORMAT_TYPE_HM, posterData.getStopTime()) : "";
                    if (dateFormat3.length() > 0) {
                        dateFormat2 = dateFormat2 + "-" + dateFormat3;
                    }
                    String location = posterData.getLocation();
                    if (location != null) {
                        if (!(!StringsKt.isBlank(location))) {
                            location = null;
                        }
                        if (location != null && (obj = StringsKt.trim((CharSequence) location).toString()) != null) {
                            str = obj;
                        }
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append(dateFormat);
                    sb.append(PPSLabelView.Code);
                    sb.append(dateFormat2);
                    if (isShowCity && str.length() > 0) {
                        sb.append(PPSLabelView.Code);
                        sb.append(str);
                    }
                    String sb2 = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
                    textView.setText(sb2);
                }
            }
        }
    }

    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b5\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001Bã\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0014\u001a\u00020\b\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u0017\u001a\u00020\b\u0012\b\b\u0002\u0010\u0018\u001a\u00020\b\u0012\b\b\u0002\u0010\u0019\u001a\u00020\b\u0012\b\b\u0002\u0010\u001a\u001a\u00020\b\u0012\b\b\u0002\u0010\u001b\u001a\u00020\b\u0012\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d¢\u0006\u0002\u0010\u001fJ\t\u0010<\u001a\u00020\u0003HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\t\u0010>\u001a\u00020\u000bHÆ\u0003J\t\u0010?\u001a\u00020\u000bHÆ\u0003J\t\u0010@\u001a\u00020\u000bHÆ\u0003J\t\u0010A\u001a\u00020\bHÆ\u0003J\t\u0010B\u001a\u00020\u0005HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\t\u0010D\u001a\u00020\bHÆ\u0003J\t\u0010E\u001a\u00020\bHÆ\u0003J\t\u0010F\u001a\u00020\bHÆ\u0003J\t\u0010G\u001a\u00020\u0005HÆ\u0003J\t\u0010H\u001a\u00020\bHÆ\u0003J\t\u0010I\u001a\u00020\bHÆ\u0003J\u000f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dHÆ\u0003J\t\u0010K\u001a\u00020\u0003HÆ\u0003J\t\u0010L\u001a\u00020\bHÆ\u0003J\t\u0010M\u001a\u00020\u0005HÆ\u0003J\t\u0010N\u001a\u00020\u000bHÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u000eHÆ\u0003Jõ\u0001\u0010R\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010\u0012\u001a\u00020\u000b2\b\b\u0002\u0010\u0013\u001a\u00020\u000b2\b\b\u0002\u0010\u0014\u001a\u00020\b2\b\b\u0002\u0010\u0015\u001a\u00020\u00052\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u0017\u001a\u00020\b2\b\b\u0002\u0010\u0018\u001a\u00020\b2\b\b\u0002\u0010\u0019\u001a\u00020\b2\b\b\u0002\u0010\u001a\u001a\u00020\b2\b\b\u0002\u0010\u001b\u001a\u00020\b2\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dHÆ\u0001J\u0013\u0010S\u001a\u00020T2\b\u0010U\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010V\u001a\u00020\bHÖ\u0001J\t\u0010W\u001a\u00020\u000bHÖ\u0001R\u0011\u0010\u0019\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!R\u0011\u0010\u0017\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b#\u0010!R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b*\u0010%R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b+\u0010)R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0011\u0010\u0013\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b0\u0010)R\u0011\u0010\u0014\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b1\u0010!R\u0011\u0010\u0012\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b2\u0010)R\u0011\u0010\u0011\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b3\u0010)R\u0011\u0010\u0015\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b4\u0010/R\u0011\u0010\u0018\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b5\u0010!R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u0010-R\u0011\u0010\u001a\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b7\u0010!R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b8\u0010/R\u0013\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b9\u0010)R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b:\u0010)R\u0011\u0010\u001b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b;\u0010!¨\u0006X"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/poster/PosterGenerator$PosterData;", "", "totalDis", "", "totalTime", "", "speed", "avgStep", "", "startTime", "userName", "", "userIcon", "mapBitmap", "Landroid/graphics/Bitmap;", "chartBitmap", NotificationCompat.CATEGORY_PROGRESS, "statusText", "statusCompleteDetail", "stateIcon", "statusBackgroundRes", "stopTime", "location", MyRunningGoalStore.TYPE_PACE_CALORIE, "totalAscent", "avgPower", "totalSteps", "userSex", "lapRows", "", "Lcom/zjwh/android_wh_physicalfitness/entity/database/LapsBean;", "(DJDIJLjava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJLjava/lang/String;IIIIILjava/util/List;)V", "getAvgPower", "()I", "getAvgStep", "getCalorie", "getChartBitmap", "()Landroid/graphics/Bitmap;", "getLapRows", "()Ljava/util/List;", "getLocation", "()Ljava/lang/String;", "getMapBitmap", "getProgress", "getSpeed", "()D", "getStartTime", "()J", "getStateIcon", "getStatusBackgroundRes", "getStatusCompleteDetail", "getStatusText", "getStopTime", "getTotalAscent", "getTotalDis", "getTotalSteps", "getTotalTime", "getUserIcon", "getUserName", "getUserSex", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class PosterData {
        private final int avgPower;
        private final int avgStep;
        private final int calorie;

        @Nullable
        private final Bitmap chartBitmap;

        @NotNull
        private final List<LapsBean> lapRows;

        @Nullable
        private final String location;

        @Nullable
        private final Bitmap mapBitmap;

        @Nullable
        private final String progress;
        private final double speed;
        private final long startTime;

        @NotNull
        private final String stateIcon;
        private final int statusBackgroundRes;

        @NotNull
        private final String statusCompleteDetail;

        @NotNull
        private final String statusText;
        private final long stopTime;
        private final int totalAscent;
        private final double totalDis;
        private final int totalSteps;
        private final long totalTime;

        @Nullable
        private final String userIcon;

        @NotNull
        private final String userName;
        private final int userSex;

        /* JADX WARN: Multi-variable type inference failed */
        public PosterData(double d, long j, double d2, int i, long j2, @NotNull String userName, @Nullable String str, @Nullable Bitmap bitmap, @Nullable Bitmap bitmap2, @Nullable String str2, @NotNull String statusText, @NotNull String statusCompleteDetail, @NotNull String stateIcon, int i2, long j3, @Nullable String str3, int i3, int i4, int i5, int i6, int i7, @NotNull List<? extends LapsBean> lapRows) {
            Intrinsics.checkNotNullParameter(userName, "userName");
            Intrinsics.checkNotNullParameter(statusText, "statusText");
            Intrinsics.checkNotNullParameter(statusCompleteDetail, "statusCompleteDetail");
            Intrinsics.checkNotNullParameter(stateIcon, "stateIcon");
            Intrinsics.checkNotNullParameter(lapRows, "lapRows");
            this.totalDis = d;
            this.totalTime = j;
            this.speed = d2;
            this.avgStep = i;
            this.startTime = j2;
            this.userName = userName;
            this.userIcon = str;
            this.mapBitmap = bitmap;
            this.chartBitmap = bitmap2;
            this.progress = str2;
            this.statusText = statusText;
            this.statusCompleteDetail = statusCompleteDetail;
            this.stateIcon = stateIcon;
            this.statusBackgroundRes = i2;
            this.stopTime = j3;
            this.location = str3;
            this.calorie = i3;
            this.totalAscent = i4;
            this.avgPower = i5;
            this.totalSteps = i6;
            this.userSex = i7;
            this.lapRows = lapRows;
        }

        /* renamed from: component1, reason: from getter */
        public final double getTotalDis() {
            return this.totalDis;
        }

        @Nullable
        /* renamed from: component10, reason: from getter */
        public final String getProgress() {
            return this.progress;
        }

        @NotNull
        /* renamed from: component11, reason: from getter */
        public final String getStatusText() {
            return this.statusText;
        }

        @NotNull
        /* renamed from: component12, reason: from getter */
        public final String getStatusCompleteDetail() {
            return this.statusCompleteDetail;
        }

        @NotNull
        /* renamed from: component13, reason: from getter */
        public final String getStateIcon() {
            return this.stateIcon;
        }

        /* renamed from: component14, reason: from getter */
        public final int getStatusBackgroundRes() {
            return this.statusBackgroundRes;
        }

        /* renamed from: component15, reason: from getter */
        public final long getStopTime() {
            return this.stopTime;
        }

        @Nullable
        /* renamed from: component16, reason: from getter */
        public final String getLocation() {
            return this.location;
        }

        /* renamed from: component17, reason: from getter */
        public final int getCalorie() {
            return this.calorie;
        }

        /* renamed from: component18, reason: from getter */
        public final int getTotalAscent() {
            return this.totalAscent;
        }

        /* renamed from: component19, reason: from getter */
        public final int getAvgPower() {
            return this.avgPower;
        }

        /* renamed from: component2, reason: from getter */
        public final long getTotalTime() {
            return this.totalTime;
        }

        /* renamed from: component20, reason: from getter */
        public final int getTotalSteps() {
            return this.totalSteps;
        }

        /* renamed from: component21, reason: from getter */
        public final int getUserSex() {
            return this.userSex;
        }

        @NotNull
        public final List<LapsBean> component22() {
            return this.lapRows;
        }

        /* renamed from: component3, reason: from getter */
        public final double getSpeed() {
            return this.speed;
        }

        /* renamed from: component4, reason: from getter */
        public final int getAvgStep() {
            return this.avgStep;
        }

        /* renamed from: component5, reason: from getter */
        public final long getStartTime() {
            return this.startTime;
        }

        @NotNull
        /* renamed from: component6, reason: from getter */
        public final String getUserName() {
            return this.userName;
        }

        @Nullable
        /* renamed from: component7, reason: from getter */
        public final String getUserIcon() {
            return this.userIcon;
        }

        @Nullable
        /* renamed from: component8, reason: from getter */
        public final Bitmap getMapBitmap() {
            return this.mapBitmap;
        }

        @Nullable
        /* renamed from: component9, reason: from getter */
        public final Bitmap getChartBitmap() {
            return this.chartBitmap;
        }

        @NotNull
        public final PosterData copy(double totalDis, long totalTime, double speed, int avgStep, long startTime, @NotNull String userName, @Nullable String userIcon, @Nullable Bitmap mapBitmap, @Nullable Bitmap chartBitmap, @Nullable String progress, @NotNull String statusText, @NotNull String statusCompleteDetail, @NotNull String stateIcon, int statusBackgroundRes, long stopTime, @Nullable String location, int calorie, int totalAscent, int avgPower, int totalSteps, int userSex, @NotNull List<? extends LapsBean> lapRows) {
            Intrinsics.checkNotNullParameter(userName, "userName");
            Intrinsics.checkNotNullParameter(statusText, "statusText");
            Intrinsics.checkNotNullParameter(statusCompleteDetail, "statusCompleteDetail");
            Intrinsics.checkNotNullParameter(stateIcon, "stateIcon");
            Intrinsics.checkNotNullParameter(lapRows, "lapRows");
            return new PosterData(totalDis, totalTime, speed, avgStep, startTime, userName, userIcon, mapBitmap, chartBitmap, progress, statusText, statusCompleteDetail, stateIcon, statusBackgroundRes, stopTime, location, calorie, totalAscent, avgPower, totalSteps, userSex, lapRows);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PosterData)) {
                return false;
            }
            PosterData posterData = (PosterData) other;
            return Double.compare(this.totalDis, posterData.totalDis) == 0 && this.totalTime == posterData.totalTime && Double.compare(this.speed, posterData.speed) == 0 && this.avgStep == posterData.avgStep && this.startTime == posterData.startTime && Intrinsics.areEqual(this.userName, posterData.userName) && Intrinsics.areEqual(this.userIcon, posterData.userIcon) && Intrinsics.areEqual(this.mapBitmap, posterData.mapBitmap) && Intrinsics.areEqual(this.chartBitmap, posterData.chartBitmap) && Intrinsics.areEqual(this.progress, posterData.progress) && Intrinsics.areEqual(this.statusText, posterData.statusText) && Intrinsics.areEqual(this.statusCompleteDetail, posterData.statusCompleteDetail) && Intrinsics.areEqual(this.stateIcon, posterData.stateIcon) && this.statusBackgroundRes == posterData.statusBackgroundRes && this.stopTime == posterData.stopTime && Intrinsics.areEqual(this.location, posterData.location) && this.calorie == posterData.calorie && this.totalAscent == posterData.totalAscent && this.avgPower == posterData.avgPower && this.totalSteps == posterData.totalSteps && this.userSex == posterData.userSex && Intrinsics.areEqual(this.lapRows, posterData.lapRows);
        }

        public final int getAvgPower() {
            return this.avgPower;
        }

        public final int getAvgStep() {
            return this.avgStep;
        }

        public final int getCalorie() {
            return this.calorie;
        }

        @Nullable
        public final Bitmap getChartBitmap() {
            return this.chartBitmap;
        }

        @NotNull
        public final List<LapsBean> getLapRows() {
            return this.lapRows;
        }

        @Nullable
        public final String getLocation() {
            return this.location;
        }

        @Nullable
        public final Bitmap getMapBitmap() {
            return this.mapBitmap;
        }

        @Nullable
        public final String getProgress() {
            return this.progress;
        }

        public final double getSpeed() {
            return this.speed;
        }

        public final long getStartTime() {
            return this.startTime;
        }

        @NotNull
        public final String getStateIcon() {
            return this.stateIcon;
        }

        public final int getStatusBackgroundRes() {
            return this.statusBackgroundRes;
        }

        @NotNull
        public final String getStatusCompleteDetail() {
            return this.statusCompleteDetail;
        }

        @NotNull
        public final String getStatusText() {
            return this.statusText;
        }

        public final long getStopTime() {
            return this.stopTime;
        }

        public final int getTotalAscent() {
            return this.totalAscent;
        }

        public final double getTotalDis() {
            return this.totalDis;
        }

        public final int getTotalSteps() {
            return this.totalSteps;
        }

        public final long getTotalTime() {
            return this.totalTime;
        }

        @Nullable
        public final String getUserIcon() {
            return this.userIcon;
        }

        @NotNull
        public final String getUserName() {
            return this.userName;
        }

        public final int getUserSex() {
            return this.userSex;
        }

        public int hashCode() {
            int hashCode = ((((((((((Double.hashCode(this.totalDis) * 31) + Long.hashCode(this.totalTime)) * 31) + Double.hashCode(this.speed)) * 31) + Integer.hashCode(this.avgStep)) * 31) + Long.hashCode(this.startTime)) * 31) + this.userName.hashCode()) * 31;
            String str = this.userIcon;
            int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
            Bitmap bitmap = this.mapBitmap;
            int hashCode3 = (hashCode2 + (bitmap == null ? 0 : bitmap.hashCode())) * 31;
            Bitmap bitmap2 = this.chartBitmap;
            int hashCode4 = (hashCode3 + (bitmap2 == null ? 0 : bitmap2.hashCode())) * 31;
            String str2 = this.progress;
            int hashCode5 = (((((((((((hashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.statusText.hashCode()) * 31) + this.statusCompleteDetail.hashCode()) * 31) + this.stateIcon.hashCode()) * 31) + Integer.hashCode(this.statusBackgroundRes)) * 31) + Long.hashCode(this.stopTime)) * 31;
            String str3 = this.location;
            return ((((((((((((hashCode5 + (str3 != null ? str3.hashCode() : 0)) * 31) + Integer.hashCode(this.calorie)) * 31) + Integer.hashCode(this.totalAscent)) * 31) + Integer.hashCode(this.avgPower)) * 31) + Integer.hashCode(this.totalSteps)) * 31) + Integer.hashCode(this.userSex)) * 31) + this.lapRows.hashCode();
        }

        @NotNull
        public String toString() {
            return "PosterData(totalDis=" + this.totalDis + ", totalTime=" + this.totalTime + ", speed=" + this.speed + ", avgStep=" + this.avgStep + ", startTime=" + this.startTime + ", userName=" + this.userName + ", userIcon=" + this.userIcon + ", mapBitmap=" + this.mapBitmap + ", chartBitmap=" + this.chartBitmap + ", progress=" + this.progress + ", statusText=" + this.statusText + ", statusCompleteDetail=" + this.statusCompleteDetail + ", stateIcon=" + this.stateIcon + ", statusBackgroundRes=" + this.statusBackgroundRes + ", stopTime=" + this.stopTime + ", location=" + this.location + ", calorie=" + this.calorie + ", totalAscent=" + this.totalAscent + ", avgPower=" + this.avgPower + ", totalSteps=" + this.totalSteps + ", userSex=" + this.userSex + ", lapRows=" + this.lapRows + ")";
        }

        public /* synthetic */ PosterData(double d, long j, double d2, int i, long j2, String str, String str2, Bitmap bitmap, Bitmap bitmap2, String str3, String str4, String str5, String str6, int i2, long j3, String str7, int i3, int i4, int i5, int i6, int i7, List list, int i8, DefaultConstructorMarker defaultConstructorMarker) {
            this(d, j, d2, i, j2, str, str2, (i8 & 128) != 0 ? null : bitmap, (i8 & 256) != 0 ? null : bitmap2, (i8 & 512) != 0 ? null : str3, (i8 & 1024) != 0 ? "成绩达标" : str4, (i8 & 2048) != 0 ? "" : str5, (i8 & 4096) != 0 ? "" : str6, (i8 & 8192) != 0 ? 0 : i2, (i8 & 16384) != 0 ? 0L : j3, (32768 & i8) != 0 ? null : str7, (65536 & i8) != 0 ? 0 : i3, (131072 & i8) != 0 ? 0 : i4, (262144 & i8) != 0 ? 0 : i5, (524288 & i8) != 0 ? 0 : i6, (1048576 & i8) != 0 ? 0 : i7, (i8 & 2097152) != 0 ? CollectionsKt.emptyList() : list);
        }
    }
}
