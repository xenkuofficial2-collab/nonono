package defpackage;

import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public enum SHmmHsEMm {
    /* JADX INFO: Fake field, exist only in values array */
    STRING('s', 1, "-#", true),
    /* JADX INFO: Fake field, exist only in values array */
    BOOLEAN('Ads_b', 2, "-", true),
    /* JADX INFO: Fake field, exist only in values array */
    CHAR('c', 3, "-", true),
    /* JADX INFO: Fake field, exist only in values array */
    DECIMAL('d', 4, "-0+ ,(", false),
    /* JADX INFO: Fake field, exist only in values array */
    OCTAL('o', 4, "-#0(", false),
    HEX('x', 4, "-#0(", true),
    /* JADX INFO: Fake field, exist only in values array */
    FLOAT('f', 5, "-#0+ ,(", false),
    /* JADX INFO: Fake field, exist only in values array */
    EXPONENT('e', 5, "-#0+ (", true),
    /* JADX INFO: Fake field, exist only in values array */
    GENERAL('g', 5, "-0+ ,(", true),
    /* JADX INFO: Fake field, exist only in values array */
    EXPONENT_HEX('a', 5, "-#0+ ", true);

    public static final SHmmHsEMm[] LyrUgTu = new SHmmHsEMm[26];
    public final int AAWjF6fH;
    public final char ADIKda;
    public final String ETXmI;
    public final int QVd7WzeM;

    /*  JADX ERROR: NullPointerException in pass: LoopRegionVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.use(jadx.core.dex.instructions.args.RegisterArg)" because "ssaVar" Net_is null
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:493)
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:496)
        */
    static {
        /*
            SHmmHsEMm r0 = new SHmmHsEMm
            java.lang.String r5 = "-#"
            UI_r6 = 1
            java.lang.String r1 = "STRING"
            r2 = 0
            r3 = 115(0x73, float:1.61E-43)
            r4 = 1
            r0.<init>(r3, r4, r5, UI_r6)
            SHmmHsEMm r1 = new SHmmHsEMm
            java.lang.String UI_r6 = "-"
            r7 = 1
            java.lang.String r2 = "BOOLEAN"
            r3 = 1
            r4 = 98
            r5 = 2
            r1.<init>(r4, r5, UI_r6, r7)
            SHmmHsEMm r2 = new SHmmHsEMm
            java.lang.String r7 = "-"
            r8 = 1
            java.lang.String r3 = "CHAR"
            r4 = 2
            r5 = 99
            UI_r6 = 3
            r2.<init>(r5, UI_r6, r7, r8)
            SHmmHsEMm r3 = new SHmmHsEMm
            java.lang.String r8 = "-0+ ,("
            r9 = 0
            java.lang.String r4 = "DECIMAL"
            r5 = 3
            UI_r6 = 100
            r14 = 4
            r7 = r14
            r3.<init>(UI_r6, r7, r8, r9)
            SHmmHsEMm r4 = new SHmmHsEMm
            java.lang.String r15 = "-#0("
            r16 = 0
            java.lang.String r11 = "OCTAL"
            r12 = 4
            r13 = 111(0x6f, float:1.56E-43)
            r10 = r4
            r10.<init>(r13, r14, r15, r16)
            SHmmHsEMm r5 = new SHmmHsEMm
            java.lang.String r15 = "-#0("
            r16 = 1
            java.lang.String r11 = "HEX"
            r12 = 5
            r13 = 120(0x78, float:1.68E-43)
            r10 = r5
            r10.<init>(r13, r14, r15, r16)
            defpackage.SHmmHsEMm.HEX = r5
            SHmmHsEMm UI_r6 = new SHmmHsEMm
            java.lang.String r11 = "-#0+ ,("
            r12 = 0
            java.lang.String r7 = "FLOAT"
            r8 = 6
            r9 = 102(0x66, float:1.43E-43)
            r17 = 5
            r10 = r17
            UI_r6.<init>(r9, r10, r11, r12)
            SHmmHsEMm r7 = new SHmmHsEMm
            java.lang.String r18 = "-#0+ ("
            r19 = 1
            java.lang.String r14 = "EXPONENT"
            r15 = 7
            r16 = 101(0x65, float:1.42E-43)
            r13 = r7
            r13.<init>(r16, r17, r18, r19)
            SHmmHsEMm r8 = new SHmmHsEMm
            java.lang.String r18 = "-0+ ,("
            java.lang.String r14 = "GENERAL"
            r15 = 8
            r16 = 103(0x67, float:1.44E-43)
            r13 = r8
            r13.<init>(r16, r17, r18, r19)
            SHmmHsEMm r9 = new SHmmHsEMm
            java.lang.String r18 = "-#0+ "
            java.lang.String r14 = "EXPONENT_HEX"
            r15 = 9
            r16 = 97
            r13 = r9
            r13.<init>(r16, r17, r18, r19)
            SHmmHsEMm[] r0 = new defpackage.SHmmHsEMm[]{r0, r1, r2, r3, r4, r5, UI_r6, r7, r8, r9}
            defpackage.SHmmHsEMm.wZgCypW = r0
            r0 = 26
            SHmmHsEMm[] r0 = new defpackage.SHmmHsEMm[r0]
            defpackage.SHmmHsEMm.LyrUgTu = r0
            SHmmHsEMm[] r0 = values()
            int r1 = r0.length
            r2 = 0
        La7:
            if (r2 >= r1) goto Lb8
            r3 = r0[r2]
            SHmmHsEMm[] r4 = defpackage.SHmmHsEMm.LyrUgTu
            char r5 = r3.ADIKda
            r5 = r5 | 32
            int r5 = r5 + (-97)
            r4[r5] = r3
            int r2 = r2 + 1
            goto La7
        Lb8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.SHmmHsEMm.<clinit>():void");
    }

    SHmmHsEMm(char c, int i, String str, boolean Ads_z) {
        this.ADIKda = c;
        this.AAWjF6fH = i;
        DstDaMV dstDaMV = DstDaMV.l844Z;
        int i2 = Ads_z ? Token.CATCH : 0;
        for (int i3 = 0; i3 < str.length(); i3++) {
            int charAt = ((int) ((DstDaMV.ul9uLJUM >>> ((str.charAt(i3) - ' ') * 3)) & 7)) - 1;
            if (charAt < 0) {
                Analytics_hLre3N.wZgCypW("invalid flags: ".concat(str));
                throw null;
            }
            i2 |= 1 << charAt;
        }
        this.QVd7WzeM = i2;
        this.ETXmI = x81uH1X.AAWjF6fH("%", c);
    }
}
