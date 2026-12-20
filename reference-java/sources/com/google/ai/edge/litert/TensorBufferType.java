package com.google.ai.edge.litert;

import defpackage.Da39ps;
import defpackage.rFNUJbAal;
import defpackage.xYdseCv;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class TensorBufferType {
    private static final /* synthetic */ Da39ps $ENTRIES;
    private static final /* synthetic */ TensorBufferType[] $VALUES;
    public static final Companion Companion;
    private final int type;
    public static final TensorBufferType Unknown = new TensorBufferType("Unknown", 0, 0);
    public static final TensorBufferType HostMemory = new TensorBufferType("HostMemory", 1, 1);
    public static final TensorBufferType Ahwb = new TensorBufferType("Ahwb", 2, 2);
    public static final TensorBufferType Ion = new TensorBufferType("Ion", 3, 3);
    public static final TensorBufferType DmaBuf = new TensorBufferType("DmaBuf", 4, 4);
    public static final TensorBufferType FastRpc = new TensorBufferType("FastRpc", 5, 5);
    public static final TensorBufferType GlBuffer = new TensorBufferType("GlBuffer", 6, 6);
    public static final TensorBufferType GlTexture = new TensorBufferType("GlTexture", 7, 7);
    public static final TensorBufferType OpenClBuffer = new TensorBufferType("OpenClBuffer", 8, 10);
    public static final TensorBufferType OpenClBufferFp16 = new TensorBufferType("OpenClBufferFp16", 9, 11);
    public static final TensorBufferType OpenClTexture = new TensorBufferType("OpenClTexture", 10, 12);
    public static final TensorBufferType OpenClTextureFp16 = new TensorBufferType("OpenClTextureFp16", 11, 13);
    public static final TensorBufferType OpenClBufferPacked = new TensorBufferType("OpenClBufferPacked", 12, 14);
    public static final TensorBufferType OpenClImageBuffer = new TensorBufferType("OpenClImageBuffer", 13, 15);
    public static final TensorBufferType OpenClImageBufferFp16 = new TensorBufferType("OpenClImageBufferFp16", 14, 16);
    public static final TensorBufferType WebGpuBuffer = new TensorBufferType("WebGpuBuffer", 15, 20);
    public static final TensorBufferType WebGpuBufferFp16 = new TensorBufferType("WebGpuBufferFp16", 16, 21);
    public static final TensorBufferType WebGpuTexture = new TensorBufferType("WebGpuTexture", 17, 22);
    public static final TensorBufferType WebGpuTextureFp16 = new TensorBufferType("WebGpuTextureFp16", 18, 23);
    public static final TensorBufferType WebGpuImageBuffer = new TensorBufferType("WebGpuImageBuffer", 19, 24);
    public static final TensorBufferType WebGpuImageBufferFp16 = new TensorBufferType("WebGpuImageBufferFp16", 20, 25);
    public static final TensorBufferType WebGpuBufferPacked = new TensorBufferType("WebGpuBufferPacked", 21, 26);
    public static final TensorBufferType VulkanBuffer = new TensorBufferType("VulkanBuffer", 22, 40);
    public static final TensorBufferType VulkanBufferFp16 = new TensorBufferType("VulkanBufferFp16", 23, 41);
    public static final TensorBufferType VulkanTexture = new TensorBufferType("VulkanTexture", 24, 42);
    public static final TensorBufferType VulkanTextureFp16 = new TensorBufferType("VulkanTextureFp16", 25, 43);
    public static final TensorBufferType VulkanImageBuffer = new TensorBufferType("VulkanImageBuffer", 26, 44);
    public static final TensorBufferType VulkanImageBufferFp16 = new TensorBufferType("VulkanImageBufferFp16", 27, 45);
    public static final TensorBufferType VulkanBufferPacked = new TensorBufferType("VulkanBufferPacked", 28, 46);

    private static final /* synthetic */ TensorBufferType[] $values() {
        return new TensorBufferType[]{Unknown, HostMemory, Ahwb, Ion, DmaBuf, FastRpc, GlBuffer, GlTexture, OpenClBuffer, OpenClBufferFp16, OpenClTexture, OpenClTextureFp16, OpenClBufferPacked, OpenClImageBuffer, OpenClImageBufferFp16, WebGpuBuffer, WebGpuBufferFp16, WebGpuTexture, WebGpuTextureFp16, WebGpuImageBuffer, WebGpuImageBufferFp16, WebGpuBufferPacked, VulkanBuffer, VulkanBufferFp16, VulkanTexture, VulkanTextureFp16, VulkanImageBuffer, VulkanImageBufferFp16, VulkanBufferPacked};
    }

    static {
        TensorBufferType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = rFNUJbAal.O6GpiiET($values);
        Companion = new Companion(null);
    }

    private TensorBufferType(String str, int i, int i2) {
        this.type = i2;
    }

    public static Da39ps getEntries() {
        return $ENTRIES;
    }

    public static TensorBufferType valueOf(String str) {
        return (TensorBufferType) Enum.valueOf(TensorBufferType.class, str);
    }

    public static TensorBufferType[] values() {
        return (TensorBufferType[]) $VALUES.clone();
    }

    public static final class Companion {
        public /* synthetic */ Companion(xYdseCv xydsecv) {
            this();
        }

        public final TensorBufferType of(int i) {
            TensorBufferType tensorBufferType;
            TensorBufferType[] values = TensorBufferType.values();
            int length = values.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    tensorBufferType = null;
                    break;
                }
                tensorBufferType = values[i2];
                if (tensorBufferType.type == i) {
                    break;
                }
                i2++;
            }
            return tensorBufferType == null ? TensorBufferType.Unknown : tensorBufferType;
        }

        private Companion() {
        }
    }
}
