package defpackage;

import android.content.Context;
import android.content.res.AssetManager;
import android.os.Process;
import android.os.SystemClock;
import android.util.Log;
import com.alluka.keyflawx.auth.AccountPolicyManager;
import com.google.ai.edge.litert.Accelerator;
import com.google.ai.edge.litert.CompiledModel;
import java.util.LinkedHashMap;
import java.util.ListIterator;
import java.util.Objects;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final /* synthetic */ class OI9BOFd implements Runnable {
    public final /* synthetic */ Context AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ OI9BOFd(Context context, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x0226 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x026d A[SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Object obj;
        O3OQM o3oqm;
        Object obj2;
        Graphics_gbgYnTns gbgyntns;
        Object qTFpCLH;
        long j;
        Graphics_gbgYnTns gbgyntns2;
        Object qTFpCLH2;
        Object qTFpCLH3;
        Object qTFpCLH4;
        Object qTFpCLH5;
        long j2;
        long j3;
        O3OQM o3oqm2;
        long j4;
        long j5;
        int i = 2;
        final int i2 = 0;
        switch (this.ADIKda) {
            case 0:
                Context context = this.AAWjF6fH;
                Object obj3 = yBY4Y.f6rOkeW;
                context.getClass();
                try {
                    Process.setThreadPriority(10);
                } catch (Throwable unused) {
                }
                QzM388E qzM388E = new QzM388E();
                long j6 = 0;
                while (true) {
                    synchronized (yBY4Y.f6rOkeW) {
                        while (true) {
                            try {
                                long uptimeMillis = SystemClock.uptimeMillis();
                                JAvXTOIr7 jAvXTOIr7 = yBY4Y.ul9uLJUM;
                                ListIterator listIterator = jAvXTOIr7.listIterator(jAvXTOIr7.l844Z());
                                while (true) {
                                    if (listIterator.hasPrevious()) {
                                        obj = listIterator.previous();
                                        if (((O3OQM) obj).ul9uLJUM) {
                                        }
                                    } else {
                                        obj = null;
                                    }
                                }
                                o3oqm = (O3OQM) obj;
                                JAvXTOIr7 jAvXTOIr72 = yBY4Y.ul9uLJUM;
                                ListIterator listIterator2 = jAvXTOIr72.listIterator(jAvXTOIr72.l844Z());
                                while (true) {
                                    if (listIterator2.hasPrevious()) {
                                        obj2 = listIterator2.previous();
                                        if (!((O3OQM) obj2).ul9uLJUM) {
                                        }
                                    } else {
                                        obj2 = null;
                                    }
                                }
                                O3OQM o3oqm3 = (O3OQM) obj2;
                                if (o3oqm == null) {
                                    o3oqm = (o3oqm3 == null || uptimeMillis < j6) ? null : o3oqm3;
                                }
                                if (o3oqm == null) {
                                    if (qzM388E.ul9uLJUM != null) {
                                        j2 = 0;
                                        j3 = qzM388E.l844Z + 15000;
                                    } else {
                                        j2 = 0;
                                        j3 = Long.MAX_VALUE;
                                    }
                                    if (qzM388E.f6rOkeW != null) {
                                        o3oqm2 = o3oqm3;
                                        j4 = qzM388E.whjgU + 60000;
                                    } else {
                                        o3oqm2 = o3oqm3;
                                        j4 = Long.MAX_VALUE;
                                    }
                                    long min = Math.min(j3, j4);
                                    if (min == Long.MAX_VALUE) {
                                        min = j2;
                                    }
                                    long j7 = 1;
                                    if (1 > min || min > uptimeMillis) {
                                        if (o3oqm2 != null) {
                                            j5 = j6 - uptimeMillis;
                                            if (j5 < 1) {
                                            }
                                            j7 = j5;
                                        } else if (min > j2) {
                                            j5 = min - uptimeMillis;
                                            if (j5 < 1) {
                                            }
                                            j7 = j5;
                                        } else {
                                            j7 = j2;
                                        }
                                        yBY4Y.f6rOkeW.wait(j7);
                                    }
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (o3oqm != null) {
                            yBY4Y.ul9uLJUM.remove(o3oqm);
                            yBY4Y.l844Z = o3oqm;
                        } else {
                            o3oqm = null;
                        }
                    }
                    if (o3oqm == null) {
                        qzM388E.f6rOkeW(SystemClock.uptimeMillis());
                    } else {
                        yBY4Y.whjgU();
                        final int i3 = 1;
                        if (AccountPolicyManager.checkFeatureOrNotify(context, "ai_depth")) {
                            EQ6FBnnl eQ6FBnnl = o3oqm.HFMOOd6dn;
                            EQ6FBnnl eQ6FBnnl2 = EQ6FBnnl.REALTIME;
                            if (eQ6FBnnl != eQ6FBnnl2) {
                                if (o3oqm.ul9uLJUM && !qzM388E.UgSSdblux) {
                                    gbgyntns2 = qzM388E.ul9uLJUM;
                                    if (gbgyntns2 == null) {
                                        try {
                                            final AssetManager assets = context.getAssets();
                                            assets.getClass();
                                            EQ6FBnnl eQ6FBnnl3 = EQ6FBnnl.DETAILED;
                                            dLG4I dlg4i = new dLG4I() { // from class: hVirh
                                                @Override // defpackage.dLG4I
                                                public final Object invoke(Object obj4) {
                                                    switch (i3) {
                                                        case 0:
                                                            CompiledModel.Options options = (CompiledModel.Options) obj4;
                                                            options.getClass();
                                                            return CompiledModel.Companion.create$default(CompiledModel.Companion, assets, "depth/depth_fast.tflite", options, null, 8, null);
                                                        default:
                                                            CompiledModel.Options options2 = (CompiledModel.Options) obj4;
                                                            options2.getClass();
                                                            return CompiledModel.Companion.create$default(CompiledModel.Companion, assets, "depth/depth_model.tflite", options2, null, 8, null);
                                                    }
                                                }
                                            };
                                            qTFpCLH3 = Graphics_ii35xBF.f6rOkeW(eQ6FBnnl3, dlg4i);
                                            if (qTFpCLH3 == null) {
                                                int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk(Runtime.getRuntime().availableProcessors() / i, i, 4);
                                                CompiledModel.Options options = new CompiledModel.Options(Accelerator.CPU);
                                                options.setCpuOptions(new CompiledModel.CpuOptions(Integer.valueOf(Nz1TwXGk), null, null));
                                                qTFpCLH3 = new Graphics_gbgYnTns((CompiledModel) dlg4i.invoke(options), "CPU", eQ6FBnnl3);
                                            }
                                        } catch (Throwable th2) {
                                            qTFpCLH3 = new DataModel_QTFpCLH(th2);
                                        }
                                        if (qTFpCLH3 instanceof DataModel_QTFpCLH) {
                                            qTFpCLH3 = null;
                                        }
                                        gbgyntns2 = (Graphics_gbgYnTns) qTFpCLH3;
                                        if (gbgyntns2 != null) {
                                            qzM388E.ul9uLJUM = gbgyntns2;
                                            qzM388E.l844Z = SystemClock.uptimeMillis();
                                        } else {
                                            qzM388E.UgSSdblux = true;
                                        }
                                    }
                                }
                                gbgyntns2 = qzM388E.ezDzCv6;
                                if (gbgyntns2 == null) {
                                    try {
                                        AssetManager assets2 = context.getAssets();
                                        assets2.getClass();
                                        qTFpCLH2 = Graphics_ii35xBF.whjgU(assets2, EQ6FBnnl.DETAILED);
                                    } catch (Throwable th3) {
                                        qTFpCLH2 = new DataModel_QTFpCLH(th3);
                                    }
                                    if (qTFpCLH2 instanceof DataModel_QTFpCLH) {
                                        qTFpCLH2 = null;
                                    }
                                    gbgyntns2 = (Graphics_gbgYnTns) qTFpCLH2;
                                    if (gbgyntns2 != null) {
                                        qzM388E.ezDzCv6 = gbgyntns2;
                                        EffectDef_p54LN8d.Nz1TwXGk(Runtime.getRuntime().availableProcessors() / i, i, 4);
                                    } else {
                                        gbgyntns2 = null;
                                    }
                                }
                            } else if (!yBY4Y.ADIKda) {
                                gbgyntns2 = qzM388E.f6rOkeW;
                                if (gbgyntns2 == null) {
                                    try {
                                        final AssetManager assets3 = context.getAssets();
                                        assets3.getClass();
                                        qTFpCLH4 = Graphics_ii35xBF.f6rOkeW(eQ6FBnnl2, new dLG4I() { // from class: hVirh
                                            @Override // defpackage.dLG4I
                                            public final Object invoke(Object obj4) {
                                                switch (i2) {
                                                    case 0:
                                                        CompiledModel.Options options2 = (CompiledModel.Options) obj4;
                                                        options2.getClass();
                                                        return CompiledModel.Companion.create$default(CompiledModel.Companion, assets3, "depth/depth_fast.tflite", options2, null, 8, null);
                                                    default:
                                                        CompiledModel.Options options22 = (CompiledModel.Options) obj4;
                                                        options22.getClass();
                                                        return CompiledModel.Companion.create$default(CompiledModel.Companion, assets3, "depth/depth_model.tflite", options22, null, 8, null);
                                                }
                                            }
                                        });
                                    } catch (Throwable th4) {
                                        qTFpCLH4 = new DataModel_QTFpCLH(th4);
                                    }
                                    if (qTFpCLH4 instanceof DataModel_QTFpCLH) {
                                        qTFpCLH4 = null;
                                    }
                                    gbgyntns2 = (Graphics_gbgYnTns) qTFpCLH4;
                                    if (gbgyntns2 == null) {
                                        try {
                                            AssetManager assets4 = context.getAssets();
                                            assets4.getClass();
                                            qTFpCLH5 = Graphics_ii35xBF.whjgU(assets4, EQ6FBnnl.REALTIME);
                                        } catch (Throwable th5) {
                                            qTFpCLH5 = new DataModel_QTFpCLH(th5);
                                        }
                                        if (qTFpCLH5 instanceof DataModel_QTFpCLH) {
                                            qTFpCLH5 = null;
                                        }
                                        gbgyntns2 = (Graphics_gbgYnTns) qTFpCLH5;
                                    }
                                    if (gbgyntns2 == null) {
                                        yBY4Y.ADIKda = true;
                                    } else {
                                        qzM388E.f6rOkeW = gbgyntns2;
                                        qzM388E.whjgU = SystemClock.uptimeMillis();
                                        yBY4Y.AAWjF6fH = true;
                                    }
                                }
                            }
                            gbgyntns = gbgyntns2;
                            if (gbgyntns == null) {
                                long uptimeMillis2 = SystemClock.uptimeMillis();
                                try {
                                    qTFpCLH = yBY4Y.f6rOkeW(gbgyntns, o3oqm.whjgU, o3oqm.ezDzCv6, o3oqm.l844Z);
                                } catch (Throwable th6) {
                                    qTFpCLH = new DataModel_QTFpCLH(th6);
                                }
                                if (qTFpCLH instanceof DataModel_QTFpCLH) {
                                    qTFpCLH = null;
                                }
                                vZoLCyL9 vzolcyl9 = (vZoLCyL9) qTFpCLH;
                                long uptimeMillis3 = SystemClock.uptimeMillis();
                                long j8 = uptimeMillis3 - uptimeMillis2;
                                Object obj4 = yBY4Y.f6rOkeW;
                                Objects.toString(gbgyntns.AAWjF6fH);
                                if (gbgyntns == qzM388E.ul9uLJUM) {
                                    qzM388E.l844Z = uptimeMillis3;
                                }
                                if (gbgyntns == qzM388E.f6rOkeW) {
                                    qzM388E.whjgU = uptimeMillis3;
                                }
                                if (!o3oqm.ul9uLJUM) {
                                    j6 = uptimeMillis3 + j8;
                                }
                                Object obj5 = yBY4Y.f6rOkeW;
                                synchronized (obj5) {
                                    try {
                                        yBY4Y.l844Z = null;
                                        if (vzolcyl9 != null) {
                                            LinkedHashMap linkedHashMap = yBY4Y.whjgU;
                                            linkedHashMap.put(Long.valueOf(o3oqm.f6rOkeW), vzolcyl9);
                                            Object obj6 = yBY4Y.f6rOkeW;
                                            yBY4Y.ezDzCv6(96, linkedHashMap);
                                            LinkedHashMap linkedHashMap2 = yBY4Y.ezDzCv6;
                                            j = j6;
                                            linkedHashMap2.put(o3oqm.l844Z, new vRpOPhWo(o3oqm.f6rOkeW, vzolcyl9, o3oqm.UgSSdblux));
                                            yBY4Y.ezDzCv6(32, linkedHashMap2);
                                        } else {
                                            j = j6;
                                        }
                                        obj5.notifyAll();
                                    } catch (Throwable th7) {
                                        throw th7;
                                    }
                                }
                                yBY4Y.whjgU();
                                if (Log.isLoggable("AiDepth", 3)) {
                                    Objects.toString(gbgyntns.AAWjF6fH);
                                }
                                if (vzolcyl9 != null) {
                                    try {
                                        o3oqm.pCMOplmOO.f6rOkeW();
                                    } catch (Throwable unused2) {
                                    }
                                }
                                qzM388E.f6rOkeW(SystemClock.uptimeMillis());
                                j6 = j;
                                i = 2;
                                i2 = 0;
                            } else if (o3oqm.HFMOOd6dn == EQ6FBnnl.REALTIME && !yBY4Y.pCMOplmOO) {
                                Object obj7 = yBY4Y.f6rOkeW;
                                synchronized (obj7) {
                                    yBY4Y.l844Z = null;
                                    kD6XDyk.M2b6zB(yBY4Y.ul9uLJUM, new aCfaIW(20));
                                    obj7.notifyAll();
                                }
                                yBY4Y.whjgU();
                                try {
                                    o3oqm.pCMOplmOO.f6rOkeW();
                                } catch (Throwable unused3) {
                                }
                            }
                        }
                        gbgyntns = null;
                        if (gbgyntns == null) {
                        }
                    }
                }
                Object obj8 = yBY4Y.f6rOkeW;
                synchronized (obj8) {
                    yBY4Y.pCMOplmOO = true;
                    yBY4Y.ul9uLJUM.clear();
                    yBY4Y.l844Z = null;
                    yBY4Y.UgSSdblux = null;
                    obj8.notifyAll();
                }
                yBY4Y.whjgU();
                return;
            case 1:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new OI9BOFd(this.AAWjF6fH, i));
                return;
            default:
                EffectDef_yk.nRQYckxJL(this.AAWjF6fH, new dSta2FfV2(0), EffectDef_yk.ezDzCv6, false);
                return;
        }
    }
}
