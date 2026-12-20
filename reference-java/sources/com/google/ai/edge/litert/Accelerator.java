package com.google.ai.edge.litert;

import defpackage.Da39ps;
import defpackage.hLre3N;
import defpackage.lwH0w;
import defpackage.rFNUJbAal;
import defpackage.xYdseCv;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class Accelerator {
    private static final /* synthetic */ Da39ps $ENTRIES;
    private static final /* synthetic */ Accelerator[] $VALUES;
    public static final Companion Companion;
    private final int value;
    public static final Accelerator NONE = new Accelerator("NONE", 0, 0);
    public static final Accelerator CPU = new Accelerator("CPU", 1, 1);
    public static final Accelerator GPU = new Accelerator("GPU", 2, 2);
    public static final Accelerator NPU = new Accelerator("NPU", 3, 3);

    private static final /* synthetic */ Accelerator[] $values() {
        return new Accelerator[]{NONE, CPU, GPU, NPU};
    }

    static {
        Accelerator[] $values = $values();
        $VALUES = $values;
        $ENTRIES = rFNUJbAal.O6GpiiET($values);
        Companion = new Companion(null);
    }

    private Accelerator(String str, int i, int i2) {
        this.value = i2;
    }

    public static Da39ps getEntries() {
        return $ENTRIES;
    }

    public static Accelerator valueOf(String str) {
        return (Accelerator) Enum.valueOf(Accelerator.class, str);
    }

    public static Accelerator[] values() {
        return (Accelerator[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }

    public static final class Companion {
        public /* synthetic */ Companion(xYdseCv xydsecv) {
            this();
        }

        public final Accelerator of$third_party_odml_litert_litert_kotlin_litert_api_for_maven(int i) {
            Accelerator accelerator = Accelerator.NONE;
            if (i == accelerator.getValue()) {
                return accelerator;
            }
            Accelerator accelerator2 = Accelerator.CPU;
            if (i == accelerator2.getValue()) {
                return accelerator2;
            }
            Accelerator accelerator3 = Accelerator.GPU;
            if (i == accelerator3.getValue()) {
                return accelerator3;
            }
            Accelerator accelerator4 = Accelerator.NPU;
            if (i == accelerator4.getValue()) {
                return accelerator4;
            }
            hLre3N.wZgCypW(lwH0w.pCMOplmOO(i, "Invalid accelerator value: "));
            return null;
        }

        private Companion() {
        }
    }
}
