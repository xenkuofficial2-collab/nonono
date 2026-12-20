package com.google.ai.edge.litert;

import defpackage.L8WylxF6;
import defpackage.Skjdi;
import defpackage.cHVQD;
import defpackage.fQrfCTWK;
import defpackage.gFtJR2g0;
import defpackage.h2YQEP;
import defpackage.kg2B870dM;
import defpackage.s6jImW7A;
import defpackage.xYdseCv;
import defpackage.xd5R7wH;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes.dex */
public final class ModelSelector {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "ModelSelector";
    private final Set<ModelProvider> modelProviders;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ModelSelector(ModelProvider... modelProviderArr) {
        this((Set<? extends ModelProvider>) L8WylxF6.v1apS(Arrays.copyOf(modelProviderArr, modelProviderArr.length)));
        modelProviderArr.getClass();
    }

    private final ModelProvider ensureModelFileAvailable(ModelProvider modelProvider) {
        if (modelProvider.isReady()) {
            return modelProvider;
        }
        xd5R7wH.UgSSdblux("Model is not ready to be used yet.");
        return null;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(6:5|6|7|(1:(1:(1:(5:12|13|14|15|16)(2:19|20))(5:21|22|23|24|25))(2:59|60))(14:64|(2:65|(2:67|(1:69)(1:106))(2:107|108))|70|(2:72|(2:74|(2:76|(2:78|49))))|79|(2:80|(2:82|(1:102)(1:87))(2:104|105))|88|(6:92|93|(1:95)|98|24|25)|29|(2:30|(2:32|(1:54)(1:40))(2:57|58))|41|(4:45|(3:47|(2:50|14)|49)|15|16)|51|52)|61|62))|113|6|7|(0)(0)|61|62|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0033, code lost:
    
        r11 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x016a, code lost:
    
        r11.getMessage();
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x005c, code lost:
    
        r13 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x00ae, code lost:
    
        r13.getMessage();
        r1 = r1;
        r12 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x00fc, code lost:
    
