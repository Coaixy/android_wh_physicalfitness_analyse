package com.sensetime.stmobile;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class STCommonNative {
    public static final int ST_DYNAMIC_GESTURE_TYPE_FOREFINGER_CLICK = 1;
    public static final int ST_DYNAMIC_GESTURE_TYPE_FOREFINGER_ROTATION_ANTICLOCKWISE = 3;
    public static final int ST_DYNAMIC_GESTURE_TYPE_FOREFINGER_ROTATION_CLOCKWISE = 2;
    public static final int ST_DYNAMIC_GESTURE_TYPE_HOLD_ON = 0;
    public static final int ST_DYNAMIC_GESTURE_TYPE_INVALID = -1;
    public static final int ST_DYNAMIC_GESTURE_TYPE_MAX_NUM = 7;
    public static final int ST_DYNAMIC_GESTURE_TYPE_PALM_FAN = 4;
    public static final int ST_DYNAMIC_GESTURE_TYPE_PALM_MOVING_LEFT_AND_RIGHT = 5;
    public static final int ST_DYNAMIC_GESTURE_TYPE_PALM_MOVING_UP_AND_DOWN = 6;
    public static final int ST_MOBILE_HUMAN_ACTION_MAX_FACE_COUNT = 10;
    public static final int ST_MOBILE_TRACKING_ENABLE_DEBOUNCE = 16;
    public static final int ST_MOBILE_TRACKING_ENABLE_FACE_ACTION = 32;
    public static final int ST_MOBILE_TRACKING_MULTI_THREAD = 0;
    public static final int ST_MOBILE_TRACKING_SINGLE_THREAD = 65536;
    public static final int ST_PIX_FMT_BGR888 = 5;
    public static final int ST_PIX_FMT_BGRA8888 = 4;
    public static final int ST_PIX_FMT_GRAY8 = 0;
    public static final int ST_PIX_FMT_NV12 = 2;
    public static final int ST_PIX_FMT_NV21 = 3;
    public static final int ST_PIX_FMT_RGBA8888 = 6;
    public static final int ST_PIX_FMT_YUV420P = 1;

    public enum ResultCode {
        ST_OK(0),
        ST_E_INVALIDARG(-1),
        ST_E_HANDLE(-2),
        ST_E_OUTOFMEMORY(-3),
        ST_E_FAIL(-4),
        ST_E_DELNOTFOUND(-5),
        ST_E_INVALID_PIXEL_FORMAT(-6),
        ST_E_FILE_NOT_FOUND(-7),
        ST_E_INVALID_FILE_FORMAT(-8),
        ST_E_FILE_EXPIRE(-9),
        ST_E_INVALID_AUTH(-13),
        ST_E_INVALID_APPID(-14),
        ST_E_AUTH_EXPIRE(-15),
        ST_E_UUID_MISMATCH(-16),
        ST_E_ONLINE_AUTH_CONNECT_FAIL(-17),
        ST_E_ONLINE_AUTH_TIMEOUT(-18),
        ST_E_ONLINE_AUTH_INVALID(-19),
        ST_E_LICENSE_IS_NOT_ACTIVABLE(-20),
        ST_E_ACTIVE_FAIL(-21),
        ST_E_ACTIVE_CODE_INVALID(-22),
        ST_E_NO_CAPABILITY(-23),
        ST_E_GET_UDID_FAIL(-24),
        ST_E_SOCKET_INIT_FAILED(-25),
        ST_E_SOCKET_NO_VERSION_TWO_POINT_TWO(-26),
        ST_E_GET_HOST_ERROR(-27),
        ST_E_ONLINE_ACTIVATE_FAIL(-28),
        ST_E_ONLINE_ACTIVATE_CODE_INVALID(-29),
        ST_E_ONLINE_ACTIVATE_CONNECT_FAIL(-30),
        ST_E_MODEL_NOT_IN_MEMORY(-31),
        ST_E_UNSUPPORTED_ZIP(-32),
        ST_E_PACKAGE_EXIST_IN_MEMORY(-33),
        ST_E_NOT_CONNECT_TO_NETWORK(-34),
        ST_E_OTHER_LINK_ERRORS_IN_HTTPS(-35),
        ST_E_CERTIFICAT_NOT_BE_TRUSTED(-36),
        ST_E_LICENSE_LIMIT_EXCEEDED(-37),
        ST_E_NOFACE(-38),
        ST_E_INVALID_GL_CONTEXT(-39);

        private final int resultCode;

        ResultCode(int i) {
            this.resultCode = i;
        }

        public int getResultCode() {
            return this.resultCode;
        }
    }

    static {
        System.loadLibrary("st_mobile");
        System.loadLibrary("stmobile_jni");
    }

    public static native void setBrowjumpThreshold(float f);

    public static native void setEyeblinkThreshold(float f);

    public static native void setHeadpitchThreshold(float f);

    public static native void setHeadposeThreshold(float f);

    public static native void setHeadyawThreshold(float f);

    public static native void setMouthahThreshold(float f);

    public static native void setSmoothThreshold(float f);

    public static native int stColorConvert(byte[] bArr, byte[] bArr2, int i, int i2, int i3);

    public static native int stImageRotate(byte[] bArr, byte[] bArr2, int i, int i2, int i3, int i4);
}
