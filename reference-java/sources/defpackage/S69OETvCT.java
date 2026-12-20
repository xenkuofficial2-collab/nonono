package defpackage;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.Iterator;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final /* synthetic */ class S69OETvCT implements dLG4I {
    public final /* synthetic */ int AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ int QVd7WzeM;

    public /* synthetic */ S69OETvCT(int i, int i2, bcOBOeMNL bcoboemnl) {
        this.ADIKda = 1;
        this.AAWjF6fH = i;
        this.QVd7WzeM = i2;
        this.ETXmI = bcoboemnl;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        int i = this.ADIKda;
        int i2 = this.AAWjF6fH;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        int i3 = this.QVd7WzeM;
        Object obj2 = this.ETXmI;
        switch (i) {
            case 0:
                dLG4I dlg4i = (dLG4I) obj2;
                float Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk(((Integer) obj).intValue(), 1, Math.max(i2, i3));
                if (Nz1TwXGk > 20000.0f) {
                    Nz1TwXGk = 20000.0f;
                }
                dlg4i.invoke(Float.valueOf(Nz1TwXGk));
                break;
            case 1:
                bcOBOeMNL bcoboemnl = (bcOBOeMNL) obj2;
                GH189hEdB gH189hEdB = (GH189hEdB) obj;
                gH189hEdB.getClass();
                float whjgU = (gGXc3OEx.whjgU(gH189hEdB.l844Z()) / 2.0f) - gH189hEdB.JYycKj(12.0f);
                yLL1s yll1s = new yLL1s(0, 12, 1);
                ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(yll1s, 10));
                Iterator it = yll1s.iterator();
                while (true) {
                    vga4y9f vga4y9fVar = (vga4y9f) it;
                    if (!vga4y9fVar.QVd7WzeM) {
                        GH189hEdB.rDKpR1(gH189hEdB, new aOytWZO(gH189hEdB.K54fJgGL(), arrayList), whjgU, gH189hEdB.K54fJgGL(), 120);
                        int i4 = this.AAWjF6fH;
                        GH189hEdB.rDKpR1(gH189hEdB, new wux8DHSd(oq9Xze3p.w1oFEcp8(new FLGa5(i4 == 1 ? FLGa5.l844Z : FLGa5.whjgU), new FLGa5(FLGa5.ETXmI)), gH189hEdB.K54fJgGL(), whjgU), whjgU, gH189hEdB.K54fJgGL(), 120);
                        GH189hEdB.nRQYckxJL(gH189hEdB, XcKdE5p6S.rGxYDgGQl, whjgU * 0.65f, gH189hEdB.K54fJgGL(), TimelineKeyframeEngine.ezDzCv6, new rt0wCs(gH189hEdB.JYycKj(1.0f), TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), Token.ASSIGN_MOD);
                        GH189hEdB gH189hEdB2 = gH189hEdB;
                        Iterator it2 = oq9Xze3p.udFZ2CUi(Jt291r.f6rOkeW).iterator();
                        while (true) {
                            vga4y9f vga4y9fVar2 = (vga4y9f) it2;
                            if (!vga4y9fVar2.QVd7WzeM) {
                                break;
                            } else {
                                int nextInt = vga4y9fVar2.nextInt();
                                long AAWjF6fH = EffectDef_dw.AAWjF6fH(i4, bcoboemnl, nextInt, whjgU, gH189hEdB2.K54fJgGL());
                                int i5 = i4;
                                GH189hEdB gH189hEdB3 = gH189hEdB2;
                                GH189hEdB.nRQYckxJL(gH189hEdB3, XcKdE5p6S.AAWjF6fH, gH189hEdB2.JYycKj(7.0f), AAWjF6fH, TimelineKeyframeEngine.ezDzCv6, null, 120);
                                int i6 = FLGa5.LyrUgTu;
                                GH189hEdB.nRQYckxJL(gH189hEdB3, Model3D_ts1.u7AVZt5(((rWPTY) Jt291r.f6rOkeW.get(nextInt)).ezDzCv6, 1.0f), gH189hEdB3.JYycKj(5.0f), AAWjF6fH, TimelineKeyframeEngine.ezDzCv6, null, 120);
                                if (nextInt == i3) {
                                    GH189hEdB.nRQYckxJL(gH189hEdB3, XcKdE5p6S.IexGxNR, gH189hEdB3.JYycKj(9.0f), AAWjF6fH, TimelineKeyframeEngine.ezDzCv6, new rt0wCs(gH189hEdB3.JYycKj(2.0f), TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), Token.ASSIGN_MOD);
                                }
                                gH189hEdB2 = gH189hEdB3;
                                i4 = i5;
                            }
                        }
                    } else {
                        int nextInt2 = vga4y9fVar.nextInt();
                        int i7 = FLGa5.LyrUgTu;
                        arrayList.add(new FLGa5(Model3D_ts1.u7AVZt5((630.0f - (nextInt2 * 30.0f)) % 360.0f, 1.0f)));
                    }
                }
            default:
                OEaAD oEaAD = (OEaAD) obj2;
                dHZPTyi dhzptyi = (dHZPTyi) obj;
                Graphics_V1iwRXBMq v1iwRXBMq = dhzptyi.f6rOkeW;
                int ul9uLJUM = dhzptyi.ul9uLJUM(i2);
                int ul9uLJUM2 = dhzptyi.ul9uLJUM(i3);
                CharSequence charSequence = v1iwRXBMq.l844Z;
                if (ul9uLJUM < 0 || ul9uLJUM > ul9uLJUM2 || ul9uLJUM2 > charSequence.length()) {
                    StringBuilder qLct9R1Ik = lwH0w.qLct9R1Ik("start(", ") or end(", ul9uLJUM, ") Net_is out Ads_of range [0..", ul9uLJUM2);
                    qLct9R1Ik.append(charSequence.length());
                    qLct9R1Ik.append("], or start > end!");
                    ZI9iNdU.f6rOkeW(qLct9R1Ik.toString());
                }
                Path path = new Path();
                R6KShBp3 r6KShBp3 = v1iwRXBMq.ul9uLJUM;
                r6KShBp3.UgSSdblux.getSelectionPath(ul9uLJUM, ul9uLJUM2, path);
                int Ads_i8 = r6KShBp3.pCMOplmOO;
                if (Ads_i8 != 0 && !path.isEmpty()) {
                    path.offset(TimelineKeyframeEngine.ezDzCv6, Ads_i8);
                }
                OEaAD oEaAD2 = new OEaAD(path);
                oEaAD2.wZgCypW((Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) << 32) | (Float.floatToRawIntBits(dhzptyi.UgSSdblux) & 4294967295L));
                OEaAD.whjgU(oEaAD, oEaAD2);
                break;
        }
        return rHta768t;
    }

    public /* synthetic */ S69OETvCT(Object obj, int i, int i2, int i3) {
        this.ADIKda = i3;
        this.ETXmI = obj;
        this.AAWjF6fH = i;
        this.QVd7WzeM = i2;
    }
}
