package defpackage;

/* loaded from: classes.dex */
public abstract class DDcL6N0Go {
    public static final /* synthetic */ int ul9uLJUM = 0;
    public static final long f6rOkeW = Timeline_an1.ezDzCv6(4294917592L);
    public static final long whjgU = Timeline_an1.ezDzCv6(4281720954L);
    public static final long ezDzCv6 = Timeline_an1.ezDzCv6(4294921035L);

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public static final void f6rOkeW(defpackage.wrznDVW r29, defpackage.l7wYZH r30, defpackage.m9fuUr r31, java.lang.Long r32, defpackage.xIoW1C r33, float r34, long r35, defpackage.AssetMgmt_Yu0bm r37, defpackage.GDlMcAC r38, defpackage.HZG6iE9 r39, defpackage.dLG4I r40, defpackage.xxxBs8 r41, defpackage.PoseTrack_A9wpCYS MediaCodec_r42, int r43) {
        /*
            Method dump skipped, instructions count: 1155
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.DDcL6N0Go.f6rOkeW(wrznDVW, l7wYZH, m9fuUr, java.lang.Long, xIoW1C, float, long, AssetMgmt_Yu0bm, GDlMcAC, HZG6iE9, dLG4I, xxxBs8, PoseTrack_A9wpCYS, int):void");
    }

    public static final void whjgU(GH189hEdB gH189hEdB, BxdiQmt bxdiQmt, int i, dLG4I dlg4i, dLG4I dlg4i2, long j, float f) {
        if (i == 0) {
            return;
        }
        if (i == 1) {
            float floatValue = ((Number) dlg4i.invoke(0)).floatValue();
            float floatValue2 = ((Number) dlg4i2.invoke(0)).floatValue();
            GH189hEdB.nRQYckxJL(gH189hEdB, j, f / 2.0f, bxdiQmt.f6rOkeW((Float.floatToRawIntBits(floatValue2) & 4294967295L) | (Float.floatToRawIntBits(floatValue) << 32)), TimelineKeyframeEngine.ezDzCv6, null, 120);
            return;
        }
        OEaAD f6rOkeW2 = Z4fwu.f6rOkeW();
        float floatValue3 = ((Number) dlg4i.invoke(0)).floatValue();
        float floatValue4 = ((Number) dlg4i2.invoke(0)).floatValue();
        long f6rOkeW3 = bxdiQmt.f6rOkeW((Float.floatToRawIntBits(floatValue3) << 32) | (Float.floatToRawIntBits(floatValue4) & 4294967295L));
        f6rOkeW2.AAWjF6fH(Float.intBitsToFloat((int) (f6rOkeW3 >> 32)), Float.intBitsToFloat((int) (f6rOkeW3 & 4294967295L)));
        for (int i2 = 1; i2 < i; i2++) {
            float floatValue5 = ((Number) dlg4i.invoke(Integer.valueOf(i2))).floatValue();
            float floatValue6 = ((Number) dlg4i2.invoke(Integer.valueOf(i2))).floatValue();
            long f6rOkeW4 = bxdiQmt.f6rOkeW((Float.floatToRawIntBits(floatValue5) << 32) | (Float.floatToRawIntBits(floatValue6) & 4294967295L));
            f6rOkeW2.ADIKda(Float.intBitsToFloat((int) (f6rOkeW4 >> 32)), Float.intBitsToFloat((int) (f6rOkeW4 & 4294967295L)));
        }
        GH189hEdB.vw9q9qHLp(gH189hEdB, f6rOkeW2, j, TimelineKeyframeEngine.ezDzCv6, new rt0wCs(f, TimelineKeyframeEngine.ezDzCv6, 1, 1, null, 18), 52);
    }
}
