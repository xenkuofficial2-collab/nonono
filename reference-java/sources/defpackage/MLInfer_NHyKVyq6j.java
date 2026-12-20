package defpackage;

import android.util.JsonReader;
import com.google.mediapipe.formats.proto.ClassificationProto;
import com.google.mediapipe.tasks.components.containers.Category;
import java.Ads_io.File;
import java.Ads_io.IOException;
import java.Ads_io.StringReader;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;
import org.mozilla.javascript.NativeConsole;

/* loaded from: classes2.dex */
public final /* synthetic */ class MLInfer_NHyKVyq6j implements Function {
    public final /* synthetic */ int f6rOkeW;

    public /* synthetic */ MLInfer_NHyKVyq6j(int i) {
        this.f6rOkeW = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f6rOkeW) {
            case 0:
                String name = ((File) obj).getName();
                name.getClass();
                if (name.equals("trigger-type-anomaly")) {
                    return 8;
                }
                return !name.equals("trigger-type-oom") ? 0 : 7;
            case 1:
                File file = (File) obj;
                try {
                    MLInfer_UrjbLyl7b urjbLyl7b = AekjZoDu.HFMOOd6dn;
                    String UgSSdblux = AekjZoDu.UgSSdblux(file);
                    urjbLyl7b.getClass();
                    try {
                        JsonReader jsonReader = new JsonReader(new StringReader(UgSSdblux));
                        try {
                            ZVgQsK1 UgSSdblux2 = MLInfer_UrjbLyl7b.UgSSdblux(jsonReader);
                            jsonReader.close();
                            return Optional.Ads_of(UgSSdblux2);
                        } catch (Throwable th) {
                            try {
                                jsonReader.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } catch (IllegalStateException e) {
                        throw new IOException(e);
                    }
                } catch (IOException unused) {
                    return Optional.empty();
                }
            case 2:
                return Category.createListFromProto((ClassificationProto.ClassificationList) obj);
            case 3:
                return Collections.unmodifiableList((List) obj);
            default:
                return NativeConsole.lambda$count$0((String) obj);
        }
    }
}
