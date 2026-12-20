package com.google.mediapipe.tasks.components.processors;

import com.google.mediapipe.tasks.components.processors.AutoValue_ClassifierOptions;
import com.google.mediapipe.tasks.components.processors.proto.ClassifierOptionsProto;
import defpackage.hLre3N;
import defpackage.oNxkw;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/* loaded from: classes2.dex */
public abstract class ClassifierOptions {

    public static abstract class Builder {
        public abstract ClassifierOptions autoBuild();

        public final ClassifierOptions build() {
            ClassifierOptions autoBuild = autoBuild();
            if (!autoBuild.maxResults().isPresent() || autoBuild.maxResults().get().intValue() > 0) {
                return autoBuild;
            }
            hLre3N.wZgCypW("If specified, maxResults must be > 0");
            return null;
        }

        public abstract Builder setCategoryAllowlist(List<String> list);

        public abstract Builder setCategoryDenylist(List<String> list);

        public abstract Builder setDisplayNamesLocale(String str);

        public abstract Builder setMaxResults(Integer num);

        public abstract Builder setScoreThreshold(Float f);
    }

    public static Builder builder() {
        AutoValue_ClassifierOptions.Builder builder = new AutoValue_ClassifierOptions.Builder();
        List<String> list = Collections.EMPTY_LIST;
        return builder.setCategoryAllowlist(list).setCategoryDenylist(list);
    }

    public abstract List<String> categoryAllowlist();

    public abstract List<String> categoryDenylist();

    public ClassifierOptionsProto.ClassifierOptions convertToProto() {
        ClassifierOptionsProto.ClassifierOptions.Builder newBuilder = ClassifierOptionsProto.ClassifierOptions.newBuilder();
        Optional<String> displayNamesLocale = displayNamesLocale();
        Objects.requireNonNull(newBuilder);
        displayNamesLocale.ifPresent(new oNxkw(newBuilder, 0));
        maxResults().ifPresent(new oNxkw(newBuilder, 1));
        scoreThreshold().ifPresent(new oNxkw(newBuilder, 2));
        if (!categoryAllowlist().isEmpty()) {
            newBuilder.addAllCategoryAllowlist(categoryAllowlist());
        }
        if (!categoryDenylist().isEmpty()) {
            newBuilder.addAllCategoryDenylist(categoryDenylist());
        }
        return (ClassifierOptionsProto.ClassifierOptions) newBuilder.build();
    }

    public abstract Optional<String> displayNamesLocale();

    public abstract Optional<Integer> maxResults();

    public abstract Optional<Float> scoreThreshold();
}
