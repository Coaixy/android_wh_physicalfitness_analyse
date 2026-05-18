package com.life.humanaction.staisport.entity;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.life.humanaction.staisport.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\b\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0013\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001eB\u001d\b\u0004\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0019\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\n\u0082\u0001\u0013\u001f !\"#$%&'()*+,-./01¨\u00062"}, d2 = {"Lcom/life/humanaction/staisport/entity/SoundPools;", "", "sounds", "", "", RemoteMessageConst.Notification.PRIORITY, "([Ljava/lang/Integer;I)V", "getPriority", "()I", "getSounds", "()[Ljava/lang/Integer;", "[Ljava/lang/Integer;", "AngleStable", "Complete", "Count_Last10", "Count_Push50", "Count_Start10", "Count_Start100", "Count_Start30", "Count_Start50", "Count_Start80", "DeviceStable", "Ding", "GO", "PersonMiss", "Ready", "Time_Last10", "Time_Last20", "Time_Plus30", "Time_Start10", "Time_Start30", "Lcom/life/humanaction/staisport/entity/SoundPools$AngleStable;", "Lcom/life/humanaction/staisport/entity/SoundPools$Complete;", "Lcom/life/humanaction/staisport/entity/SoundPools$Count_Last10;", "Lcom/life/humanaction/staisport/entity/SoundPools$Count_Push50;", "Lcom/life/humanaction/staisport/entity/SoundPools$Count_Start10;", "Lcom/life/humanaction/staisport/entity/SoundPools$Count_Start100;", "Lcom/life/humanaction/staisport/entity/SoundPools$Count_Start30;", "Lcom/life/humanaction/staisport/entity/SoundPools$Count_Start50;", "Lcom/life/humanaction/staisport/entity/SoundPools$Count_Start80;", "Lcom/life/humanaction/staisport/entity/SoundPools$DeviceStable;", "Lcom/life/humanaction/staisport/entity/SoundPools$Ding;", "Lcom/life/humanaction/staisport/entity/SoundPools$GO;", "Lcom/life/humanaction/staisport/entity/SoundPools$PersonMiss;", "Lcom/life/humanaction/staisport/entity/SoundPools$Ready;", "Lcom/life/humanaction/staisport/entity/SoundPools$Time_Last10;", "Lcom/life/humanaction/staisport/entity/SoundPools$Time_Last20;", "Lcom/life/humanaction/staisport/entity/SoundPools$Time_Plus30;", "Lcom/life/humanaction/staisport/entity/SoundPools$Time_Start10;", "Lcom/life/humanaction/staisport/entity/SoundPools$Time_Start30;", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class SoundPools {
    private final int priority;

    @NotNull
    private final Integer[] sounds;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/life/humanaction/staisport/entity/SoundPools$AngleStable;", "Lcom/life/humanaction/staisport/entity/SoundPools;", "()V", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class AngleStable extends SoundPools {

        @NotNull
        public static final AngleStable INSTANCE = new AngleStable();

        private AngleStable() {
            super(new Integer[]{Integer.valueOf(R.raw.tt_ai_audio_angle_stable_1), Integer.valueOf(R.raw.tt_ai_audio_angle_stable_2)}, 100000, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/life/humanaction/staisport/entity/SoundPools$Complete;", "Lcom/life/humanaction/staisport/entity/SoundPools;", "()V", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Complete extends SoundPools {

        @NotNull
        public static final Complete INSTANCE = new Complete();

        private Complete() {
            super(new Integer[]{Integer.valueOf(R.raw.tt_ai_audio_complete_1), Integer.valueOf(R.raw.tt_ai_audio_complete_2), Integer.valueOf(R.raw.tt_ai_audio_complete_3), Integer.valueOf(R.raw.tt_ai_audio_complete_4)}, 100000, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/life/humanaction/staisport/entity/SoundPools$Count_Last10;", "Lcom/life/humanaction/staisport/entity/SoundPools;", "()V", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Count_Last10 extends SoundPools {

        @NotNull
        public static final Count_Last10 INSTANCE = new Count_Last10();

        private Count_Last10() {
            super(new Integer[]{Integer.valueOf(R.raw.tt_ai_audio_count_last10_1), Integer.valueOf(R.raw.tt_ai_audio_count_last10_2)}, 100000, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/life/humanaction/staisport/entity/SoundPools$Count_Push50;", "Lcom/life/humanaction/staisport/entity/SoundPools;", "()V", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Count_Push50 extends SoundPools {

        @NotNull
        public static final Count_Push50 INSTANCE = new Count_Push50();

        private Count_Push50() {
            super(new Integer[]{Integer.valueOf(R.raw.tt_ai_audio_count_plus50_1), Integer.valueOf(R.raw.tt_ai_audio_count_plus50_2), Integer.valueOf(R.raw.tt_ai_audio_count_plus50_3)}, 100000, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/life/humanaction/staisport/entity/SoundPools$Count_Start10;", "Lcom/life/humanaction/staisport/entity/SoundPools;", "()V", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Count_Start10 extends SoundPools {

        @NotNull
        public static final Count_Start10 INSTANCE = new Count_Start10();

        private Count_Start10() {
            super(new Integer[]{Integer.valueOf(R.raw.tt_ai_audio_count_start10_1), Integer.valueOf(R.raw.tt_ai_audio_count_start10_2)}, 100000, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/life/humanaction/staisport/entity/SoundPools$Count_Start100;", "Lcom/life/humanaction/staisport/entity/SoundPools;", "()V", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Count_Start100 extends SoundPools {

        @NotNull
        public static final Count_Start100 INSTANCE = new Count_Start100();

        private Count_Start100() {
            super(new Integer[]{Integer.valueOf(R.raw.tt_ai_audio_count_start100_1)}, 100000, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/life/humanaction/staisport/entity/SoundPools$Count_Start30;", "Lcom/life/humanaction/staisport/entity/SoundPools;", "()V", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Count_Start30 extends SoundPools {

        @NotNull
        public static final Count_Start30 INSTANCE = new Count_Start30();

        private Count_Start30() {
            super(new Integer[]{Integer.valueOf(R.raw.tt_ai_audio_count_start30_1), Integer.valueOf(R.raw.tt_ai_audio_count_start30_2)}, 100000, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/life/humanaction/staisport/entity/SoundPools$Count_Start50;", "Lcom/life/humanaction/staisport/entity/SoundPools;", "()V", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Count_Start50 extends SoundPools {

        @NotNull
        public static final Count_Start50 INSTANCE = new Count_Start50();

        private Count_Start50() {
            super(new Integer[]{Integer.valueOf(R.raw.tt_ai_audio_count_start50_1)}, 100000, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/life/humanaction/staisport/entity/SoundPools$Count_Start80;", "Lcom/life/humanaction/staisport/entity/SoundPools;", "()V", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Count_Start80 extends SoundPools {

        @NotNull
        public static final Count_Start80 INSTANCE = new Count_Start80();

        private Count_Start80() {
            super(new Integer[]{Integer.valueOf(R.raw.tt_ai_audio_count_start80_1)}, 100000, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/life/humanaction/staisport/entity/SoundPools$DeviceStable;", "Lcom/life/humanaction/staisport/entity/SoundPools;", "()V", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class DeviceStable extends SoundPools {

        @NotNull
        public static final DeviceStable INSTANCE = new DeviceStable();

        private DeviceStable() {
            super(new Integer[]{Integer.valueOf(R.raw.tt_ai_audio_device_stable_1), Integer.valueOf(R.raw.tt_ai_audio_device_stable_2), Integer.valueOf(R.raw.tt_ai_audio_device_stable_3)}, 100000, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/life/humanaction/staisport/entity/SoundPools$Ding;", "Lcom/life/humanaction/staisport/entity/SoundPools;", "()V", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Ding extends SoundPools {

        @NotNull
        public static final Ding INSTANCE = new Ding();

        private Ding() {
            super(new Integer[]{Integer.valueOf(R.raw.tt_ai_audio_ding)}, 100000, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/life/humanaction/staisport/entity/SoundPools$GO;", "Lcom/life/humanaction/staisport/entity/SoundPools;", "()V", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class GO extends SoundPools {

        @NotNull
        public static final GO INSTANCE = new GO();

        private GO() {
            super(new Integer[]{Integer.valueOf(R.raw.tt_ai_audio_321_go)}, 100000, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/life/humanaction/staisport/entity/SoundPools$PersonMiss;", "Lcom/life/humanaction/staisport/entity/SoundPools;", "()V", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class PersonMiss extends SoundPools {

        @NotNull
        public static final PersonMiss INSTANCE = new PersonMiss();

        private PersonMiss() {
            super(new Integer[]{Integer.valueOf(R.raw.tt_ai_audio_persion_miss_1), Integer.valueOf(R.raw.tt_ai_audio_persion_miss_2), Integer.valueOf(R.raw.tt_ai_audio_persion_miss_3)}, 100000, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/life/humanaction/staisport/entity/SoundPools$Ready;", "Lcom/life/humanaction/staisport/entity/SoundPools;", "()V", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Ready extends SoundPools {

        @NotNull
        public static final Ready INSTANCE = new Ready();

        private Ready() {
            super(new Integer[]{Integer.valueOf(R.raw.tt_ai_audio_ready)}, 100000, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/life/humanaction/staisport/entity/SoundPools$Time_Last10;", "Lcom/life/humanaction/staisport/entity/SoundPools;", "()V", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Time_Last10 extends SoundPools {

        @NotNull
        public static final Time_Last10 INSTANCE = new Time_Last10();

        private Time_Last10() {
            super(new Integer[]{Integer.valueOf(R.raw.tt_ai_audio_time_last10_1), Integer.valueOf(R.raw.tt_ai_audio_time_last10_2)}, 100000, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/life/humanaction/staisport/entity/SoundPools$Time_Last20;", "Lcom/life/humanaction/staisport/entity/SoundPools;", "()V", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Time_Last20 extends SoundPools {

        @NotNull
        public static final Time_Last20 INSTANCE = new Time_Last20();

        private Time_Last20() {
            super(new Integer[]{Integer.valueOf(R.raw.tt_ai_audio_time_last20_1)}, 100000, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/life/humanaction/staisport/entity/SoundPools$Time_Plus30;", "Lcom/life/humanaction/staisport/entity/SoundPools;", "()V", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Time_Plus30 extends SoundPools {

        @NotNull
        public static final Time_Plus30 INSTANCE = new Time_Plus30();

        private Time_Plus30() {
            super(new Integer[]{Integer.valueOf(R.raw.tt_ai_auido_time_plus30_1), Integer.valueOf(R.raw.tt_ai_auido_time_plus30_2), Integer.valueOf(R.raw.tt_ai_auido_time_plus30_3)}, 100000, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/life/humanaction/staisport/entity/SoundPools$Time_Start10;", "Lcom/life/humanaction/staisport/entity/SoundPools;", "()V", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Time_Start10 extends SoundPools {

        @NotNull
        public static final Time_Start10 INSTANCE = new Time_Start10();

        private Time_Start10() {
            super(new Integer[]{Integer.valueOf(R.raw.tt_ai_audio_time_start10_1)}, 100000, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/life/humanaction/staisport/entity/SoundPools$Time_Start30;", "Lcom/life/humanaction/staisport/entity/SoundPools;", "()V", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Time_Start30 extends SoundPools {

        @NotNull
        public static final Time_Start30 INSTANCE = new Time_Start30();

        private Time_Start30() {
            super(new Integer[]{Integer.valueOf(R.raw.tt_ai_audio_time_start30_1), Integer.valueOf(R.raw.tt_ai_audio_time_start30_2)}, 100000, null);
        }
    }

    public /* synthetic */ SoundPools(Integer[] numArr, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(numArr, i);
    }

    public final int getPriority() {
        return this.priority;
    }

    @NotNull
    public final Integer[] getSounds() {
        return this.sounds;
    }

    private SoundPools(Integer[] numArr, int i) {
        this.sounds = numArr;
        this.priority = i;
    }
}
