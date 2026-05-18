package com.zjwh.android_wh_physicalfitness.mvi.setting.metronome;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.SeekBar;
import com.huawei.openalliance.ad.constant.br;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.databinding.DialogMetronomeSettingsBinding;
import com.zjwh.android_wh_physicalfitness.mvi.setting.metronome.MetronomeSettingsDialog;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.music.VoiceManager;
import com.zjwh.android_wh_physicalfitness.utils.music.VoicePackId;
import com.zjwh.android_wh_physicalfitness.view.SettingBar;
import com.zjwh.android_wh_physicalfitness.view.SwitchButton;
import com.zjwh.android_wh_physicalfitness.view.dialog.RollSelectDialog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntProgression;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0002J\u0012\u0010\u0011\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0014J\b\u0010\u0014\u001a\u00020\u000fH\u0002J\b\u0010\u0015\u001a\u00020\u000fH\u0002J\b\u0010\u0016\u001a\u00020\u000fH\u0002J\b\u0010\u0017\u001a\u00020\u000fH\u0002J\b\u0010\u0018\u001a\u00020\u000fH\u0002J\b\u0010\u0019\u001a\u00020\u000fH\u0002J\b\u0010\u001a\u001a\u00020\u000fH\u0002J\b\u0010\u001b\u001a\u00020\u000fH\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/setting/metronome/MetronomeSettingsDialog;", "Landroid/app/Dialog;", "context", "Landroid/content/Context;", "initialConfig", "Lcom/zjwh/android_wh_physicalfitness/mvi/setting/metronome/MetronomeConfig;", "(Landroid/content/Context;Lcom/zjwh/android_wh_physicalfitness/mvi/setting/metronome/MetronomeConfig;)V", "binding", "Lcom/zjwh/android_wh_physicalfitness/databinding/DialogMetronomeSettingsBinding;", "currentConfig", "metronomeManager", "Lcom/zjwh/android_wh_physicalfitness/mvi/setting/metronome/MetronomeManager;", "voiceManager", "Lcom/zjwh/android_wh_physicalfitness/utils/music/VoiceManager;", br.b.C, "", "initViews", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "setupListeners", "setupWindow", "showCustomBpmDialog", "showMetronomeTypeDialog", "showPresetAudioDialog", "showPresetBeatDialog", "updateUI", "updateVoiceSwitchUi", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMetronomeSettingsDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MetronomeSettingsDialog.kt\ncom/zjwh/android_wh_physicalfitness/mvi/setting/metronome/MetronomeSettingsDialog\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,266:1\n11065#2:267\n11400#2,3:268\n11065#2:271\n11400#2,3:272\n11065#2:279\n11400#2,3:280\n1549#3:275\n1620#3,3:276\n*S KotlinDebug\n*F\n+ 1 MetronomeSettingsDialog.kt\ncom/zjwh/android_wh_physicalfitness/mvi/setting/metronome/MetronomeSettingsDialog\n*L\n171#1:267\n171#1:268,3\n192#1:271\n192#1:272,3\n241#1:279\n241#1:280,3\n216#1:275\n216#1:276,3\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class MetronomeSettingsDialog extends Dialog {
    private DialogMetronomeSettingsBinding binding;

    @NotNull
    private MetronomeConfig currentConfig;

    @NotNull
    private final MetronomeConfig initialConfig;

    @NotNull
    private final MetronomeManager metronomeManager;

    @NotNull
    private final VoiceManager voiceManager;

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MetronomeType.values().length];
            try {
                iArr[MetronomeType.PRESET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MetronomeType.CUSTOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MetronomeSettingsDialog(@NotNull Context context, @NotNull MetronomeConfig initialConfig) {
        super(context, R.style.BaseDialogTheme);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(initialConfig, "initialConfig");
        this.initialConfig = initialConfig;
        this.currentConfig = MetronomeConfig.copy$default(initialConfig, false, null, null, 0, 0, null, null, 127, null);
        this.metronomeManager = MetronomeManager.INSTANCE.getInstance();
        this.voiceManager = VoiceManager.INSTANCE.getInstance(context);
    }

    private final void initViews() {
        DialogMetronomeSettingsBinding dialogMetronomeSettingsBinding = this.binding;
        DialogMetronomeSettingsBinding dialogMetronomeSettingsBinding2 = null;
        if (dialogMetronomeSettingsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogMetronomeSettingsBinding = null;
        }
        dialogMetronomeSettingsBinding.switchMetronomeEnable.setChecked(this.currentConfig.isEnabled());
        DialogMetronomeSettingsBinding dialogMetronomeSettingsBinding3 = this.binding;
        if (dialogMetronomeSettingsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogMetronomeSettingsBinding3 = null;
        }
        dialogMetronomeSettingsBinding3.seekBarVolume.setProgress(this.currentConfig.getVolume());
        DialogMetronomeSettingsBinding dialogMetronomeSettingsBinding4 = this.binding;
        if (dialogMetronomeSettingsBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            dialogMetronomeSettingsBinding2 = dialogMetronomeSettingsBinding4;
        }
        dialogMetronomeSettingsBinding2.tvVolumeValue.setText(this.currentConfig.getVolume() + "%");
    }

    private final void setupListeners() {
        DialogMetronomeSettingsBinding dialogMetronomeSettingsBinding = this.binding;
        DialogMetronomeSettingsBinding dialogMetronomeSettingsBinding2 = null;
        if (dialogMetronomeSettingsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogMetronomeSettingsBinding = null;
        }
        dialogMetronomeSettingsBinding.switchMetronomeEnable.setOnCheckedChangeListener(new SwitchButton.OnCheckedChangeListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.setting.metronome.MetronomeSettingsDialog$setupListeners$1
            @Override // com.zjwh.android_wh_physicalfitness.view.SwitchButton.OnCheckedChangeListener
            public void onCheckedChanged(@NotNull SwitchButton button, boolean checked) {
                MetronomeConfig metronomeConfig;
                MetronomeManager metronomeManager;
                MetronomeConfig metronomeConfig2;
                MetronomeConfig metronomeConfig3;
                MetronomeManager metronomeManager2;
                MetronomeManager metronomeManager3;
                Intrinsics.checkNotNullParameter(button, "button");
                metronomeConfig = MetronomeSettingsDialog.this.currentConfig;
                metronomeConfig.setEnabled(checked);
                MetronomeSettingsDialog.this.updateUI();
                metronomeManager = MetronomeSettingsDialog.this.metronomeManager;
                metronomeConfig2 = MetronomeSettingsDialog.this.currentConfig;
                metronomeManager.updateConfig(metronomeConfig2);
                metronomeConfig3 = MetronomeSettingsDialog.this.currentConfig;
                if (metronomeConfig3.isEnabled()) {
                    metronomeManager3 = MetronomeSettingsDialog.this.metronomeManager;
                    metronomeManager3.start();
                } else {
                    metronomeManager2 = MetronomeSettingsDialog.this.metronomeManager;
                    metronomeManager2.stop();
                }
            }
        });
        DialogMetronomeSettingsBinding dialogMetronomeSettingsBinding3 = this.binding;
        if (dialogMetronomeSettingsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogMetronomeSettingsBinding3 = null;
        }
        dialogMetronomeSettingsBinding3.settingMetronomeType.setOnClickListener(new View.OnClickListener() { // from class: qc0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MetronomeSettingsDialog.setupListeners$lambda$1(MetronomeSettingsDialog.this, view);
            }
        });
        DialogMetronomeSettingsBinding dialogMetronomeSettingsBinding4 = this.binding;
        if (dialogMetronomeSettingsBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogMetronomeSettingsBinding4 = null;
        }
        dialogMetronomeSettingsBinding4.settingBeatFrequency.setOnClickListener(new View.OnClickListener() { // from class: rc0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MetronomeSettingsDialog.setupListeners$lambda$2(MetronomeSettingsDialog.this, view);
            }
        });
        DialogMetronomeSettingsBinding dialogMetronomeSettingsBinding5 = this.binding;
        if (dialogMetronomeSettingsBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogMetronomeSettingsBinding5 = null;
        }
        dialogMetronomeSettingsBinding5.settingBeatStyle.setOnClickListener(new View.OnClickListener() { // from class: sc0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MetronomeSettingsDialog.setupListeners$lambda$3(MetronomeSettingsDialog.this, view);
            }
        });
        DialogMetronomeSettingsBinding dialogMetronomeSettingsBinding6 = this.binding;
        if (dialogMetronomeSettingsBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogMetronomeSettingsBinding6 = null;
        }
        dialogMetronomeSettingsBinding6.seekBarVolume.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.setting.metronome.MetronomeSettingsDialog$setupListeners$5
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(@Nullable SeekBar seekBar, int progress, boolean fromUser) {
                MetronomeConfig metronomeConfig;
                DialogMetronomeSettingsBinding dialogMetronomeSettingsBinding7;
                MetronomeManager metronomeManager;
                MetronomeConfig metronomeConfig2;
                MetronomeConfig metronomeConfig3;
                MetronomeManager metronomeManager2;
                if (fromUser) {
                    metronomeConfig = MetronomeSettingsDialog.this.currentConfig;
                    metronomeConfig.setVolume(progress);
                    dialogMetronomeSettingsBinding7 = MetronomeSettingsDialog.this.binding;
                    if (dialogMetronomeSettingsBinding7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        dialogMetronomeSettingsBinding7 = null;
                    }
                    dialogMetronomeSettingsBinding7.tvVolumeValue.setText(progress + "%");
                    metronomeManager = MetronomeSettingsDialog.this.metronomeManager;
                    metronomeConfig2 = MetronomeSettingsDialog.this.currentConfig;
                    metronomeManager.updateConfig(metronomeConfig2);
                    metronomeConfig3 = MetronomeSettingsDialog.this.currentConfig;
                    if (metronomeConfig3.isEnabled()) {
                        metronomeManager2 = MetronomeSettingsDialog.this.metronomeManager;
                        metronomeManager2.start();
                    }
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(@Nullable SeekBar seekBar) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(@Nullable SeekBar seekBar) {
            }
        });
        DialogMetronomeSettingsBinding dialogMetronomeSettingsBinding7 = this.binding;
        if (dialogMetronomeSettingsBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogMetronomeSettingsBinding7 = null;
        }
        ImageView dialogClose = dialogMetronomeSettingsBinding7.dialogClose;
        Intrinsics.checkNotNullExpressionValue(dialogClose, "dialogClose");
        AppExtendKt.setOnClickListen$default(dialogClose, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.setting.metronome.MetronomeSettingsDialog$setupListeners$6
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                MetronomeSettingsDialog.this.dismiss();
            }
        }, 1, null);
        DialogMetronomeSettingsBinding dialogMetronomeSettingsBinding8 = this.binding;
        if (dialogMetronomeSettingsBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogMetronomeSettingsBinding8 = null;
        }
        SettingBar settingVoiceFemale = dialogMetronomeSettingsBinding8.settingVoiceFemale;
        Intrinsics.checkNotNullExpressionValue(settingVoiceFemale, "settingVoiceFemale");
        AppExtendKt.setOnClickListen$default(settingVoiceFemale, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.setting.metronome.MetronomeSettingsDialog$setupListeners$7
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                VoiceManager voiceManager;
                VoiceManager voiceManager2;
                voiceManager = MetronomeSettingsDialog.this.voiceManager;
                VoicePackId selectedVoicePackId = voiceManager.getSelectedVoicePackId();
                VoicePackId voicePackId = VoicePackId.STANDARD_FEMALE;
                if (selectedVoicePackId == voicePackId) {
                    return;
                }
                voiceManager2 = MetronomeSettingsDialog.this.voiceManager;
                voiceManager2.setSelectedVoicePackId(voicePackId);
                MetronomeSettingsDialog.this.updateVoiceSwitchUi();
            }
        }, 1, null);
        DialogMetronomeSettingsBinding dialogMetronomeSettingsBinding9 = this.binding;
        if (dialogMetronomeSettingsBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            dialogMetronomeSettingsBinding2 = dialogMetronomeSettingsBinding9;
        }
        SettingBar settingVoiceMale = dialogMetronomeSettingsBinding2.settingVoiceMale;
        Intrinsics.checkNotNullExpressionValue(settingVoiceMale, "settingVoiceMale");
        AppExtendKt.setOnClickListen$default(settingVoiceMale, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.setting.metronome.MetronomeSettingsDialog$setupListeners$8
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                VoiceManager voiceManager;
                VoiceManager voiceManager2;
                voiceManager = MetronomeSettingsDialog.this.voiceManager;
                VoicePackId selectedVoicePackId = voiceManager.getSelectedVoicePackId();
                VoicePackId voicePackId = VoicePackId.STANDARD_MALE;
                if (selectedVoicePackId == voicePackId) {
                    return;
                }
                voiceManager2 = MetronomeSettingsDialog.this.voiceManager;
                voiceManager2.setSelectedVoicePackId(voicePackId);
                MetronomeSettingsDialog.this.updateVoiceSwitchUi();
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupListeners$lambda$1(MetronomeSettingsDialog this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.showMetronomeTypeDialog();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupListeners$lambda$2(MetronomeSettingsDialog this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        int i = WhenMappings.$EnumSwitchMapping$0[this$0.currentConfig.getType().ordinal()];
        if (i == 1) {
            this$0.showPresetBeatDialog();
        } else {
            if (i != 2) {
                return;
            }
            this$0.showCustomBpmDialog();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupListeners$lambda$3(MetronomeSettingsDialog this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.showPresetAudioDialog();
    }

    private final void setupWindow() {
        Window window = getWindow();
        if (window != null) {
            window.setGravity(80);
            window.setLayout(-1, -2);
        }
    }

    private final void showCustomBpmDialog() {
        IntProgression step = RangesKt.step(new IntRange(150, 210), 10);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(step, 10));
        Iterator<Integer> it = step.iterator();
        while (it.hasNext()) {
            arrayList.add(((IntIterator) it).nextInt() + "次/分钟");
        }
        final List list = CollectionsKt.toList(RangesKt.step(new IntRange(150, 210), 10));
        String str = this.currentConfig.getCustomBpm() + "次/分钟";
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        new RollSelectDialog.Builder(context, "选择节拍频率", new ArrayList(arrayList), str, new Function1<Integer, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.setting.metronome.MetronomeSettingsDialog$showCustomBpmDialog$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final void invoke(int i) {
                MetronomeConfig metronomeConfig;
                MetronomeManager metronomeManager;
                MetronomeConfig metronomeConfig2;
                MetronomeConfig metronomeConfig3;
                MetronomeManager metronomeManager2;
                metronomeConfig = MetronomeSettingsDialog.this.currentConfig;
                metronomeConfig.setCustomBpm(list.get(i).intValue());
                MetronomeSettingsDialog.this.updateUI();
                metronomeManager = MetronomeSettingsDialog.this.metronomeManager;
                metronomeConfig2 = MetronomeSettingsDialog.this.currentConfig;
                metronomeManager.updateConfig(metronomeConfig2);
                metronomeConfig3 = MetronomeSettingsDialog.this.currentConfig;
                if (metronomeConfig3.isEnabled()) {
                    metronomeManager2 = MetronomeSettingsDialog.this.metronomeManager;
                    metronomeManager2.start();
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }
        }).show();
    }

    private final void showMetronomeTypeDialog() {
        MetronomeType[] values = MetronomeType.values();
        ArrayList arrayList = new ArrayList(values.length);
        for (MetronomeType metronomeType : values) {
            arrayList.add(metronomeType.getDisplayName());
        }
        String displayName = this.currentConfig.getType().getDisplayName();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        new RollSelectDialog.Builder(context, "选择节拍器类型", new ArrayList(arrayList), displayName, new Function1<Integer, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.setting.metronome.MetronomeSettingsDialog$showMetronomeTypeDialog$1
            {
                super(1);
            }

            public final void invoke(int i) {
                MetronomeConfig metronomeConfig;
                MetronomeManager metronomeManager;
                MetronomeConfig metronomeConfig2;
                MetronomeConfig metronomeConfig3;
                MetronomeManager metronomeManager2;
                metronomeConfig = MetronomeSettingsDialog.this.currentConfig;
                metronomeConfig.setType(MetronomeType.values()[i]);
                MetronomeSettingsDialog.this.updateUI();
                metronomeManager = MetronomeSettingsDialog.this.metronomeManager;
                metronomeConfig2 = MetronomeSettingsDialog.this.currentConfig;
                metronomeManager.updateConfig(metronomeConfig2);
                metronomeConfig3 = MetronomeSettingsDialog.this.currentConfig;
                if (metronomeConfig3.isEnabled()) {
                    metronomeManager2 = MetronomeSettingsDialog.this.metronomeManager;
                    metronomeManager2.start();
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }
        }).show();
    }

    private final void showPresetAudioDialog() {
        PresetAudioStyle[] values = PresetAudioStyle.values();
        ArrayList arrayList = new ArrayList(values.length);
        for (PresetAudioStyle presetAudioStyle : values) {
            arrayList.add(presetAudioStyle.getDisplayName());
        }
        String displayName = this.currentConfig.getPresetAudioStyle().getDisplayName();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        new RollSelectDialog.Builder(context, "选择预设音频", new ArrayList(arrayList), displayName, new Function1<Integer, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.setting.metronome.MetronomeSettingsDialog$showPresetAudioDialog$1
            {
                super(1);
            }

            public final void invoke(int i) {
                MetronomeConfig metronomeConfig;
                MetronomeConfig metronomeConfig2;
                MetronomeManager metronomeManager;
                MetronomeConfig metronomeConfig3;
                MetronomeConfig metronomeConfig4;
                MetronomeManager metronomeManager2;
                metronomeConfig = MetronomeSettingsDialog.this.currentConfig;
                metronomeConfig.setBeatStyle(BeatStyle.PRESET_AUDIO);
                metronomeConfig2 = MetronomeSettingsDialog.this.currentConfig;
                metronomeConfig2.setPresetAudioStyle(PresetAudioStyle.values()[i]);
                MetronomeSettingsDialog.this.updateUI();
                metronomeManager = MetronomeSettingsDialog.this.metronomeManager;
                metronomeConfig3 = MetronomeSettingsDialog.this.currentConfig;
                metronomeManager.updateConfig(metronomeConfig3);
                metronomeConfig4 = MetronomeSettingsDialog.this.currentConfig;
                if (metronomeConfig4.isEnabled()) {
                    metronomeManager2 = MetronomeSettingsDialog.this.metronomeManager;
                    metronomeManager2.start();
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }
        }).show();
    }

    private final void showPresetBeatDialog() {
        PresetBeatType[] values = PresetBeatType.values();
        ArrayList arrayList = new ArrayList(values.length);
        for (PresetBeatType presetBeatType : values) {
            arrayList.add(presetBeatType.getDisplayName() + "：" + presetBeatType.getBpm() + "次/分钟");
        }
        String str = this.currentConfig.getPresetType().getDisplayName() + "：" + this.currentConfig.getPresetType().getBpm() + "次/分钟";
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        new RollSelectDialog.Builder(context, "选择预设节拍器", new ArrayList(arrayList), str, new Function1<Integer, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.setting.metronome.MetronomeSettingsDialog$showPresetBeatDialog$1
            {
                super(1);
            }

            public final void invoke(int i) {
                MetronomeConfig metronomeConfig;
                MetronomeManager metronomeManager;
                MetronomeConfig metronomeConfig2;
                MetronomeConfig metronomeConfig3;
                MetronomeManager metronomeManager2;
                metronomeConfig = MetronomeSettingsDialog.this.currentConfig;
                metronomeConfig.setPresetType(PresetBeatType.values()[i]);
                MetronomeSettingsDialog.this.updateUI();
                metronomeManager = MetronomeSettingsDialog.this.metronomeManager;
                metronomeConfig2 = MetronomeSettingsDialog.this.currentConfig;
                metronomeManager.updateConfig(metronomeConfig2);
                metronomeConfig3 = MetronomeSettingsDialog.this.currentConfig;
                if (metronomeConfig3.isEnabled()) {
                    metronomeManager2 = MetronomeSettingsDialog.this.metronomeManager;
                    metronomeManager2.start();
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateUI() {
        String str;
        String str2;
        DialogMetronomeSettingsBinding dialogMetronomeSettingsBinding = this.binding;
        DialogMetronomeSettingsBinding dialogMetronomeSettingsBinding2 = null;
        if (dialogMetronomeSettingsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogMetronomeSettingsBinding = null;
        }
        dialogMetronomeSettingsBinding.settingMetronomeType.setRightText(this.currentConfig.getType().getDisplayName());
        MetronomeType type = this.currentConfig.getType();
        int[] iArr = WhenMappings.$EnumSwitchMapping$0;
        int i = iArr[type.ordinal()];
        if (i == 1) {
            str = this.currentConfig.getPresetType().getDisplayName() + PPSLabelView.Code + this.currentConfig.getPresetType().getBpm() + "次/分钟";
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            str = this.currentConfig.getCustomBpm() + "次/分钟";
        }
        DialogMetronomeSettingsBinding dialogMetronomeSettingsBinding3 = this.binding;
        if (dialogMetronomeSettingsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogMetronomeSettingsBinding3 = null;
        }
        dialogMetronomeSettingsBinding3.settingBeatFrequency.setRightText(str);
        DialogMetronomeSettingsBinding dialogMetronomeSettingsBinding4 = this.binding;
        if (dialogMetronomeSettingsBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogMetronomeSettingsBinding4 = null;
        }
        dialogMetronomeSettingsBinding4.settingBeatStyle.setRightText(this.currentConfig.getPresetAudioStyle().getDisplayName());
        int i2 = iArr[this.currentConfig.getType().ordinal()];
        if (i2 == 1) {
            str2 = "预设节拍器";
        } else {
            if (i2 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            str2 = "节拍频率";
        }
        DialogMetronomeSettingsBinding dialogMetronomeSettingsBinding5 = this.binding;
        if (dialogMetronomeSettingsBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogMetronomeSettingsBinding5 = null;
        }
        dialogMetronomeSettingsBinding5.settingBeatFrequency.setLeftText(str2);
        DialogMetronomeSettingsBinding dialogMetronomeSettingsBinding6 = this.binding;
        if (dialogMetronomeSettingsBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            dialogMetronomeSettingsBinding2 = dialogMetronomeSettingsBinding6;
        }
        dialogMetronomeSettingsBinding2.metronomeDetailContainer.setVisibility(this.currentConfig.isEnabled() ? 0 : 8);
        updateVoiceSwitchUi();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateVoiceSwitchUi() {
        VoicePackId selectedVoicePackId = this.voiceManager.getSelectedVoicePackId();
        boolean z = selectedVoicePackId == VoicePackId.STANDARD_FEMALE;
        boolean z2 = selectedVoicePackId == VoicePackId.STANDARD_MALE;
        DialogMetronomeSettingsBinding dialogMetronomeSettingsBinding = this.binding;
        DialogMetronomeSettingsBinding dialogMetronomeSettingsBinding2 = null;
        if (dialogMetronomeSettingsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogMetronomeSettingsBinding = null;
        }
        dialogMetronomeSettingsBinding.tvVoiceFemaleAction.setText(z ? "使用中" : "使用");
        DialogMetronomeSettingsBinding dialogMetronomeSettingsBinding3 = this.binding;
        if (dialogMetronomeSettingsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogMetronomeSettingsBinding3 = null;
        }
        dialogMetronomeSettingsBinding3.tvVoiceFemaleAction.setEnabled(!z);
        DialogMetronomeSettingsBinding dialogMetronomeSettingsBinding4 = this.binding;
        if (dialogMetronomeSettingsBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogMetronomeSettingsBinding4 = null;
        }
        dialogMetronomeSettingsBinding4.tvVoiceMaleAction.setText(z2 ? "使用中" : "使用");
        DialogMetronomeSettingsBinding dialogMetronomeSettingsBinding5 = this.binding;
        if (dialogMetronomeSettingsBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            dialogMetronomeSettingsBinding2 = dialogMetronomeSettingsBinding5;
        }
        dialogMetronomeSettingsBinding2.tvVoiceMaleAction.setEnabled(!z2);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
    }

    @Override // android.app.Dialog
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(1);
        DialogMetronomeSettingsBinding inflate = DialogMetronomeSettingsBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        setContentView(inflate.getRoot());
        setupWindow();
        initViews();
        setupListeners();
        updateUI();
    }
}
