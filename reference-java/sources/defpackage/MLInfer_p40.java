package defpackage;

import com.google.mediapipe.proto.CalculatorProto;
import com.google.mediapipe.proto.PacketGeneratorProto;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.UUID;

/* loaded from: classes2.dex */
public final class MLInfer_p40 implements pr1 {
    public final /* synthetic */ int f6rOkeW;

    public /* synthetic */ MLInfer_p40(int i) {
        this.f6rOkeW = i;
    }

    @Override // defpackage.tr1
    public final Object ul9uLJUM() {
        switch (this.f6rOkeW) {
            case 0:
                return "interstitial";
            case 1:
                return ka.AD_LOADER;
            case 2:
                return "native";
            case 3:
                return null;
            case 4:
                return new ih0();
            case 5:
            case 6:
            case 7:
                return null;
            case 8:
                return new e80();
            case 9:
                return new u80();
            case 10:
                return new a90();
            case 11:
                jq jqVar = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar);
                return new d90(jqVar);
            case 12:
                return new h90(11, 12, 1007);
            case 13:
                return new h90(19, 20, 1008);
            case 14:
                return new h90(13, 14, 1004);
            case 15:
                return new h90(CalculatorProto.CalculatorGraphConfig.OPTIONS_FIELD_NUMBER, 1002, PacketGeneratorProto.PacketGeneratorConfig.EXTERNAL_OUTPUT_FIELD_NUMBER);
            case 16:
                return new h90(15, 16, CalculatorProto.CalculatorGraphConfig.Node.EXTERNAL_INPUT_FIELD_NUMBER);
            case 17:
                return new h90(17, 18, 1006);
            case 18:
                return new ea0("ttc", wo0.SIGNALS);
            case 19:
                return new ea0("t_load_as", wo0.PRELOADED_LOADER);
            case 20:
                return new pa0();
            case 21:
                return new gb0();
            case 22:
                UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
                String uuid = UUID.randomUUID().toString();
                Graphics_ucfY3hUbt.lfEweIeJ(uuid);
                return uuid;
            case 23:
                return new td0();
            case 24:
                jq jqVar2 = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar2);
                return new yg0(jqVar2);
            case 25:
                return new jh0();
            case 26:
                return new ji0();
            case 27:
                jq jqVar3 = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar3);
                return new dj0(jqVar3, 0);
            case 28:
                Object arrayList = new ArrayList();
                qc qcVar = PoseTrack_tc.y8D34pUs;
                g5 g5Var = g5.l844Z;
                if (!((String) g5Var.ezDzCv6.f6rOkeW(qcVar)).isEmpty()) {
                    arrayList = Arrays.asList(((String) g5Var.ezDzCv6.f6rOkeW(qcVar)).split(","));
                }
                Graphics_ucfY3hUbt.lfEweIeJ(arrayList);
                return arrayList;
            default:
                jq jqVar4 = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar4);
                return new dj0(jqVar4, 1);
        }
    }
}
