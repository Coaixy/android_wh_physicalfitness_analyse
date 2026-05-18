package io.flutter.embedding.engine.systemchannels;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.nio.ByteBuffer;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
public class PlatformViewCreationRequest {
    public final int direction;
    public final RequestedDisplayMode displayMode;
    public final double logicalHeight;
    public final double logicalLeft;
    public final double logicalTop;
    public final double logicalWidth;

    @Nullable
    public final ByteBuffer params;
    public final int viewId;

    @NonNull
    public final String viewType;

    public enum RequestedDisplayMode {
        TEXTURE_WITH_VIRTUAL_FALLBACK,
        TEXTURE_WITH_HYBRID_FALLBACK,
        HYBRID_ONLY
    }

    @VisibleForTesting
    public PlatformViewCreationRequest(int i, @NonNull String str, double d, double d2, double d3, double d4, int i2, @Nullable ByteBuffer byteBuffer) {
        this(i, str, d, d2, d3, d4, i2, RequestedDisplayMode.TEXTURE_WITH_VIRTUAL_FALLBACK, byteBuffer);
    }

    public static PlatformViewCreationRequest createHCPPRequest(int i, String str, int i2, ByteBuffer byteBuffer) {
        return new PlatformViewCreationRequest(i, str, 0.0d, 0.0d, 0.0d, 0.0d, i2, null, byteBuffer);
    }

    public static PlatformViewCreationRequest createHybridCompositionRequest(int i, String str, int i2, ByteBuffer byteBuffer) {
        return new PlatformViewCreationRequest(i, str, 0.0d, 0.0d, 0.0d, 0.0d, i2, RequestedDisplayMode.HYBRID_ONLY, byteBuffer);
    }

    public static PlatformViewCreationRequest createTLHCWithFallbackRequest(int i, String str, double d, double d2, double d3, double d4, int i2, boolean z, ByteBuffer byteBuffer) {
        return new PlatformViewCreationRequest(i, str, d, d2, d3, d4, i2, z ? RequestedDisplayMode.TEXTURE_WITH_HYBRID_FALLBACK : RequestedDisplayMode.TEXTURE_WITH_VIRTUAL_FALLBACK, byteBuffer);
    }

    public PlatformViewCreationRequest(int i, @NonNull String str, double d, double d2, double d3, double d4, int i2, @Nullable RequestedDisplayMode requestedDisplayMode, @Nullable ByteBuffer byteBuffer) {
        this.viewId = i;
        this.viewType = str;
        this.logicalTop = d;
        this.logicalLeft = d2;
        this.logicalWidth = d3;
        this.logicalHeight = d4;
        this.direction = i2;
        this.displayMode = requestedDisplayMode;
        this.params = byteBuffer;
    }
}
