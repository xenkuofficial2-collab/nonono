package com.google.ai.edge.litert;

import android.os.Build;
import com.google.ai.edge.litert.NpuCompatibilityChecker;
import defpackage.FrFCZD;
import defpackage.T2AXuk0;

/* loaded from: classes.dex */
public interface NpuCompatibilityChecker {
    public static final Companion Companion = Companion.$$INSTANCE;

    public static final class Companion {
        private static final int GOOGLE_TENSOR_MIN_SDK_INT = 36;
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final NpuCompatibilityChecker Qualcomm = new NpuCompatibilityChecker() { // from class: com.google.ai.edge.litert.NpuCompatibilityChecker$Companion$Qualcomm$1
            @Override // com.google.ai.edge.litert.NpuCompatibilityChecker
            public boolean isDeviceSupported() {
                boolean isQualcommDevice;
                isQualcommDevice = NpuCompatibilityChecker.Companion.$$INSTANCE.isQualcommDevice();
                return isQualcommDevice;
            }
        };
        private static final NpuCompatibilityChecker Mediatek = new NpuCompatibilityChecker() { // from class: com.google.ai.edge.litert.NpuCompatibilityChecker$Companion$Mediatek$1
            @Override // com.google.ai.edge.litert.NpuCompatibilityChecker
            public boolean isDeviceSupported() {
                boolean isMediaTekDevice;
                isMediaTekDevice = NpuCompatibilityChecker.Companion.$$INSTANCE.isMediaTekDevice();
                return isMediaTekDevice;
            }
        };
        private static final NpuCompatibilityChecker GoogleTensor = new NpuCompatibilityChecker() { // from class: com.google.ai.edge.litert.NpuCompatibilityChecker$Companion$GoogleTensor$1
            @Override // com.google.ai.edge.litert.NpuCompatibilityChecker
            public boolean isDeviceSupported() {
                boolean isGoogleTensorDevice;
                isGoogleTensorDevice = NpuCompatibilityChecker.Companion.$$INSTANCE.isGoogleTensorDevice();
                return isGoogleTensorDevice;
            }
        };
        private static final NpuCompatibilityChecker Samsung = new NpuCompatibilityChecker() { // from class: com.google.ai.edge.litert.NpuCompatibilityChecker$Companion$Samsung$1
            @Override // com.google.ai.edge.litert.NpuCompatibilityChecker
            public boolean isDeviceSupported() {
                boolean isSamsungDevice;
                isSamsungDevice = NpuCompatibilityChecker.Companion.$$INSTANCE.isSamsungDevice();
                return isSamsungDevice;
            }
        };
        private static final NpuCompatibilityChecker Default = new NpuCompatibilityChecker() { // from class: com.google.ai.edge.litert.NpuCompatibilityChecker$Companion$Default$1
            @Override // com.google.ai.edge.litert.NpuCompatibilityChecker
            public boolean isDeviceSupported() {
                NpuCompatibilityChecker.Companion companion = NpuCompatibilityChecker.Companion.$$INSTANCE;
                return companion.getQualcomm().isDeviceSupported() || companion.getMediatek().isDeviceSupported() || companion.getGoogleTensor().isDeviceSupported() || companion.getSamsung().isDeviceSupported();
            }
        };

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean isGoogleTensorDevice() {
            String str;
            String str2;
            if (Build.VERSION.SDK_INT < 36) {
                return false;
            }
            String str3 = Build.ID;
            str3.getClass();
            if (str3.startsWith("BP2A")) {
                return false;
            }
            str = Build.SOC_MANUFACTURER;
            str.getClass();
            String obj = FrFCZD.KGq6Kc274(str).toString();
            str2 = Build.SOC_MODEL;
            str2.getClass();
            String obj2 = FrFCZD.KGq6Kc274(str2).toString();
            String str4 = Build.HARDWARE;
            if (!"Google".equalsIgnoreCase(obj) && !FrFCZD.UhKhm3qDn(obj2, "Tensor", true)) {
                str4.getClass();
                if (!FrFCZD.UhKhm3qDn(str4, "tensor", true)) {
                    return false;
                }
            }
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean isMediaTekDevice() {
            String str;
            if (Build.VERSION.SDK_INT < 31) {
                return false;
            }
            str = Build.SOC_MANUFACTURER;
            str.getClass();
            String obj = FrFCZD.KGq6Kc274(str).toString();
            return "Mediatek".equalsIgnoreCase(obj) || "MTK".equalsIgnoreCase(obj);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean isQualcommDevice() {
            String str;
            if (Build.VERSION.SDK_INT < 31) {
                return false;
            }
            str = Build.SOC_MANUFACTURER;
            str.getClass();
            String obj = FrFCZD.KGq6Kc274(str).toString();
            return "Qualcomm".equalsIgnoreCase(obj) || "QTI".equalsIgnoreCase(obj);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean isSamsungDevice() {
            String str;
            if (Build.VERSION.SDK_INT < 31) {
                return false;
            }
            str = Build.SOC_MANUFACTURER;
            str.getClass();
            String obj = FrFCZD.KGq6Kc274(str).toString();
            obj.getClass();
            return T2AXuk0.DeqBrqJkz(0, 0, 7, obj, "Samsung", true) || "Exynos".equalsIgnoreCase(obj);
        }

        public final NpuCompatibilityChecker getDefault() {
            return Default;
        }

        public final NpuCompatibilityChecker getGoogleTensor() {
            return GoogleTensor;
        }

        public final NpuCompatibilityChecker getMediatek() {
            return Mediatek;
        }

        public final NpuCompatibilityChecker getQualcomm() {
            return Qualcomm;
        }

        public final NpuCompatibilityChecker getSamsung() {
            return Samsung;
        }
    }

    boolean isDeviceSupported();
}
