package defpackage;

import kotlinx.coroutines.sync.Mutex;

/* loaded from: classes.dex */
public final class LjMrUGiNK extends ml5g8EE implements HZG6iE9 {
    public AssetMgmt_Yu0bm AAWjF6fH;
    public Mutex ADIKda;
    public String ETXmI;
    public int K9OlLG;
    public final /* synthetic */ int LjzdkTaiR;
    public int LyrUgTu;
    public final /* synthetic */ String O6GpiiET;
    public String QVd7WzeM;
    public final /* synthetic */ lbPc7RGt0 VqSO4Lt;
    public final /* synthetic */ AssetMgmt_Yu0bm qLct9R1Ik;
    public final /* synthetic */ String rGxYDgGQl;
    public final /* synthetic */ int rj2oTU;
    public final /* synthetic */ HZG6iE9 v1apS;
    public int wZgCypW;
    public ml5g8EE yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public LjMrUGiNK(lbPc7RGt0 lbpc7rgt0, AssetMgmt_Yu0bm yu0bm, int i, String str, String str2, HZG6iE9 hZG6iE9, int i2, Skjdi skjdi) {
        super(2, skjdi);
        this.VqSO4Lt = lbpc7rgt0;
        this.qLct9R1Ik = yu0bm;
        this.rj2oTU = i;
        this.rGxYDgGQl = str;
        this.O6GpiiET = str2;
        this.v1apS = hZG6iE9;
        this.LjzdkTaiR = i2;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        return new LjMrUGiNK(this.VqSO4Lt, this.qLct9R1Ik, this.rj2oTU, this.rGxYDgGQl, this.O6GpiiET, this.v1apS, this.LjzdkTaiR, skjdi);
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        return ((LjMrUGiNK) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(RHta768t.f6rOkeW);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstInlineVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected instance arg in invoke
        	at jadx.core.dex.visitors.ConstInlineVisitor.addExplicitCast(ConstInlineVisitor.java:285)
        	at jadx.core.dex.visitors.ConstInlineVisitor.replaceArg(ConstInlineVisitor.java:267)
        	at jadx.core.dex.visitors.ConstInlineVisitor.replaceConst(ConstInlineVisitor.java:177)
        	at jadx.core.dex.visitors.ConstInlineVisitor.checkInsn(ConstInlineVisitor.java:110)
        	at jadx.core.dex.visitors.ConstInlineVisitor.process(ConstInlineVisitor.java:55)
        	at jadx.core.dex.visitors.ConstInlineVisitor.visit(ConstInlineVisitor.java:47)
        */
    @Override // defpackage.NiMjmtpSR
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 304
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.LjMrUGiNK.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
