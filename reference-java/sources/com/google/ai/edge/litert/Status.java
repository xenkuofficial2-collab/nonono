package com.google.ai.edge.litert;

import com.google.mediapipe.proto.CalculatorProto;
import com.google.mediapipe.proto.PacketGeneratorProto;
import defpackage.Da39ps;
import defpackage.lwH0w;
import defpackage.rFNUJbAal;
import defpackage.w0AmcI;
import defpackage.xYdseCv;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class Status {
    private static final /* synthetic */ Da39ps $ENTRIES;
    private static final /* synthetic */ Status[] $VALUES;
    public static final Companion Companion;
    private final int code;
    public static final Status Ok = new Status("Ok", 0, 0);
    public static final Status ErrorInvalidArgument = new Status("ErrorInvalidArgument", 1, 1);
    public static final Status ErrorMemoryAllocationFailure = new Status("ErrorMemoryAllocationFailure", 2, 2);
    public static final Status ErrorRuntimeFailure = new Status("ErrorRuntimeFailure", 3, 3);
    public static final Status ErrorMissingInputTensor = new Status("ErrorMissingInputTensor", 4, 4);
    public static final Status ErrorUnsupported = new Status("ErrorUnsupported", 5, 5);
    public static final Status ErrorNotFound = new Status("ErrorNotFound", 6, 6);
    public static final Status ErrorTimeoutExpired = new Status("ErrorTimeoutExpired", 7, 7);
    public static final Status ErrorWrongVersion = new Status("ErrorWrongVersion", 8, 8);
    public static final Status ErrorUnknown = new Status("ErrorUnknown", 9, 9);
    public static final Status ErrorAlreadyExists = new Status("ErrorAlreadyExists", 10, 10);
    public static final Status ErrorCancelled = new Status("ErrorCancelled", 11, 11);
    public static final Status ErrorFileIO = new Status("ErrorFileIO", 12, 500);
    public static final Status ErrorInvalidFlatbuffer = new Status("ErrorInvalidFlatbuffer", 13, 501);
    public static final Status ErrorDynamicLoading = new Status("ErrorDynamicLoading", 14, 502);
    public static final Status ErrorSerialization = new Status("ErrorSerialization", 15, 503);
    public static final Status ErrorCompilation = new Status("ErrorCompilation", 16, 504);
    public static final Status ErrorIndexOOB = new Status("ErrorIndexOOB", 17, 1000);
    public static final Status ErrorInvalidIrType = new Status("ErrorInvalidIrType", 18, CalculatorProto.CalculatorGraphConfig.OPTIONS_FIELD_NUMBER);
    public static final Status ErrorInvalidGraphInvariant = new Status("ErrorInvalidGraphInvariant", 19, 1002);
    public static final Status ErrorGraphModification = new Status("ErrorGraphModification", 20, PacketGeneratorProto.PacketGeneratorConfig.EXTERNAL_OUTPUT_FIELD_NUMBER);
    public static final Status ErrorInvalidToolConfig = new Status("ErrorInvalidToolConfig", 21, 1500);
    public static final Status LegalizeNoMatch = new Status("LegalizeNoMatch", 22, 2000);
    public static final Status ErrorInvalidLegalization = new Status("ErrorInvalidLegalization", 23, 2001);
    public static final Status PatternNoMatch = new Status("PatternNoMatch", 24, 3000);
    public static final Status ErrorInvalidTransformation = new Status("ErrorInvalidTransformation", 25, 3001);
    public static final Status ErrorUnsupportedRuntimeVersion = new Status("ErrorUnsupportedRuntimeVersion", 26, 4000);
    public static final Status ErrorUnsupportedCompilerVersion = new Status("ErrorUnsupportedCompilerVersion", 27, 4001);
    public static final Status ErrorIncompatibleByteCodeVersion = new Status("ErrorIncompatibleByteCodeVersion", 28, 4002);
    public static final Status ErrorUnsupportedShapeInferencedOp = new Status("ErrorUnsupportedShapeInferencedOp", 29, 5000);
    public static final Status ErrorShapeInferenceFailed = new Status("ErrorShapeInferenceFailed", 30, 5001);

    private static final /* synthetic */ Status[] $values() {
        return new Status[]{Ok, ErrorInvalidArgument, ErrorMemoryAllocationFailure, ErrorRuntimeFailure, ErrorMissingInputTensor, ErrorUnsupported, ErrorNotFound, ErrorTimeoutExpired, ErrorWrongVersion, ErrorUnknown, ErrorAlreadyExists, ErrorCancelled, ErrorFileIO, ErrorInvalidFlatbuffer, ErrorDynamicLoading, ErrorSerialization, ErrorCompilation, ErrorIndexOOB, ErrorInvalidIrType, ErrorInvalidGraphInvariant, ErrorGraphModification, ErrorInvalidToolConfig, LegalizeNoMatch, ErrorInvalidLegalization, PatternNoMatch, ErrorInvalidTransformation, ErrorUnsupportedRuntimeVersion, ErrorUnsupportedCompilerVersion, ErrorIncompatibleByteCodeVersion, ErrorUnsupportedShapeInferencedOp, ErrorShapeInferenceFailed};
    }

    static {
        Status[] $values = $values();
        $VALUES = $values;
        $ENTRIES = rFNUJbAal.O6GpiiET($values);
        Companion = new Companion(null);
    }

    private Status(String str, int i, int i2) {
        this.code = i2;
    }

    public static Da39ps getEntries() {
        return $ENTRIES;
    }

    public static Status valueOf(String str) {
        return (Status) Enum.valueOf(Status.class, str);
    }

    public static Status[] values() {
        return (Status[]) $VALUES.clone();
    }

    public final int getCode() {
        return this.code;
    }

    public static final class Companion {
        public /* synthetic */ Companion(xYdseCv xydsecv) {
            this();
        }

        public final Status fromCode(int i) {
            Status status;
            Status[] values = Status.values();
            int length = values.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    status = null;
                    break;
                }
                status = values[i2];
                if (status.getCode() == i) {
                    break;
                }
                i2++;
            }
            if (status != null) {
                return status;
            }
            w0AmcI.K9OlLG(lwH0w.pCMOplmOO(i, "Unknown status code: "));
            return null;
        }

        private Companion() {
        }
    }
}
