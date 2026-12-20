package defpackage;

import java.util.List;
import java.util.ListIterator;

/* loaded from: classes.dex */
public final class Timeline_kM3i4P7R2 extends ml5g8EE implements HZG6iE9 {
    public final /* synthetic */ String AAWjF6fH;
    public final /* synthetic */ int ADIKda = 1;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ long QVd7WzeM;
    public final /* synthetic */ Object yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public Timeline_kM3i4P7R2(NVU1I76T nvu1i76t, String str, xIoW1C xiow1c, long j, Skjdi skjdi) {
        super(2, skjdi);
        this.ETXmI = nvu1i76t;
        this.AAWjF6fH = str;
        this.yzolvGg = xiow1c;
        this.QVd7WzeM = j;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        int i = this.ADIKda;
        Object obj2 = this.yzolvGg;
        Object obj3 = this.ETXmI;
        switch (i) {
            case 0:
                long j = this.QVd7WzeM;
                return new Timeline_kM3i4P7R2(this.AAWjF6fH, (DataModel_ku1nCC8J) obj3, (BiWD0) obj2, j, skjdi);
            default:
                long j2 = this.QVd7WzeM;
                return new Timeline_kM3i4P7R2((NVU1I76T) obj3, this.AAWjF6fH, (xIoW1C) obj2, j2, skjdi);
        }
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        umLoksz umloksz = (umLoksz) obj;
        Skjdi skjdi = (Skjdi) obj2;
        switch (i) {
            case 0:
                ((Timeline_kM3i4P7R2) create(umloksz, skjdi)).invokeSuspend(rHta768t);
                break;
            default:
                ((Timeline_kM3i4P7R2) create(umloksz, skjdi)).invokeSuspend(rHta768t);
                break;
        }
        return rHta768t;
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        long j = this.QVd7WzeM;
        Object obj3 = this.yzolvGg;
        String str = this.AAWjF6fH;
        Object obj4 = this.ETXmI;
        switch (i) {
            case 0:
                UI_s6jImW7A.rGxYDgGQl(obj);
                BiWD0 biWD0 = (BiWD0) obj3;
                List list = Timeline_G5BExk.f6rOkeW;
                ListIterator listIterator = ((DataModel_ku1nCC8J) obj4).listIterator();
                while (true) {
                    l3YuaMdA6 l3yuamda6 = (l3YuaMdA6) listIterator;
                    if (l3yuamda6.hasNext()) {
                        obj2 = l3yuamda6.next();
                        if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj2).f6rOkeW, str)) {
                        }
                    } else {
                        obj2 = null;
                    }
                }
                wrznDVW wrzndvw = (wrznDVW) obj2;
                if (wrzndvw != null) {
                    String str2 = wrzndvw.f6rOkeW;
                    if (EffectDef_s4NUsDJA4.K9OlLG(wrzndvw) != null || Timeline_an1.v1apS(wrzndvw) != null) {
                        List ADIKda = biWD0.ADIKda(str2, "time:remap");
                        if (!ADIKda.isEmpty()) {
                            if (EffectDef_s4NUsDJA4.K9OlLG(wrzndvw) != null) {
                                long j2 = wrzndvw.pCMOplmOO;
                                long ezDzCv6 = wrzndvw.ezDzCv6(j);
                                if (ADIKda.size() >= 2 && (((AXn6vn2N) BVWVeKmIb.K54fJgGL(ADIKda)).AAWjF6fH != j2 || ((AXn6vn2N) BVWVeKmIb.Kw4VCW3(ADIKda)).AAWjF6fH != ezDzCv6)) {
                                    lHeGSFXII K9OlLG = EffectDef_s4NUsDJA4.K9OlLG(wrzndvw);
                                    biWD0.UgSSdblux(str2, "time:remap", EffectDef_s4NUsDJA4.VqSO4Lt(ADIKda, j2, ezDzCv6, K9OlLG != null ? K9OlLG.f6rOkeW : 0L));
                                    break;
                                }
                            }
                        } else {
                            biWD0.UgSSdblux(str2, "time:remap", EffectDef_s4NUsDJA4.ADIKda(wrzndvw, j));
                            break;
                        }
                    }
                }
                break;
            default:
                UI_s6jImW7A.rGxYDgGQl(obj);
                NVU1I76T nvu1i76t = (NVU1I76T) obj4;
                int i2 = ((xIoW1C) obj3).ezDzCv6;
                nvu1i76t.getClass();
                DataModel_V5wTnZ v5wTnZ = nvu1i76t.whjgU;
                str.getClass();
                if (!EffectDef_kpF3wsvz.efpUr(nvu1i76t.ADIKda, str)) {
                    nvu1i76t.ADIKda = str;
                    v5wTnZ.setValue(Integer.valueOf(EffectDef_p54LN8d.Nz1TwXGk(i2, 1, 240)));
                    int ADIKda2 = nvu1i76t.ADIKda(j);
                    nvu1i76t.HFMOOd6dn.setValue(Integer.valueOf(ADIKda2 >= 1 ? ADIKda2 : 1));
                    nvu1i76t.yzolvGg(0);
                    nvu1i76t.AAWjF6fH();
                    break;
                } else if (1 <= i2 && i2 < 241) {
                    v5wTnZ.setValue(Integer.valueOf(i2));
                    break;
                }
                break;
        }
        return rHta768t;
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public Timeline_kM3i4P7R2(String str, DataModel_ku1nCC8J ku1ncc8j, BiWD0 biWD0, long j, Skjdi skjdi) {
        super(2, skjdi);
        this.AAWjF6fH = str;
        this.ETXmI = ku1ncc8j;
        this.yzolvGg = biWD0;
        this.QVd7WzeM = j;
    }
}
