package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class AXn6vn2N implements Comparable {
    public final long AAWjF6fH;
    public final String ADIKda;
    public final d24Zke ETXmI;
    public final LGma1wH K9OlLG;
    public final eN7m3vlA LyrUgTu;
    public final float QVd7WzeM;
    public final List VqSO4Lt;
    public final Float qLct9R1Ik;
    public final Float rj2oTU;
    public final int wZgCypW;
    public final eN7m3vlA yzolvGg;

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" Net_is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public AXn6vn2N(java.lang.String r16, long r17, float r19, defpackage.d24Zke EffectDef_r20, defpackage.eN7m3vlA r21, defpackage.eN7m3vlA r22, int r23, defpackage.LGma1wH r24, java.util.List r25, java.lang.Float r26, java.lang.Float r27, int r28) {
        /*
            r15 = this;
            r0 = r28
            r1 = r0 & 1
            if (r1 == 0) goto Lc
            java.lang.String r1 = defpackage.EffectDef_yk.UhKhm3qDn()
            r3 = r1
            goto Le
        Lc:
            r3 = r16
        Le:
            r1 = r0 & 8
            if (r1 == 0) goto L16
            d24Zke r1 = defpackage.d24Zke.LINEAR
            r7 = r1
            goto L18
        L16:
            r7 = EffectDef_r20
        L18:
            r1 = r0 & 16
            if (r1 == 0) goto L20
            eN7m3vlA r1 = defpackage.eN7m3vlA.ul9uLJUM
            r8 = r1
            goto L22
        L20:
            r8 = r21
        L22:
            r1 = r0 & 32
            if (r1 == 0) goto L2a
            eN7m3vlA r1 = defpackage.eN7m3vlA.ezDzCv6
            r9 = r1
            goto L2c
        L2a:
            r9 = r22
        L2c:
            r1 = r0 & 64
            if (r1 == 0) goto L33
            r1 = 1
            r10 = r1
            goto L35
        L33:
            r10 = r23
        L35:
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L3d
            LGma1wH r1 = defpackage.LGma1wH.l844Z
            r11 = r1
            goto L3f
        L3d:
            r11 = r24
        L3f:
            r1 = r0 & 256(0x100, float:3.59E-43)
            r2 = 0
            if (r1 == 0) goto L46
            r12 = r2
            goto L48
        L46:
            r12 = r25
        L48:
            r1 = r0 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L4e
            r13 = r2
            goto L50
        L4e:
            r13 = r26
        L50:
            r0 = r0 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L5b
            r14 = r2
            r4 = r17
            UI_r6 = r19
            r2 = r15
            goto L62
        L5b:
            r14 = r27
            r2 = r15
            r4 = r17
            UI_r6 = r19
        L62:
            r2.<init>(r3, r4, UI_r6, r7, r8, r9, r10, r11, r12, r13, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.AXn6vn2N.<init>(java.lang.String, long, float, d24Zke, eN7m3vlA, eN7m3vlA, int, LGma1wH, java.util.List, java.lang.Float, java.lang.Float, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v14, types: [java.util.List] */
    public static AXn6vn2N f6rOkeW(AXn6vn2N aXn6vn2N, String str, long j, float f, d24Zke d24zke, eN7m3vlA en7m3vla, eN7m3vlA en7m3vla2, int i, LGma1wH lGma1wH, ArrayList arrayList, Float f2, Float f3, int i2) {
        if ((i2 & 1) != 0) {
            str = aXn6vn2N.ADIKda;
        }
        String str2 = str;
        long j2 = (i2 & 2) != 0 ? aXn6vn2N.AAWjF6fH : j;
        float f4 = (i2 & 4) != 0 ? aXn6vn2N.QVd7WzeM : f;
        d24Zke d24zke2 = (i2 & 8) != 0 ? aXn6vn2N.ETXmI : d24zke;
        eN7m3vlA en7m3vla3 = (i2 & 16) != 0 ? aXn6vn2N.yzolvGg : en7m3vla;
        eN7m3vlA en7m3vla4 = (i2 & 32) != 0 ? aXn6vn2N.LyrUgTu : en7m3vla2;
        int i3 = (i2 & 64) != 0 ? aXn6vn2N.wZgCypW : i;
        LGma1wH lGma1wH2 = (i2 & Token.CATCH) != 0 ? aXn6vn2N.K9OlLG : lGma1wH;
        ArrayList arrayList2 = (i2 & 256) != 0 ? aXn6vn2N.VqSO4Lt : arrayList;
        Float f5 = (i2 & 512) != 0 ? aXn6vn2N.qLct9R1Ik : f2;
        Float f6 = (i2 & 1024) != 0 ? aXn6vn2N.rj2oTU : f3;
        aXn6vn2N.getClass();
        str2.getClass();
        d24zke2.getClass();
        en7m3vla3.getClass();
        en7m3vla4.getClass();
        lGma1wH2.getClass();
        return new AXn6vn2N(str2, j2, f4, d24zke2, en7m3vla3, en7m3vla4, i3, lGma1wH2, arrayList2, f5, f6);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        AXn6vn2N aXn6vn2N = (AXn6vn2N) obj;
        aXn6vn2N.getClass();
        return EffectDef_kpF3wsvz.lfEweIeJ(this.AAWjF6fH, aXn6vn2N.AAWjF6fH);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AXn6vn2N)) {
            return false;
        }
        AXn6vn2N aXn6vn2N = (AXn6vn2N) obj;
        return EffectDef_kpF3wsvz.efpUr(this.ADIKda, aXn6vn2N.ADIKda) && this.AAWjF6fH == aXn6vn2N.AAWjF6fH && Float.compare(this.QVd7WzeM, aXn6vn2N.QVd7WzeM) == 0 && this.ETXmI == aXn6vn2N.ETXmI && EffectDef_kpF3wsvz.efpUr(this.yzolvGg, aXn6vn2N.yzolvGg) && EffectDef_kpF3wsvz.efpUr(this.LyrUgTu, aXn6vn2N.LyrUgTu) && this.wZgCypW == aXn6vn2N.wZgCypW && EffectDef_kpF3wsvz.efpUr(this.K9OlLG, aXn6vn2N.K9OlLG) && EffectDef_kpF3wsvz.efpUr(this.VqSO4Lt, aXn6vn2N.VqSO4Lt) && EffectDef_kpF3wsvz.efpUr(this.qLct9R1Ik, aXn6vn2N.qLct9R1Ik) && EffectDef_kpF3wsvz.efpUr(this.rj2oTU, aXn6vn2N.rj2oTU);
    }

    public final int hashCode() {
        int hashCode = (this.K9OlLG.hashCode() + lwH0w.ezDzCv6(this.wZgCypW, (this.LyrUgTu.hashCode() + ((this.yzolvGg.hashCode() + ((this.ETXmI.hashCode() + lwH0w.whjgU(this.QVd7WzeM, x81uH1X.UgSSdblux(this.AAWjF6fH, this.ADIKda.hashCode() * 31, 31), 31)) * 31)) * 31)) * 31, 31)) * 31;
        List list = this.VqSO4Lt;
        int hashCode2 = (hashCode + (list == null ? 0 : list.hashCode())) * 31;
        Float f = this.qLct9R1Ik;
        int hashCode3 = (hashCode2 + (f == null ? 0 : f.hashCode())) * 31;
        Float f2 = this.rj2oTU;
        return hashCode3 + (f2 != null ? f2.hashCode() : 0);
    }

    public final String toString() {
        return "Keyframe(id=" + this.ADIKda + ", timeMs=" + this.AAWjF6fH + ", value=" + this.QVd7WzeM + ", interpolation=" + this.ETXmI + ", easeIn=" + this.yzolvGg + ", easeOut=" + this.LyrUgTu + ", easePower=" + this.wZgCypW + ", easeParams=" + this.K9OlLG + ", shape=" + this.VqSO4Lt + ", spatialIn=" + this.qLct9R1Ik + ", spatialOut=" + this.rj2oTU + ")";
    }

    public final AXn6vn2N whjgU(dLG4I dlg4i) {
        float f = this.QVd7WzeM;
        float floatValue = ((Number) dlg4i.invoke(Float.valueOf(f))).floatValue();
        Float f2 = this.rj2oTU;
        Float f3 = this.qLct9R1Ik;
        if (f3 == null && f2 == null) {
            return f6rOkeW(this, null, 0L, floatValue, null, null, null, 0, null, null, null, null, 2043);
        }
        return f6rOkeW(this, null, 0L, floatValue, null, null, null, 0, null, null, f3 != null ? Float.valueOf(((Number) dlg4i.invoke(Float.valueOf(f3.floatValue() + f))).floatValue() - floatValue) : null, f2 != null ? Float.valueOf(((Number) dlg4i.invoke(Float.valueOf(f2.floatValue() + f))).floatValue() - floatValue) : null, 507);
    }

    public AXn6vn2N(String str, long j, float f, d24Zke d24zke, eN7m3vlA en7m3vla, eN7m3vlA en7m3vla2, int i, LGma1wH lGma1wH, List list, Float f2, Float f3) {
        str.getClass();
        d24zke.getClass();
        en7m3vla.getClass();
        en7m3vla2.getClass();
        lGma1wH.getClass();
        this.ADIKda = str;
        this.AAWjF6fH = j;
        this.QVd7WzeM = f;
        this.ETXmI = d24zke;
        this.yzolvGg = en7m3vla;
        this.LyrUgTu = en7m3vla2;
        this.wZgCypW = i;
        this.K9OlLG = lGma1wH;
        this.VqSO4Lt = list;
        this.qLct9R1Ik = f2;
        this.rj2oTU = f3;
    }
}
