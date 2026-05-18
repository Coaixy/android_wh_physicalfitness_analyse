package com.life.humanaction.staisport.viewmodel;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/life/humanaction/staisport/viewmodel/CameraParameter;", "", "()V", "Companion", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class CameraParameter {
    private static int aboveCameraId;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final int API_VERSION_1 = 1;
    private static final int API_VERSION_2 = 2;
    private static int useApiVersion = 2;
    private static int belowCameraId = 1;
    private static boolean isShowPreviewView = true;
    private static boolean isShowCallbackImage = true;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0006\"\u0004\b\u000f\u0010\fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R\u001a\u0010\u0017\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0006\"\u0004\b\u0019\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/life/humanaction/staisport/viewmodel/CameraParameter$Companion;", "", "()V", "API_VERSION_1", "", "getAPI_VERSION_1", "()I", "API_VERSION_2", "getAPI_VERSION_2", "aboveCameraId", "getAboveCameraId", "setAboveCameraId", "(I)V", "belowCameraId", "getBelowCameraId", "setBelowCameraId", "isShowCallbackImage", "", "()Z", "setShowCallbackImage", "(Z)V", "isShowPreviewView", "setShowPreviewView", "useApiVersion", "getUseApiVersion", "setUseApiVersion", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getAPI_VERSION_1() {
            return CameraParameter.API_VERSION_1;
        }

        public final int getAPI_VERSION_2() {
            return CameraParameter.API_VERSION_2;
        }

        public final int getAboveCameraId() {
            return CameraParameter.aboveCameraId;
        }

        public final int getBelowCameraId() {
            return CameraParameter.belowCameraId;
        }

        public final int getUseApiVersion() {
            return CameraParameter.useApiVersion;
        }

        public final boolean isShowCallbackImage() {
            return CameraParameter.isShowCallbackImage;
        }

        public final boolean isShowPreviewView() {
            return CameraParameter.isShowPreviewView;
        }

        public final void setAboveCameraId(int i) {
            CameraParameter.aboveCameraId = i;
        }

        public final void setBelowCameraId(int i) {
            CameraParameter.belowCameraId = i;
        }

        public final void setShowCallbackImage(boolean z) {
            CameraParameter.isShowCallbackImage = z;
        }

        public final void setShowPreviewView(boolean z) {
            CameraParameter.isShowPreviewView = z;
        }

        public final void setUseApiVersion(int i) {
            CameraParameter.useApiVersion = i;
        }

        private Companion() {
        }
    }
}
