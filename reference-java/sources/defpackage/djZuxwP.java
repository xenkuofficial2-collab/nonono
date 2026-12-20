package defpackage;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class djZuxwP extends ml5g8EE implements HZG6iE9 {
    public int AAWjF6fH;
    public final /* synthetic */ int ADIKda = 0;
    public final /* synthetic */ String ETXmI;
    public final /* synthetic */ List QVd7WzeM;
    public final /* synthetic */ PoseTrack_PGGFC5a1 yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public djZuxwP(List list, PoseTrack_PGGFC5a1 pGGFC5a1, String str, Skjdi skjdi) {
        super(2, skjdi);
        this.QVd7WzeM = list;
        this.yzolvGg = pGGFC5a1;
        this.ETXmI = str;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        int i = this.ADIKda;
        PoseTrack_PGGFC5a1 pGGFC5a1 = this.yzolvGg;
        String str = this.ETXmI;
        List list = this.QVd7WzeM;
        switch (i) {
            case 0:
                return new djZuxwP(list, pGGFC5a1, str, skjdi);
            default:
                return new djZuxwP(list, str, pGGFC5a1, skjdi);
        }
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        umLoksz umloksz = (umLoksz) obj;
        Skjdi skjdi = (Skjdi) obj2;
        switch (i) {
        }
        return ((djZuxwP) create(umloksz, skjdi)).invokeSuspend(rHta768t);
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        PoseTrack_PGGFC5a1 pGGFC5a1 = this.yzolvGg;
        String str = this.ETXmI;
        List list = this.QVd7WzeM;
        cHVQD chvqd = cHVQD.ADIKda;
        switch (i) {
            case 0:
                int i2 = this.AAWjF6fH;
                if (i2 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    Iterator it = list.iterator();
                    int i3 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i3 = -1;
                        } else if (!EffectDef_kpF3wsvz.efpUr(((eIbOzF) it.next()).f6rOkeW.f6rOkeW, str)) {
                            i3++;
                        }
                    }
                    if (i3 >= 0) {
                        this.AAWjF6fH = 1;
                        if (PoseTrack_PGGFC5a1.UgSSdblux(pGGFC5a1, i3, this) == chvqd) {
                            break;
                        }
                    }
                } else if (i2 != 1) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    break;
                }
                break;
            default:
                int i4 = this.AAWjF6fH;
                if (i4 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    int indexOf = list.indexOf(str);
                    if (indexOf >= 0) {
                        this.AAWjF6fH = 1;
                        if (PoseTrack_PGGFC5a1.UgSSdblux(pGGFC5a1, indexOf, this) == chvqd) {
                            break;
                        }
                    }
                } else if (i4 != 1) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    break;
                }
                break;
        }
        return chvqd;
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public djZuxwP(List list, String str, PoseTrack_PGGFC5a1 pGGFC5a1, Skjdi skjdi) {
        super(2, skjdi);
        this.QVd7WzeM = list;
        this.ETXmI = str;
        this.yzolvGg = pGGFC5a1;
    }
}
