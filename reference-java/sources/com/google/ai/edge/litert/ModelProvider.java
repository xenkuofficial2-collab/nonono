package com.google.ai.edge.litert;

import com.google.ai.edge.litert.ModelProvider;
import defpackage.Da39ps;
import defpackage.L8WylxF6;
import defpackage.RHta768t;
import defpackage.Skjdi;
import defpackage.fQrfCTWK;
import defpackage.gFtJR2g0;
import defpackage.h2YQEP;
import defpackage.kg2B870dM;
import defpackage.rFNUJbAal;
import java.util.Arrays;
import java.util.Set;

/* loaded from: classes.dex */
public interface ModelProvider {
    public static final Companion Companion = Companion.$$INSTANCE;

    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final ModelProvider staticModel(final Type type, final String str, final Accelerator... acceleratorArr) {
            type.getClass();
            str.getClass();
            acceleratorArr.getClass();
            return new ModelProvider() { // from class: com.google.ai.edge.litert.ModelProvider$Companion$staticModel$1
                @Override // com.google.ai.edge.litert.ModelProvider
                public Object download(Skjdi skjdi) {
                    return RHta768t.f6rOkeW;
                }

                @Override // com.google.ai.edge.litert.ModelProvider
                public Set<Accelerator> getCompatibleAccelerators() {
                    Accelerator[] acceleratorArr2 = acceleratorArr;
                    return acceleratorArr2.length == 0 ? L8WylxF6.O6GpiiET(Accelerator.CPU) : L8WylxF6.v1apS(Arrays.copyOf(acceleratorArr2, acceleratorArr2.length));
                }

                @Override // com.google.ai.edge.litert.ModelProvider
                public String getPath() {
                    return str;
                }

                @Override // com.google.ai.edge.litert.ModelProvider
                public ModelProvider.Type getType() {
                    return ModelProvider.Type.this;
                }

                @Override // com.google.ai.edge.litert.ModelProvider
                public boolean isReady() {
                    return true;
                }
            };
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Type {
        private static final /* synthetic */ Da39ps $ENTRIES;
        private static final /* synthetic */ Type[] $VALUES;
        public static final Type ASSET = new Type("ASSET", 0);
        public static final Type FILE = new Type("FILE", 1);

        private static final /* synthetic */ Type[] $values() {
            return new Type[]{ASSET, FILE};
        }

        static {
            Type[] $values = $values();
            $VALUES = $values;
            $ENTRIES = rFNUJbAal.O6GpiiET($values);
        }

        private Type(String str, int i) {
        }

        public static Da39ps getEntries() {
            return $ENTRIES;
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }
    }

    static ModelProvider staticModel(Type type, String str, Accelerator... acceleratorArr) {
        return Companion.staticModel(type, str, acceleratorArr);
    }

    Object download(Skjdi skjdi);

    default h2YQEP downloadFuture(fQrfCTWK fqrfctwk) {
        fqrfctwk.getClass();
        return gFtJR2g0.UhKhm3qDn(kg2B870dM.K9OlLG(fqrfctwk.HFMOOd6dn()), new ModelProvider$downloadFuture$1(this, null));
    }

    Set<Accelerator> getCompatibleAccelerators();

    String getPath();

    Type getType();

    boolean isReady();
}
