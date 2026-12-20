package defpackage;

import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
public final class kGBmi9Ry extends ml5g8EE implements dLG4I {
    public DataModel_TXEfk3 AAWjF6fH;
    public G4tDHF71Z ADIKda;
    public final /* synthetic */ trRDpaY ETXmI;
    public final /* synthetic */ dLG4I K9OlLG;
    public final /* synthetic */ CCYij486c LyrUgTu;
    public int QVd7WzeM;
    public final /* synthetic */ long wZgCypW;
    public final /* synthetic */ Object yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public kGBmi9Ry(trRDpaY trrdpay, Object obj, CCYij486c cCYij486c, long j, dLG4I dlg4i, Skjdi skjdi) {
        super(1, skjdi);
        this.ETXmI = trrdpay;
        this.yzolvGg = obj;
        this.LyrUgTu = cCYij486c;
        this.wZgCypW = j;
        this.K9OlLG = dlg4i;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Skjdi skjdi) {
        return new kGBmi9Ry(this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, skjdi);
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        return ((kGBmi9Ry) create((Skjdi) obj)).invokeSuspend(RHta768t.f6rOkeW);
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        trRDpaY trrdpay;
        G4tDHF71Z g4tDHF71Z;
        DataModel_TXEfk3 tXEfk3;
        long j;
        UI_vCrHxP vcrhxp;
        G4tDHF71Z g4tDHF71Z2;
        DataModel_TXEfk3 tXEfk32;
        CancellationException cancellationException;
        CCYij486c cCYij486c = this.LyrUgTu;
        int i = this.QVd7WzeM;
        trRDpaY trrdpay2 = this.ETXmI;
        if (i == 0) {
            UI_s6jImW7A.rGxYDgGQl(obj);
            try {
                trrdpay2.ezDzCv6.QVd7WzeM = (Dr4CJZP) trrdpay2.f6rOkeW.f6rOkeW.invoke(this.yzolvGg);
                trrdpay2.l844Z.setValue(cCYij486c.QVd7WzeM);
                trrdpay2.ul9uLJUM.setValue(Boolean.TRUE);
                G4tDHF71Z g4tDHF71Z3 = trrdpay2.ezDzCv6;
                g4tDHF71Z = new G4tDHF71Z(g4tDHF71Z3.ADIKda, g4tDHF71Z3.AAWjF6fH.getValue(), Timeline_lw0.LjzdkTaiR(g4tDHF71Z3.QVd7WzeM), g4tDHF71Z3.ETXmI, Long.MIN_VALUE, g4tDHF71Z3.LyrUgTu);
                tXEfk3 = new DataModel_TXEfk3();
                j = this.wZgCypW;
                vcrhxp = new UI_vCrHxP(trrdpay2, g4tDHF71Z, this.K9OlLG, tXEfk3, 0);
                trrdpay = trrdpay2;
            } catch (CancellationException e) {
                e = e;
                trrdpay = trrdpay2;
                cancellationException = e;
                trRDpaY.whjgU(trrdpay);
                throw cancellationException;
            }
            try {
                this.ADIKda = g4tDHF71Z;
                this.AAWjF6fH = tXEfk3;
                this.QVd7WzeM = 1;
                Object O6GpiiET = EffectDef_L2rF0s4.O6GpiiET(g4tDHF71Z, cCYij486c, j, vcrhxp, this);
                cHVQD chvqd = cHVQD.ADIKda;
                if (O6GpiiET == chvqd) {
                    return chvqd;
                }
                g4tDHF71Z2 = g4tDHF71Z;
                tXEfk32 = tXEfk3;
            } catch (CancellationException e2) {
                e = e2;
                cancellationException = e;
                trRDpaY.whjgU(trrdpay);
                throw cancellationException;
            }
        } else {
            if (i != 1) {
                Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            tXEfk32 = this.AAWjF6fH;
            g4tDHF71Z2 = this.ADIKda;
            try {
                UI_s6jImW7A.rGxYDgGQl(obj);
                trrdpay = trrdpay2;
            } catch (CancellationException e3) {
                cancellationException = e3;
                trrdpay = trrdpay2;
                trRDpaY.whjgU(trrdpay);
                throw cancellationException;
            }
        }
        yggopN yggopn = tXEfk32.ADIKda ? yggopN.ADIKda : yggopN.AAWjF6fH;
        trRDpaY.whjgU(trrdpay);
        return new TdlJUf(g4tDHF71Z2, yggopn);
    }
}
