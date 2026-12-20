package com.google.ai.edge.litert;

import android.content.res.AssetManager;
import com.google.ai.edge.litert.Environment;
import defpackage.BVWVeKmIb;
import defpackage.Da39ps;
import defpackage.H6OWkXZ5h;
import defpackage.L8WylxF6;
import defpackage.LQieKsISC;
import defpackage.P70L5;
import defpackage.g29xUFQ;
import defpackage.kpF3wsvz;
import defpackage.rFNUJbAal;
import defpackage.vughN;
import defpackage.x81uH1X;
import defpackage.xYdseCv;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class CompiledModel extends JniHandle {
    public static final Companion Companion = new Companion(null);
    private final Environment env;
    private final boolean envManaged;

    static {
        System.loadLibrary("litert_jni");
    }

    public /* synthetic */ CompiledModel(long j, Environment environment, boolean z, int i, xYdseCv xydsecv) {
        this(j, environment, (i & 4) != 0 ? false : z);
    }

    public static final CompiledModel create(AssetManager assetManager, String str) {
        return Companion.create(assetManager, str);
    }

    public static /* synthetic */ TensorBuffer createInputBuffer$default(CompiledModel compiledModel, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "";
        }
        return compiledModel.createInputBuffer(str, str2);
    }

    public static /* synthetic */ List createInputBuffers$default(CompiledModel compiledModel, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        return compiledModel.createInputBuffers(i);
    }

    public static /* synthetic */ TensorBuffer createOutputBuffer$default(CompiledModel compiledModel, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "";
        }
        return compiledModel.createOutputBuffer(str, str2);
    }

    public static /* synthetic */ List createOutputBuffers$default(CompiledModel compiledModel, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        return compiledModel.createOutputBuffers(i);
    }

    public static /* synthetic */ TensorBufferRequirements getInputBufferRequirements$default(CompiledModel compiledModel, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "";
        }
        return compiledModel.getInputBufferRequirements(str, str2);
    }

    public static /* synthetic */ TensorType getInputTensorType$default(CompiledModel compiledModel, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "";
        }
        return compiledModel.getInputTensorType(str, str2);
    }

    public static /* synthetic */ TensorBufferRequirements getOutputBufferRequirements$default(CompiledModel compiledModel, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "";
        }
        return compiledModel.getOutputBufferRequirements(str, str2);
    }

    public static /* synthetic */ TensorType getOutputTensorType$default(CompiledModel compiledModel, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "";
        }
        return compiledModel.getOutputTensorType(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final native long nativeCreateFromAsset(long j, AssetManager assetManager, String str, int[] iArr, int[] iArr2, String[] strArr, int[] iArr3, String[] strArr2, int[] iArr4, String[] strArr3);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native long nativeCreateFromFile(long j, String str, int[] iArr, int[] iArr2, String[] strArr, int[] iArr3, String[] strArr2, int[] iArr4, String[] strArr3);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native long nativeCreateInputBuffer(long j, String str, String str2);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native long[] nativeCreateInputBuffers(long j, int i);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native long[] nativeCreateInputBuffersBySignature(long j, String str);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native long nativeCreateOutputBuffer(long j, String str, String str2);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native long[] nativeCreateOutputBuffers(long j, int i);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native long[] nativeCreateOutputBuffersBySignature(long j, String str);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void nativeDestroy(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native TensorBufferRequirements nativeGetInputBufferRequirements(long j, String str, String str2);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native TensorType nativeGetInputTensorType(long j, String str, String str2);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native TensorBufferRequirements nativeGetOutputBufferRequirements(long j, String str, String str2);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native TensorType nativeGetOutputTensorType(long j, String str, String str2);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void nativeRun(long j, int i, long[] jArr, long[] jArr2);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void nativeRunBySignature(long j, String str, long[] jArr, long[] jArr2);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void nativeRunBySignatureWithMap(long j, String str, String[] strArr, long[] jArr, String[] strArr2, long[] jArr2);

    public static /* synthetic */ List run$default(CompiledModel compiledModel, List list, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return compiledModel.run((List<TensorBuffer>) list, i);
    }

    public final TensorBuffer createInputBuffer(String str, String str2) {
        str.getClass();
        str2.getClass();
        assertNotDestroyed();
        return new TensorBuffer(Companion.nativeCreateInputBuffer(getHandle$third_party_odml_litert_litert_kotlin_litert_api_for_maven(), str2, str));
    }

    public final List<TensorBuffer> createInputBuffers(String str) {
        str.getClass();
        assertNotDestroyed();
        long[] nativeCreateInputBuffersBySignature = Companion.nativeCreateInputBuffersBySignature(getHandle$third_party_odml_litert_litert_kotlin_litert_api_for_maven(), str);
        ArrayList arrayList = new ArrayList(nativeCreateInputBuffersBySignature.length);
        for (long j : nativeCreateInputBuffersBySignature) {
            arrayList.add(new TensorBuffer(j));
        }
        return arrayList;
    }

    public final TensorBuffer createOutputBuffer(String str, String str2) {
        str.getClass();
        str2.getClass();
        assertNotDestroyed();
        return new TensorBuffer(Companion.nativeCreateOutputBuffer(getHandle$third_party_odml_litert_litert_kotlin_litert_api_for_maven(), str2, str));
    }

    public final List<TensorBuffer> createOutputBuffers(String str) {
        str.getClass();
        assertNotDestroyed();
        long[] nativeCreateOutputBuffersBySignature = Companion.nativeCreateOutputBuffersBySignature(getHandle$third_party_odml_litert_litert_kotlin_litert_api_for_maven(), str);
        ArrayList arrayList = new ArrayList(nativeCreateOutputBuffersBySignature.length);
        for (long j : nativeCreateOutputBuffersBySignature) {
            arrayList.add(new TensorBuffer(j));
        }
        return arrayList;
    }

    @Override // com.google.ai.edge.litert.JniHandle
    public void destroy() {
        Companion.nativeDestroy(getHandle$third_party_odml_litert_litert_kotlin_litert_api_for_maven());
        if (this.envManaged) {
            this.env.close();
        }
    }

    public final TensorBufferRequirements getInputBufferRequirements(String str, String str2) {
        str.getClass();
        str2.getClass();
        assertNotDestroyed();
        return Companion.nativeGetInputBufferRequirements(getHandle$third_party_odml_litert_litert_kotlin_litert_api_for_maven(), str2, str);
    }

    public final TensorType getInputTensorType(String str, String str2) {
        str.getClass();
        str2.getClass();
        assertNotDestroyed();
        return Companion.nativeGetInputTensorType(getHandle$third_party_odml_litert_litert_kotlin_litert_api_for_maven(), str, str2);
    }

    public final TensorBufferRequirements getOutputBufferRequirements(String str, String str2) {
        str.getClass();
        str2.getClass();
        assertNotDestroyed();
        return Companion.nativeGetOutputBufferRequirements(getHandle$third_party_odml_litert_litert_kotlin_litert_api_for_maven(), str2, str);
    }

    public final TensorType getOutputTensorType(String str, String str2) {
        str.getClass();
        str2.getClass();
        assertNotDestroyed();
        return Companion.nativeGetOutputTensorType(getHandle$third_party_odml_litert_litert_kotlin_litert_api_for_maven(), str, str2);
    }

    public final void run(Map<String, TensorBuffer> map, Map<String, TensorBuffer> map2, String str) {
        map.getClass();
        map2.getClass();
        str.getClass();
        assertNotDestroyed();
        Companion companion = Companion;
        long handle$third_party_odml_litert_litert_kotlin_litert_api_for_maven = getHandle$third_party_odml_litert_litert_kotlin_litert_api_for_maven();
        String[] strArr = (String[]) map.keySet().toArray(new String[0]);
        Collection<TensorBuffer> values = map.values();
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(values, 10));
        Iterator<T> it = values.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((TensorBuffer) it.next()).getHandle$third_party_odml_litert_litert_kotlin_litert_api_for_maven()));
        }
        long[] eV98xC0 = BVWVeKmIb.eV98xC0(arrayList);
        String[] strArr2 = (String[]) map2.keySet().toArray(new String[0]);
        Collection<TensorBuffer> values2 = map2.values();
        ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(values2, 10));
        Iterator<T> it2 = values2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Long.valueOf(((TensorBuffer) it2.next()).getHandle$third_party_odml_litert_litert_kotlin_litert_api_for_maven()));
        }
        companion.nativeRunBySignatureWithMap(handle$third_party_odml_litert_litert_kotlin_litert_api_for_maven, str, strArr, eV98xC0, strArr2, BVWVeKmIb.eV98xC0(arrayList2));
    }

    public static final class Options {
        private final Set<Accelerator> accelerators;
        private CpuOptions cpuOptions;
        private GpuOptions gpuOptions;
        private QualcommOptions qualcommOptions;
        public static final Companion Companion = new Companion(null);
        private static final Options CPU = new Options(Accelerator.CPU);

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Options(Accelerator... acceleratorArr) {
            this((Set<? extends Accelerator>) L8WylxF6.v1apS(Arrays.copyOf(acceleratorArr, acceleratorArr.length)));
            acceleratorArr.getClass();
        }

        public static final Options getCPU() {
            return Companion.getCPU();
        }

        public final Set<Accelerator> getAccelerators$third_party_odml_litert_litert_kotlin_litert_api_for_maven() {
            return this.accelerators;
        }

        public final CpuOptions getCpuOptions() {
            return this.cpuOptions;
        }

        public final GpuOptions getGpuOptions() {
            return this.gpuOptions;
        }

        public final QualcommOptions getQualcommOptions() {
            return this.qualcommOptions;
        }

        public final void setCpuOptions(CpuOptions cpuOptions) {
            this.cpuOptions = cpuOptions;
        }

        public final void setGpuOptions(GpuOptions gpuOptions) {
            this.gpuOptions = gpuOptions;
        }

        public final void setQualcommOptions(QualcommOptions qualcommOptions) {
            this.qualcommOptions = qualcommOptions;
        }

        public static final class Companion {
            public /* synthetic */ Companion(xYdseCv xydsecv) {
                this();
            }

            public static /* synthetic */ void getCPU$annotations() {
            }

            public final Options getCPU() {
                return Options.CPU;
            }

            private Companion() {
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Options(Set<? extends Accelerator> set) {
            set.getClass();
            this.accelerators = set;
        }
    }

    public static final class Companion {
        public /* synthetic */ Companion(xYdseCv xydsecv) {
            this();
        }

        public static /* synthetic */ CompiledModel create$default(Companion companion, AssetManager assetManager, String str, Options options, Environment environment, int i, Object obj) {
            if ((i & 4) != 0) {
                options = Options.Companion.getCPU();
            }
            if ((i & 8) != 0) {
                environment = null;
            }
            return companion.create(assetManager, str, options, environment);
        }

        /* JADX WARN: Removed duplicated region for block: B:25:0x007a A[LOOP:0: B:23:0x0074->B:25:0x007a, LOOP_END] */
        /* JADX WARN: Removed duplicated region for block: B:30:0x00a9 A[LOOP:1: B:28:0x00a3->B:30:0x00a9, LOOP_END] */
        /* JADX WARN: Removed duplicated region for block: B:35:0x00e6 A[LOOP:2: B:33:0x00e0->B:35:0x00e6, LOOP_END] */
        /* JADX WARN: Removed duplicated region for block: B:40:0x0122 A[LOOP:3: B:38:0x011c->B:40:0x0122, LOOP_END] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private final CompiledModel createFromAsset(AssetManager assetManager, String str, Options options, Environment environment, boolean z) {
            Set<Accelerator> accelerators$third_party_odml_litert_litert_kotlin_litert_api_for_maven;
            CpuOptions cpuOptions;
            Map<CpuOptions.Key, String> map;
            GpuOptions gpuOptions;
            QualcommOptions qualcommOptions;
            Iterator<T> it;
            Iterator<T> it2;
            Iterator<T> it3;
            Iterator<T> it4;
            Map<QualcommOptions.Key, String> map$third_party_odml_litert_litert_kotlin_litert_api_for_maven;
            Environment create$default = environment == null ? Environment.Companion.create$default(Environment.Companion, null, 1, null) : environment;
            if (options.getAccelerators$third_party_odml_litert_litert_kotlin_litert_api_for_maven().size() == 1) {
                Object vMWSEP5G = BVWVeKmIb.vMWSEP5G(options.getAccelerators$third_party_odml_litert_litert_kotlin_litert_api_for_maven());
                Accelerator accelerator = Accelerator.NPU;
                if (vMWSEP5G == accelerator) {
                    accelerators$third_party_odml_litert_litert_kotlin_litert_api_for_maven = L8WylxF6.v1apS(accelerator, Accelerator.CPU);
                    cpuOptions = options.getCpuOptions();
                    map = LQieKsISC.ADIKda;
                    if (cpuOptions != null || (r1 = cpuOptions.toMap$third_party_odml_litert_litert_kotlin_litert_api_for_maven()) == null) {
                        Map<CpuOptions.Key, String> map2 = map;
                    }
                    gpuOptions = options.getGpuOptions();
                    if (gpuOptions != null || (r3 = gpuOptions.toMap$third_party_odml_litert_litert_kotlin_litert_api_for_maven()) == null) {
                        Map<GpuOptions.Key, String> map3 = map;
                    }
                    qualcommOptions = options.getQualcommOptions();
                    if (qualcommOptions != null && (map$third_party_odml_litert_litert_kotlin_litert_api_for_maven = qualcommOptions.toMap$third_party_odml_litert_litert_kotlin_litert_api_for_maven()) != null) {
                        map = map$third_party_odml_litert_litert_kotlin_litert_api_for_maven;
                    }
                    long handle$third_party_odml_litert_litert_kotlin_litert_api_for_maven = create$default.getHandle$third_party_odml_litert_litert_kotlin_litert_api_for_maven();
                    Set<Accelerator> set = accelerators$third_party_odml_litert_litert_kotlin_litert_api_for_maven;
                    ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(set, 10));
                    it = set.iterator();
                    while (it.hasNext()) {
                        arrayList.add(Integer.valueOf(((Accelerator) it.next()).getValue()));
                    }
                    int[] VlVBNV4cW = BVWVeKmIb.VlVBNV4cW(arrayList);
                    Set<CpuOptions.Key> keySet = map2.keySet();
                    ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(keySet, 10));
                    it2 = keySet.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(Integer.valueOf(((CpuOptions.Key) it2.next()).getValue()));
                    }
                    int[] VlVBNV4cW2 = BVWVeKmIb.VlVBNV4cW(arrayList2);
                    String[] strArr = (String[]) map2.values().toArray(new String[0]);
                    Set<GpuOptions.Key> keySet2 = map3.keySet();
                    ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(keySet2, 10));
                    it3 = keySet2.iterator();
                    while (it3.hasNext()) {
                        arrayList3.add(Integer.valueOf(((GpuOptions.Key) it3.next()).getValue()));
                    }
                    int[] VlVBNV4cW3 = BVWVeKmIb.VlVBNV4cW(arrayList3);
                    String[] strArr2 = (String[]) map3.values().toArray(new String[0]);
                    Set<CpuOptions.Key> keySet3 = map.keySet();
                    ArrayList arrayList4 = new ArrayList(vughN.nRQYckxJL(keySet3, 10));
                    it4 = keySet3.iterator();
                    while (it4.hasNext()) {
                        arrayList4.add(Integer.valueOf(((QualcommOptions.Key) it4.next()).getValue()));
                    }
                    return new CompiledModel(nativeCreateFromAsset(handle$third_party_odml_litert_litert_kotlin_litert_api_for_maven, assetManager, str, VlVBNV4cW, VlVBNV4cW2, strArr, VlVBNV4cW3, strArr2, BVWVeKmIb.VlVBNV4cW(arrayList4), (String[]) map.values().toArray(new String[0])), create$default, z, null);
                }
            }
            accelerators$third_party_odml_litert_litert_kotlin_litert_api_for_maven = options.getAccelerators$third_party_odml_litert_litert_kotlin_litert_api_for_maven();
            cpuOptions = options.getCpuOptions();
            map = LQieKsISC.ADIKda;
            if (cpuOptions != null) {
            }
            Map<CpuOptions.Key, String> map22 = map;
            gpuOptions = options.getGpuOptions();
            if (gpuOptions != null) {
            }
            Map<GpuOptions.Key, String> map32 = map;
            qualcommOptions = options.getQualcommOptions();
            if (qualcommOptions != null) {
                map = map$third_party_odml_litert_litert_kotlin_litert_api_for_maven;
            }
            long handle$third_party_odml_litert_litert_kotlin_litert_api_for_maven2 = create$default.getHandle$third_party_odml_litert_litert_kotlin_litert_api_for_maven();
            Set<Accelerator> set2 = accelerators$third_party_odml_litert_litert_kotlin_litert_api_for_maven;
            ArrayList arrayList5 = new ArrayList(vughN.nRQYckxJL(set2, 10));
            it = set2.iterator();
            while (it.hasNext()) {
            }
            int[] VlVBNV4cW4 = BVWVeKmIb.VlVBNV4cW(arrayList5);
            Set<CpuOptions.Key> keySet4 = map22.keySet();
            ArrayList arrayList22 = new ArrayList(vughN.nRQYckxJL(keySet4, 10));
            it2 = keySet4.iterator();
            while (it2.hasNext()) {
            }
            int[] VlVBNV4cW22 = BVWVeKmIb.VlVBNV4cW(arrayList22);
            String[] strArr3 = (String[]) map22.values().toArray(new String[0]);
            Set<GpuOptions.Key> keySet22 = map32.keySet();
            ArrayList arrayList32 = new ArrayList(vughN.nRQYckxJL(keySet22, 10));
            it3 = keySet22.iterator();
            while (it3.hasNext()) {
            }
            int[] VlVBNV4cW32 = BVWVeKmIb.VlVBNV4cW(arrayList32);
            String[] strArr22 = (String[]) map32.values().toArray(new String[0]);
            Set<CpuOptions.Key> keySet32 = map.keySet();
            ArrayList arrayList42 = new ArrayList(vughN.nRQYckxJL(keySet32, 10));
            it4 = keySet32.iterator();
            while (it4.hasNext()) {
            }
            return new CompiledModel(nativeCreateFromAsset(handle$third_party_odml_litert_litert_kotlin_litert_api_for_maven2, assetManager, str, VlVBNV4cW4, VlVBNV4cW22, strArr3, VlVBNV4cW32, strArr22, BVWVeKmIb.VlVBNV4cW(arrayList42), (String[]) map.values().toArray(new String[0])), create$default, z, null);
        }

        public static /* synthetic */ CompiledModel createFromAsset$default(Companion companion, AssetManager assetManager, String str, Options options, Environment environment, boolean z, int i, Object obj) {
            if ((i & 4) != 0) {
                options = Options.Companion.getCPU();
            }
            Options options2 = options;
            if ((i & 8) != 0) {
                environment = null;
            }
            Environment environment2 = environment;
            if ((i & 16) != 0) {
                z = environment2 == null;
            }
            return companion.createFromAsset(assetManager, str, options2, environment2, z);
        }

        /* JADX WARN: Removed duplicated region for block: B:25:0x007a A[LOOP:0: B:23:0x0074->B:25:0x007a, LOOP_END] */
        /* JADX WARN: Removed duplicated region for block: B:30:0x00a9 A[LOOP:1: B:28:0x00a3->B:30:0x00a9, LOOP_END] */
        /* JADX WARN: Removed duplicated region for block: B:35:0x00e6 A[LOOP:2: B:33:0x00e0->B:35:0x00e6, LOOP_END] */
        /* JADX WARN: Removed duplicated region for block: B:40:0x0122 A[LOOP:3: B:38:0x011c->B:40:0x0122, LOOP_END] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private final CompiledModel createFromFile(String str, Options options, Environment environment, boolean z) {
            Set<Accelerator> accelerators$third_party_odml_litert_litert_kotlin_litert_api_for_maven;
            CpuOptions cpuOptions;
            Map<CpuOptions.Key, String> map;
            GpuOptions gpuOptions;
            QualcommOptions qualcommOptions;
            Iterator<T> it;
            Iterator<T> it2;
            Iterator<T> it3;
            Iterator<T> it4;
            Map<QualcommOptions.Key, String> map$third_party_odml_litert_litert_kotlin_litert_api_for_maven;
            Environment create$default = environment == null ? Environment.Companion.create$default(Environment.Companion, null, 1, null) : environment;
            if (options.getAccelerators$third_party_odml_litert_litert_kotlin_litert_api_for_maven().size() == 1) {
                Object vMWSEP5G = BVWVeKmIb.vMWSEP5G(options.getAccelerators$third_party_odml_litert_litert_kotlin_litert_api_for_maven());
                Accelerator accelerator = Accelerator.NPU;
                if (vMWSEP5G == accelerator) {
                    accelerators$third_party_odml_litert_litert_kotlin_litert_api_for_maven = L8WylxF6.v1apS(accelerator, Accelerator.CPU);
                    cpuOptions = options.getCpuOptions();
                    map = LQieKsISC.ADIKda;
                    if (cpuOptions != null || (r1 = cpuOptions.toMap$third_party_odml_litert_litert_kotlin_litert_api_for_maven()) == null) {
                        Map<CpuOptions.Key, String> map2 = map;
                    }
                    gpuOptions = options.getGpuOptions();
                    if (gpuOptions != null || (r3 = gpuOptions.toMap$third_party_odml_litert_litert_kotlin_litert_api_for_maven()) == null) {
                        Map<GpuOptions.Key, String> map3 = map;
                    }
                    qualcommOptions = options.getQualcommOptions();
                    if (qualcommOptions != null && (map$third_party_odml_litert_litert_kotlin_litert_api_for_maven = qualcommOptions.toMap$third_party_odml_litert_litert_kotlin_litert_api_for_maven()) != null) {
                        map = map$third_party_odml_litert_litert_kotlin_litert_api_for_maven;
                    }
                    long handle$third_party_odml_litert_litert_kotlin_litert_api_for_maven = create$default.getHandle$third_party_odml_litert_litert_kotlin_litert_api_for_maven();
                    Set<Accelerator> set = accelerators$third_party_odml_litert_litert_kotlin_litert_api_for_maven;
                    ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(set, 10));
                    it = set.iterator();
                    while (it.hasNext()) {
                        arrayList.add(Integer.valueOf(((Accelerator) it.next()).getValue()));
                    }
                    int[] VlVBNV4cW = BVWVeKmIb.VlVBNV4cW(arrayList);
                    Set<CpuOptions.Key> keySet = map2.keySet();
                    ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(keySet, 10));
                    it2 = keySet.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(Integer.valueOf(((CpuOptions.Key) it2.next()).getValue()));
                    }
                    int[] VlVBNV4cW2 = BVWVeKmIb.VlVBNV4cW(arrayList2);
                    String[] strArr = (String[]) map2.values().toArray(new String[0]);
                    Set<GpuOptions.Key> keySet2 = map3.keySet();
                    ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(keySet2, 10));
                    it3 = keySet2.iterator();
                    while (it3.hasNext()) {
                        arrayList3.add(Integer.valueOf(((GpuOptions.Key) it3.next()).getValue()));
                    }
                    int[] VlVBNV4cW3 = BVWVeKmIb.VlVBNV4cW(arrayList3);
                    String[] strArr2 = (String[]) map3.values().toArray(new String[0]);
                    Set<CpuOptions.Key> keySet3 = map.keySet();
                    ArrayList arrayList4 = new ArrayList(vughN.nRQYckxJL(keySet3, 10));
                    it4 = keySet3.iterator();
                    while (it4.hasNext()) {
                        arrayList4.add(Integer.valueOf(((QualcommOptions.Key) it4.next()).getValue()));
                    }
                    return new CompiledModel(nativeCreateFromFile(handle$third_party_odml_litert_litert_kotlin_litert_api_for_maven, str, VlVBNV4cW, VlVBNV4cW2, strArr, VlVBNV4cW3, strArr2, BVWVeKmIb.VlVBNV4cW(arrayList4), (String[]) map.values().toArray(new String[0])), create$default, z, null);
                }
            }
            accelerators$third_party_odml_litert_litert_kotlin_litert_api_for_maven = options.getAccelerators$third_party_odml_litert_litert_kotlin_litert_api_for_maven();
            cpuOptions = options.getCpuOptions();
            map = LQieKsISC.ADIKda;
            if (cpuOptions != null) {
            }
            Map<CpuOptions.Key, String> map22 = map;
            gpuOptions = options.getGpuOptions();
            if (gpuOptions != null) {
            }
            Map<GpuOptions.Key, String> map32 = map;
            qualcommOptions = options.getQualcommOptions();
            if (qualcommOptions != null) {
                map = map$third_party_odml_litert_litert_kotlin_litert_api_for_maven;
            }
            long handle$third_party_odml_litert_litert_kotlin_litert_api_for_maven2 = create$default.getHandle$third_party_odml_litert_litert_kotlin_litert_api_for_maven();
            Set<Accelerator> set2 = accelerators$third_party_odml_litert_litert_kotlin_litert_api_for_maven;
            ArrayList arrayList5 = new ArrayList(vughN.nRQYckxJL(set2, 10));
            it = set2.iterator();
            while (it.hasNext()) {
            }
            int[] VlVBNV4cW4 = BVWVeKmIb.VlVBNV4cW(arrayList5);
            Set<CpuOptions.Key> keySet4 = map22.keySet();
            ArrayList arrayList22 = new ArrayList(vughN.nRQYckxJL(keySet4, 10));
            it2 = keySet4.iterator();
            while (it2.hasNext()) {
            }
            int[] VlVBNV4cW22 = BVWVeKmIb.VlVBNV4cW(arrayList22);
            String[] strArr3 = (String[]) map22.values().toArray(new String[0]);
            Set<GpuOptions.Key> keySet22 = map32.keySet();
            ArrayList arrayList32 = new ArrayList(vughN.nRQYckxJL(keySet22, 10));
            it3 = keySet22.iterator();
            while (it3.hasNext()) {
            }
            int[] VlVBNV4cW32 = BVWVeKmIb.VlVBNV4cW(arrayList32);
            String[] strArr22 = (String[]) map32.values().toArray(new String[0]);
            Set<CpuOptions.Key> keySet32 = map.keySet();
            ArrayList arrayList42 = new ArrayList(vughN.nRQYckxJL(keySet32, 10));
            it4 = keySet32.iterator();
            while (it4.hasNext()) {
            }
            return new CompiledModel(nativeCreateFromFile(handle$third_party_odml_litert_litert_kotlin_litert_api_for_maven2, str, VlVBNV4cW4, VlVBNV4cW22, strArr3, VlVBNV4cW32, strArr22, BVWVeKmIb.VlVBNV4cW(arrayList42), (String[]) map.values().toArray(new String[0])), create$default, z, null);
        }

        public static /* synthetic */ CompiledModel createFromFile$default(Companion companion, String str, Options options, Environment environment, boolean z, int i, Object obj) {
            if ((i & 2) != 0) {
                options = Options.Companion.getCPU();
            }
            if ((i & 4) != 0) {
                environment = null;
            }
            if ((i & 8) != 0) {
                z = environment == null;
            }
            return companion.createFromFile(str, options, environment, z);
        }

        private final long nativeCreateFromAsset(long j, AssetManager assetManager, String str, int[] iArr, int[] iArr2, String[] strArr, int[] iArr3, String[] strArr2, int[] iArr4, String[] strArr3) {
            return CompiledModel.nativeCreateFromAsset(j, assetManager, str, iArr, iArr2, strArr, iArr3, strArr2, iArr4, strArr3);
        }

        private final long nativeCreateFromFile(long j, String str, int[] iArr, int[] iArr2, String[] strArr, int[] iArr3, String[] strArr2, int[] iArr4, String[] strArr3) {
            return CompiledModel.nativeCreateFromFile(j, str, iArr, iArr2, strArr, iArr3, strArr2, iArr4, strArr3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final long nativeCreateInputBuffer(long j, String str, String str2) {
            return CompiledModel.nativeCreateInputBuffer(j, str, str2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final long[] nativeCreateInputBuffers(long j, int i) {
            return CompiledModel.nativeCreateInputBuffers(j, i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final long[] nativeCreateInputBuffersBySignature(long j, String str) {
            return CompiledModel.nativeCreateInputBuffersBySignature(j, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final long nativeCreateOutputBuffer(long j, String str, String str2) {
            return CompiledModel.nativeCreateOutputBuffer(j, str, str2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final long[] nativeCreateOutputBuffers(long j, int i) {
            return CompiledModel.nativeCreateOutputBuffers(j, i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final long[] nativeCreateOutputBuffersBySignature(long j, String str) {
            return CompiledModel.nativeCreateOutputBuffersBySignature(j, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void nativeDestroy(long j) {
            CompiledModel.nativeDestroy(j);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final TensorBufferRequirements nativeGetInputBufferRequirements(long j, String str, String str2) {
            return CompiledModel.nativeGetInputBufferRequirements(j, str, str2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final TensorType nativeGetInputTensorType(long j, String str, String str2) {
            return CompiledModel.nativeGetInputTensorType(j, str, str2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final TensorBufferRequirements nativeGetOutputBufferRequirements(long j, String str, String str2) {
            return CompiledModel.nativeGetOutputBufferRequirements(j, str, str2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final TensorType nativeGetOutputTensorType(long j, String str, String str2) {
            return CompiledModel.nativeGetOutputTensorType(j, str, str2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void nativeRun(long j, int i, long[] jArr, long[] jArr2) {
            CompiledModel.nativeRun(j, i, jArr, jArr2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void nativeRunBySignature(long j, String str, long[] jArr, long[] jArr2) {
            CompiledModel.nativeRunBySignature(j, str, jArr, jArr2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void nativeRunBySignatureWithMap(long j, String str, String[] strArr, long[] jArr, String[] strArr2, long[] jArr2) {
            CompiledModel.nativeRunBySignatureWithMap(j, str, strArr, jArr, strArr2, jArr2);
        }

        public final CompiledModel create(AssetManager assetManager, String str, Options options, Environment environment) {
            assetManager.getClass();
            str.getClass();
            options.getClass();
            return createFromAsset$default(this, assetManager, str, options, environment, false, 16, null);
        }

        private Companion() {
        }

        public static /* synthetic */ CompiledModel create$default(Companion companion, String str, Options options, Environment environment, int i, Object obj) {
            if ((i & 2) != 0) {
                options = Options.Companion.getCPU();
            }
            if ((i & 4) != 0) {
                environment = null;
            }
            return companion.create(str, options, environment);
        }

        public final CompiledModel create(AssetManager assetManager, String str, Options options) {
            assetManager.getClass();
            str.getClass();
            options.getClass();
            return create$default(this, assetManager, str, options, null, 8, null);
        }

        public final CompiledModel create(String str) {
            str.getClass();
            return create$default(this, str, null, null, 6, null);
        }

        public final CompiledModel create(String str, Options options) {
            str.getClass();
            options.getClass();
            return create$default(this, str, options, null, 4, null);
        }

        public final CompiledModel create(AssetManager assetManager, String str) {
            assetManager.getClass();
            str.getClass();
            return create$default(this, assetManager, str, null, null, 12, null);
        }

        public final CompiledModel create(String str, Options options, Environment environment) {
            str.getClass();
            options.getClass();
            return createFromFile$default(this, str, options, environment, false, 8, null);
        }
    }

    public static final CompiledModel create(AssetManager assetManager, String str, Options options) {
        return Companion.create(assetManager, str, options);
    }

    public static final CompiledModel create(AssetManager assetManager, String str, Options options, Environment environment) {
        return Companion.create(assetManager, str, options, environment);
    }

    private CompiledModel(long j, Environment environment, boolean z) {
        super(j);
        this.env = environment;
        this.envManaged = z;
    }

    public static final CompiledModel create(String str) {
        return Companion.create(str);
    }

    public static final CompiledModel create(String str, Options options) {
        return Companion.create(str, options);
    }

    public static /* synthetic */ void run$default(CompiledModel compiledModel, List list, List list2, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 0;
        }
        compiledModel.run((List<TensorBuffer>) list, (List<TensorBuffer>) list2, i);
    }

    public static final CompiledModel create(String str, Options options, Environment environment) {
        return Companion.create(str, options, environment);
    }

    public static /* synthetic */ void run$default(CompiledModel compiledModel, Map map, Map map2, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            str = "";
        }
        compiledModel.run((Map<String, TensorBuffer>) map, (Map<String, TensorBuffer>) map2, str);
    }

    public /* synthetic */ CompiledModel(long j, Environment environment, boolean z, xYdseCv xydsecv) {
        this(j, environment, z);
    }

    public static final class CpuOptions {
        private final Integer numThreads;
        private final Integer xnnPackFlags;
        private final String xnnPackWeightCachePath;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class Key {
            private static final /* synthetic */ Da39ps $ENTRIES;
            private static final /* synthetic */ Key[] $VALUES;
            public static final Key NUM_THREADS = new Key("NUM_THREADS", 0, 0);
            public static final Key XNNPACK_FLAGS = new Key("XNNPACK_FLAGS", 1, 1);
            public static final Key XNNPACK_WEIGHT_CACHE_PATH = new Key("XNNPACK_WEIGHT_CACHE_PATH", 2, 2);
            private final int value;

            private static final /* synthetic */ Key[] $values() {
                return new Key[]{NUM_THREADS, XNNPACK_FLAGS, XNNPACK_WEIGHT_CACHE_PATH};
            }

            static {
                Key[] $values = $values();
                $VALUES = $values;
                $ENTRIES = rFNUJbAal.O6GpiiET($values);
            }

            private Key(String str, int i, int i2) {
                this.value = i2;
            }

            public static Da39ps getEntries() {
                return $ENTRIES;
            }

            public static Key valueOf(String str) {
                return (Key) Enum.valueOf(Key.class, str);
            }

            public static Key[] values() {
                return (Key[]) $VALUES.clone();
            }

            public final int getValue() {
                return this.value;
            }
        }

        public /* synthetic */ CpuOptions(Integer num, Integer num2, String str, int i, xYdseCv xydsecv) {
            this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : num2, (i & 4) != 0 ? null : str);
        }

        public static /* synthetic */ CpuOptions copy$default(CpuOptions cpuOptions, Integer num, Integer num2, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                num = cpuOptions.numThreads;
            }
            if ((i & 2) != 0) {
                num2 = cpuOptions.xnnPackFlags;
            }
            if ((i & 4) != 0) {
                str = cpuOptions.xnnPackWeightCachePath;
            }
            return cpuOptions.copy(num, num2, str);
        }

        public final Integer component1() {
            return this.numThreads;
        }

        public final Integer component2() {
            return this.xnnPackFlags;
        }

        public final String component3() {
            return this.xnnPackWeightCachePath;
        }

        public final CpuOptions copy(Integer num, Integer num2, String str) {
            return new CpuOptions(num, num2, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CpuOptions)) {
                return false;
            }
            CpuOptions cpuOptions = (CpuOptions) obj;
            return kpF3wsvz.efpUr(this.numThreads, cpuOptions.numThreads) && kpF3wsvz.efpUr(this.xnnPackFlags, cpuOptions.xnnPackFlags) && kpF3wsvz.efpUr(this.xnnPackWeightCachePath, cpuOptions.xnnPackWeightCachePath);
        }

        public final Integer getNumThreads() {
            return this.numThreads;
        }

        public final Integer getXnnPackFlags() {
            return this.xnnPackFlags;
        }

        public final String getXnnPackWeightCachePath() {
            return this.xnnPackWeightCachePath;
        }

        public int hashCode() {
            Integer num = this.numThreads;
            int hashCode = (num == null ? 0 : num.hashCode()) * 31;
            Integer num2 = this.xnnPackFlags;
            int hashCode2 = (hashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
            String str = this.xnnPackWeightCachePath;
            return hashCode2 + (str != null ? str.hashCode() : 0);
        }

        public final Map<Key, String> toMap$third_party_odml_litert_litert_kotlin_litert_api_for_maven() {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Integer num = this.numThreads;
            if (num != null) {
                linkedHashMap.put(Key.NUM_THREADS, String.valueOf(num.intValue()));
            }
            Integer num2 = this.xnnPackFlags;
            if (num2 != null) {
                linkedHashMap.put(Key.XNNPACK_FLAGS, String.valueOf(num2.intValue()));
            }
            String str = this.xnnPackWeightCachePath;
            if (str != null) {
                linkedHashMap.put(Key.XNNPACK_WEIGHT_CACHE_PATH, str);
            }
            return P70L5.WfEYtijf(linkedHashMap);
        }

        public String toString() {
            Integer num = this.numThreads;
            Integer num2 = this.xnnPackFlags;
            String str = this.xnnPackWeightCachePath;
            StringBuilder sb = new StringBuilder("CpuOptions(numThreads=");
            sb.append(num);
            sb.append(", xnnPackFlags=");
            sb.append(num2);
            sb.append(", xnnPackWeightCachePath=");
            return H6OWkXZ5h.rGxYDgGQl(str, ")", sb);
        }

        public CpuOptions(Integer num, Integer num2, String str) {
            this.numThreads = num;
            this.xnnPackFlags = num2;
            this.xnnPackWeightCachePath = str;
        }

        public CpuOptions() {
            this(null, null, null, 7, null);
        }
    }

    public final List<TensorBuffer> createInputBuffers(int i) {
        assertNotDestroyed();
        long[] nativeCreateInputBuffers = Companion.nativeCreateInputBuffers(getHandle$third_party_odml_litert_litert_kotlin_litert_api_for_maven(), i);
        ArrayList arrayList = new ArrayList(nativeCreateInputBuffers.length);
        for (long j : nativeCreateInputBuffers) {
            arrayList.add(new TensorBuffer(j));
        }
        return arrayList;
    }

    public final List<TensorBuffer> createOutputBuffers(int i) {
        assertNotDestroyed();
        long[] nativeCreateOutputBuffers = Companion.nativeCreateOutputBuffers(getHandle$third_party_odml_litert_litert_kotlin_litert_api_for_maven(), i);
        ArrayList arrayList = new ArrayList(nativeCreateOutputBuffers.length);
        for (long j : nativeCreateOutputBuffers) {
            arrayList.add(new TensorBuffer(j));
        }
        return arrayList;
    }

    public final List<TensorBuffer> createInputBuffers() {
        return createInputBuffers$default(this, 0, 1, null);
    }

    public final List<TensorBuffer> createOutputBuffers() {
        return createOutputBuffers$default(this, 0, 1, null);
    }

    public static final class QualcommOptions {
        private final String dlcDir;
        private final List<Integer> dumpTensorIds;
        private final Boolean enableWeightSharing;
        private final HtpPerformanceMode htpPerformanceMode;
        private final String irJsonDir;
        private final LogLevel logLevel;
        private final Integer numHvxThreads;
        private final OptimizationLevel optimizationLevel;
        private final Profiling profiling;
        private final Boolean useConvHmx;
        private final Boolean useFoldRelu;
        private final Boolean useHtpPreference;
        private final Boolean useQint16AsQuint16;
        private final Integer vtcmSize;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class HtpPerformanceMode {
            private static final /* synthetic */ Da39ps $ENTRIES;
            private static final /* synthetic */ HtpPerformanceMode[] $VALUES;
            private final int value;
            public static final HtpPerformanceMode DEFAULT = new HtpPerformanceMode("DEFAULT", 0, 0);
            public static final HtpPerformanceMode SUSTAINED_HIGH_PERFORMANCE = new HtpPerformanceMode("SUSTAINED_HIGH_PERFORMANCE", 1, 1);
            public static final HtpPerformanceMode BURST = new HtpPerformanceMode("BURST", 2, 2);
            public static final HtpPerformanceMode HIGH_PERFORMANCE = new HtpPerformanceMode("HIGH_PERFORMANCE", 3, 3);
            public static final HtpPerformanceMode POWER_SAVER = new HtpPerformanceMode("POWER_SAVER", 4, 4);
            public static final HtpPerformanceMode LOW_POWER_SAVER = new HtpPerformanceMode("LOW_POWER_SAVER", 5, 5);
            public static final HtpPerformanceMode HIGH_POWER_SAVER = new HtpPerformanceMode("HIGH_POWER_SAVER", 6, 6);
            public static final HtpPerformanceMode LOW_BALANCED = new HtpPerformanceMode("LOW_BALANCED", 7, 7);
            public static final HtpPerformanceMode BALANCED = new HtpPerformanceMode("BALANCED", 8, 8);
            public static final HtpPerformanceMode EXTREME_POWER_SAVER = new HtpPerformanceMode("EXTREME_POWER_SAVER", 9, 9);

            private static final /* synthetic */ HtpPerformanceMode[] $values() {
                return new HtpPerformanceMode[]{DEFAULT, SUSTAINED_HIGH_PERFORMANCE, BURST, HIGH_PERFORMANCE, POWER_SAVER, LOW_POWER_SAVER, HIGH_POWER_SAVER, LOW_BALANCED, BALANCED, EXTREME_POWER_SAVER};
            }

            static {
                HtpPerformanceMode[] $values = $values();
                $VALUES = $values;
                $ENTRIES = rFNUJbAal.O6GpiiET($values);
            }

            private HtpPerformanceMode(String str, int i, int i2) {
                this.value = i2;
            }

            public static Da39ps getEntries() {
                return $ENTRIES;
            }

            public static HtpPerformanceMode valueOf(String str) {
                return (HtpPerformanceMode) Enum.valueOf(HtpPerformanceMode.class, str);
            }

            public static HtpPerformanceMode[] values() {
                return (HtpPerformanceMode[]) $VALUES.clone();
            }

            public final int getValue() {
                return this.value;
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class Key {
            private static final /* synthetic */ Da39ps $ENTRIES;
            private static final /* synthetic */ Key[] $VALUES;
            private final int value;
            public static final Key LOG_LEVEL = new Key("LOG_LEVEL", 0, 0);
            public static final Key USE_HTP_PREFERENCE = new Key("USE_HTP_PREFERENCE", 1, 1);
            public static final Key USE_QINT16_AS_QUINT16 = new Key("USE_QINT16_AS_QUINT16", 2, 2);
            public static final Key ENABLE_WEIGHT_SHARING = new Key("ENABLE_WEIGHT_SHARING", 3, 3);
            public static final Key DUMP_TENSOR_IDS = new Key("DUMP_TENSOR_IDS", 4, 4);
            public static final Key USE_CONV_HMX = new Key("USE_CONV_HMX", 5, 5);
            public static final Key USE_FOLD_RELU = new Key("USE_FOLD_RELU", 6, 6);
            public static final Key HTP_PERFORMANCE_MODE = new Key("HTP_PERFORMANCE_MODE", 7, 7);
            public static final Key PROFILING = new Key("PROFILING", 8, 8);
            public static final Key IR_JSON_DIR = new Key("IR_JSON_DIR", 9, 9);
            public static final Key DLC_DIR = new Key("DLC_DIR", 10, 10);
            public static final Key VTCM_SIZE = new Key("VTCM_SIZE", 11, 11);
            public static final Key NUM_HVX_THREADS = new Key("NUM_HVX_THREADS", 12, 12);
            public static final Key OPTIMIZATION_LEVEL = new Key("OPTIMIZATION_LEVEL", 13, 13);

            private static final /* synthetic */ Key[] $values() {
                return new Key[]{LOG_LEVEL, USE_HTP_PREFERENCE, USE_QINT16_AS_QUINT16, ENABLE_WEIGHT_SHARING, DUMP_TENSOR_IDS, USE_CONV_HMX, USE_FOLD_RELU, HTP_PERFORMANCE_MODE, PROFILING, IR_JSON_DIR, DLC_DIR, VTCM_SIZE, NUM_HVX_THREADS, OPTIMIZATION_LEVEL};
            }

            static {
                Key[] $values = $values();
                $VALUES = $values;
                $ENTRIES = rFNUJbAal.O6GpiiET($values);
            }

            private Key(String str, int i, int i2) {
                this.value = i2;
            }

            public static Da39ps getEntries() {
                return $ENTRIES;
            }

            public static Key valueOf(String str) {
                return (Key) Enum.valueOf(Key.class, str);
            }

            public static Key[] values() {
                return (Key[]) $VALUES.clone();
            }

            public final int getValue() {
                return this.value;
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class LogLevel {
            private static final /* synthetic */ Da39ps $ENTRIES;
            private static final /* synthetic */ LogLevel[] $VALUES;
            private final int value;
            public static final LogLevel OFF = new LogLevel("OFF", 0, 0);
            public static final LogLevel ERROR = new LogLevel("ERROR", 1, 1);
            public static final LogLevel WARN = new LogLevel("WARN", 2, 2);
            public static final LogLevel INFO = new LogLevel("INFO", 3, 3);
            public static final LogLevel VERBOSE = new LogLevel("VERBOSE", 4, 4);
            public static final LogLevel DEBUG = new LogLevel("DEBUG", 5, 5);

            private static final /* synthetic */ LogLevel[] $values() {
                return new LogLevel[]{OFF, ERROR, WARN, INFO, VERBOSE, DEBUG};
            }

            static {
                LogLevel[] $values = $values();
                $VALUES = $values;
                $ENTRIES = rFNUJbAal.O6GpiiET($values);
            }

            private LogLevel(String str, int i, int i2) {
                this.value = i2;
            }

            public static Da39ps getEntries() {
                return $ENTRIES;
            }

            public static LogLevel valueOf(String str) {
                return (LogLevel) Enum.valueOf(LogLevel.class, str);
            }

            public static LogLevel[] values() {
                return (LogLevel[]) $VALUES.clone();
            }

            public final int getValue() {
                return this.value;
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class OptimizationLevel {
            private static final /* synthetic */ Da39ps $ENTRIES;
            private static final /* synthetic */ OptimizationLevel[] $VALUES;
            private final int value;
            public static final OptimizationLevel HTP_OPTIMIZE_FOR_INFERENCE = new OptimizationLevel("HTP_OPTIMIZE_FOR_INFERENCE", 0, 0);
            public static final OptimizationLevel HTP_OPTIMIZE_FOR_PREPARE = new OptimizationLevel("HTP_OPTIMIZE_FOR_PREPARE", 1, 1);
            public static final OptimizationLevel HTP_OPTIMIZE_FOR_INFERENCE_O3 = new OptimizationLevel("HTP_OPTIMIZE_FOR_INFERENCE_O3", 2, 2);

            private static final /* synthetic */ OptimizationLevel[] $values() {
                return new OptimizationLevel[]{HTP_OPTIMIZE_FOR_INFERENCE, HTP_OPTIMIZE_FOR_PREPARE, HTP_OPTIMIZE_FOR_INFERENCE_O3};
            }

            static {
                OptimizationLevel[] $values = $values();
                $VALUES = $values;
                $ENTRIES = rFNUJbAal.O6GpiiET($values);
            }

            private OptimizationLevel(String str, int i, int i2) {
                this.value = i2;
            }

            public static Da39ps getEntries() {
                return $ENTRIES;
            }

            public static OptimizationLevel valueOf(String str) {
                return (OptimizationLevel) Enum.valueOf(OptimizationLevel.class, str);
            }

            public static OptimizationLevel[] values() {
                return (OptimizationLevel[]) $VALUES.clone();
            }

            public final int getValue() {
                return this.value;
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class Profiling {
            private static final /* synthetic */ Da39ps $ENTRIES;
            private static final /* synthetic */ Profiling[] $VALUES;
            private final int value;
            public static final Profiling OFF = new Profiling("OFF", 0, 0);
            public static final Profiling BASIC = new Profiling("BASIC", 1, 1);
            public static final Profiling DETAILED = new Profiling("DETAILED", 2, 2);
            public static final Profiling LINTING = new Profiling("LINTING", 3, 3);
            public static final Profiling OPTRACE = new Profiling("OPTRACE", 4, 4);

            private static final /* synthetic */ Profiling[] $values() {
                return new Profiling[]{OFF, BASIC, DETAILED, LINTING, OPTRACE};
            }

            static {
                Profiling[] $values = $values();
                $VALUES = $values;
                $ENTRIES = rFNUJbAal.O6GpiiET($values);
            }

            private Profiling(String str, int i, int i2) {
                this.value = i2;
            }

            public static Da39ps getEntries() {
                return $ENTRIES;
            }

            public static Profiling valueOf(String str) {
                return (Profiling) Enum.valueOf(Profiling.class, str);
            }

            public static Profiling[] values() {
                return (Profiling[]) $VALUES.clone();
            }

            public final int getValue() {
                return this.value;
            }
        }

        public /* synthetic */ QualcommOptions(LogLevel logLevel, Boolean bool, Boolean bool2, Boolean bool3, List list, Boolean bool4, Boolean bool5, HtpPerformanceMode htpPerformanceMode, Profiling profiling, String str, String str2, Integer num, Integer num2, OptimizationLevel optimizationLevel, int i, xYdseCv xydsecv) {
            this((i & 1) != 0 ? null : logLevel, (i & 2) != 0 ? null : bool, (i & 4) != 0 ? null : bool2, (i & 8) != 0 ? null : bool3, (i & 16) != 0 ? null : list, (i & 32) != 0 ? null : bool4, (i & 64) != 0 ? null : bool5, (i & Token.CATCH) != 0 ? null : htpPerformanceMode, (i & 256) != 0 ? null : profiling, (i & 512) != 0 ? null : str, (i & 1024) != 0 ? null : str2, (i & 2048) != 0 ? null : num, (i & 4096) != 0 ? null : num2, (i & 8192) != 0 ? null : optimizationLevel);
        }

        @g29xUFQ
        public static /* synthetic */ void getUseHtpPreference$annotations() {
        }

        @g29xUFQ
        public static /* synthetic */ void getUseQint16AsQuint16$annotations() {
        }

        public final LogLevel component1() {
            return this.logLevel;
        }

        public final String component10() {
            return this.irJsonDir;
        }

        public final String component11() {
            return this.dlcDir;
        }

        public final Integer component12() {
            return this.vtcmSize;
        }

        public final Integer component13() {
            return this.numHvxThreads;
        }

        public final OptimizationLevel component14() {
            return this.optimizationLevel;
        }

        public final Boolean component2() {
            return this.useHtpPreference;
        }

        public final Boolean component3() {
            return this.useQint16AsQuint16;
        }

        public final Boolean component4() {
            return this.enableWeightSharing;
        }

        public final List<Integer> component5() {
            return this.dumpTensorIds;
        }

        public final Boolean component6() {
            return this.useConvHmx;
        }

        public final Boolean component7() {
            return this.useFoldRelu;
        }

        public final HtpPerformanceMode component8() {
            return this.htpPerformanceMode;
        }

        public final Profiling component9() {
            return this.profiling;
        }

        public final QualcommOptions copy(LogLevel logLevel, Boolean bool, Boolean bool2, Boolean bool3, List<Integer> list, Boolean bool4, Boolean bool5, HtpPerformanceMode htpPerformanceMode, Profiling profiling, String str, String str2, Integer num, Integer num2, OptimizationLevel optimizationLevel) {
            return new QualcommOptions(logLevel, bool, bool2, bool3, list, bool4, bool5, htpPerformanceMode, profiling, str, str2, num, num2, optimizationLevel);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof QualcommOptions)) {
                return false;
            }
            QualcommOptions qualcommOptions = (QualcommOptions) obj;
            return this.logLevel == qualcommOptions.logLevel && kpF3wsvz.efpUr(this.useHtpPreference, qualcommOptions.useHtpPreference) && kpF3wsvz.efpUr(this.useQint16AsQuint16, qualcommOptions.useQint16AsQuint16) && kpF3wsvz.efpUr(this.enableWeightSharing, qualcommOptions.enableWeightSharing) && kpF3wsvz.efpUr(this.dumpTensorIds, qualcommOptions.dumpTensorIds) && kpF3wsvz.efpUr(this.useConvHmx, qualcommOptions.useConvHmx) && kpF3wsvz.efpUr(this.useFoldRelu, qualcommOptions.useFoldRelu) && this.htpPerformanceMode == qualcommOptions.htpPerformanceMode && this.profiling == qualcommOptions.profiling && kpF3wsvz.efpUr(this.irJsonDir, qualcommOptions.irJsonDir) && kpF3wsvz.efpUr(this.dlcDir, qualcommOptions.dlcDir) && kpF3wsvz.efpUr(this.vtcmSize, qualcommOptions.vtcmSize) && kpF3wsvz.efpUr(this.numHvxThreads, qualcommOptions.numHvxThreads) && this.optimizationLevel == qualcommOptions.optimizationLevel;
        }

        public final String getDlcDir() {
            return this.dlcDir;
        }

        public final List<Integer> getDumpTensorIds() {
            return this.dumpTensorIds;
        }

        public final Boolean getEnableWeightSharing() {
            return this.enableWeightSharing;
        }

        public final HtpPerformanceMode getHtpPerformanceMode() {
            return this.htpPerformanceMode;
        }

        public final String getIrJsonDir() {
            return this.irJsonDir;
        }

        public final LogLevel getLogLevel() {
            return this.logLevel;
        }

        public final Integer getNumHvxThreads() {
            return this.numHvxThreads;
        }

        public final OptimizationLevel getOptimizationLevel() {
            return this.optimizationLevel;
        }

        public final Profiling getProfiling() {
            return this.profiling;
        }

        public final Boolean getUseConvHmx() {
            return this.useConvHmx;
        }

        public final Boolean getUseFoldRelu() {
            return this.useFoldRelu;
        }

        public final Boolean getUseHtpPreference() {
            return this.useHtpPreference;
        }

        public final Boolean getUseQint16AsQuint16() {
            return this.useQint16AsQuint16;
        }

        public final Integer getVtcmSize() {
            return this.vtcmSize;
        }

        public int hashCode() {
            LogLevel logLevel = this.logLevel;
            int hashCode = (logLevel == null ? 0 : logLevel.hashCode()) * 31;
            Boolean bool = this.useHtpPreference;
            int hashCode2 = (hashCode + (bool == null ? 0 : bool.hashCode())) * 31;
            Boolean bool2 = this.useQint16AsQuint16;
            int hashCode3 = (hashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
            Boolean bool3 = this.enableWeightSharing;
            int hashCode4 = (hashCode3 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
            List<Integer> list = this.dumpTensorIds;
            int hashCode5 = (hashCode4 + (list == null ? 0 : list.hashCode())) * 31;
            Boolean bool4 = this.useConvHmx;
            int hashCode6 = (hashCode5 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
            Boolean bool5 = this.useFoldRelu;
            int hashCode7 = (hashCode6 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
            HtpPerformanceMode htpPerformanceMode = this.htpPerformanceMode;
            int hashCode8 = (hashCode7 + (htpPerformanceMode == null ? 0 : htpPerformanceMode.hashCode())) * 31;
            Profiling profiling = this.profiling;
            int hashCode9 = (hashCode8 + (profiling == null ? 0 : profiling.hashCode())) * 31;
            String str = this.irJsonDir;
            int hashCode10 = (hashCode9 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.dlcDir;
            int hashCode11 = (hashCode10 + (str2 == null ? 0 : str2.hashCode())) * 31;
            Integer num = this.vtcmSize;
            int hashCode12 = (hashCode11 + (num == null ? 0 : num.hashCode())) * 31;
            Integer num2 = this.numHvxThreads;
            int hashCode13 = (hashCode12 + (num2 == null ? 0 : num2.hashCode())) * 31;
            OptimizationLevel optimizationLevel = this.optimizationLevel;
            return hashCode13 + (optimizationLevel != null ? optimizationLevel.hashCode() : 0);
        }

        public final Map<Key, String> toMap$third_party_odml_litert_litert_kotlin_litert_api_for_maven() {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            LogLevel logLevel = this.logLevel;
            if (logLevel != null) {
                linkedHashMap.put(Key.LOG_LEVEL, String.valueOf(logLevel.getValue()));
            }
            Boolean bool = this.enableWeightSharing;
            if (bool != null) {
                linkedHashMap.put(Key.ENABLE_WEIGHT_SHARING, String.valueOf(bool.booleanValue()));
            }
            List<Integer> list = this.dumpTensorIds;
            if (list != null) {
                linkedHashMap.put(Key.DUMP_TENSOR_IDS, BVWVeKmIb.RB9Whqf(list, ",", null, null, null, 62));
            }
            Boolean bool2 = this.useConvHmx;
            if (bool2 != null) {
                linkedHashMap.put(Key.USE_CONV_HMX, String.valueOf(bool2.booleanValue()));
            }
            Boolean bool3 = this.useFoldRelu;
            if (bool3 != null) {
                linkedHashMap.put(Key.USE_FOLD_RELU, String.valueOf(bool3.booleanValue()));
            }
            HtpPerformanceMode htpPerformanceMode = this.htpPerformanceMode;
            if (htpPerformanceMode != null) {
                linkedHashMap.put(Key.HTP_PERFORMANCE_MODE, String.valueOf(htpPerformanceMode.getValue()));
            }
            Profiling profiling = this.profiling;
            if (profiling != null) {
                linkedHashMap.put(Key.PROFILING, String.valueOf(profiling.getValue()));
            }
            String str = this.irJsonDir;
            if (str != null) {
                linkedHashMap.put(Key.IR_JSON_DIR, str);
            }
            String str2 = this.dlcDir;
            if (str2 != null) {
                linkedHashMap.put(Key.DLC_DIR, str2);
            }
            Integer num = this.vtcmSize;
            if (num != null) {
                linkedHashMap.put(Key.VTCM_SIZE, String.valueOf(num.intValue()));
            }
            Integer num2 = this.numHvxThreads;
            if (num2 != null) {
                linkedHashMap.put(Key.NUM_HVX_THREADS, String.valueOf(num2.intValue()));
            }
            OptimizationLevel optimizationLevel = this.optimizationLevel;
            if (optimizationLevel != null) {
                linkedHashMap.put(Key.OPTIMIZATION_LEVEL, String.valueOf(optimizationLevel.getValue()));
            }
            return P70L5.WfEYtijf(linkedHashMap);
        }

        public String toString() {
            return "QualcommOptions(logLevel=" + this.logLevel + ", useHtpPreference=" + this.useHtpPreference + ", useQint16AsQuint16=" + this.useQint16AsQuint16 + ", enableWeightSharing=" + this.enableWeightSharing + ", dumpTensorIds=" + this.dumpTensorIds + ", useConvHmx=" + this.useConvHmx + ", useFoldRelu=" + this.useFoldRelu + ", htpPerformanceMode=" + this.htpPerformanceMode + ", profiling=" + this.profiling + ", irJsonDir=" + this.irJsonDir + ", dlcDir=" + this.dlcDir + ", vtcmSize=" + this.vtcmSize + ", numHvxThreads=" + this.numHvxThreads + ", optimizationLevel=" + this.optimizationLevel + ")";
        }

        public QualcommOptions(LogLevel logLevel, Boolean bool, Boolean bool2, Boolean bool3, List<Integer> list, Boolean bool4, Boolean bool5, HtpPerformanceMode htpPerformanceMode, Profiling profiling, String str, String str2, Integer num, Integer num2, OptimizationLevel optimizationLevel) {
            this.logLevel = logLevel;
            this.useHtpPreference = bool;
            this.useQint16AsQuint16 = bool2;
            this.enableWeightSharing = bool3;
            this.dumpTensorIds = list;
            this.useConvHmx = bool4;
            this.useFoldRelu = bool5;
            this.htpPerformanceMode = htpPerformanceMode;
            this.profiling = profiling;
            this.irJsonDir = str;
            this.dlcDir = str2;
            this.vtcmSize = num;
            this.numHvxThreads = num2;
            this.optimizationLevel = optimizationLevel;
        }

        public QualcommOptions() {
            this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
        }
    }

    public final void run(List<TensorBuffer> list, List<TensorBuffer> list2) {
        list.getClass();
        list2.getClass();
        run$default(this, list, list2, 0, 4, (Object) null);
    }

    public final List<TensorBuffer> run(List<TensorBuffer> list, int i) {
        list.getClass();
        assertNotDestroyed();
        List<TensorBuffer> createOutputBuffers = createOutputBuffers(i);
        run(list, createOutputBuffers, i);
        return createOutputBuffers;
    }

    public final List<TensorBuffer> run(List<TensorBuffer> list, String str) {
        list.getClass();
        str.getClass();
        assertNotDestroyed();
        List<TensorBuffer> createOutputBuffers = createOutputBuffers(str);
        run(list, createOutputBuffers, str);
        return createOutputBuffers;
    }

    public static final class GpuOptions {
        private final Boolean allowSrcQuantizedFcConvOps;
        private final Backend backend;
        private final BufferStorageType bufferStorageType;
        private final Boolean constantTensorSharing;
        private final String externalTensorPattern;
        private final Boolean externalTensorsMode;
        private final Boolean infiniteFloatCapping;
        private final String modelCacheKey;
        private final Integer numStepsOfCommandBufferPreparations;
        private final Precision precision;
        private final Boolean preferTextureWeights;
        private final Priority priority;
        private final String serializationDir;
        private final Boolean serializeExternalTensors;
        private final Boolean serializeProgramCache;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class Backend {
            private static final /* synthetic */ Da39ps $ENTRIES;
            private static final /* synthetic */ Backend[] $VALUES;
            private final int value;
            public static final Backend AUTOMATIC = new Backend("AUTOMATIC", 0, 0);
            public static final Backend OPENCL = new Backend("OPENCL", 1, 1);

            @g29xUFQ
            public static final Backend WEBGPU = new Backend("WEBGPU", 2, 2);
            public static final Backend OPENGL = new Backend("OPENGL", 3, 3);

            private static final /* synthetic */ Backend[] $values() {
                return new Backend[]{AUTOMATIC, OPENCL, WEBGPU, OPENGL};
            }

            static {
                Backend[] $values = $values();
                $VALUES = $values;
                $ENTRIES = rFNUJbAal.O6GpiiET($values);
            }

            private Backend(String str, int i, int i2) {
                this.value = i2;
            }

            public static Da39ps getEntries() {
                return $ENTRIES;
            }

            public static Backend valueOf(String str) {
                return (Backend) Enum.valueOf(Backend.class, str);
            }

            public static Backend[] values() {
                return (Backend[]) $VALUES.clone();
            }

            public final int getValue() {
                return this.value;
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class BufferStorageType {
            private static final /* synthetic */ Da39ps $ENTRIES;
            private static final /* synthetic */ BufferStorageType[] $VALUES;
            private final int value;
            public static final BufferStorageType DEFAULT = new BufferStorageType("DEFAULT", 0, 0);
            public static final BufferStorageType BUFFER = new BufferStorageType("BUFFER", 1, 1);
            public static final BufferStorageType TEXTURE_2D = new BufferStorageType("TEXTURE_2D", 2, 2);

            private static final /* synthetic */ BufferStorageType[] $values() {
                return new BufferStorageType[]{DEFAULT, BUFFER, TEXTURE_2D};
            }

            static {
                BufferStorageType[] $values = $values();
                $VALUES = $values;
                $ENTRIES = rFNUJbAal.O6GpiiET($values);
            }

            private BufferStorageType(String str, int i, int i2) {
                this.value = i2;
            }

            public static Da39ps getEntries() {
                return $ENTRIES;
            }

            public static BufferStorageType valueOf(String str) {
                return (BufferStorageType) Enum.valueOf(BufferStorageType.class, str);
            }

            public static BufferStorageType[] values() {
                return (BufferStorageType[]) $VALUES.clone();
            }

            public final int getValue() {
                return this.value;
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class Key {
            private static final /* synthetic */ Da39ps $ENTRIES;
            private static final /* synthetic */ Key[] $VALUES;
            private final int value;
            public static final Key CONSTANT_TENSOR_SHARING = new Key("CONSTANT_TENSOR_SHARING", 0, 0);
            public static final Key INFINITE_FLOAT_CAPPING = new Key("INFINITE_FLOAT_CAPPING", 1, 1);
            public static final Key ALLOW_SRC_QUANTIZED_FC_CONV_OPS = new Key("ALLOW_SRC_QUANTIZED_FC_CONV_OPS", 2, 2);
            public static final Key PRECISION = new Key("PRECISION", 3, 3);
            public static final Key BUFFER_STORAGE_TYPE = new Key("BUFFER_STORAGE_TYPE", 4, 4);
            public static final Key PREFER_TEXTURE_WEIGHTS = new Key("PREFER_TEXTURE_WEIGHTS", 5, 5);
            public static final Key SERIALIZATION_DIR = new Key("SERIALIZATION_DIR", 6, 6);
            public static final Key MODEL_CACHE_KEY = new Key("MODEL_CACHE_KEY", 7, 7);
            public static final Key SERIALIZE_PROGRAM_CACHE = new Key("SERIALIZE_PROGRAM_CACHE", 8, 8);
            public static final Key SERIALIZE_EXTERNAL_TENSORS = new Key("SERIALIZE_EXTERNAL_TENSORS", 9, 9);
            public static final Key EXTERNAL_TENSORS_MODE = new Key("EXTERNAL_TENSORS_MODE", 10, 10);
            public static final Key EXTERNAL_TENSOR_PATTERN = new Key("EXTERNAL_TENSOR_PATTERN", 11, 11);
            public static final Key BACKEND = new Key("BACKEND", 12, 12);
            public static final Key PRIORITY = new Key("PRIORITY", 13, 13);
            public static final Key NUM_STEPS_OF_COMMAND_BUFFER_PREPARATIONS = new Key("NUM_STEPS_OF_COMMAND_BUFFER_PREPARATIONS", 14, 14);

            private static final /* synthetic */ Key[] $values() {
                return new Key[]{CONSTANT_TENSOR_SHARING, INFINITE_FLOAT_CAPPING, ALLOW_SRC_QUANTIZED_FC_CONV_OPS, PRECISION, BUFFER_STORAGE_TYPE, PREFER_TEXTURE_WEIGHTS, SERIALIZATION_DIR, MODEL_CACHE_KEY, SERIALIZE_PROGRAM_CACHE, SERIALIZE_EXTERNAL_TENSORS, EXTERNAL_TENSORS_MODE, EXTERNAL_TENSOR_PATTERN, BACKEND, PRIORITY, NUM_STEPS_OF_COMMAND_BUFFER_PREPARATIONS};
            }

            static {
                Key[] $values = $values();
                $VALUES = $values;
                $ENTRIES = rFNUJbAal.O6GpiiET($values);
            }

            private Key(String str, int i, int i2) {
                this.value = i2;
            }

            public static Da39ps getEntries() {
                return $ENTRIES;
            }

            public static Key valueOf(String str) {
                return (Key) Enum.valueOf(Key.class, str);
            }

            public static Key[] values() {
                return (Key[]) $VALUES.clone();
            }

            public final int getValue() {
                return this.value;
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class Precision {
            private static final /* synthetic */ Da39ps $ENTRIES;
            private static final /* synthetic */ Precision[] $VALUES;
            private final int value;
            public static final Precision DEFAULT = new Precision("DEFAULT", 0, 0);
            public static final Precision FP16 = new Precision("FP16", 1, 1);
            public static final Precision FP32 = new Precision("FP32", 2, 2);
            public static final Precision FP16_WITH_FP32_ACCUM = new Precision("FP16_WITH_FP32_ACCUM", 3, 3);

            private static final /* synthetic */ Precision[] $values() {
                return new Precision[]{DEFAULT, FP16, FP32, FP16_WITH_FP32_ACCUM};
            }

            static {
                Precision[] $values = $values();
                $VALUES = $values;
                $ENTRIES = rFNUJbAal.O6GpiiET($values);
            }

            private Precision(String str, int i, int i2) {
                this.value = i2;
            }

            public static Da39ps getEntries() {
                return $ENTRIES;
            }

            public static Precision valueOf(String str) {
                return (Precision) Enum.valueOf(Precision.class, str);
            }

            public static Precision[] values() {
                return (Precision[]) $VALUES.clone();
            }

            public final int getValue() {
                return this.value;
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class Priority {
            private static final /* synthetic */ Da39ps $ENTRIES;
            private static final /* synthetic */ Priority[] $VALUES;
            private final int value;
            public static final Priority DEFAULT = new Priority("DEFAULT", 0, 0);
            public static final Priority LOW = new Priority("LOW", 1, 1);
            public static final Priority NORMAL = new Priority("NORMAL", 2, 2);
            public static final Priority HIGH = new Priority("HIGH", 3, 3);

            private static final /* synthetic */ Priority[] $values() {
                return new Priority[]{DEFAULT, LOW, NORMAL, HIGH};
            }

            static {
                Priority[] $values = $values();
                $VALUES = $values;
                $ENTRIES = rFNUJbAal.O6GpiiET($values);
            }

            private Priority(String str, int i, int i2) {
                this.value = i2;
            }

            public static Da39ps getEntries() {
                return $ENTRIES;
            }

            public static Priority valueOf(String str) {
                return (Priority) Enum.valueOf(Priority.class, str);
            }

            public static Priority[] values() {
                return (Priority[]) $VALUES.clone();
            }

            public final int getValue() {
                return this.value;
            }
        }

        public /* synthetic */ GpuOptions(Boolean bool, Boolean bool2, Boolean bool3, Precision precision, BufferStorageType bufferStorageType, Boolean bool4, String str, String str2, Boolean bool5, Boolean bool6, Boolean bool7, String str3, Backend backend, Priority priority, Integer num, int i, xYdseCv xydsecv) {
            this((i & 1) != 0 ? null : bool, (i & 2) != 0 ? null : bool2, (i & 4) != 0 ? null : bool3, (i & 8) != 0 ? null : precision, (i & 16) != 0 ? null : bufferStorageType, (i & 32) != 0 ? null : bool4, (i & 64) != 0 ? null : str, (i & Token.CATCH) != 0 ? null : str2, (i & 256) != 0 ? null : bool5, (i & 512) != 0 ? null : bool6, (i & 1024) != 0 ? null : bool7, (i & 2048) != 0 ? null : str3, (i & 4096) != 0 ? null : backend, (i & 8192) != 0 ? null : priority, (i & 16384) != 0 ? null : num);
        }

        public final Boolean component1() {
            return this.constantTensorSharing;
        }

        public final Boolean component10() {
            return this.serializeExternalTensors;
        }

        public final Boolean component11() {
            return this.externalTensorsMode;
        }

        public final String component12() {
            return this.externalTensorPattern;
        }

        public final Backend component13() {
            return this.backend;
        }

        public final Priority component14() {
            return this.priority;
        }

        public final Integer component15() {
            return this.numStepsOfCommandBufferPreparations;
        }

        public final Boolean component2() {
            return this.infiniteFloatCapping;
        }

        public final Boolean component3() {
            return this.allowSrcQuantizedFcConvOps;
        }

        public final Precision component4() {
            return this.precision;
        }

        public final BufferStorageType component5() {
            return this.bufferStorageType;
        }

        public final Boolean component6() {
            return this.preferTextureWeights;
        }

        public final String component7() {
            return this.serializationDir;
        }

        public final String component8() {
            return this.modelCacheKey;
        }

        public final Boolean component9() {
            return this.serializeProgramCache;
        }

        public final GpuOptions copy(Boolean bool, Boolean bool2, Boolean bool3, Precision precision, BufferStorageType bufferStorageType, Boolean bool4, String str, String str2, Boolean bool5, Boolean bool6, Boolean bool7, String str3, Backend backend, Priority priority, Integer num) {
            return new GpuOptions(bool, bool2, bool3, precision, bufferStorageType, bool4, str, str2, bool5, bool6, bool7, str3, backend, priority, num);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof GpuOptions)) {
                return false;
            }
            GpuOptions gpuOptions = (GpuOptions) obj;
            return kpF3wsvz.efpUr(this.constantTensorSharing, gpuOptions.constantTensorSharing) && kpF3wsvz.efpUr(this.infiniteFloatCapping, gpuOptions.infiniteFloatCapping) && kpF3wsvz.efpUr(this.allowSrcQuantizedFcConvOps, gpuOptions.allowSrcQuantizedFcConvOps) && this.precision == gpuOptions.precision && this.bufferStorageType == gpuOptions.bufferStorageType && kpF3wsvz.efpUr(this.preferTextureWeights, gpuOptions.preferTextureWeights) && kpF3wsvz.efpUr(this.serializationDir, gpuOptions.serializationDir) && kpF3wsvz.efpUr(this.modelCacheKey, gpuOptions.modelCacheKey) && kpF3wsvz.efpUr(this.serializeProgramCache, gpuOptions.serializeProgramCache) && kpF3wsvz.efpUr(this.serializeExternalTensors, gpuOptions.serializeExternalTensors) && kpF3wsvz.efpUr(this.externalTensorsMode, gpuOptions.externalTensorsMode) && kpF3wsvz.efpUr(this.externalTensorPattern, gpuOptions.externalTensorPattern) && this.backend == gpuOptions.backend && this.priority == gpuOptions.priority && kpF3wsvz.efpUr(this.numStepsOfCommandBufferPreparations, gpuOptions.numStepsOfCommandBufferPreparations);
        }

        public final Boolean getAllowSrcQuantizedFcConvOps() {
            return this.allowSrcQuantizedFcConvOps;
        }

        public final Backend getBackend() {
            return this.backend;
        }

        public final BufferStorageType getBufferStorageType() {
            return this.bufferStorageType;
        }

        public final Boolean getConstantTensorSharing() {
            return this.constantTensorSharing;
        }

        public final String getExternalTensorPattern() {
            return this.externalTensorPattern;
        }

        public final Boolean getExternalTensorsMode() {
            return this.externalTensorsMode;
        }

        public final Boolean getInfiniteFloatCapping() {
            return this.infiniteFloatCapping;
        }

        public final String getModelCacheKey() {
            return this.modelCacheKey;
        }

        public final Integer getNumStepsOfCommandBufferPreparations() {
            return this.numStepsOfCommandBufferPreparations;
        }

        public final Precision getPrecision() {
            return this.precision;
        }

        public final Boolean getPreferTextureWeights() {
            return this.preferTextureWeights;
        }

        public final Priority getPriority() {
            return this.priority;
        }

        public final String getSerializationDir() {
            return this.serializationDir;
        }

        public final Boolean getSerializeExternalTensors() {
            return this.serializeExternalTensors;
        }

        public final Boolean getSerializeProgramCache() {
            return this.serializeProgramCache;
        }

        public int hashCode() {
            Boolean bool = this.constantTensorSharing;
            int hashCode = (bool == null ? 0 : bool.hashCode()) * 31;
            Boolean bool2 = this.infiniteFloatCapping;
            int hashCode2 = (hashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
            Boolean bool3 = this.allowSrcQuantizedFcConvOps;
            int hashCode3 = (hashCode2 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
            Precision precision = this.precision;
            int hashCode4 = (hashCode3 + (precision == null ? 0 : precision.hashCode())) * 31;
            BufferStorageType bufferStorageType = this.bufferStorageType;
            int hashCode5 = (hashCode4 + (bufferStorageType == null ? 0 : bufferStorageType.hashCode())) * 31;
            Boolean bool4 = this.preferTextureWeights;
            int hashCode6 = (hashCode5 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
            String str = this.serializationDir;
            int hashCode7 = (hashCode6 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.modelCacheKey;
            int hashCode8 = (hashCode7 + (str2 == null ? 0 : str2.hashCode())) * 31;
            Boolean bool5 = this.serializeProgramCache;
            int hashCode9 = (hashCode8 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
            Boolean bool6 = this.serializeExternalTensors;
            int hashCode10 = (hashCode9 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
            Boolean bool7 = this.externalTensorsMode;
            int hashCode11 = (hashCode10 + (bool7 == null ? 0 : bool7.hashCode())) * 31;
            String str3 = this.externalTensorPattern;
            int hashCode12 = (hashCode11 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Backend backend = this.backend;
            int hashCode13 = (hashCode12 + (backend == null ? 0 : backend.hashCode())) * 31;
            Priority priority = this.priority;
            int hashCode14 = (hashCode13 + (priority == null ? 0 : priority.hashCode())) * 31;
            Integer num = this.numStepsOfCommandBufferPreparations;
            return hashCode14 + (num != null ? num.hashCode() : 0);
        }

        public final Map<Key, String> toMap$third_party_odml_litert_litert_kotlin_litert_api_for_maven() {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Boolean bool = this.constantTensorSharing;
            if (bool != null) {
                linkedHashMap.put(Key.CONSTANT_TENSOR_SHARING, String.valueOf(bool.booleanValue()));
            }
            Boolean bool2 = this.infiniteFloatCapping;
            if (bool2 != null) {
                linkedHashMap.put(Key.INFINITE_FLOAT_CAPPING, String.valueOf(bool2.booleanValue()));
            }
            Boolean bool3 = this.allowSrcQuantizedFcConvOps;
            if (bool3 != null) {
                linkedHashMap.put(Key.ALLOW_SRC_QUANTIZED_FC_CONV_OPS, String.valueOf(bool3.booleanValue()));
            }
            Precision precision = this.precision;
            if (precision != null) {
                linkedHashMap.put(Key.PRECISION, String.valueOf(precision.getValue()));
            }
            BufferStorageType bufferStorageType = this.bufferStorageType;
            if (bufferStorageType != null) {
                linkedHashMap.put(Key.BUFFER_STORAGE_TYPE, String.valueOf(bufferStorageType.getValue()));
            }
            Boolean bool4 = this.preferTextureWeights;
            if (bool4 != null) {
                linkedHashMap.put(Key.PREFER_TEXTURE_WEIGHTS, String.valueOf(bool4.booleanValue()));
            }
            String str = this.serializationDir;
            if (str != null) {
                linkedHashMap.put(Key.SERIALIZATION_DIR, str);
            }
            String str2 = this.modelCacheKey;
            if (str2 != null) {
                linkedHashMap.put(Key.MODEL_CACHE_KEY, str2);
            }
            Boolean bool5 = this.serializeProgramCache;
            if (bool5 != null) {
                linkedHashMap.put(Key.SERIALIZE_PROGRAM_CACHE, String.valueOf(bool5.booleanValue()));
            }
            Boolean bool6 = this.serializeExternalTensors;
            if (bool6 != null) {
                linkedHashMap.put(Key.SERIALIZE_EXTERNAL_TENSORS, String.valueOf(bool6.booleanValue()));
            }
            Boolean bool7 = this.externalTensorsMode;
            if (bool7 != null) {
                linkedHashMap.put(Key.EXTERNAL_TENSORS_MODE, String.valueOf(bool7.booleanValue()));
            }
            String str3 = this.externalTensorPattern;
            if (str3 != null) {
                linkedHashMap.put(Key.EXTERNAL_TENSOR_PATTERN, str3);
            }
            Backend backend = this.backend;
            if (backend != null) {
                linkedHashMap.put(Key.BACKEND, String.valueOf(backend.getValue()));
            }
            Priority priority = this.priority;
            if (priority != null) {
                linkedHashMap.put(Key.PRIORITY, String.valueOf(priority.getValue()));
            }
            Integer num = this.numStepsOfCommandBufferPreparations;
            if (num != null) {
                linkedHashMap.put(Key.NUM_STEPS_OF_COMMAND_BUFFER_PREPARATIONS, String.valueOf(num.intValue()));
            }
            return P70L5.WfEYtijf(linkedHashMap);
        }

        public String toString() {
            Boolean bool = this.constantTensorSharing;
            Boolean bool2 = this.infiniteFloatCapping;
            Boolean bool3 = this.allowSrcQuantizedFcConvOps;
            Precision precision = this.precision;
            BufferStorageType bufferStorageType = this.bufferStorageType;
            Boolean bool4 = this.preferTextureWeights;
            String str = this.serializationDir;
            String str2 = this.modelCacheKey;
            Boolean bool5 = this.serializeProgramCache;
            Boolean bool6 = this.serializeExternalTensors;
            Boolean bool7 = this.externalTensorsMode;
            String str3 = this.externalTensorPattern;
            Backend backend = this.backend;
            Priority priority = this.priority;
            Integer num = this.numStepsOfCommandBufferPreparations;
            StringBuilder sb = new StringBuilder("GpuOptions(constantTensorSharing=");
            sb.append(bool);
            sb.append(", infiniteFloatCapping=");
            sb.append(bool2);
            sb.append(", allowSrcQuantizedFcConvOps=");
            sb.append(bool3);
            sb.append(", precision=");
            sb.append(precision);
            sb.append(", bufferStorageType=");
            sb.append(bufferStorageType);
            sb.append(", preferTextureWeights=");
            sb.append(bool4);
            sb.append(", serializationDir=");
            x81uH1X.O6GpiiET(sb, str, ", modelCacheKey=", str2, ", serializeProgramCache=");
            sb.append(bool5);
            sb.append(", serializeExternalTensors=");
            sb.append(bool6);
            sb.append(", externalTensorsMode=");
            sb.append(bool7);
            sb.append(", externalTensorPattern=");
            sb.append(str3);
            sb.append(", backend=");
            sb.append(backend);
            sb.append(", priority=");
            sb.append(priority);
            sb.append(", numStepsOfCommandBufferPreparations=");
            sb.append(num);
            sb.append(")");
            return sb.toString();
        }

        public GpuOptions(Boolean bool, Boolean bool2, Boolean bool3, Precision precision, BufferStorageType bufferStorageType, Boolean bool4, String str, String str2, Boolean bool5, Boolean bool6, Boolean bool7, String str3, Backend backend, Priority priority, Integer num) {
            this.constantTensorSharing = bool;
            this.infiniteFloatCapping = bool2;
            this.allowSrcQuantizedFcConvOps = bool3;
            this.precision = precision;
            this.bufferStorageType = bufferStorageType;
            this.preferTextureWeights = bool4;
            this.serializationDir = str;
            this.modelCacheKey = str2;
            this.serializeProgramCache = bool5;
            this.serializeExternalTensors = bool6;
            this.externalTensorsMode = bool7;
            this.externalTensorPattern = str3;
            this.backend = backend;
            this.priority = priority;
            this.numStepsOfCommandBufferPreparations = num;
        }

        public GpuOptions() {
            this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
        }
    }

    public final void run(List<TensorBuffer> list, List<TensorBuffer> list2, int i) {
        list.getClass();
        list2.getClass();
        assertNotDestroyed();
        Companion companion = Companion;
        long handle$third_party_odml_litert_litert_kotlin_litert_api_for_maven = getHandle$third_party_odml_litert_litert_kotlin_litert_api_for_maven();
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((TensorBuffer) it.next()).getHandle$third_party_odml_litert_litert_kotlin_litert_api_for_maven()));
        }
        long[] eV98xC0 = BVWVeKmIb.eV98xC0(arrayList);
        ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Long.valueOf(((TensorBuffer) it2.next()).getHandle$third_party_odml_litert_litert_kotlin_litert_api_for_maven()));
        }
        companion.nativeRun(handle$third_party_odml_litert_litert_kotlin_litert_api_for_maven, i, eV98xC0, BVWVeKmIb.eV98xC0(arrayList2));
    }

    public final void run(List<TensorBuffer> list, List<TensorBuffer> list2, String str) {
        list.getClass();
        list2.getClass();
        str.getClass();
        assertNotDestroyed();
        Companion companion = Companion;
        long handle$third_party_odml_litert_litert_kotlin_litert_api_for_maven = getHandle$third_party_odml_litert_litert_kotlin_litert_api_for_maven();
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((TensorBuffer) it.next()).getHandle$third_party_odml_litert_litert_kotlin_litert_api_for_maven()));
        }
        long[] eV98xC0 = BVWVeKmIb.eV98xC0(arrayList);
        ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Long.valueOf(((TensorBuffer) it2.next()).getHandle$third_party_odml_litert_litert_kotlin_litert_api_for_maven()));
        }
        companion.nativeRunBySignature(handle$third_party_odml_litert_litert_kotlin_litert_api_for_maven, str, eV98xC0, BVWVeKmIb.eV98xC0(arrayList2));
    }

    public final List<TensorBuffer> run(List<TensorBuffer> list) {
        list.getClass();
        return run$default(this, list, 0, 2, null);
    }
}
