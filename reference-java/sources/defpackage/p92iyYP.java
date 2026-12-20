package defpackage;

import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final /* synthetic */ class p92iyYP implements OeH2scV0n {
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ p92iyYP(int i) {
        this.ADIKda = i;
    }

    @Override // defpackage.OeH2scV0n
    public final Object f6rOkeW() {
        int i = this.ADIKda;
        int i2 = 10;
        int i3 = 5;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        switch (i) {
            case 0:
                return GLRender_Nah0nt.HFMOOd6dn("Preset", new eLrpWci2(7));
            case 1:
                return GLRender_Nah0nt.HFMOOd6dn("PresetImport", new eLrpWci2(13));
            case 2:
                return GLRender_Nah0nt.HFMOOd6dn("PresetShare", new eLrpWci2(i3));
            case 3:
                return GLRender_Nah0nt.HFMOOd6dn("PresetFile", new eLrpWci2(i2));
            case 4:
                return GLRender_Nah0nt.HFMOOd6dn("PresetWarning", new eLrpWci2(12));
            case 6:
                Map map = GLRender_lIOc7qPJY.f6rOkeW;
            case 5:
                return rHta768t;
            case 7:
                Map map2 = GLRender_lIOc7qPJY.f6rOkeW;
                return rHta768t;
            case 8:
                Map map3 = GLRender_lIOc7qPJY.f6rOkeW;
                return rHta768t;
            case 9:
                GLRender_lIOc7qPJY.JDp16.getClass();
                return GLRender_eiF65DCY.ezDzCv6();
            case 10:
                JEwy4wf6 jEwy4wf6 = JEwy4wf6.f6rOkeW;
                JEwy4wf6.UgSSdblux.ADIKda(null);
                return rHta768t;
            case 11:
                if (!((Collection) JEwy4wf6.whjgU.getValue()).isEmpty()) {
                    bW8tfPp bw8tfpp = JEwy4wf6.UgSSdblux;
                    bw8tfpp.getClass();
                    bw8tfpp.AAWjF6fH(null, mJnreU.AAWjF6fH);
                }
                return rHta768t;
            case 12:
                JEwy4wf6 jEwy4wf62 = JEwy4wf6.f6rOkeW;
                JEwy4wf6.UgSSdblux.ADIKda(null);
                return rHta768t;
            case 13:
                return EffectDef_yk.UhKhm3qDn();
            case 14:
                return GLRender_Nah0nt.HFMOOd6dn("ClipCopy", new ToI0c9rWw(2));
            case 15:
                return GLRender_Nah0nt.HFMOOd6dn("PartBlending", new lAMYYDs(19));
            case 16:
                return GLRender_Nah0nt.HFMOOd6dn("PartMasks", new lAMYYDs(24));
            case 17:
                return GLRender_Nah0nt.HFMOOd6dn("PartTextStyle", new lAMYYDs(29));
            case 18:
                return GLRender_Nah0nt.HFMOOd6dn("PartKeyframes", new ToI0c9rWw(0));
            case 19:
                return GLRender_Nah0nt.HFMOOd6dn("ClipPaste", new lAMYYDs(15));
            case 20:
                return GLRender_Nah0nt.HFMOOd6dn("ClipProperties", new lAMYYDs(27));
            case 21:
                return GLRender_Nah0nt.HFMOOd6dn("ClipDuplicate", new lAMYYDs(i2));
            case 22:
                return GLRender_Nah0nt.HFMOOd6dn("PartPosition", new lAMYYDs(11));
            case 23:
                return GLRender_Nah0nt.HFMOOd6dn("PartScale", new ToI0c9rWw(i3));
            case 24:
                return GLRender_Nah0nt.HFMOOd6dn("PartRotation", new lAMYYDs(22));
            case 25:
                return GLRender_Nah0nt.HFMOOd6dn("PartAnchor", new lAMYYDs(23));
            case 26:
                return GLRender_Nah0nt.HFMOOd6dn("PartOpacity", new lAMYYDs(25));
            case 27:
                return GLRender_Nah0nt.HFMOOd6dn("PartEffects", new lAMYYDs(14));
            case 28:
                List list = PoseTrack_Q0RgxZDQx.f6rOkeW;
                return rHta768t;
            default:
                try {
                    return KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.getDecoder().decode("MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEA0PpabpfK6JPr8na1P/ECmqNNfjgGKOZEXp+LOPNdoKTc2OKc0yRZe9tC5+wGO83bbsthzFEjX5rEgpzcOq9H2dxrpWnuRnEDi+OsKhxV67z23OCxE+kRT/05fEuxdwmbESj+ElGmwUxv3Lw2RX1Clixdlj5o3pfMETbphuqAtsIakQKEQm1v1AjZT3FTHSKD1Qun/l24XrJVo4tiSF8ESBWKGW6txQ9yTCcsnKUho68YsDPTQv3tEBlSf95b20kPpJIncQcJOrY4HMU4JpOpeRmmkWNVIAuLEVwhRZAO2mBYu98WxEw1oUzHfPyXUqownfYqL3FdOXc6SXcNtP0k+wIDAQAB")));
                } catch (IllegalArgumentException | GeneralSecurityException unused) {
                    return null;
                }
        }
    }
}
