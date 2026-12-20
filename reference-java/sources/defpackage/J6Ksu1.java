package defpackage;

import android.content.Context;
import android.os.LocaleList;
import android.view.textclassifier.TextClassification;
import android.view.textclassifier.TextClassifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;

/* loaded from: classes.dex */
public final class J6Ksu1 {
    public TextClassifier UgSSdblux;
    public final y1zGc5f ezDzCv6;
    public final URTwCe9Pt f6rOkeW;
    public final A92Mc ul9uLJUM;
    public final Context whjgU;
    public final IIKfq5vsI l844Z = new IIKfq5vsI();
    public final DataModel_V5wTnZ HFMOOd6dn = EffectDef_lpDEzQ097.Nz1TwXGk(null);
    public final Object pCMOplmOO = new Object();

    public J6Ksu1(URTwCe9Pt uRTwCe9Pt, Context context, y1zGc5f y1zgc5f, A92Mc a92Mc) {
        this.f6rOkeW = uRTwCe9Pt;
        this.whjgU = context;
        this.ezDzCv6 = y1zgc5f;
        this.ul9uLJUM = a92Mc;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0082 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009a A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object f6rOkeW(J6Ksu1 j6Ksu1, CharSequence charSequence, long j, TextClassifier textClassifier, ZoQjxgQI zoQjxgQI) {
        erSpI erspi;
        int i;
        long j2;
        CharSequence charSequence2;
        TextClassifier textClassifier2;
        IIKfq5vsI iIKfq5vsI;
        Object obj;
        iKUy193hI ikuy193hi;
        cHVQD chvqd;
        boolean Ads_z;
        Object obj2;
        TextClassification.Request.Builder defaultLocales;
        TextClassification.Request build;
        TextClassification classifyText;
        long j3;
        CharSequence charSequence3;
        IIKfq5vsI iIKfq5vsI2 = j6Ksu1.l844Z;
        DataModel_V5wTnZ v5wTnZ = j6Ksu1.HFMOOd6dn;
        try {
            if (zoQjxgQI instanceof erSpI) {
                erspi = (erSpI) zoQjxgQI;
                int i2 = erspi.wZgCypW;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    erspi.wZgCypW = i2 - Integer.MIN_VALUE;
                    Object obj3 = erspi.yzolvGg;
                    i = erspi.wZgCypW;
                    RHta768t rHta768t = RHta768t.f6rOkeW;
                    cHVQD chvqd2 = cHVQD.ADIKda;
                    if (i != 0) {
                        UI_s6jImW7A.rGxYDgGQl(obj3);
                        erspi.ADIKda = charSequence;
                        erspi.AAWjF6fH = textClassifier;
                        erspi.QVd7WzeM = iIKfq5vsI2;
                        j2 = j;
                        erspi.ETXmI = j2;
                        erspi.wZgCypW = 1;
                        if (iIKfq5vsI2.l844Z(erspi) == chvqd2) {
                            return chvqd2;
                        }
                        charSequence2 = charSequence;
                        textClassifier2 = textClassifier;
                        iIKfq5vsI = iIKfq5vsI2;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            j3 = erspi.ETXmI;
                            iIKfq5vsI2 = erspi.QVd7WzeM;
                            classifyText = (TextClassification) erspi.AAWjF6fH;
                            charSequence3 = erspi.ADIKda;
                            UI_s6jImW7A.rGxYDgGQl(obj3);
                            try {
                                v5wTnZ.setValue(new iKUy193hI(charSequence3, j3, classifyText));
                                return rHta768t;
                            } finally {
                                iIKfq5vsI2.pCMOplmOO(null);
                            }
                        }
                        j2 = erspi.ETXmI;
                        iIKfq5vsI = erspi.QVd7WzeM;
                        textClassifier2 = (TextClassifier) erspi.AAWjF6fH;
                        charSequence2 = erspi.ADIKda;
                        UI_s6jImW7A.rGxYDgGQl(obj3);
                    }
                    ikuy193hi = (iKUy193hI) v5wTnZ.getValue();
                    if (ikuy193hi == null) {
                        try {
                            jKCVpB2J jkcvpb2j = D9KCYL56L.f6rOkeW;
                            chvqd = chvqd2;
                            if (daAp3zg.whjgU(j2, ikuy193hi.whjgU)) {
                                if (EffectDef_kpF3wsvz.efpUr(charSequence2, ikuy193hi.f6rOkeW)) {
                                    Ads_z = true;
                                    if (!Ads_z) {
                                        return rHta768t;
                                    }
                                    obj2 = null;
                                }
                            }
                            Ads_z = false;
                            if (!Ads_z) {
                            }
                        } catch (Throwable th) {
                            th = th;
                            obj = null;
                            iIKfq5vsI2.pCMOplmOO(obj);
                            throw th;
                        }
                    } else {
                        chvqd = chvqd2;
                        obj2 = null;
                    }
                    iIKfq5vsI2.pCMOplmOO(obj2);
                    w7krsKZg.l844Z();
                    defaultLocales = w7krsKZg.whjgU(charSequence2, daAp3zg.UgSSdblux(j2), daAp3zg.l844Z(j2)).setDefaultLocales(j6Ksu1.whjgU());
                    build = defaultLocales.build();
                    classifyText = textClassifier2.classifyText(build);
                    erspi.ADIKda = charSequence2;
                    erspi.AAWjF6fH = classifyText;
                    erspi.QVd7WzeM = iIKfq5vsI2;
                    erspi.ETXmI = j2;
                    erspi.wZgCypW = 2;
                    if (iIKfq5vsI2.l844Z(erspi) != chvqd) {
                        return chvqd;
                    }
                    j3 = j2;
                    charSequence3 = charSequence2;
                    v5wTnZ.setValue(new iKUy193hI(charSequence3, j3, classifyText));
                    return rHta768t;
                }
            }
            ikuy193hi = (iKUy193hI) v5wTnZ.getValue();
            if (ikuy193hi == null) {
            }
            iIKfq5vsI2.pCMOplmOO(obj2);
            w7krsKZg.l844Z();
            defaultLocales = w7krsKZg.whjgU(charSequence2, daAp3zg.UgSSdblux(j2), daAp3zg.l844Z(j2)).setDefaultLocales(j6Ksu1.whjgU());
            build = defaultLocales.build();
            classifyText = textClassifier2.classifyText(build);
            erspi.ADIKda = charSequence2;
            erspi.AAWjF6fH = classifyText;
            erspi.QVd7WzeM = iIKfq5vsI2;
            erspi.ETXmI = j2;
            erspi.wZgCypW = 2;
            if (iIKfq5vsI2.l844Z(erspi) != chvqd) {
            }
        } catch (Throwable th2) {
            th = th2;
            obj = null;
        }
        erspi = new erSpI(j6Ksu1, zoQjxgQI);
        Object obj32 = erspi.yzolvGg;
        i = erspi.wZgCypW;
        RHta768t rHta768t2 = RHta768t.f6rOkeW;
        cHVQD chvqd22 = cHVQD.ADIKda;
        if (i != 0) {
        }
    }

    public final LocaleList whjgU() {
        A92Mc a92Mc = this.ul9uLJUM;
        if (a92Mc == null) {
            return new LocaleList(((eW4MH2i) TQCDR.f6rOkeW.qLct9R1Ik().ADIKda.get(0)).f6rOkeW);
        }
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(a92Mc, 10));
        Iterator it = a92Mc.ADIKda.iterator();
        while (it.hasNext()) {
            arrayList.add(((eW4MH2i) it.next()).f6rOkeW);
        }
        Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
        return new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length));
    }
}
