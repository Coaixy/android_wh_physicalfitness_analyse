package com.miui.zeus.mimo.sdk.diagnosis;

import android.text.TextUtils;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.miui.zeus.mimo.sdk.b;
import ijiami_1011.s.s.s;
import kotlin.io.encoding.Base64;
import okio.Utf8;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public enum DiagnosisStep {
    KEY_EXCEPTION_WHEN_INIT_MIMO_SDK { // from class: com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep.1
        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public int getReasonLevel() {
            return 1;
        }

        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public String getSuggest() {
            return s.d(new byte[]{17, 83, Ascii.CAN, 65, -119, -105, -42, -115, -77, -92, -48, -43, -126, -123, Byte.MIN_VALUE, -46, -122, -93, -2, -115, -107, -109, -46, -32, -118}, "9b1aa8");
        }

        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public String getThrowableReason(String str) {
            return s.d(new byte[]{17, 85, 16, 70, -42, -79, -4, Byte.MIN_VALUE, -107, ByteSourceJsonBootstrapper.UTF8_BOM_2, -46, -22, -81, -127, -66, -36, -44, -73, -47, Byte.MIN_VALUE, -114, -78, -46, -34, -127, -117, -123, -22, -37, -106, -57, -125, -79, -75, -33, -63, -72, -117, -123, -4, 57}, "9d9f39") + str;
        }
    },
    KEY_FAIL_WHEN_LOAD_AD_NOT_INIT { // from class: com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep.2
        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public String getErrorReason() {
            return s.d(new byte[]{75, 2, 79, Ascii.DC2, -35, -35, -34, Byte.MIN_VALUE, -93, -70, -46, -20, -61, -37, -37, -113, -35, -64, -48, -115, -122, -107, Ascii.ESC, 70, -117, -100, -64, -44, ByteSourceJsonBootstrapper.UTF8_BOM_2, -31, -119, -62, -77, -33, -117, -4, 48, 119, 45, -44, -92, -50, -124, -19, -81, -43, -112, -19, -122, ByteSourceJsonBootstrapper.UTF8_BOM_3, -16}, "c3f28d");
        }

        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public int getReasonLevel() {
            return 3;
        }

        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public String getSuggest() {
            return s.d(new byte[]{73, 84, Ascii.EM, 16, -36, -115, -34, Byte.MIN_VALUE, -93, -70, -46, -20, -63, -115, -115, -115, -36, -117, -28, -116, -109, -117, -46, -6, -55, 54, 116, 123, -33, -88, -53, Byte.MIN_VALUE, -70, -83, -46, -63, -22, Byte.MIN_VALUE, -68, -90, -33, -68, -15, Byte.MIN_VALUE, -72, -81, -45, -33, -22, Byte.MIN_VALUE, -96, -66, -42, -120, -19, -115, -99, -121, -45, -35, -11, -126, -117, -74, -33, -70, -13, -125, -83, -107, -33, -31, -53, Byte.MIN_VALUE, -121, -127, -34, -82, -27, -127, -119, -109, -48, -58, -32}, "ae0094");
        }
    },
    KEY_FAIL_WHEN_LOAD_AD_NOT_INIT_SUCCESS { // from class: com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep.3
        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public String getErrorReason() {
            return s.d(new byte[]{16, 2, Ascii.US, Ascii.NAK, -47, -33, -34, Byte.MIN_VALUE, -93, -70, -46, -20, -104, -37, -117, -120, -47, -62, -48, -115, -122, -107, Ascii.ESC, 70, -48, -100, -112, -45, -73, -29, -119, -62, -77, -33, -117, -4, 107, 119, 125, -45, -88, -52, -124, -19, -81, -43, -112, -19, -35, ByteSourceJsonBootstrapper.UTF8_BOM_3, -96, -45, -68, -10, -124, ByteSourceJsonBootstrapper.UTF8_BOM_1, -83}, "83654f");
        }

        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public int getReasonLevel() {
            return 3;
        }

        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public String getSuggest() {
            return s.d(new byte[]{73, 82, 74, Ascii.ETB, -40, -55, -42, -125, -125, -78, -46, -33, -34, -122, -14, -67, -43, -39, -28, -116, -109, -117, -46, -6, -55, 48, 39, 124, -42, -6, -53, Byte.MIN_VALUE, -70, -83, -46, -63, -22, -122, ByteSourceJsonBootstrapper.UTF8_BOM_1, -95, -42, -18, -15, Byte.MIN_VALUE, -72, -81, -45, -33, -22, -122, -13, -71, -33, -38, -19, -115, -99, -121, -45, -35, -11, -124, -40, -79, -42, -24, -13, -125, -83, -107, -33, -31, -53, -122, -44, -122, -41, -4, -27, -127, -119, -109, -48, -58, -32}, "acc70f");
        }
    },
    KEY_FAIL_WHEN_SHOW_AD_NOT_INIT { // from class: com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep.4
        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public String getErrorReason() {
            return s.d(new byte[]{Ascii.FS, 9, 17, 68, -46, -36, -34, Byte.MIN_VALUE, -93, -70, -46, -41, -95, -33, -100, -34, -46, -63, -48, -115, -122, -107, Ascii.ESC, 70, -36, -105, -98, -126, -76, -32, -119, -62, -77, -33, -117, -4, 103, 124, 115, -126, -85, -49, -124, -19, -81, -43, -112, -19, -47, -76, -82}, "488d7e");
        }

        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public int getReasonLevel() {
            return 3;
        }

        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public String getSuggest() {
            return s.d(new byte[]{Ascii.US, 84, 17, 68, -48, -124, -12, -126, -106, -118, -46, -33, -120, Byte.MIN_VALUE, -87, -18, -48, -118, -28, -116, -109, -117, -46, -6, -97, 54, 124, 47, -45, -87, -53, Byte.MIN_VALUE, -70, -83, -46, -63, -68, Byte.MIN_VALUE, -76, -14, -45, -67, -15, Byte.MIN_VALUE, -72, -81, -45, -33, -68, Byte.MIN_VALUE, -88, -22, -38, -119, -19, -115, -99, -121, -45, -35, -93, -126, -125, -30, -45, ByteSourceJsonBootstrapper.UTF8_BOM_2, -13, -125, -83, -107, -33, -31, -99, Byte.MIN_VALUE, -113, -43, -46, -81, -27, -127, -119, -109, -48, -58, -74}, "7e8d55");
        }
    },
    KEY_FAIL_WHEN_SHOW_AD_NOT_INIT_SUCCESS { // from class: com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep.5
        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public String getErrorReason() {
            return s.d(new byte[]{Ascii.US, 4, 77, 70, -122, -38, -34, Byte.MIN_VALUE, -93, -70, -46, -41, -94, -46, -64, -36, -122, -57, -48, -115, -122, -107, Ascii.ESC, 70, -33, -102, -62, Byte.MIN_VALUE, -32, -26, -119, -62, -77, -33, -117, -4, 100, 113, 47, Byte.MIN_VALUE, -1, -55, -124, -19, -81, -43, -112, -19, -46, -71, -14, Byte.MIN_VALUE, -21, -13, -124, ByteSourceJsonBootstrapper.UTF8_BOM_1, -83}, "75dfcc");
        }

        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public int getReasonLevel() {
            return 3;
        }

        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public String getSuggest() {
            return s.d(new byte[]{77, 7, Ascii.FS, 17, -127, Byte.MIN_VALUE, -12, -126, -106, -118, -46, -33, -38, -45, -92, ByteSourceJsonBootstrapper.UTF8_BOM_2, -127, -114, -28, -116, -109, -117, -46, -6, -51, 101, 113, 122, -126, -83, -53, Byte.MIN_VALUE, -70, -83, -46, -63, -18, -45, -71, -89, -126, -71, -15, Byte.MIN_VALUE, -72, -81, -45, -33, -18, -45, -91, ByteSourceJsonBootstrapper.UTF8_BOM_3, -117, -115, -19, -115, -99, -121, -45, -35, -15, -47, -114, -73, -126, ByteSourceJsonBootstrapper.UTF8_BOM_3, -13, -125, -83, -107, -33, -31, -49, -45, -126, Byte.MIN_VALUE, -125, -85, -27, -127, -119, -109, -48, -58, -28}, "e651d1");
        }
    },
    KEY_EXCEPTION_WHEN_CREATE_AD_VIEW { // from class: com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep.6
        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public int getReasonLevel() {
            return 1;
        }

        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public String getSuggest() {
            return s.d(new byte[]{Ascii.RS, 83, 16, Ascii.NAK, -115, -50, -42, -115, -77, -92, -48, -43, -115, -123, -120, -122, -126, -6, -2, -115, -107, -109, -46, -32, -123}, "6b95ea");
        }

        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public String getThrowableReason(String str) {
            if (TextUtils.isEmpty(str)) {
                return s.d(new byte[]{Ascii.CAN, 5, 75, Ascii.CAN, -125, -116, -34, Byte.MIN_VALUE, -93, -70, -46, -41, -91, -45, -58, -126, -125, -111, -48, -115, -122, -107, Ascii.ESC, 70, -43, -68, -7, -35, -35, -113, Ascii.ETB, 12, 87, 71, -46, -31, -118, -45, -20, -120, Byte.MIN_VALUE, -87, -53, -126, -83, -107, -46, -38, -78, -47, -38, Byte.MIN_VALUE}, "04b8f5");
            }
            return s.d(new byte[]{Ascii.EM, 4, Ascii.US, 17, -42, -117, -34, Byte.MIN_VALUE, -93, -70, -46, -41, -92, -46, -110, -117, -42, -106, -48, -115, -122, -107, Ascii.ESC, 70, -44, -67, -83, -44, -120, -120, Ascii.ETB, 12, 87, 71, -46, -38, -77, -48, -114, -119, Ascii.US, Ascii.DC2, -119, -54, -108, -42, -76, -29, -39, -110, -73, -34, -113, -88, 107}, "156132") + str;
        }
    },
    KEY_EXCEPTION_WHEN_CREATE_ACTIVITY { // from class: com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep.7
        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public int getReasonLevel() {
            return 1;
        }

        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public String getSuggest() {
            return s.d(new byte[]{Ascii.ESC, 4, 17, Ascii.DC4, -116, -100, -42, -115, -77, -92, -48, -43, -120, -46, -119, -121, -125, -88, -2, -115, -107, -109, -46, -32, Byte.MIN_VALUE}, "3584d3");
        }

        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public String getThrowableReason(String str) {
            if (TextUtils.isEmpty(str)) {
                return s.d(new byte[]{26, 7, 16, 70, -121, -113, -34, Byte.MIN_VALUE, -93, -70, -46, -41, -89, -47, -99, -36, -121, -110, -48, -115, -122, -107, Ascii.ESC, 70, -41, -90, -106, -125, -24, -98, 32, 6, 70, 89, 65, 15, 70, 79, -36, -31, -40, -47, ByteSourceJsonBootstrapper.UTF8_BOM_1, -43, -44, -84, -99, -127, -83, -109, -36, -38, -32, -45, -39, -35}, "269fb6");
            }
            return s.d(new byte[]{76, 0, 79, Ascii.NAK, -44, -120, -34, Byte.MIN_VALUE, -93, -70, -46, -41, -15, -42, -62, -113, -44, -107, -48, -115, -122, -107, Ascii.ESC, 70, -127, -95, -55, -48, ByteSourceJsonBootstrapper.UTF8_BOM_2, -103, 32, 6, 70, 89, 65, 15, 16, 72, -125, -78, -117, -42, ByteSourceJsonBootstrapper.UTF8_BOM_1, -43, -41, -116, -75, -125, -36, -119, 74, Ascii.NAK, -39, -98, -57, -125, -79, -75, -33, -63, -27, -34, -38, -81, 59}, "d1f511") + str;
        }
    },
    KEY_EXCEPTION_WHEN_SHOW_AD { // from class: com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep.8
        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public String getErrorReason(int i, String str) {
            return b.a(i, str, 1);
        }

        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public int getReasonLevel() {
            return 2;
        }

        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public String getSuggest(int i) {
            return b.a(i);
        }
    },
    KEY_EXCEPTION_WHEN_START_AD_REQUEST { // from class: com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep.9
        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public int getReasonLevel() {
            return 1;
        }

        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public String getSuggest() {
            return s.d(new byte[]{Ascii.RS, 7, Ascii.ESC, 65, -36, -100, -42, -115, -77, -92, -48, -43, -115, -47, -125, -46, -45, -88, -2, -115, -107, -109, -46, -32, -123}, "662a43");
        }

        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public String getThrowableReason(String str) {
            if (TextUtils.isEmpty(str)) {
                return s.d(new byte[]{16, 5, Ascii.US, Ascii.CAN, -44, -37, -34, Byte.MIN_VALUE, -93, -70, -33, -55, -113, -46, -121, -70, -44, -58, -48, -115, -122, -107, Ascii.ESC, 70, -35, -92, -103, -35, ByteSourceJsonBootstrapper.UTF8_BOM_2, -54, -121, -14, -124, -43, -80, -36, -33, -70, -122, -36, -117, -28, -121, -7, -104, -41, -88, -61, -35, -120, -76, -35, -119, -38}, "84681b");
            }
            return s.d(new byte[]{Ascii.RS, 80, 76, 19, -44, -118, -34, Byte.MIN_VALUE, -93, -70, -33, -55, -127, -121, -44, -79, -44, -105, -48, -115, -122, -107, Ascii.ESC, 70, -45, -15, -54, -42, ByteSourceJsonBootstrapper.UTF8_BOM_2, -101, -121, -14, -124, -43, -80, -36, -47, ByteSourceJsonBootstrapper.UTF8_BOM_1, -43, -41, -117, -75, -124, -39, -80, -43, -113, -34, 26, 65, -115, -100, -105, -43, -30, -32, -38, -105, -74, -119, -118, -5, 111}, "6ae313") + str;
        }
    },
    KEY_FAIL_WHEN_NO_NETWORK { // from class: com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep.10
        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public String getErrorReason() {
            return s.d(new byte[]{Ascii.FS, 87, Ascii.FS, Ascii.CAN, -45, -36, -34, Byte.MIN_VALUE, -93, -70, -33, -55, -125, Byte.MIN_VALUE, -124, -70, -45, -63, -48, -115, -122, -107, Ascii.ESC, 70, -36, -55, -109, -34, -75, -32, -119, -62, -77, -33, -117, -4, -46, -15, -107, -35, -71, -54, -122, -15, -102, -41, -118, -9, -45, -35, -87}, "4f586e");
        }

        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public int getReasonLevel() {
            return 3;
        }

        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public String getSuggest() {
            return s.d(new byte[]{Ascii.US, 83, 79, Ascii.ETB, -33, -105, -31, -125, -83, -107, -48, -37, -90, -123, -35, -85, -33, -84, -50, Byte.MIN_VALUE, -94, -106, -47, ByteSourceJsonBootstrapper.UTF8_BOM_1, -92, -121, -38, -73, 51}, "7bf794") + s.d(new byte[]{Ascii.FS, 5, 76, 70, -47, -63, -31, -125, -83, -107, -48, -37, -91, -48, -34, -6, -47, -6, -50, Byte.MIN_VALUE, -94, -106, -46, -38, -76, -46, -11, -55, -45, -39, -62, -126, -94, -74, -40, -38, -72, -33, -54, -47, -46, -25, -46, -116, -91, -99, -45, -35, -105, -48, -11, -32, -47, -22, -9, Byte.MIN_VALUE, -70, -73, -47, -21, -106, -47, -19, -10, -48, -59, -38, Byte.MIN_VALUE, -72, -104, -48, -37, -91, -48, -34, -6, -45, -37, -22, Byte.MIN_VALUE, -94, -66, -46, -32, -71, -47, -48, -19, -33, -51, -12, 111}, "47ef7b");
        }
    },
    KEY_EXCEPTION_WHEN_EXECUTE_AD_REQUEST { // from class: com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep.11
        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public int getReasonLevel() {
            return 1;
        }

        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public String getSuggest() {
            return s.d(new byte[]{Ascii.RS, 5, Ascii.US, Ascii.NAK, -47, -101, -42, -115, -77, -92, -48, -43, -115, -45, -121, -122, -34, -81, -2, -115, -107, -109, -46, -32, -123}, "646594");
        }

        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public String getThrowableReason(String str) {
            if (TextUtils.isEmpty(str)) {
                return s.d(new byte[]{Ascii.GS, 4, Ascii.RS, 67, -48, -116, -34, Byte.MIN_VALUE, -93, -70, -33, -55, -126, -45, -122, -31, -48, -111, -48, -115, -122, -107, Ascii.ESC, 70, -45, -68, -112, -117, -108, -71, -121, -14, -124, -43, -80, -36, -46, ByteSourceJsonBootstrapper.UTF8_BOM_2, -121, -121, -113, -77, -121, -7, -104, -41, -88, -61, -48, -119, -75, -122, -115, -115}, "557c55");
            }
            return s.d(new byte[]{75, 83, 75, 16, Byte.MIN_VALUE, -114, -34, Byte.MIN_VALUE, -93, -70, -33, -55, -44, -124, -45, -78, Byte.MIN_VALUE, -109, -48, -115, -122, -107, Ascii.ESC, 70, -123, -21, -59, -40, -60, ByteSourceJsonBootstrapper.UTF8_BOM_2, -121, -14, -124, -43, -80, -36, -124, -20, -46, -44, -33, -79, -124, -39, -80, -43, -113, -34, 79, 66, -118, -97, -61, -47, -30, -32, -38, -105, -74, -119, -33, -8, 104}, "cbb0e7") + str;
        }
    },
    KEY_EXCEPTION_WHEN_BUILD_AD_HTTP_REQUEST { // from class: com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep.12
        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public int getReasonLevel() {
            return 1;
        }

        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public String getSuggest() {
            return s.d(new byte[]{75, 80, Ascii.CAN, 68, -125, -59, -31, -125, -83, -107, -48, -37, -14, -122, -118, -8, -125, -2, -50, Byte.MIN_VALUE, -94, -106, -47, ByteSourceJsonBootstrapper.UTF8_BOM_1, -16, -124, -115, -28, 111}, "ca1def") + s.d(new byte[]{75, 0, 74, Ascii.NAK, -42, -59, -31, -125, -83, -107, -48, -37, -14, -43, -40, -87, -42, -2, -50, Byte.MIN_VALUE, -94, -106, -46, -38, -29, -41, -13, -102, -44, -35, -62, -126, -94, -74, -40, -38, ByteSourceJsonBootstrapper.UTF8_BOM_1, -38, -52, -126, -43, -29, -46, -116, -91, -99, -45, -35, -64, -43, -13, -77, -42, -18, -9, Byte.MIN_VALUE, -70, -73, -47, -21, -63, -44, -21, -91, -41, -63, -38, Byte.MIN_VALUE, -72, -104, -48, -37, -14, -43, -40, -87, -44, -33, -22, Byte.MIN_VALUE, -94, -66, -46, -32, -18, -44, -42, -66, -40, -55, -12, 111}, "c2c50f");
        }

        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public String getThrowableReason(String str) {
            if (TextUtils.isEmpty(str)) {
                return s.d(new byte[]{76, 3, Ascii.FS, 70, -42, -37, -34, Byte.MIN_VALUE, -93, -70, -33, -55, -45, -44, -124, -28, -42, -58, -48, -115, -122, -107, Ascii.ESC, 70, -126, -84, -79, -125, -120, -40, 41, 17, 70, SignedBytes.MAX_POWER_OF_TWO, 101, 3, Ascii.NAK, 71, 80, Ascii.NAK, 71, -124, -10, -45, -41, -73, -115, -127, -22, -126, -48, -38, -79, -121, -39, -35}, "d25f3b");
            }
            return s.d(new byte[]{Ascii.CAN, 5, 75, 16, -127, -118, -34, Byte.MIN_VALUE, -93, -70, -33, -55, -121, -46, -45, -78, -127, -105, -48, -115, -122, -107, Ascii.ESC, 70, -42, -86, -26, -43, -33, -119, 41, 17, 70, SignedBytes.MAX_POWER_OF_TWO, 101, 3, 65, 65, 7, 67, 16, -43, -10, -45, -41, -73, -115, -127, -66, -124, -121, -116, -26, -42, -39, -35, Ascii.RS, 16, -33, -55, -106, -46, -31, -75, -116, -108, -32, -118, -114, -86, Base64.padSymbol}, "04b0d3") + str;
        }
    },
    KEY_EXCEPTION_WHEN_BUILD_DOWNLOAD_HTTP_REQUEST { // from class: com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep.13
        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public int getReasonLevel() {
            return 1;
        }

        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public String getSuggest() {
            return s.d(new byte[]{Ascii.RS, 9, 75, 69, -33, -107, -31, -125, -83, -107, -48, -37, -89, -33, -39, -7, -33, -82, -50, Byte.MIN_VALUE, -94, -106, -47, ByteSourceJsonBootstrapper.UTF8_BOM_1, -91, -35, -34, -27, 51}, "68be96") + s.d(new byte[]{73, 3, Ascii.EM, 66, -45, -64, -31, -125, -83, -107, -48, -37, -16, -42, -117, -2, -45, -5, -50, Byte.MIN_VALUE, -94, -106, -46, -38, -31, -44, -96, -51, -47, -40, -62, -126, -94, -74, -40, -38, -19, -39, -97, -43, -48, -26, -46, -116, -91, -99, -45, -35, -62, -42, -96, -28, -45, -21, -9, Byte.MIN_VALUE, -70, -73, -47, -21, -61, -41, -72, -14, -46, -60, -38, Byte.MIN_VALUE, -72, -104, -48, -37, -16, -42, -117, -2, -47, -38, -22, Byte.MIN_VALUE, -94, -66, -46, -32, -20, -41, -123, -23, -35, -52, -12, 111}, "a10b5c");
        }

        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public String getThrowableReason(String str) {
            if (TextUtils.isEmpty(str)) {
                return s.d(new byte[]{Ascii.US, 5, Ascii.FS, 16, -125, -40, -34, Byte.MIN_VALUE, -93, -70, -48, -46, -105, -46, -88, -96, -126, -39, -22, -115, -113, -115, -46, -62, -122, -36, -127, -107, -119, -35, -19, -125, -84, -76, -46, -35, -115, 124, 65, 68, Ascii.SYN, 51, 4, Ascii.DC4, 71, 85, 68, Ascii.DC2, -47, -93, -125, -43, -31, -37, -122, -21, -126, -43, -117, -28, -46, -116, -115}, "7450fa");
            }
            return s.d(new byte[]{Ascii.CAN, 9, 26, Ascii.SYN, Byte.MIN_VALUE, -127, -34, Byte.MIN_VALUE, -93, -70, -48, -46, -112, -34, -82, -90, -127, Byte.MIN_VALUE, -22, -115, -113, -115, -46, -62, -127, -48, -121, -109, -118, -124, -19, -125, -84, -76, -46, -35, -118, 112, 71, 66, Ascii.NAK, 106, 4, Ascii.DC4, 71, 85, 68, Ascii.DC2, -42, -81, -123, -45, -30, -126, -122, -21, -126, -43, -117, -28, -43, Byte.MIN_VALUE, -117, 26, 69, -48, -50, -61, -44, -77, -78, -114, -105, -71, -36, -118, -1, 50}, "0836e8") + str;
        }
    },
    KEY_EXCEPTION_WHEN_PERFORM_AD_REQUEST { // from class: com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep.14
        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public int getReasonLevel() {
            return 1;
        }

        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public String getSuggest() {
            return s.d(new byte[]{77, 1, 79, 65, -46, -101, -31, -125, -83, -107, -48, -37, -12, -41, -35, -3, -46, -96, -50, Byte.MIN_VALUE, -94, -106, -47, ByteSourceJsonBootstrapper.UTF8_BOM_1, -10, -43, -38, -31, 62}, "e0fa48") + s.d(new byte[]{74, 11, 26, 69, -123, -57, -31, -125, -83, -107, -48, -37, -13, -34, -120, -7, -123, -4, -50, Byte.MIN_VALUE, -94, -106, -46, -38, -30, -36, -93, -54, -121, -33, -62, -126, -94, -74, -40, -38, -18, -47, -100, -46, -122, -31, -46, -116, -91, -99, -45, -35, -63, -34, -93, -29, -123, -20, -9, Byte.MIN_VALUE, -70, -73, -47, -21, -64, -33, ByteSourceJsonBootstrapper.UTF8_BOM_2, -11, -124, -61, -38, Byte.MIN_VALUE, -72, -104, -48, -37, -13, -34, -120, -7, -121, -35, -22, Byte.MIN_VALUE, -94, -66, -46, -32, ByteSourceJsonBootstrapper.UTF8_BOM_1, -33, -122, -18, -117, -53, -12, 111}, "b93ecd");
        }

        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public String getThrowableReason(String str) {
            if (TextUtils.isEmpty(str)) {
                return s.d(new byte[]{77, 8, Ascii.GS, 17, -44, -33, -34, Byte.MIN_VALUE, -93, -70, -33, -55, -46, -33, -123, -77, -44, -62, -48, -115, -122, -107, Ascii.ESC, 70, Byte.MIN_VALUE, -79, -81, -44, -118, -36, -119, -54, -123, -42, -122, -28, -115, -122, -86, -41, ByteSourceJsonBootstrapper.UTF8_BOM_3, -61, -124, -30, -120, -41, -71, -42, Byte.MIN_VALUE, -123, -74, -44, -119, -34}, "e9411f");
            }
            return s.d(new byte[]{74, 7, 76, 16, -46, Byte.MIN_VALUE, -34, Byte.MIN_VALUE, -93, -70, -33, -55, -43, -48, -44, -78, -46, -99, -48, -115, -122, -107, Ascii.ESC, 70, -121, -66, -2, -43, -116, -125, -119, -54, -123, -42, -122, -28, -118, -119, -5, -42, -71, -100, -124, -30, -120, -41, -71, -42, -121, -118, -25, -43, -113, -127, -114, -39, -66, -40, -104, -64, -124, -75, -32, -40, -112, -72, -114, -39, -88, 58}, "b6e079") + str;
        }
    },
    KEY_ERROR_WHEN_PARSE_DOWNLOAD_DATA { // from class: com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep.15
        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public int getReasonLevel() {
            return 1;
        }

        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public String getSuggest() {
            return s.d(new byte[]{26, 4, Ascii.FS, Ascii.DC4, -39, -55, -42, -115, -77, -92, -48, -43, -119, -46, -124, -121, -42, -3, -2, -115, -107, -109, -46, -32, -127}, "25541f");
        }

        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public String getThrowableReason(String str) {
            if (TextUtils.isEmpty(str)) {
                return s.d(new byte[]{Ascii.FS, 80, Ascii.EM, Ascii.NAK, Byte.MIN_VALUE, -117, -34, Byte.MIN_VALUE, -93, -70, -46, -20, -108, -119, -115, -120, Byte.MIN_VALUE, -106, -48, -115, -122, -107, Ascii.ESC, 70, -45, -43, -112, -45, -8, -94, -119, -48, -74, -42, -115, -10, -46, -12, Byte.MIN_VALUE, -45, -24, -100, -124, -39, -80, -43, -113, -34}, "4a05e2");
            }
            return s.d(new byte[]{Ascii.FS, 5, Ascii.CAN, Ascii.EM}, "441981") + str;
        }
    },
    KEY_EXCEPTION_WHEN_PERFORM_DOWNLOAD_REQUEST { // from class: com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep.16
        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public int getReasonLevel() {
            return 1;
        }

        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public String getSuggest() {
            return s.d(new byte[]{17, 9, Ascii.EM, Ascii.EM, Byte.MIN_VALUE, -112, -31, -125, -83, -107, -48, -37, -88, -33, -117, -91, Byte.MIN_VALUE, -85, -50, Byte.MIN_VALUE, -94, -106, -47, ByteSourceJsonBootstrapper.UTF8_BOM_1, -86, -35, -116, -71, 108}, "9809f3") + s.d(new byte[]{Ascii.EM, 5, 77, Ascii.NAK, Byte.MIN_VALUE, -111, -31, -125, -83, -107, -48, -37, -96, -48, -33, -87, Byte.MIN_VALUE, -86, -50, Byte.MIN_VALUE, -94, -106, -46, -38, -79, -46, -12, -102, -126, -119, -62, -126, -94, -74, -40, -38, -67, -33, -53, -126, -125, -73, -46, -116, -91, -99, -45, -35, -110, -48, -12, -77, Byte.MIN_VALUE, -70, -9, Byte.MIN_VALUE, -70, -73, -47, -21, -109, -47, -20, -91, -127, -107, -38, Byte.MIN_VALUE, -72, -104, -48, -37, -96, -48, -33, -87, -126, -117, -22, Byte.MIN_VALUE, -94, -66, -46, -32, -68, -47, -47, -66, -114, -99, -12, 111}, "17d5f2");
        }

        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public String getThrowableReason(String str) {
            if (TextUtils.isEmpty(str)) {
                return s.d(new byte[]{74, 87, 75, 19, Byte.MIN_VALUE, -33, -34, Byte.MIN_VALUE, -93, -70, -48, -46, -62, Byte.MIN_VALUE, -1, -93, -127, -34, -22, -115, -113, -115, -46, -62, -45, -114, -42, -106, 73, 70, -124, -19, -87, -43, -116, -36, -122, -34, -23, -37, -40, -37, -119, -38, -84, -42, -71, -61, -121, -31, -40, -44, -21, -42, -124, -39, -80, -43, -113, -34}, "bfb3ef");
            }
            return s.d(new byte[]{78, 2, 16, 66, -44, -38, -34, Byte.MIN_VALUE, -93, -70, -45, -34, -19, -37, -124, -33, -42, -41, -63, -125, -81, -96, -46, -62, -41, -37, -115, -57, Ascii.GS, 67, -124, -19, -87, -43, -116, -36, -126, -117, -78, -118, -116, -34, -119, -38, -84, -42, -71, -61, -125, -76, -125, -123, ByteSourceJsonBootstrapper.UTF8_BOM_3, -45, -124, -39, -80, -43, -113, -34, -119, -113, -75, -118, -98, -59, -121, -26, -73, -40, -112, -25, -119, -113, -93, 104}, "f39b1c") + str;
        }
    },
    KEY_EXCEPTION_WHEN_DOWNLOAD_TO_FILE { // from class: com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep.17
        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public int getReasonLevel() {
            return 1;
        }

        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public String getSuggest() {
            return s.d(new byte[]{26, 8, 16, 17, -48, -105, -42, -115, -77, -92, -48, -43, -119, -34, -120, -126, -33, -93, -2, -115, -107, -109, -46, -32, -127}, "299188");
        }

        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public String getThrowableReason(String str) {
            if (TextUtils.isEmpty(str)) {
                return s.d(new byte[]{75, 85, Ascii.RS, 69, -41, Byte.MIN_VALUE, -34, Byte.MIN_VALUE, -93, -70, -48, -46, -61, -126, -86, -11, -42, -127, -22, -115, -113, -115, -46, -62, -46, -116, -125, -64, Ascii.RS, Ascii.EM, -124, -29, -85, -43, -78, -61, 37, 13, 91, 0, -44, -82, -41, Byte.MIN_VALUE, -75, -118, -48, -24, -45, -127, -117, -25, -41, -127, -39}, "cd7e29");
            }
            return s.d(new byte[]{Ascii.ESC, 84, 74, 68, -122, -40, -34, Byte.MIN_VALUE, -93, -70, -48, -46, -109, -125, -2, -12, -121, -39, -22, -115, -113, -115, -46, -62, -126, -115, -41, -63, 79, 65, -124, -29, -85, -43, -78, -61, 117, 12, 15, 1, -123, -10, -41, Byte.MIN_VALUE, -75, -118, -48, -24, -125, Byte.MIN_VALUE, -33, -26, -122, -39, -39, 73, Ascii.DC2, -40, -104, -64, -43, -26, -26, -116, -60, -32, -114, -39, -88, 58}, "3ecdca") + str;
        }
    },
    KEY_FAIL_WHEN_AD_SERVER_HTTP_STATUS_CODE_IS_NOT_200 { // from class: com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep.18
        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public String getErrorReason(int i, String str) {
            if (TextUtils.isEmpty(str)) {
                return s.d(new byte[]{Ascii.FS, 8, 76, 19, Byte.MIN_VALUE, -35, -34, Byte.MIN_VALUE, -93, -70, -33, -55, -125, -33, -44, -79, Byte.MIN_VALUE, -64, -48, -115, -122, -107, Ascii.ESC, 70, -47, -86, -24, -42, -33, -16, -121, -14, -124, -40, -120, -14, -47, -94, -5, -42, -39, -26, -124, -35, -118, -41, -67, -48, -46, -71, -28, -44, -59, -27, 77, 69, -38, -97, -111, Byte.MIN_VALUE, -73, -68, -115, -108, -28, -117, -35, -1, 90, 68, 67, Ascii.SYN, 113, 75, Ascii.ETB, 92, Ascii.ETB, 39, 14, 1, 87, 16, 10, 70}, "49e3ed") + i;
            }
            return s.d(new byte[]{75, 2, 74, 19, -43, -119, -34, Byte.MIN_VALUE, -93, -70, -33, -55, -44, -43, -46, -79, -43, -108, -48, -115, -122, -107, Ascii.ESC, 70, -122, -96, -18, -42, -118, -92, -121, -14, -124, -40, -120, -14, -122, -88, -3, -42, -116, -78, -124, -35, -118, 120, 67, Ascii.DC2, 19, -44, -23, -123, -42, -80, -32, -126, -110, -79, Ascii.ESC, 70, -117, -100, -59, -43, -77, -75, -119, -62, -77, -33, -117, -4, 11, 71, Ascii.ETB, 67, 117, 66, 19, 10, SignedBytes.MAX_POWER_OF_TWO, 115, 88, 2, 6, 19, 94, 19}, "c3c300") + i + s.d(new byte[]{Ascii.RS, 70, 95, Ascii.SYN, Ascii.ETB, 119, 19, Ascii.ETB, 93, 66, 122, 3, 65, Ascii.NAK, 86, 5, 6, Ascii.DC2, 92, 69}, "2f7bc2") + str;
        }

        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public int getReasonLevel() {
            return 2;
        }

        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public String getSuggest(int i) {
            return s.d(new byte[]{17, 9, 17, Ascii.EM, -123, -106, -31, -125, -83, -107, -48, -37, -88, -33, -125, -91, -123, -83, -50, Byte.MIN_VALUE, -94, -106, -47, ByteSourceJsonBootstrapper.UTF8_BOM_1, -86, -35, -124, -71, 105}, "9889c5") + s.d(new byte[]{77, 87, 17, 65, -124, -112, -31, -125, -83, -107, -48, -37, -12, -126, -125, -3, -124, -85, -50, Byte.MIN_VALUE, -94, -106, -46, -38, -27, Byte.MIN_VALUE, -88, -50, -122, -120, -62, -126, -94, -74, -40, -38, -23, -115, -105, -42, -121, -74, -46, -116, -91, -99, -45, -35, -58, -126, -88, -25, -124, ByteSourceJsonBootstrapper.UTF8_BOM_2, -9, Byte.MIN_VALUE, -70, -73, -47, -21, -57, -125, -80, -15, -123, -108, -38, Byte.MIN_VALUE, -72, -104, -48, -37, -12, -126, -125, -3, -122, -118, -22, Byte.MIN_VALUE, -94, -66, -46, -32, -24, -125, -115, -22, -118, -100, -12, 111}, "ee8ab3");
        }
    },
    KEY_FAIL_WHEN_DOWNLOAD_COMMIT_FILE_CACHE { // from class: com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep.19
        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public int getReasonLevel() {
            return 1;
        }

        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public String getSuggest() {
            return s.d(new byte[]{Ascii.ESC, 9, 79, Ascii.DC2, -116, -102, -42, -115, -77, -92, -48, -43, -120, -33, -41, -127, -125, -82, -2, -115, -107, -109, -46, -32, Byte.MIN_VALUE}, "38f2d5");
        }

        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public String getThrowableReason(String str) {
            if (TextUtils.isEmpty(str)) {
                return s.d(new byte[]{Ascii.FS, 3, Ascii.US, Ascii.SYN, -45, -120, -34, Byte.MIN_VALUE, -93, -70, -48, -46, -108, -44, -85, -90, -46, -119, -22, -115, -113, -115, -46, -62, -123, -38, -126, -109, 26, 17, -124, -29, -85, -43, -78, -61, 112, 91, 69, 93, 122, 67, Ascii.DC4, 38, 83, 83, 95, 3, -46, -91, Byte.MIN_VALUE, -45, -79, -117, -122, -21, -126, -43, -117, -28, -47, -118, -114}, "426661");
            }
            return s.d(new byte[]{Ascii.ESC, 6, 75, 65, -35, -116, -34, Byte.MIN_VALUE, -93, -70, -48, -46, -109, -47, -1, -15, -36, -115, -22, -115, -113, -115, -46, -62, -126, -33, -42, -60, Ascii.DC4, Ascii.NAK, -124, -29, -85, -43, -78, -61, 119, 94, 17, 10, 116, 71, Ascii.DC4, 38, 83, 83, 95, 3, -43, -96, -44, -124, ByteSourceJsonBootstrapper.UTF8_BOM_3, -113, -122, -21, -126, -43, -117, -28, -42, -113, -38, 77, Ascii.CAN, -35, -50, -61, -44, -77, -78, -114, -108, -74, -115, -35, -94, Utf8.REPLACEMENT_BYTE}, "37ba85") + str;
        }
    },
    KEY_FAIL_WHEN_DOWNLOAD_HTTP_STATUS_CODE_IS_NOT_200 { // from class: com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep.20
        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public String getErrorReason(int i, String str) {
            if (TextUtils.isEmpty(str)) {
                return s.d(new byte[]{73, 3, Ascii.ESC, Ascii.CAN, -125, -37, -34, Byte.MIN_VALUE, -93, -70, -48, -46, -63, -44, -81, -88, -126, -38, -22, -115, -113, -115, -46, -62, -48, -38, -122, -99, 74, 66, -124, -10, ByteSourceJsonBootstrapper.UTF8_BOM_3, -43, -115, -14, -121, -91, -124, -48, -39, -10, -124, -2, -84, -43, -117, -28, -124, -118, -118, 112, Ascii.DC2, Ascii.SYN, 17, -126, -72, -122, -47, -26, -32, -43, -110, -71, 74, 66, -119, -54, -108, -42, -76, -29, -119, -107, -77, -41, -38, -8, 9, 17, 70, SignedBytes.MAX_POWER_OF_TWO, 114, Ascii.DC4, 19, 93, SignedBytes.MAX_POWER_OF_TWO, 123, 9, 6, 4, 69, 15, 16}, "a228fb") + i;
            }
            return s.d(new byte[]{26, 5, Ascii.CAN, 70, -127, -40, -34, Byte.MIN_VALUE, -93, -70, -48, -46, -110, -46, -84, -10, Byte.MIN_VALUE, -39, -22, -115, -113, -115, -46, -62, -125, -36, -123, -61, 72, 65, -124, -10, ByteSourceJsonBootstrapper.UTF8_BOM_3, -43, -115, -14, -44, -93, -121, -114, -37, -11, -124, -2, -84, -43, -117, -28, -41, -116, -119, 46, 16, Ascii.NAK, 17, -126, -72, -122, -47, -26, -77, -45, -111, -25, 72, 65, -119, -54, -108, -42, -76, -29, -38, -109, -80, -119, -40, -5, 9, 17, 70, SignedBytes.MAX_POWER_OF_TWO, 114, Ascii.DC4, SignedBytes.MAX_POWER_OF_TWO, 91, 67, 37, 11, 5, 4, 69, 15, 16}, "241fda") + i + s.d(new byte[]{Ascii.DC4, 70, 13, 16, 77, 115, 19, Ascii.ETB, 93, 66, 122, 3, 75, Ascii.NAK, 4, 3, 92, Ascii.SYN, 92, 69}, "8fed96") + str;
        }

        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public int getReasonLevel() {
            return 2;
        }

        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public String getSuggest(int i) {
            return s.d(new byte[]{78, 8, 79, Ascii.NAK, -41, -57, -31, -125, -83, -107, -48, -37, -9, -34, -35, -87, -41, -4, -50, Byte.MIN_VALUE, -94, -106, -47, ByteSourceJsonBootstrapper.UTF8_BOM_1, -11, -36, -38, -75, 59}, "f9f51d") + s.d(new byte[]{17, 87, 74, Ascii.ETB, -45, -58, -31, -125, -83, -107, -48, -37, -88, -126, -40, -85, -45, -3, -50, Byte.MIN_VALUE, -94, -106, -46, -38, -71, Byte.MIN_VALUE, -13, -104, -47, -34, -62, -126, -94, -74, -40, -38, -75, -115, -52, Byte.MIN_VALUE, -48, -32, -46, -116, -91, -99, -45, -35, -102, -126, -13, -79, -45, -19, -9, Byte.MIN_VALUE, -70, -73, -47, -21, -101, -125, -21, -89, -46, -62, -38, Byte.MIN_VALUE, -72, -104, -48, -37, -88, -126, -40, -85, -47, -36, -22, Byte.MIN_VALUE, -94, -66, -46, -32, -76, -125, -42, -68, -35, -54, -12, 111}, "9ec75e");
        }
    },
    KEY_FAIL_WHEN_SERVER_RESPONSE_IS_NULL { // from class: com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep.21
        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public String getErrorReason() {
            return s.d(new byte[]{Ascii.RS, 5, 74, 16, -45, -116, -34, Byte.MIN_VALUE, -93, -70, -33, -55, -127, -46, -46, -78, -45, -111, -48, -115, -122, -107, Ascii.ESC, 70, -34, -101, -59, -42, -75, -80, -119, -62, -77, -33, -117, -4, -34, -117, -9, -43, -83, -85, -122, -1, -74, -42, -94, -42, -48, -71, -51, -44, -114, -113, 47, 16, 94, 92}, "64c065");
        }

        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public int getReasonLevel() {
            return 3;
        }

        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public String getSuggest() {
            return s.d(new byte[]{78, 85, 17, Ascii.ETB, -126, -108, -31, -125, -83, -107, -48, -37, -9, -125, -125, -85, -126, -81, -50, Byte.MIN_VALUE, -94, -106, -47, ByteSourceJsonBootstrapper.UTF8_BOM_1, -11, -127, -124, -73, 110}, "fd87d7") + s.d(new byte[]{78, 2, 76, Ascii.NAK, -123, -59, -31, -125, -83, -107, -48, -37, -9, -41, -34, -87, -123, -2, -50, Byte.MIN_VALUE, -94, -106, -46, -38, -26, -43, -11, -102, -121, -35, -62, -126, -94, -74, -40, -38, -22, -40, -54, -126, -122, -29, -46, -116, -91, -99, -45, -35, -59, -41, -11, -77, -123, -18, -9, Byte.MIN_VALUE, -70, -73, -47, -21, -60, -42, -19, -91, -124, -63, -38, Byte.MIN_VALUE, -72, -104, -48, -37, -9, -41, -34, -87, -121, -33, -22, Byte.MIN_VALUE, -94, -66, -46, -32, -21, -42, -48, -66, -117, -55, -12, 111}, "f0e5cf") + s.d(new byte[]{17, 86, Ascii.US, Ascii.EM, -123, -107, -31, -125, -83, -107, -46, -37, -86, Byte.MIN_VALUE, ByteSourceJsonBootstrapper.UTF8_BOM_3, -76, -123, -82, -50, -126, -90, -104, -48, -4, -67, Byte.MIN_VALUE, -113, -122, -122, -89, -21, -127, -113, -67, -47, -2, -106, Byte.MIN_VALUE, -86, -111, -122, -90, -57, Byte.MIN_VALUE, -126, ByteSourceJsonBootstrapper.UTF8_BOM_3, -48, -41, -118, Byte.MIN_VALUE, -113, -118, -122, -71, -47, -116, -73, -67, -48, -37, -105, -125, -101, -102, -124, -105, -49}, "9e69c6");
        }
    },
    KEY_FAIL_WHEN_PARSE_RESPONSE_DATA_ARRAY_IS_EMPTY { // from class: com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep.22
        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public String getErrorReason() {
            return s.d(new byte[]{75, 82, 72, 17, -36, -40, -34, Byte.MIN_VALUE, -93, -70, -33, -55, -44, -123, -48, -77, -36, -59, -48, -115, -122, -107, Ascii.ESC, 70, -117, -52, -57, -41, -70, -28, -119, -62, -77, -33, -117, -4, -123, -1, -20, -44, -77, -64, -122, -50, -99, -40, -120, -14, -122, -8, -1, -42, -93, -27, -121, -16, -126, -42, -70, -56, -121, -37, -52, -42, -93, -27, 0, 1, 123, 94, 81, 9, 16, -121, -39, -117, 119, Ascii.DC4, 13, 9}, "cca19a");
        }

        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public int getReasonLevel() {
            return 3;
        }

        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public String getSuggest() {
            return s.d(new byte[]{Ascii.ESC, 7, 79, Ascii.DC4, -125, -108, -31, -125, -83, -107, -48, -37, -94, -47, -35, -88, -125, -81, -50, Byte.MIN_VALUE, -94, -106, -47, ByteSourceJsonBootstrapper.UTF8_BOM_1, -96, -45, -38, -76, 111}, "36f4e7") + s.d(new byte[]{77, 83, 16, Ascii.DC4, -44, -112, -31, -125, -83, -107, -48, -37, -12, -122, -126, -88, -44, -85, -50, Byte.MIN_VALUE, -94, -106, -46, -38, -27, -124, -87, -101, -42, -120, -62, -126, -94, -74, -40, -38, -23, -119, -106, -125, -41, -74, -46, -116, -91, -99, -45, -35, -58, -122, -87, -78, -44, ByteSourceJsonBootstrapper.UTF8_BOM_2, -9, Byte.MIN_VALUE, -70, -73, -47, -21, -57, -121, -79, -92, -43, -108, -38, Byte.MIN_VALUE, -72, -104, -48, -37, -12, -122, -126, -88, -42, -118, -22, Byte.MIN_VALUE, -94, -66, -46, -32, -24, -121, -116, ByteSourceJsonBootstrapper.UTF8_BOM_3, -38, -100, -12, 111}, "ea9423") + s.d(new byte[]{Ascii.CAN, 81, Ascii.ESC, 69, -34, -101, -31, -125, -83, -107, -46, -37, -93, -121, ByteSourceJsonBootstrapper.UTF8_BOM_2, -24, -34, -96, -50, -126, -90, -104, -48, -4, -76, -121, -117, -38, -35, -87, -21, -127, -113, -67, -47, -2, -97, -121, -82, -51, -35, -88, -57, Byte.MIN_VALUE, -126, ByteSourceJsonBootstrapper.UTF8_BOM_3, -48, -41, -125, -121, -117, -42, -35, -73, -47, -116, -73, -67, -48, -37, -98, -124, -97, -58, -33, -103, -49}, "0b2e88");
        }
    },
    KEY_FAIL_WHEN_PARSE_RESPONSE_DATA { // from class: com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep.23
        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public int getReasonLevel() {
            return 1;
        }

        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public String getSuggest() {
            return s.d(new byte[]{Ascii.US, 2, 72, Ascii.CAN, -114, -53, -42, -115, -77, -92, -48, -43, -116, -44, -48, -117, -127, -1, -2, -115, -107, -109, -46, -32, -124}, "73a8fd");
        }

        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public String getThrowableReason(String str) {
            if (TextUtils.isEmpty(str)) {
                return s.d(new byte[]{73, 2, Ascii.ESC, 66, -41, -38, -34, Byte.MIN_VALUE, -93, -70, -33, -55, -42, -43, -125, -32, -41, -57, -48, -115, -122, -107, Ascii.ESC, 70, -119, -100, -108, -124, -79, -26, -119, -62, -77, -33, -117, -4, -119, -108, -111, -124, -84, -13, -121, -7, ByteSourceJsonBootstrapper.UTF8_BOM_3, -43, -67, -57, -122, -104, -99, -118, -115, -9, -124, -2, -84, -41, -83, -30, 43, 96, 125, 44, -44, -10, -47, -125, ByteSourceJsonBootstrapper.UTF8_BOM_3, -98, -46, -31, -37, -44, -68, -46, -41, -33, -29, Byte.MIN_VALUE, -118, -120}, "a32b2c");
            }
            return s.d(new byte[]{74, 9, 74, Ascii.DC4, -125, -33, -34, Byte.MIN_VALUE, -93, -70, -33, -55, -43, -34, -46, -74, -125, -62, -48, -115, -122, -107, Ascii.ESC, 70, -118, -105, -59, -46, -27, -29, -119, -62, -77, -33, -117, -4, -118, -97, -64, -46, -8, -10, -121, -7, ByteSourceJsonBootstrapper.UTF8_BOM_3, -43, -67, -57, -123, -109, -52, -36, -39, -14, -124, -2, -84, -41, -83, -30, 40, 107, 44, 122, Byte.MIN_VALUE, -13, -47, -125, ByteSourceJsonBootstrapper.UTF8_BOM_3, -98, -46, -31, -40, -33, -19, -124, -125, -38, -29, Byte.MIN_VALUE, -118, -120, Ascii.ESC, 70, -118, -105, -59, -46, -27, -29, -119, -62, -77, -33, -117, -4, 104}, "b8c4ff") + str;
        }
    },
    KEY_FAIL_WHEN_PARSE_RESPONSE_STATUS_CODE_IS_NOT_SUCCESS { // from class: com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep.24
        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public String getErrorReason(int i, String str) {
            return b.a(i, str, 0);
        }

        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public int getReasonLevel() {
            return 2;
        }

        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public String getSuggest(int i) {
            return b.a(i);
        }
    },
    KEY_EXCEPTION_WHEN_CONNECT { // from class: com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep.25
        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public int getReasonLevel() {
            return 1;
        }

        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public String getSuggest() {
            return s.d(new byte[]{73, 8, Ascii.CAN, 66, -37, -105, -42, -115, -77, -92, -48, -43, -38, -34, Byte.MIN_VALUE, -47, -44, -93, -2, -115, -107, -109, -46, -32, -46}, "a91b38");
        }

        @Override // com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep
        public String getThrowableReason(String str) {
            if (TextUtils.isEmpty(str)) {
                return s.d(new byte[]{Ascii.GS, 80, 26, 69, -121, -38, -34, Byte.MIN_VALUE, -93, -70, -33, -55, -126, -121, -126, -25, -121, -57, -48, -115, -122, -107, Ascii.ESC, 70, -35, -50, -107, -125, -31, -26, -119, -62, -77, -33, -117, -4, -48, -23, -88, Byte.MIN_VALUE, -39, -39, -119, -54, -123, -42, -122, -28, -35, -34, -83, -125, -20, -58, -121, -14, -124, -43, -80, -36, -46, ByteSourceJsonBootstrapper.UTF8_BOM_1, -125, -125, -2, -55, -122, -6, -105, -39, -93, -1, -35, -50, -100}, "5a3ebc");
            }
            return s.d(new byte[]{Ascii.FS, 83, Ascii.ESC, 69, -35, -113, -34, Byte.MIN_VALUE, -93, -70, -33, -55, -125, -124, -125, -25, -35, -110, -48, -115, -122, -107, Ascii.ESC, 70, -36, -51, -108, -125, ByteSourceJsonBootstrapper.UTF8_BOM_2, -77, -119, -62, -77, -33, -117, -4, -47, -22, -87, Byte.MIN_VALUE, -125, -116, -119, -54, -123, -42, -122, -28, -36, -35, -84, -125, -74, -109, -121, -14, -124, -43, -80, -36, -45, -20, -126, -125, -92, -100, -122, -6, -105, -39, -93, -1, -36, -51, -99, 73, Ascii.CAN, -34, -50, -61, -44, -77, -78, -114, -109, -29, -35, -39, -94, 60}, "4b2e86") + str;
        }
    };

    public String getErrorReason() {
        return null;
    }

    public int getReasonLevel() {
        return 1;
    }

    public String getSuggest() {
        return null;
    }

    public String getThrowableReason(String str) {
        return null;
    }

    public String getErrorReason(int i, String str) {
        return null;
    }

    public String getSuggest(int i) {
        return null;
    }
}
