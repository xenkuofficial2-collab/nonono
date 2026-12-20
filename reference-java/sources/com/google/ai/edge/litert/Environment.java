package com.google.ai.edge.litert;

import android.content.Context;
import defpackage.BVWVeKmIb;
import defpackage.Da39ps;
import defpackage.LQieKsISC;
import defpackage.rFNUJbAal;
import defpackage.vughN;
import defpackage.xYdseCv;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class Environment extends JniHandle {
    public static final Companion Companion = new Companion(null);
    private static final int ENV_OPTION_TAG_COMPILER_CACHE_DIR = 18;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Option {
        private static final /* synthetic */ Da39ps $ENTRIES;
        private static final /* synthetic */ Option[] $VALUES;
        private final int value;
        public static final Option CompilerPluginLibraryDir = new Option("CompilerPluginLibraryDir", 0, 0);
        public static final Option DispatchLibraryDir = new Option("DispatchLibraryDir", 1, 1);
        public static final Option SystemRuntimeHandle = new Option("SystemRuntimeHandle", 2, 23);
        public static final Option SystemContextHandle = new Option("SystemContextHandle", 3, 28);
        public static final Option SystemGpuAcceleratorHandle = new Option("SystemGpuAcceleratorHandle", 4, 30);

        private static final /* synthetic */ Option[] $values() {
            return new Option[]{CompilerPluginLibraryDir, DispatchLibraryDir, SystemRuntimeHandle, SystemContextHandle, SystemGpuAcceleratorHandle};
        }

        static {
            Option[] $values = $values();
            $VALUES = $values;
            $ENTRIES = rFNUJbAal.O6GpiiET($values);
        }

        private Option(String str, int i, int i2) {
            this.value = i2;
        }

        public static Da39ps getEntries() {
            return $ENTRIES;
        }

        public static Option valueOf(String str) {
            return (Option) Enum.valueOf(Option.class, str);
        }

        public static Option[] values() {
            return (Option[]) $VALUES.clone();
        }

        public final int getValue() {
            return this.value;
        }
    }

    static {
        System.loadLibrary("litert_jni");
    }

    public /* synthetic */ Environment(long j, xYdseCv xydsecv) {
        this(j);
    }

    public static final Environment create() {
        return Companion.create();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final native long nativeCreate(int[] iArr, String[] strArr);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void nativeDestroy(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native int[] nativeGetAvailableAccelerators(long j);

    @Override // com.google.ai.edge.litert.JniHandle
    public void destroy() {
        Companion.nativeDestroy(getHandle$third_party_odml_litert_litert_kotlin_litert_api_for_maven());
    }

    public final Set<Accelerator> getAvailableAccelerators() {
        assertNotDestroyed();
        int[] nativeGetAvailableAccelerators = Companion.nativeGetAvailableAccelerators(getHandle$third_party_odml_litert_litert_kotlin_litert_api_for_maven());
        ArrayList arrayList = new ArrayList(nativeGetAvailableAccelerators.length);
        for (int i : nativeGetAvailableAccelerators) {
            arrayList.add(Accelerator.Companion.of$third_party_odml_litert_litert_kotlin_litert_api_for_maven(i));
        }
        return BVWVeKmIb.veVFw0SX(arrayList);
    }

    public static final class Companion {
        public /* synthetic */ Companion(xYdseCv xydsecv) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Environment create$default(Companion companion, Context context, Map map, boolean z, int i, Object obj) {
            if ((i & 2) != 0) {
                map = LQieKsISC.ADIKda;
            }
            if ((i & 4) != 0) {
                z = true;
            }
            return companion.create(context, (Map<Option, String>) map, z);
        }

        private final long nativeCreate(int[] iArr, String[] strArr) {
            return Environment.nativeCreate(iArr, strArr);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void nativeDestroy(long j) {
            Environment.nativeDestroy(j);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int[] nativeGetAvailableAccelerators(long j) {
            return Environment.nativeGetAvailableAccelerators(j);
        }

        public final Environment create(Context context, NpuAcceleratorProvider npuAcceleratorProvider, Map<Option, String> map, boolean z) {
            File cacheDir;
            String absolutePath;
            context.getClass();
            npuAcceleratorProvider.getClass();
            map.getClass();
            LinkedHashMap linkedHashMap = new LinkedHashMap(map);
            if (npuAcceleratorProvider.isDeviceSupported() && npuAcceleratorProvider.isLibraryReady()) {
                linkedHashMap.put(Option.DispatchLibraryDir, npuAcceleratorProvider.getLibraryDir());
                linkedHashMap.put(Option.CompilerPluginLibraryDir, npuAcceleratorProvider.getLibraryDir());
            }
            Set keySet = linkedHashMap.keySet();
            ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(keySet, 10));
            Iterator it = keySet.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((Option) it.next()).getValue()));
            }
            ArrayList arrayList2 = new ArrayList(arrayList);
            ArrayList Dvw0y = BVWVeKmIb.Dvw0y(linkedHashMap.values());
            if (z && (cacheDir = context.getCacheDir()) != null && (absolutePath = cacheDir.getAbsolutePath()) != null) {
                arrayList2.add(18);
                Dvw0y.add(absolutePath);
            }
            return new Environment(nativeCreate(BVWVeKmIb.VlVBNV4cW(arrayList2), (String[]) Dvw0y.toArray(new String[0])), null);
        }

        private Companion() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Environment create$default(Companion companion, Map map, int i, Object obj) {
            if ((i & 1) != 0) {
                map = LQieKsISC.ADIKda;
            }
            return companion.create((Map<Option, String>) map);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Environment create$default(Companion companion, Context context, NpuAcceleratorProvider npuAcceleratorProvider, Map map, boolean z, int i, Object obj) {
            if ((i & 4) != 0) {
                map = LQieKsISC.ADIKda;
            }
            if ((i & 8) != 0) {
                z = true;
            }
            return companion.create(context, npuAcceleratorProvider, map, z);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Environment create$default(Companion companion, NpuAcceleratorProvider npuAcceleratorProvider, Map map, int i, Object obj) {
            if ((i & 2) != 0) {
                map = LQieKsISC.ADIKda;
            }
            return companion.create(npuAcceleratorProvider, (Map<Option, String>) map);
        }

        public final Environment create(Context context) {
            context.getClass();
            return create$default(this, context, null, false, 6, null);
        }

        public final Environment create(Context context, NpuAcceleratorProvider npuAcceleratorProvider) {
            context.getClass();
            npuAcceleratorProvider.getClass();
            return create$default(this, context, npuAcceleratorProvider, null, false, 12, null);
        }

        public final Environment create(Context context, NpuAcceleratorProvider npuAcceleratorProvider, Map<Option, String> map) {
            context.getClass();
            npuAcceleratorProvider.getClass();
            map.getClass();
            return create$default(this, context, npuAcceleratorProvider, map, false, 8, null);
        }

        public final Environment create(Context context, Map<Option, String> map) {
            context.getClass();
            map.getClass();
            return create$default(this, context, map, false, 4, null);
        }

        public final Environment create(NpuAcceleratorProvider npuAcceleratorProvider) {
            npuAcceleratorProvider.getClass();
            return create$default(this, npuAcceleratorProvider, null, 2, null);
        }

        public final Environment create(Context context, Map<Option, String> map, boolean z) {
            File cacheDir;
            String absolutePath;
            context.getClass();
            map.getClass();
            Set<Option> keySet = map.keySet();
            ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(keySet, 10));
            Iterator<T> it = keySet.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((Option) it.next()).getValue()));
            }
            ArrayList arrayList2 = new ArrayList(arrayList);
            ArrayList Dvw0y = BVWVeKmIb.Dvw0y(map.values());
            if (z && (cacheDir = context.getCacheDir()) != null && (absolutePath = cacheDir.getAbsolutePath()) != null) {
                arrayList2.add(18);
                Dvw0y.add(absolutePath);
            }
            return new Environment(nativeCreate(BVWVeKmIb.VlVBNV4cW(arrayList2), (String[]) Dvw0y.toArray(new String[0])), null);
        }

        public final Environment create(Map<Option, String> map) {
            map.getClass();
            Set<Option> keySet = map.keySet();
            ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(keySet, 10));
            Iterator<T> it = keySet.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((Option) it.next()).getValue()));
            }
            return new Environment(nativeCreate(BVWVeKmIb.VlVBNV4cW(arrayList), (String[]) map.values().toArray(new String[0])), null);
        }

        public final Environment create() {
            return create$default(this, null, 1, null);
        }

        public final Environment create(NpuAcceleratorProvider npuAcceleratorProvider, Map<Option, String> map) {
            npuAcceleratorProvider.getClass();
            map.getClass();
            LinkedHashMap linkedHashMap = new LinkedHashMap(map);
            if (npuAcceleratorProvider.isDeviceSupported() && npuAcceleratorProvider.isLibraryReady()) {
                linkedHashMap.put(Option.DispatchLibraryDir, npuAcceleratorProvider.getLibraryDir());
                linkedHashMap.put(Option.CompilerPluginLibraryDir, npuAcceleratorProvider.getLibraryDir());
            }
            Set keySet = linkedHashMap.keySet();
            ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(keySet, 10));
            Iterator it = keySet.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((Option) it.next()).getValue()));
            }
            return new Environment(nativeCreate(BVWVeKmIb.VlVBNV4cW(arrayList), (String[]) linkedHashMap.values().toArray(new String[0])), null);
        }
    }

    private Environment(long j) {
        super(j);
    }

    public static final Environment create(Context context) {
        return Companion.create(context);
    }

    public static final Environment create(Context context, NpuAcceleratorProvider npuAcceleratorProvider) {
        return Companion.create(context, npuAcceleratorProvider);
    }

    public static final Environment create(Context context, NpuAcceleratorProvider npuAcceleratorProvider, Map<Option, String> map) {
        return Companion.create(context, npuAcceleratorProvider, map);
    }

    public static final Environment create(Context context, NpuAcceleratorProvider npuAcceleratorProvider, Map<Option, String> map, boolean z) {
        return Companion.create(context, npuAcceleratorProvider, map, z);
    }

    public static final Environment create(Context context, Map<Option, String> map) {
        return Companion.create(context, map);
    }

    public static final Environment create(Context context, Map<Option, String> map, boolean z) {
        return Companion.create(context, map, z);
    }

    public static final Environment create(NpuAcceleratorProvider npuAcceleratorProvider) {
        return Companion.create(npuAcceleratorProvider);
    }

    public static final Environment create(NpuAcceleratorProvider npuAcceleratorProvider, Map<Option, String> map) {
        return Companion.create(npuAcceleratorProvider, map);
    }

    public static final Environment create(Map<Option, String> map) {
        return Companion.create(map);
    }
}
