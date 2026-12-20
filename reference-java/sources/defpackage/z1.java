package defpackage;

import java.Ads_io.ByteArrayOutputStream;
import java.Ads_io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/* loaded from: classes2.dex */
public final /* synthetic */ class z1 implements q2 {
    public static final /* synthetic */ z1 AAWjF6fH;
    public static final /* synthetic */ z1 ADIKda;
    public static final /* synthetic */ z1 ETXmI;
    public static final /* synthetic */ z1 HFMOOd6dn;
    public static final /* synthetic */ z1 K9OlLG;
    public static final /* synthetic */ z1 LyrUgTu;
    public static final /* synthetic */ z1 QVd7WzeM;
    public static final /* synthetic */ z1 UgSSdblux;
    public static final /* synthetic */ z1 VqSO4Lt;
    public static final /* synthetic */ z1 ezDzCv6;
    public static final /* synthetic */ z1 l844Z;
    public static final /* synthetic */ z1 pCMOplmOO;
    public static final /* synthetic */ z1 ul9uLJUM;
    public static final /* synthetic */ z1 wZgCypW;
    public static final /* synthetic */ z1 whjgU;
    public static final /* synthetic */ z1 yzolvGg;
    public final /* synthetic */ int f6rOkeW;

    static {
        int i = (((((~358984857) & 11257432) | 369424399) + ((358984857 & 615188052) | 873771151)) - 1245366369) ^ (1985433483 % 395279207);
        int i2 = (((((~1402492972) & 1009329808) | 1643537068) + ((1402492972 & 503911450) | 580170602)) - (-2136216298)) ^ (1489001354 % 953691761);
        int i3 = (((((~1389079342) & 405954790) | 5768193) + ((1389079342 & 967468022) | 1640566552)) - 1618010502) ^ (1588695568 % 1155465115);
        int i4 = (((((~1666231349) & 289538432) | 621649449) + ((1666231349 & 406985104) | 264059443)) - 1093855303) ^ (1698487330 % 272312086);
        int i5 = (((((~1953161956) & 2021553924) | 1308628610) + ((1953161956 & 813590916) | 134225131)) - 2074905685) ^ (1172063133 % 990526343);
        int i6 = (((((~1889804310) & 69748745) | 707083896) + ((1889804310 & 604795185) | 951435262)) - 1284100923) ^ (1663080928 % 610506582);
        int i7 = (((((~279121308) & 136482862) | 293951273) + ((279121308 & 1302561302) | 1440046744)) - 1857458389) ^ (1404515797 % 695748720);
        int Ads_i8 = (((((~1460082195) & 849562858) | 543970048) + ((1460082195 & 381881578) | 1279262981)) - 1872584419) ^ (1122336503 % 861109485);
        int UI_i9 = (((((~70788355) & 1377181904) | 713084892) + ((70788355 & 1410740224) | 99160279)) - 1955016785) ^ (1156541312 % 318561886);
        int i10 = (((((~12895151) & 1277237303) | 185162640) + ((12895151 & 1411547303) | 306429832)) - 1475739783) ^ (1498617647 % 669908538);
        int i11 = (((((~1566288819) & 1018167620) | 793479703) + ((1566288819 & 284165456) | 1648575546)) - (-1895196318)) ^ (846942590 % 524688209);
        int i12 = (((((~1540846267) & 571107379) | 1484708373) + ((1540846267 & 709108258) | 1568035525)) - (-834164565)) ^ (2037335344 % 1874960596);
        VqSO4Lt = new z1((((((~1245644428) & 268473430) | 2019232319) + ((1245644428 & 2266696) | 1693582250)) - (-827594116)) ^ (1308581515 % 354367395));
        K9OlLG = new z1((((((~464837581) & 1181588952) | 603091067) + ((464837581 & 1544523140) | 967967255)) - (-2124025763)) ^ (1295815494 % 753959819));
        wZgCypW = new z1(i12);
        LyrUgTu = new z1(i3);
        yzolvGg = new z1(i4);
        ETXmI = new z1(i5);
        QVd7WzeM = new z1(i2);
        AAWjF6fH = new z1(i6);
        ADIKda = new z1(i7);
        pCMOplmOO = new z1(Ads_i8);
        HFMOOd6dn = new z1(i);
        UgSSdblux = new z1(UI_i9);
        l844Z = new z1(i10);
        ul9uLJUM = new z1(i11);
        ezDzCv6 = new z1(1);
        whjgU = new z1(0);
    }

    public /* synthetic */ z1(int i) {
        this.f6rOkeW = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        m1 m1Var;
        w2 w2Var;
        int i = 0;
        try {
            try {
                try {
                    try {
                        try {
                            switch (this.f6rOkeW) {
                                case 0:
                                    return ((s2) obj).f6rOkeW();
                                case 1:
                                    try {
                                        bz8BEpgZV bz8bepgzv = ((s2) obj).f6rOkeW;
                                        long yzolvGg2 = bz8bepgzv.l844Z().yzolvGg();
                                        w2 l844Z2 = bz8bepgzv.l844Z();
                                        List wZgCypW2 = l844Z2.wZgCypW();
                                        if (yzolvGg2 < 0) {
                                            yzolvGg2 += ((ArrayList) wZgCypW2).size();
                                        }
                                        if (yzolvGg2 >= 0) {
                                            ArrayList arrayList = (ArrayList) wZgCypW2;
                                            if (yzolvGg2 < arrayList.size()) {
                                                arrayList.remove((int) yzolvGg2);
                                                bz8bepgzv.ul9uLJUM(l844Z2);
                                                return Optional.empty();
                                            }
                                        }
                                        throw new v2();
                                    } catch (v2 unused) {
                                        m1Var = m1.NypfFTf;
                                        break;
                                    }
                                case 2:
                                    s2 s2Var = (s2) obj;
                                    bz8BEpgZV bz8bepgzv2 = s2Var.f6rOkeW;
                                    w2 l844Z3 = bz8bepgzv2.l844Z();
                                    b2 LyrUgTu2 = bz8bepgzv2.l844Z().LyrUgTu();
                                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                    l844Z3.QVd7WzeM(byteArrayOutputStream);
                                    s2Var.f6rOkeW.ul9uLJUM(w2.ul9uLJUM(LyrUgTu2.ul9uLJUM(b2.l844Z(byteArrayOutputStream.toByteArray()))));
                                    return Optional.empty();
                                case 3:
                                    s2 s2Var2 = (s2) obj;
                                    bz8BEpgZV bz8bepgzv3 = s2Var2.f6rOkeW;
                                    w2 l844Z4 = bz8bepgzv3.l844Z();
                                    b2 LyrUgTu3 = bz8bepgzv3.l844Z().LyrUgTu();
                                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                                    Graphics_gYOzq72AO.wDcZsq(l844Z4.yzolvGg(), new gUgBW1mY(19, byteArrayOutputStream2), false);
                                    s2Var2.f6rOkeW.ul9uLJUM(w2.ul9uLJUM(LyrUgTu3.ul9uLJUM(b2.l844Z(byteArrayOutputStream2.toByteArray()))));
                                    return Optional.empty();
                                case 4:
                                    s2 s2Var3 = (s2) obj;
                                    kYvkGUN kyvkgun = s2Var3.ezDzCv6;
                                    bz8BEpgZV bz8bepgzv4 = s2Var3.f6rOkeW;
                                    bz8bepgzv4.f6rOkeW.set(bz8bepgzv4.ezDzCv6(-(s2Var3.whjgU.O6GpiiET().whjgU + kyvkgun.LyrUgTu())), bz8bepgzv4.l844Z());
                                    return Optional.empty();
                                case 5:
                                    bz8BEpgZV bz8bepgzv5 = ((s2) obj).f6rOkeW;
                                    bz8bepgzv5.ul9uLJUM(w2.whjgU(bz8bepgzv5.l844Z().yzolvGg() << ((int) bz8bepgzv5.l844Z().yzolvGg())));
                                    return Optional.empty();
                                case 6:
                                    bz8BEpgZV bz8bepgzv6 = ((s2) obj).f6rOkeW;
                                    bz8bepgzv6.ul9uLJUM(w2.whjgU(bz8bepgzv6.l844Z().yzolvGg() >>> ((int) bz8bepgzv6.l844Z().yzolvGg())));
                                    return Optional.empty();
                                case 7:
                                    bz8BEpgZV bz8bepgzv7 = ((s2) obj).f6rOkeW;
                                    bz8bepgzv7.ul9uLJUM(w2.ezDzCv6(bz8bepgzv7.l844Z().VqSO4Lt() - bz8bepgzv7.l844Z().VqSO4Lt()));
                                    return Optional.empty();
                                case 8:
                                    bz8BEpgZV bz8bepgzv8 = ((s2) obj).f6rOkeW;
                                    bz8bepgzv8.ul9uLJUM(w2.whjgU(bz8bepgzv8.l844Z().yzolvGg() - bz8bepgzv8.l844Z().yzolvGg()));
                                    return Optional.empty();
                                case 9:
                                    s2 s2Var4 = (s2) obj;
                                    bz8BEpgZV bz8bepgzv9 = s2Var4.f6rOkeW;
                                    long yzolvGg3 = bz8bepgzv9.l844Z().yzolvGg();
                                    w2 l844Z5 = bz8bepgzv9.l844Z();
                                    bz8BEpgZV bz8bepgzv10 = s2Var4.f6rOkeW;
                                    w2 UgSSdblux2 = bz8bepgzv10.UgSSdblux(yzolvGg3);
                                    bz8bepgzv10.f6rOkeW.set(bz8bepgzv10.ezDzCv6(yzolvGg3), l844Z5);
                                    bz8bepgzv10.ul9uLJUM(UgSSdblux2);
                                    return Optional.empty();
                                case 10:
                                    s2 s2Var5 = (s2) obj;
                                    bz8BEpgZV bz8bepgzv11 = s2Var5.f6rOkeW;
                                    long yzolvGg4 = s2Var5.whjgU.O6GpiiET().whjgU + bz8bepgzv11.l844Z().yzolvGg();
                                    w2 l844Z6 = bz8bepgzv11.l844Z();
                                    bz8BEpgZV bz8bepgzv12 = s2Var5.f6rOkeW;
                                    long j = -yzolvGg4;
                                    w2 UgSSdblux3 = bz8bepgzv12.UgSSdblux(j);
                                    bz8bepgzv12.f6rOkeW.set(bz8bepgzv12.ezDzCv6(j), l844Z6);
                                    bz8bepgzv12.ul9uLJUM(UgSSdblux3);
                                    return Optional.empty();
                                case 11:
                                    s2 s2Var6 = (s2) obj;
                                    kYvkGUN kyvkgun2 = s2Var6.ezDzCv6;
                                    bz8BEpgZV bz8bepgzv13 = s2Var6.f6rOkeW;
                                    long LyrUgTu4 = s2Var6.whjgU.O6GpiiET().whjgU + kyvkgun2.LyrUgTu();
                                    w2 l844Z7 = bz8bepgzv13.l844Z();
                                    long j2 = -LyrUgTu4;
                                    w2 UgSSdblux4 = bz8bepgzv13.UgSSdblux(j2);
                                    bz8bepgzv13.f6rOkeW.set(bz8bepgzv13.ezDzCv6(j2), l844Z7);
                                    bz8bepgzv13.ul9uLJUM(UgSSdblux4);
                                    return Optional.empty();
                                case 12:
                                    s2 s2Var7 = (s2) obj;
                                    long yzolvGg5 = s2Var7.f6rOkeW.l844Z().yzolvGg();
                                    try {
                                        bz8BEpgZV bz8bepgzv14 = s2Var7.f6rOkeW;
                                        if (yzolvGg5 == 0) {
                                            w2Var = bz8bepgzv14.l844Z();
                                        } else {
                                            bz8bepgzv14.whjgU--;
                                            w2Var = (w2) bz8bepgzv14.f6rOkeW.remove(bz8bepgzv14.ezDzCv6(yzolvGg5));
                                        }
                                        bz8bepgzv14.ul9uLJUM(w2Var);
                                        return Optional.empty();
                                    } catch (k2 unused2) {
                                        m1Var = m1.K9OlLG;
                                        break;
                                    }
                                case 13:
                                    s2 s2Var8 = (s2) obj;
                                    try {
                                        bz8BEpgZV bz8bepgzv15 = s2Var8.f6rOkeW;
                                        long yzolvGg6 = bz8bepgzv15.l844Z().yzolvGg();
                                        long yzolvGg7 = bz8bepgzv15.l844Z().yzolvGg();
                                        UI_ld9AgrP2i ld9agrp2i = s2Var8.whjgU;
                                        kYvkGUN kyvkgun3 = s2Var8.ezDzCv6;
                                        ld9agrp2i.VqSO4Lt(kyvkgun3.ADIKda(), yzolvGg7, ld9agrp2i.O6GpiiET().whjgU);
                                        kyvkgun3.HFMOOd6dn(yzolvGg6);
                                        return Optional.empty();
                                    } catch (e2 | f2 unused3) {
                                        m1Var = m1.efpUr;
                                        break;
                                    } catch (i2 unused4) {
                                        m1Var = m1.BeCsUfuE;
                                        break;
                                    } catch (j2 unused5) {
                                        m1Var = m1.rDKpR1;
                                        break;
                                    }
                                case 14:
                                    s2 s2Var9 = (s2) obj;
                                    try {
                                        s2Var9.f6rOkeW.ul9uLJUM(w2.HFMOOd6dn(s2Var9.f6rOkeW.l844Z().ETXmI()));
                                        return Optional.empty();
                                    } catch (u2 unused6) {
                                        m1Var = m1.u7AVZt5;
                                        break;
                                    }
                                default:
                                    try {
                                        bz8BEpgZV bz8bepgzv16 = ((s2) obj).f6rOkeW;
                                        ArrayList arrayList2 = (ArrayList) bz8bepgzv16.l844Z().wZgCypW();
                                        int size = arrayList2.size();
                                        while (i < size) {
                                            Object obj2 = arrayList2.get(i);
                                            i++;
                                            bz8bepgzv16.ul9uLJUM((w2) obj2);
                                        }
                                        return Optional.empty();
                                    } catch (l2 unused7) {
                                        m1Var = m1.AAWjF6fH;
                                        break;
                                    }
                            }
                        } catch (j2 | k2 unused8) {
                            m1Var = m1.lfEweIeJ;
                        }
                    } catch (k2 unused9) {
                        m1Var = m1.VqSO4Lt;
                    }
                } catch (l2 e) {
                    e = e;
                    throw new AssertionError(a2.f6rOkeW("CEiv6BFfPnitUE+D"), e);
                }
            } catch (d2 | f2 | u2 unused10) {
                m1Var = m1.j8bBm6Bc;
            }
        } catch (IOException e2) {
            e = e2;
            throw new AssertionError(a2.f6rOkeW("CEiv6BFfPnitUE+D"), e);
        } catch (u2 unused11) {
            m1Var = m1.rGxYDgGQl;
        }
        return Optional.Ads_of(m1Var);
    }
}