        if (r13.download(r0) == r6) goto L92;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0154 A[Catch: IllegalStateException -> 0x0033, TryCatch #1 {IllegalStateException -> 0x0033, blocks: (B:13:0x002e, B:15:0x0165, B:45:0x014e, B:47:0x0154), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0140 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /* JADX WARN: Type inference failed for: r11v0, types: [com.google.ai.edge.litert.ModelSelector] */
    /* JADX WARN: Type inference failed for: r12v0, types: [com.google.ai.edge.litert.Environment] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v21, types: [com.google.ai.edge.litert.ModelProvider] */
    /* JADX WARN: Type inference failed for: r12v28 */
    /* JADX WARN: Type inference failed for: r12v29 */
    /* JADX WARN: Type inference failed for: r12v30 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v19 */
    /* JADX WARN: Type inference failed for: r13v24, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.lang.Object, java.util.Set] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object selectModel(Environment environment, Skjdi skjdi) {
        ModelSelector$selectModel$1 modelSelector$selectModel$1;
        int i;
        ModelProvider modelProvider;
        Set set;
        Object obj;
        ModelProvider modelProvider2;
        Set set2;
        ModelProvider modelProvider3;
        IllegalStateException e;
        Iterator it;
        Object obj2;
        ModelProvider modelProvider4;
        ModelProvider modelProvider5;
        ModelProvider modelProvider6;
        if (skjdi instanceof ModelSelector$selectModel$1) {
            modelSelector$selectModel$1 = (ModelSelector$selectModel$1) skjdi;
            int i2 = modelSelector$selectModel$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                modelSelector$selectModel$1.label = i2 - Integer.MIN_VALUE;
                Object obj3 = modelSelector$selectModel$1.result;
                i = modelSelector$selectModel$1.label;
                cHVQD chvqd = cHVQD.ADIKda;
                if (i != 0) {
                    s6jImW7A.rGxYDgGQl(obj3);
                    ?? availableAccelerators = environment.getAvailableAccelerators();
                    Iterator it2 = this.modelProviders.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            modelProvider6 = null;
                            break;
                        }
                        modelProvider6 = it2.next();
                        if (((ModelProvider) modelProvider6).getCompatibleAccelerators().contains(Accelerator.NPU)) {
                            break;
                        }
                    }
                    ModelProvider modelProvider7 = modelProvider6;
                    ?? r1 = availableAccelerators;
                    ModelProvider modelProvider8 = modelProvider7;
                    if (modelProvider7 != null) {
                        boolean contains = availableAccelerators.contains(Accelerator.NPU);
                        r1 = availableAccelerators;
                        modelProvider8 = modelProvider7;
                        if (contains) {
                            boolean isReady = modelProvider7.isReady();
                            i = availableAccelerators;
                            environment = modelProvider7;
                            if (!isReady) {
                                modelSelector$selectModel$1.L$0 = availableAccelerators;
                                modelSelector$selectModel$1.L$1 = modelProvider7;
                                modelSelector$selectModel$1.label = 1;
                                Object download = modelProvider7.download(modelSelector$selectModel$1);
                                i = availableAccelerators;
                                environment = modelProvider7;
                                if (download == chvqd) {
                                    return chvqd;
                                }
                            }
                        }
                    }
                    Set set3 = r1;
                    modelProvider = modelProvider8;
                    set = set3;
                    Iterator it3 = this.modelProviders.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it3.next();
                        ModelProvider modelProvider9 = (ModelProvider) obj;
                        if (modelProvider9.getCompatibleAccelerators().contains(Accelerator.GPU) && !modelProvider9.equals(modelProvider)) {
                            break;
                        }
                    }
                    modelProvider2 = (ModelProvider) obj;
                    if (modelProvider2 != null && set.contains(Accelerator.GPU)) {
                        try {
                            if (!modelProvider2.isReady()) {
                                modelSelector$selectModel$1.L$0 = set;
                                modelSelector$selectModel$1.L$1 = modelProvider;
                                modelSelector$selectModel$1.L$2 = modelProvider2;
                                modelSelector$selectModel$1.label = 2;
                            }
                            set2 = set;
                            modelProvider3 = modelProvider2;
                            return this.ensureModelFileAvailable(modelProvider3);
                        } catch (IllegalStateException e2) {
                            set2 = set;
                            modelProvider3 = modelProvider2;
                            e = e2;
                            e.getMessage();
                            modelProvider2 = modelProvider3;
                            set = set2;
                            it = this.modelProviders.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                }
                            }
                            modelProvider4 = (ModelProvider) obj2;
                            if (modelProvider4 != null) {
                                if (!modelProvider4.isReady()) {
                                }
                                return this.ensureModelFileAvailable(modelProvider4);
                            }
                            xd5R7wH.UgSSdblux("No model is available.");
                            return null;
                        }
                    }
                    it = this.modelProviders.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            obj2 = null;
                            break;
                        }
                        obj2 = it.next();
                        ModelProvider modelProvider10 = (ModelProvider) obj2;
                        if (modelProvider10.getCompatibleAccelerators().contains(Accelerator.CPU) && !modelProvider10.equals(modelProvider) && !modelProvider10.equals(modelProvider2)) {
                            break;
                        }
                    }
                    modelProvider4 = (ModelProvider) obj2;
                    if (modelProvider4 != null && set.contains(Accelerator.CPU)) {
                        if (!modelProvider4.isReady()) {
                            modelSelector$selectModel$1.L$0 = modelProvider4;
                            modelSelector$selectModel$1.L$1 = null;
                            modelSelector$selectModel$1.L$2 = null;
                            modelSelector$selectModel$1.label = 3;
                            if (modelProvider4.download(modelSelector$selectModel$1) != chvqd) {
                                modelProvider5 = modelProvider4;
                                modelProvider4 = modelProvider5;
                            }
                            return chvqd;
                        }
                        return this.ensureModelFileAvailable(modelProvider4);
                    }
                    xd5R7wH.UgSSdblux("No model is available.");
                    return null;
                }
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        modelProvider5 = (ModelProvider) modelSelector$selectModel$1.L$0;
                        s6jImW7A.rGxYDgGQl(obj3);
                        modelProvider4 = modelProvider5;
                        return this.ensureModelFileAvailable(modelProvider4);
                    }
                    modelProvider3 = (ModelProvider) modelSelector$selectModel$1.L$2;
                    modelProvider = (ModelProvider) modelSelector$selectModel$1.L$1;
                    set2 = (Set) modelSelector$selectModel$1.L$0;
                    try {
                        s6jImW7A.rGxYDgGQl(obj3);
                        return this.ensureModelFileAvailable(modelProvider3);
                    } catch (IllegalStateException e3) {
                        e = e3;
                        e.getMessage();
                        modelProvider2 = modelProvider3;
                        set = set2;
                        it = this.modelProviders.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                            }
                        }
                        modelProvider4 = (ModelProvider) obj2;
                        if (modelProvider4 != null) {
                        }
                        xd5R7wH.UgSSdblux("No model is available.");
                        return null;
                    }
                }
                ModelProvider modelProvider11 = (ModelProvider) modelSelector$selectModel$1.L$1;
                ?? r12 = (Set) modelSelector$selectModel$1.L$0;
                s6jImW7A.rGxYDgGQl(obj3);
                i = r12;
                environment = modelProvider11;
                return ensureModelFileAvailable(environment);
            }
        }
        modelSelector$selectModel$1 = new ModelSelector$selectModel$1(this, skjdi);
        Object obj32 = modelSelector$selectModel$1.result;
        i = modelSelector$selectModel$1.label;
        cHVQD chvqd2 = cHVQD.ADIKda;
        if (i != 0) {
        }
        return ensureModelFileAvailable(environment);
    }

    public final h2YQEP selectModelFuture(Environment environment, fQrfCTWK fqrfctwk) {
        environment.getClass();
        fqrfctwk.getClass();
        return gFtJR2g0.UhKhm3qDn(kg2B870dM.K9OlLG(fqrfctwk.HFMOOd6dn()), new ModelSelector$selectModelFuture$1(this, environment, null));
    }

    public static final class Companion {
        public /* synthetic */ Companion(xYdseCv xydsecv) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ModelSelector(Set<? extends ModelProvider> set) {
        set.getClass();
        this.modelProviders = set;
    }
}
