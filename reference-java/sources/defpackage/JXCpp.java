package defpackage;

import java.util.Arrays;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes.dex */
public final /* synthetic */ class JXCpp implements dLG4I {
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ JXCpp(int i) {
        this.ADIKda = i;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        switch (this.ADIKda) {
            case 0:
                float f = ((nHIu5uD) obj).f6rOkeW;
                return new GXIrryl0((Float.floatToRawIntBits(r0.whjgU) & 4294967295L) | (Float.floatToRawIntBits(f) << 32));
            case 1:
                long j = ((Lk9JHt1hY) obj).f6rOkeW;
                return new nHIu5uD((int) (j >> 32), (int) (4294967295L & j));
            case 2:
                nHIu5uD nhiu5ud = (nHIu5uD) obj;
                return new Lk9JHt1hY((Math.round(nhiu5ud.whjgU) & 4294967295L) | (Math.round(nhiu5ud.f6rOkeW) << 32));
            case 3:
                long j2 = ((YycEtMW9G) obj).f6rOkeW;
                return new nHIu5uD((int) (j2 >> 32), (int) (4294967295L & j2));
            case 4:
                nHIu5uD nhiu5ud2 = (nHIu5uD) obj;
                int round = Math.round(nhiu5ud2.f6rOkeW);
                if (round < 0) {
                    round = 0;
                }
                return new YycEtMW9G((round << 32) | (4294967295L & (Math.round(nhiu5ud2.whjgU) >= 0 ? r0 : 0)));
            case 5:
                G47j96X g47j96X = (G47j96X) obj;
                return new ACebvxC9(g47j96X.f6rOkeW, g47j96X.whjgU, g47j96X.ezDzCv6, g47j96X.ul9uLJUM);
            case 6:
                ACebvxC9 aCebvxC9 = (ACebvxC9) obj;
                return new G47j96X(aCebvxC9.f6rOkeW, aCebvxC9.whjgU, aCebvxC9.ezDzCv6, aCebvxC9.ul9uLJUM);
            case 7:
                return Float.valueOf(((YWZ9qI) obj).f6rOkeW);
            case 8:
                return v9PYFr2V.HFMOOd6dn(((Integer) obj).intValue(), "%");
            case 9:
                return v9PYFr2V.HFMOOd6dn(((Integer) obj).intValue(), "°");
            case 10:
                return String.valueOf(((Integer) obj).intValue());
            case 11:
                Byte Ads_b = (Byte) obj;
                Ads_b.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{Ads_b}, 1));
            case 12:
                Map singletonMap = Collections.singletonMap("pan", Float.valueOf(((Float) obj).floatValue() * 360.0f));
                singletonMap.getClass();
                return singletonMap;
            default:
                sV0X9q sv0x9q = (sV0X9q) obj;
                sv0x9q.getClass();
                return sV0X9q.f6rOkeW(sv0x9q, !sv0x9q.f6rOkeW, 0, 0, false, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, 510);
        }
    }
}
