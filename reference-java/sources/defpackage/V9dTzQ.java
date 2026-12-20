package defpackage;

import android.os.Build;
import android.view.textclassifier.TextClassification;
import android.view.textclassifier.TextClassifier;
import android.view.textclassifier.TextSelection;

/* loaded from: classes.dex */
public final class V9dTzQ extends ml5g8EE implements HZG6iE9 {
    public long AAWjF6fH;
    public final /* synthetic */ int ADIKda = 1;
    public final /* synthetic */ long ETXmI;
    public Object K9OlLG;
    public Object LyrUgTu;
    public int QVd7WzeM;
    public final /* synthetic */ Object VqSO4Lt;
    public /* synthetic */ Object qLct9R1Ik;
    public final /* synthetic */ Object wZgCypW;
    public Object yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public V9dTzQ(EXaioM eXaioM, long j, Graphics_uIY5Upc uiy5upc, MpAp3zo mpAp3zo, ePIJk3pl epijk3pl, Skjdi skjdi) {
        super(2, skjdi);
        this.wZgCypW = eXaioM;
        this.ETXmI = j;
        this.K9OlLG = uiy5upc;
        this.VqSO4Lt = mpAp3zo;
        this.qLct9R1Ik = epijk3pl;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        int i = this.ADIKda;
        Object obj2 = this.VqSO4Lt;
        Object obj3 = this.wZgCypW;
        switch (i) {
            case 0:
                V9dTzQ v9dTzQ = new V9dTzQ((CharSequence) obj2, this.ETXmI, (J6Ksu1) obj3, skjdi);
                v9dTzQ.qLct9R1Ik = obj;
                return v9dTzQ;
            default:
                ePIJk3pl epijk3pl = (ePIJk3pl) this.qLct9R1Ik;
                return new V9dTzQ((EXaioM) obj3, this.ETXmI, (Graphics_uIY5Upc) this.K9OlLG, (MpAp3zo) obj2, epijk3pl, skjdi);
        }
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        switch (i) {
            case 0:
                return ((V9dTzQ) create((TextClassifier) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            default:
                return ((V9dTzQ) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00fc  */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        TextSelection.Request.Builder defaultLocales;
        TextSelection.Request build;
        TextSelection suggestSelection;
        long HFMOOd6dn;
        long j;
        TextClassification textClassification;
        IIKfq5vsI iIKfq5vsI;
        TextSelection textSelection;
        TextClassification textClassification2;
        Graphics_uIY5Upc uiy5upc;
        int i;
        int i2;
        Object f6rOkeW;
        long j2;
        Object UgSSdblux;
        Long l;
        vAoclda6 vaoclda6;
        long j3;
        Object whjgU;
        Long l2;
        Object UgSSdblux2;
        vAoclda6 vaoclda62;
        byte[] f6rOkeW2;
        int i3 = this.ADIKda;
        cHVQD chvqd = cHVQD.ADIKda;
        long j4 = this.ETXmI;
        Object obj2 = this.wZgCypW;
        Object obj3 = this.VqSO4Lt;
        switch (i3) {
            case 0:
                J6Ksu1 j6Ksu1 = (J6Ksu1) obj2;
                CharSequence charSequence = (CharSequence) obj3;
                int i4 = this.QVd7WzeM;
                if (i4 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    TextClassifier textClassifier = (TextClassifier) this.qLct9R1Ik;
                    w7krsKZg.UgSSdblux();
                    defaultLocales = w7krsKZg.ul9uLJUM(charSequence, daAp3zg.UgSSdblux(j4), daAp3zg.l844Z(j4)).setDefaultLocales(j6Ksu1.whjgU());
                    int i5 = Build.VERSION.SDK_INT;
                    if (i5 >= 31) {
                        defaultLocales.setIncludeTextClassification(true);
                    }
                    build = defaultLocales.build();
                    suggestSelection = textClassifier.suggestSelection(build);
                    HFMOOd6dn = PoseTrack_ATPsxy9L.HFMOOd6dn(suggestSelection.getSelectionStartIndex(), suggestSelection.getSelectionEndIndex());
                    if (i5 >= 31) {
                        textClassification = suggestSelection.getTextClassification();
                        if (textClassification != null) {
                            iIKfq5vsI = j6Ksu1.l844Z;
                            this.qLct9R1Ik = suggestSelection;
                            this.yzolvGg = iIKfq5vsI;
                            this.LyrUgTu = j6Ksu1;
                            this.K9OlLG = charSequence;
                            this.AAWjF6fH = HFMOOd6dn;
                            this.QVd7WzeM = 1;
                            if (iIKfq5vsI.l844Z(this) == chvqd) {
                                return chvqd;
                            }
                            textSelection = suggestSelection;
                            textClassification2 = textSelection.getTextClassification();
                            textClassification2.getClass();
                            j6Ksu1.HFMOOd6dn.setValue(new iKUy193hI(charSequence, HFMOOd6dn, textClassification2));
                            iIKfq5vsI.pCMOplmOO(null);
                        }
                    }
                    this.AAWjF6fH = HFMOOd6dn;
                    this.QVd7WzeM = 2;
                    if (J6Ksu1.f6rOkeW((J6Ksu1) obj2, (CharSequence) obj3, HFMOOd6dn, textClassifier, this) == chvqd) {
                        return chvqd;
                    }
                    j = HFMOOd6dn;
                    HFMOOd6dn = j;
                } else if (i4 == 1) {
                    long j5 = this.AAWjF6fH;
                    charSequence = (CharSequence) this.K9OlLG;
                    J6Ksu1 j6Ksu12 = (J6Ksu1) this.LyrUgTu;
                    iIKfq5vsI = (IIKfq5vsI) this.yzolvGg;
                    textSelection = (TextSelection) this.qLct9R1Ik;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    HFMOOd6dn = j5;
                    j6Ksu1 = j6Ksu12;
                    try {
                        textClassification2 = textSelection.getTextClassification();
                        textClassification2.getClass();
                        j6Ksu1.HFMOOd6dn.setValue(new iKUy193hI(charSequence, HFMOOd6dn, textClassification2));
                        iIKfq5vsI.pCMOplmOO(null);
                    } catch (Throwable th) {
                        iIKfq5vsI.pCMOplmOO(null);
                        throw th;
                    }
                } else {
                    if (i4 != 2) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j = this.AAWjF6fH;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    HFMOOd6dn = j;
                }
                return new daAp3zg(HFMOOd6dn);
            default:
                Graphics_uIY5Upc uiy5upc2 = (Graphics_uIY5Upc) this.K9OlLG;
                MpAp3zo mpAp3zo = (MpAp3zo) obj3;
                EXaioM eXaioM = (EXaioM) obj2;
                int i6 = this.QVd7WzeM;
                if (i6 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    Long ezDzCv6 = eXaioM.ezDzCv6();
                    if (ezDzCv6 != null) {
                        long longValue = ezDzCv6.longValue();
                        long j6 = this.ETXmI;
                        if (j6 == longValue) {
                            this.AAWjF6fH = longValue;
                            this.QVd7WzeM = 1;
                            UgSSdblux = uiy5upc2.UgSSdblux(mpAp3zo, j6, this);
                            if (UgSSdblux == chvqd) {
                                return chvqd;
                            }
                            return new LQcuc((TLjlLQ) uiy5upc2.ul9uLJUM((MpAp3zo) obj3, (EXaioM) obj2, (XaeDjnlqw) UgSSdblux, this.ETXmI, null, null).ADIKda, true);
                        }
                        MpAp3zo mpAp3zo2 = (MpAp3zo) obj3;
                        boolean Ads_z = j6 > longValue;
                        this.AAWjF6fH = longValue;
                        this.QVd7WzeM = 2;
                        uiy5upc = uiy5upc2;
                        i = 3;
                        i2 = 4;
                        f6rOkeW = Graphics_uIY5Upc.f6rOkeW(uiy5upc, mpAp3zo2, j6, Ads_z, this);
                        if (f6rOkeW == chvqd) {
                            return chvqd;
                        }
                        j2 = longValue;
                        l = (Long) f6rOkeW;
                        if (l == null) {
                        }
                    }
                    return null;
                }
                if (i6 == 1) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    UgSSdblux = obj;
                    return new LQcuc((TLjlLQ) uiy5upc2.ul9uLJUM((MpAp3zo) obj3, (EXaioM) obj2, (XaeDjnlqw) UgSSdblux, this.ETXmI, null, null).ADIKda, true);
                }
                if (i6 == 2) {
                    long j7 = this.AAWjF6fH;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    i2 = 4;
                    j2 = j7;
                    uiy5upc = uiy5upc2;
                    f6rOkeW = obj;
                    i = 3;
                    l = (Long) f6rOkeW;
                    if (l == null) {
                        ePIJk3pl epijk3pl = (ePIJk3pl) this.qLct9R1Ik;
                        long longValue2 = l.longValue();
                        this.yzolvGg = l;
                        this.AAWjF6fH = j2;
                        this.QVd7WzeM = i;
                        j3 = j2;
                        whjgU = Graphics_uIY5Upc.whjgU(uiy5upc, (MpAp3zo) obj3, epijk3pl, longValue2, this);
                        if (whjgU == chvqd) {
                            return chvqd;
                        }
                        l2 = l;
                        vaoclda6 = (vAoclda6) whjgU;
                        l = l2;
                        j2 = j3;
                        this.yzolvGg = l;
                        this.LyrUgTu = vaoclda6;
                        this.AAWjF6fH = j2;
                        this.QVd7WzeM = i2;
                        UgSSdblux2 = uiy5upc.UgSSdblux(mpAp3zo, j4, this);
                        if (UgSSdblux2 == chvqd) {
                        }
                    } else {
                        vaoclda6 = null;
                        this.yzolvGg = l;
                        this.LyrUgTu = vaoclda6;
                        this.AAWjF6fH = j2;
                        this.QVd7WzeM = i2;
                        UgSSdblux2 = uiy5upc.UgSSdblux(mpAp3zo, j4, this);
                        if (UgSSdblux2 == chvqd) {
                        }
                    }
                } else if (i6 == 3) {
                    long j8 = this.AAWjF6fH;
                    l2 = (Long) this.yzolvGg;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    j3 = j8;
                    uiy5upc = uiy5upc2;
                    whjgU = obj;
                    i2 = 4;
                    vaoclda6 = (vAoclda6) whjgU;
                    l = l2;
                    j2 = j3;
                    this.yzolvGg = l;
                    this.LyrUgTu = vaoclda6;
                    this.AAWjF6fH = j2;
                    this.QVd7WzeM = i2;
                    UgSSdblux2 = uiy5upc.UgSSdblux(mpAp3zo, j4, this);
                    if (UgSSdblux2 == chvqd) {
                        return chvqd;
                    }
                    vaoclda62 = vaoclda6;
                } else {
                    if (i6 != 4) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    vAoclda6 vaoclda63 = (vAoclda6) this.LyrUgTu;
                    l = (Long) this.yzolvGg;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    UgSSdblux2 = obj;
                    vaoclda62 = vaoclda63;
                    uiy5upc = uiy5upc2;
                }
                XaeDjnlqw xaeDjnlqw = (XaeDjnlqw) UgSSdblux2;
                if (vaoclda62 != null) {
                    TLjlLQ tLjlLQ = (TLjlLQ) uiy5upc.ul9uLJUM((MpAp3zo) obj3, (EXaioM) obj2, xaeDjnlqw, this.ETXmI, vaoclda62, null).ADIKda;
                    dihi0xo dihi0xoVar = eXaioM.UgSSdblux;
                    return new LQcuc(tLjlLQ, dihi0xoVar != null && dihi0xoVar.f6rOkeW(l.longValue()));
                }
                Graphics_uIY5Upc uiy5upc3 = uiy5upc;
                ePIJk3pl epijk3pl2 = (ePIJk3pl) this.qLct9R1Ik;
                XaeDjnlqw ezDzCv62 = Graphics_uIY5Upc.ezDzCv6(xaeDjnlqw);
                float[] UgSSdblux3 = (epijk3pl2 == null || (f6rOkeW2 = epijk3pl2.f6rOkeW(epijk3pl2.ezDzCv6(j4), null)) == null) ? null : EffectDef_AzTh91e.UgSSdblux(f6rOkeW2, epijk3pl2.f6rOkeW, epijk3pl2.whjgU, ezDzCv62.f6rOkeW, ezDzCv62.whjgU);
                if (UgSSdblux3 != null || !eXaioM.UgSSdblux(j4).isEmpty()) {
                    return new LQcuc((TLjlLQ) uiy5upc3.ul9uLJUM((MpAp3zo) obj3, (EXaioM) obj2, xaeDjnlqw, this.ETXmI, null, UgSSdblux3).ADIKda, false);
                }
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public V9dTzQ(CharSequence charSequence, long j, J6Ksu1 j6Ksu1, Skjdi skjdi) {
        super(2, skjdi);
        this.VqSO4Lt = charSequence;
        this.ETXmI = j;
        this.wZgCypW = j6Ksu1;
    }
}
