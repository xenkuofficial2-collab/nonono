package defpackage;

import android.graphics.DashPathEffect;
import java.util.List;
import java.util.Map;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final /* synthetic */ class Graphics_Js4ARJAK implements dLG4I {
    public final /* synthetic */ long AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ long QVd7WzeM;
    public final /* synthetic */ Object yzolvGg;

    public /* synthetic */ Graphics_Js4ARJAK(long j, DataModel_ku1nCC8J ku1ncc8j, long j2, DataModel_rDGEZzxE rdgezzxe) {
        this.ADIKda = 4;
        this.AAWjF6fH = j;
        this.ETXmI = ku1ncc8j;
        this.QVd7WzeM = j2;
        this.yzolvGg = rdgezzxe;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        int i;
        int i2;
        int i3;
        long j;
        long j2;
        int i4 = this.ADIKda;
        long j3 = this.QVd7WzeM;
        long j4 = this.AAWjF6fH;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Object obj2 = this.yzolvGg;
        Object obj3 = this.ETXmI;
        switch (i4) {
            case 0:
                T77YT68 t77yt68 = (T77YT68) obj;
                t77yt68.whjgU();
                GH189hEdB.KGq6Kc274(t77yt68, (GzURhGOF) obj3, this.AAWjF6fH, this.QVd7WzeM, TimelineKeyframeEngine.ezDzCv6, (AE05qdu) obj2, Token.ASSIGN_MOD);
                return rHta768t;
            case 1:
                List list = (List) obj2;
                wrznDVW wrzndvw = (wrznDVW) obj;
                wrzndvw.getClass();
                return Boolean.valueOf(!EffectDef_kpF3wsvz.efpUr(((jAL4kp1Rj) obj3).get(wrzndvw.f6rOkeW), Boolean.FALSE) && pE6DD.wZgCypW(list, wrzndvw, this.AAWjF6fH, this.QVd7WzeM, null));
            case 2:
                Map map = (Map) obj3;
                Map map2 = (Map) obj2;
                wrznDVW wrzndvw2 = (wrznDVW) obj;
                wrzndvw2.getClass();
                String str = wrzndvw2.f6rOkeW;
                if ((wrzndvw2.ul9uLJUM instanceof WqvhZ9) || EffectDef_kpF3wsvz.efpUr(map.get(str), Boolean.FALSE) || !wrzndvw2.K9OlLG(j4, j3)) {
                    i = 0;
                } else {
                    List list2 = T8sVV.f6rOkeW;
                    i = T8sVV.f6rOkeW((String) map2.get(str));
                }
                return Integer.valueOf(i);
            case 3:
                jAL4kp1Rj jal4kp1rj = (jAL4kp1Rj) obj3;
                jAL4kp1Rj jal4kp1rj2 = (jAL4kp1Rj) obj2;
                wrznDVW wrzndvw3 = (wrznDVW) obj;
                wrzndvw3.getClass();
                String str2 = wrzndvw3.f6rOkeW;
                if ((wrzndvw3.ul9uLJUM instanceof WqvhZ9) || EffectDef_kpF3wsvz.efpUr(jal4kp1rj.get(str2), Boolean.FALSE) || !wrzndvw3.K9OlLG(j4, j3)) {
                    i2 = 0;
                } else {
                    List list3 = T8sVV.f6rOkeW;
                    i2 = T8sVV.f6rOkeW((String) jal4kp1rj2.get(str2));
                }
                return Integer.valueOf(i2);
            default:
                DataModel_ku1nCC8J ku1ncc8j = (DataModel_ku1nCC8J) obj3;
                DataModel_rDGEZzxE rdgezzxe = (DataModel_rDGEZzxE) obj2;
                GH189hEdB gH189hEdB = (GH189hEdB) obj;
                gH189hEdB.getClass();
                float JYycKj = gH189hEdB.JYycKj(18.0f);
                float JYycKj2 = gH189hEdB.JYycKj(1.0f);
                float f = JYycKj / 2.0f;
                for (float f2 = f; f2 < Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)); f2 += JYycKj) {
                    float f3 = f;
                    while (f3 < Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32))) {
                        GH189hEdB.nRQYckxJL(gH189hEdB, this.AAWjF6fH, JYycKj2, (Float.floatToRawIntBits(f3) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, null, 120);
                        f3 += JYycKj;
                        rdgezzxe = rdgezzxe;
                    }
                }
                DataModel_rDGEZzxE rdgezzxe2 = rdgezzxe;
                GXIrryl0 gXIrryl0 = (GXIrryl0) BVWVeKmIb.NrZbcH(ku1ncc8j);
                if (gXIrryl0 != null) {
                    long j5 = gXIrryl0.f6rOkeW;
                    int HFMOOd6dn = rdgezzxe2.HFMOOd6dn();
                    long j6 = this.QVd7WzeM;
                    if (HFMOOd6dn == 1) {
                        i3 = 1;
                        j = j6;
                        int i5 = (int) (j5 & 4294967295L);
                        j2 = j5;
                        GH189hEdB.rGxYDgGQl(gH189hEdB, FLGa5.ezDzCv6(j, 0.35f), (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat(i5)) & 4294967295L), (Float.floatToRawIntBits(Float.intBitsToFloat(i5)) & 4294967295L) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32))) << 32), gH189hEdB.JYycKj(1.0f), 0, new Graphics_mwICN(new DashPathEffect(new float[]{gH189hEdB.JYycKj(4.0f), gH189hEdB.JYycKj(4.0f)}, TimelineKeyframeEngine.ezDzCv6)), TimelineKeyframeEngine.ezDzCv6, 464);
                    } else if (HFMOOd6dn != 2) {
                        j2 = j5;
                        i3 = 1;
                        j = j6;
                    } else {
                        int i6 = (int) (j5 >> 32);
                        i3 = 1;
                        j = j6;
                        GH189hEdB.rGxYDgGQl(gH189hEdB, FLGa5.ezDzCv6(j6, 0.35f), (Float.floatToRawIntBits(Float.intBitsToFloat(i6)) << 32) | (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) & 4294967295L), (Float.floatToRawIntBits(Float.intBitsToFloat(i6)) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L))) & 4294967295L), gH189hEdB.JYycKj(1.0f), 0, new Graphics_mwICN(new DashPathEffect(new float[]{gH189hEdB.JYycKj(4.0f), gH189hEdB.JYycKj(4.0f)}, TimelineKeyframeEngine.ezDzCv6)), TimelineKeyframeEngine.ezDzCv6, 464);
                        j2 = j5;
                    }
                    int size = ku1ncc8j.size();
                    for (int i7 = i3; i7 < size; i7++) {
                        GH189hEdB.rGxYDgGQl(gH189hEdB, FLGa5.ezDzCv6(j, (i7 / ku1ncc8j.size()) * 0.6f), ((GXIrryl0) ku1ncc8j.get(i7 - 1)).f6rOkeW, ((GXIrryl0) ku1ncc8j.get(i7)).f6rOkeW, gH189hEdB.JYycKj(3.0f), 1, null, TimelineKeyframeEngine.ezDzCv6, 480);
                    }
                    long j7 = j2;
                    GH189hEdB.nRQYckxJL(gH189hEdB, FLGa5.ezDzCv6(j, 0.18f), gH189hEdB.JYycKj(18.0f), j7, TimelineKeyframeEngine.ezDzCv6, null, 120);
                    GH189hEdB.nRQYckxJL(gH189hEdB, j, gH189hEdB.JYycKj(5.0f), j7, TimelineKeyframeEngine.ezDzCv6, null, 120);
                }
                return rHta768t;
        }
    }

    public /* synthetic */ Graphics_Js4ARJAK(jAL4kp1Rj jal4kp1rj, List list, long j, long j2) {
        this.ADIKda = 1;
        this.ETXmI = jal4kp1rj;
        this.yzolvGg = list;
        this.AAWjF6fH = j;
        this.QVd7WzeM = j2;
    }

    public /* synthetic */ Graphics_Js4ARJAK(Object obj, long j, long j2, Object obj2, int i) {
        this.ADIKda = i;
        this.ETXmI = obj;
        this.AAWjF6fH = j;
        this.QVd7WzeM = j2;
        this.yzolvGg = obj2;
    }
}
