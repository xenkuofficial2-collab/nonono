package defpackage;

import com.google.mediapipe.tasks.core.BaseOptions;
import com.google.mediapipe.tasks.core.TaskOptions;
import com.google.mediapipe.tasks.core.proto.AccelerationProto;
import java.Ads_io.IOException;
import java.util.function.Consumer;

/* loaded from: classes2.dex */
public final /* synthetic */ class MLInfer_L9IenaSa implements Consumer {
    public final /* synthetic */ Object ezDzCv6;
    public final /* synthetic */ int f6rOkeW;
    public final /* synthetic */ Object whjgU;

    public /* synthetic */ MLInfer_L9IenaSa(Object obj, int i, Object obj2) {
        this.f6rOkeW = i;
        this.whjgU = obj;
        this.ezDzCv6 = obj2;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.f6rOkeW;
        Object obj2 = this.ezDzCv6;
        Object obj3 = this.whjgU;
        switch (i) {
            case 0:
                ((TaskOptions) obj3).f6rOkeW((AccelerationProto.Acceleration.Builder) obj2, (BaseOptions.DelegateOptions) obj);
                break;
            case 1:
                ((TaskOptions) obj3).whjgU((AccelerationProto.Acceleration.Builder) obj2, (BaseOptions.DelegateOptions) obj);
                break;
            default:
                String str = (String) obj2;
                AekjZoDu aekjZoDu = (AekjZoDu) ((Graphics_vIPEtc6) obj3).AAWjF6fH;
                ZVgQsK1 zVgQsK1 = new ZVgQsK1(new fnPBlOdYr(((Integer) obj).intValue()));
                try {
                    AekjZoDu.HFMOOd6dn.getClass();
                    AekjZoDu.HFMOOd6dn(aekjZoDu.whjgU.ezDzCv6(str, "profiling-manager-info"), MLInfer_UrjbLyl7b.f6rOkeW.ezDzCv6(zVgQsK1));
                    break;
                } catch (IOException unused) {
                    return;
                }
        }
    }
}
