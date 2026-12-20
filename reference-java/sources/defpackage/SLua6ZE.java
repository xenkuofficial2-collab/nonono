package defpackage;

import java.Ads_io.FileOutputStream;
import java.util.Map;

/* loaded from: classes.dex */
public final /* synthetic */ class SLua6ZE extends igZqu implements dLG4I {
    public final /* synthetic */ int VqSO4Lt;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public SLua6ZE(GLRender_MQETX mqetx, int i) {
        super(1, mqetx, GLRender_MQETX.class, "uniform", "uniform(Ljava/lang/String;)I", 0, 0);
        this.VqSO4Lt = i;
        switch (i) {
            case 13:
                super(1, mqetx, GLRender_MQETX.class, "uniform", "uniform(Ljava/lang/String;)I", 0, 0);
                break;
            case 14:
                super(1, mqetx, GLRender_MQETX.class, "uniform", "uniform(Ljava/lang/String;)I", 0, 0);
                break;
            default:
                break;
        }
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        Object[] objArr;
        Object[] objArr2;
        int i;
        int i2 = this.VqSO4Lt;
        float f = TimelineKeyframeEngine.ezDzCv6;
        int i3 = 0;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Object obj2 = this.AAWjF6fH;
        switch (i2) {
            case 0:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                PoseTrack_uuDgVx uudgvx = (PoseTrack_uuDgVx) obj2;
                Jj0Ta0fwS jj0Ta0fwS = uudgvx.jFnKp;
                if (booleanValue) {
                    uudgvx.VlVBNV4cW();
                } else {
                    if (uudgvx.u7AVZt5 != null) {
                        Object[] objArr3 = jj0Ta0fwS.ezDzCv6;
                        long[] jArr = jj0Ta0fwS.f6rOkeW;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i4 = 0;
                            while (true) {
                                long j = jArr[i4];
                                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i5 = 8;
                                    int i6 = 8 - ((~(i4 - length)) >>> 31);
                                    int i7 = 0;
                                    while (i7 < i6) {
                                        if ((255 & j) < 128) {
                                            i = i5;
                                            objArr2 = objArr3;
                                            EffectDef_kpF3wsvz.udFZ2CUi(uudgvx.Wfzx5PyIL(), null, null, new izqyVazTG(uudgvx, (Vn6PGL) objArr3[(i4 << 3) + i7], null, i3), 3);
                                        } else {
                                            objArr2 = objArr3;
                                            i = i5;
                                        }
                                        j >>= i;
                                        i7++;
                                        i5 = i;
                                        objArr3 = objArr2;
                                    }
                                    objArr = objArr3;
                                    if (i6 != i5) {
                                    }
                                } else {
                                    objArr = objArr3;
                                }
                                if (i4 != length) {
                                    i4++;
                                    objArr3 = objArr;
                                }
                            }
                        }
                    }
                    jj0Ta0fwS.f6rOkeW();
                    uudgvx.ChGta();
                }
                return rHta768t;
            case 1:
                Map map = (Map) obj;
                map.getClass();
                ((dMZg2EAq) obj2).getClass();
                Float f2 = (Float) map.get("startHz");
                float floatValue = f2 != null ? f2.floatValue() : 20.0f;
                Float f3 = (Float) map.get("endHz");
                float floatValue2 = f3 != null ? f3.floatValue() : 2000.0f;
                Float f4 = (Float) map.get("bands");
                int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk(ModelVideoImportPipeline.JYycKj(f4 != null ? f4.floatValue() : 64.0f), 1, 256);
                Float f5 = (Float) map.get("durationMs");
                float floatValue3 = f5 != null ? f5.floatValue() : 90.0f;
                Float f6 = (Float) map.get("offsetMs");
                if (f6 != null) {
                    f = f6.floatValue();
                }
                return new fMqRtYF0(floatValue, floatValue2, floatValue3, f, Nz1TwXGk);
            case 2:
                Map map2 = (Map) obj;
                map2.getClass();
                ((zL6kD) obj2).getClass();
                TOx3m l844Z = zL6kD.l844Z("master", map2);
                TOx3m l844Z2 = zL6kD.l844Z("red", map2);
                TOx3m l844Z3 = zL6kD.l844Z("green", map2);
                TOx3m l844Z4 = zL6kD.l844Z("blue", map2);
                byte[] bArr = new byte[1024];
                while (i3 < 256) {
                    float f6rOkeW = l844Z.f6rOkeW(i3 / 255.0f);
                    int Ads_i8 = i3 * 4;
                    bArr[Ads_i8] = (byte) Math.round(EffectDef_p54LN8d.j8bBm6Bc(l844Z2.f6rOkeW(f6rOkeW), TimelineKeyframeEngine.ezDzCv6, 1.0f) * 255.0f);
                    bArr[Ads_i8 + 1] = (byte) Math.round(EffectDef_p54LN8d.j8bBm6Bc(l844Z3.f6rOkeW(f6rOkeW), TimelineKeyframeEngine.ezDzCv6, 1.0f) * 255.0f);
                    bArr[Ads_i8 + 2] = (byte) Math.round(EffectDef_p54LN8d.j8bBm6Bc(l844Z4.f6rOkeW(f6rOkeW), TimelineKeyframeEngine.ezDzCv6, 1.0f) * 255.0f);
                    bArr[Ads_i8 + 3] = -1;
                    i3++;
                }
                return bArr;
            case 3:
                ((V7NJtcpjE) obj2).ezDzCv6(((GXIrryl0) obj).f6rOkeW);
                return rHta768t;
            case 4:
                String str = (String) obj;
                str.getClass();
                return ((clnTCv2M) obj2).hI510bb(str);
            case 5:
                return ((clnTCv2M) obj2).VnaAqpU(((Number) obj).intValue());
            case 6:
                return ((clnTCv2M) obj2).VnaAqpU(((Number) obj).intValue());
            case 7:
                ((V7NJtcpjE) obj2).ezDzCv6(((GXIrryl0) obj).f6rOkeW);
                return rHta768t;
            case 8:
                String str2 = (String) obj;
                str2.getClass();
                return ((clnTCv2M) obj2).hI510bb(str2);
            case 9:
                ((V7NJtcpjE) obj2).ezDzCv6(((GXIrryl0) obj).f6rOkeW);
                return rHta768t;
            case 10:
                ((V7NJtcpjE) obj2).ezDzCv6(((GXIrryl0) obj).f6rOkeW);
                return rHta768t;
            case 11:
                String str3 = (String) obj;
                str3.getClass();
                return ((clnTCv2M) obj2).hI510bb(str3);
            case 12:
                String str4 = (String) obj;
                str4.getClass();
                return Integer.valueOf(((GLRender_MQETX) obj2).f6rOkeW(str4));
            case 13:
                String str5 = (String) obj;
                str5.getClass();
                return Integer.valueOf(((GLRender_MQETX) obj2).f6rOkeW(str5));
            case 14:
                String str6 = (String) obj;
                str6.getClass();
                return Integer.valueOf(((GLRender_MQETX) obj2).f6rOkeW(str6));
            case 15:
                String str7 = (String) obj;
                str7.getClass();
                return ((clnTCv2M) obj2).hI510bb(str7);
            case 16:
                String str8 = (String) obj;
                str8.getClass();
                return ((clnTCv2M) obj2).hI510bb(str8);
            case 17:
                ((Dt3zE4z) obj2).qLct9R1Ik((Throwable) obj);
                return rHta768t;
            case 18:
                String str9 = (String) obj;
                str9.getClass();
                return ((clnTCv2M) obj2).hI510bb(str9);
            case 19:
                String str10 = (String) obj;
                str10.getClass();
                return ((clnTCv2M) obj2).hI510bb(str10);
            case 20:
                String str11 = (String) obj;
                str11.getClass();
                return ((clnTCv2M) obj2).hI510bb(str11);
            case 21:
                String str12 = (String) obj;
                str12.getClass();
                return ((clnTCv2M) obj2).hI510bb(str12);
            case 22:
                String str13 = (String) obj;
                str13.getClass();
                return ((clnTCv2M) obj2).hI510bb(str13);
            case 23:
                String str14 = (String) obj;
                str14.getClass();
                return ((clnTCv2M) obj2).hI510bb(str14);
            case 24:
                ((FileOutputStream) obj2).write((byte[]) obj);
                return rHta768t;
            case 25:
                ((FileOutputStream) obj2).write((byte[]) obj);
                return rHta768t;
            case 26:
                String str15 = (String) obj;
                str15.getClass();
                ((PoseTrack_enhMgvW) obj2).getClass();
                return PoseTrack_enhMgvW.UgSSdblux(str15);
            case 27:
                return Integer.valueOf(GLRender_q04aYW.f6rOkeW((GLRender_q04aYW) obj2, ((Number) obj).intValue()));
            case 28:
                String str16 = (String) obj;
                str16.getClass();
                ((PoseTrack_enhMgvW) obj2).getClass();
                return PoseTrack_enhMgvW.UgSSdblux(str16);
            default:
                return Integer.valueOf(GLRender_q04aYW.f6rOkeW((GLRender_q04aYW) obj2, ((Number) obj).intValue()));
        }
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ SLua6ZE(int i, Object obj, Class cls, String str, String str2, int i2, int i3, int i4) {
        super(i, obj, cls, str, str2, i2, i3);
        this.VqSO4Lt = i4;
    }
}
