.class public abstract Lhao1Yv;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final f6rOkeW:Ljava/util/Map;


# direct methods
.method static constructor <clinit>()V
    .locals 12

    const/high16 v0, 0x3f000000    # 0.5f

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    sget-object v1, LEffectDef_uz;->pCMOplmOO:LUXKMcjV;

    const/high16 v2, 0x3f800000    # 1.0f

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    new-instance v3, LDataModel_yluye;

    invoke-direct {v3, v1, v2}, LDataModel_yluye;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v1, LEffectDef_uz;->LyrUgTu:LUXKMcjV;

    new-instance v4, LDataModel_yluye;

    invoke-direct {v4, v1, v2}, LDataModel_yluye;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v1, LEffectDef_uz;->yzolvGg:LUXKMcjV;

    new-instance v5, LDataModel_yluye;

    invoke-direct {v5, v1, v2}, LDataModel_yluye;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v1, LEffectDef_uz;->HFMOOd6dn:LUXKMcjV;

    const v2, 0x3c23d70a    # 0.01f

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    new-instance v6, LDataModel_yluye;

    invoke-direct {v6, v1, v2}, LDataModel_yluye;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v1, LEffectDef_uz;->wZgCypW:LUXKMcjV;

    new-instance v7, LDataModel_yluye;

    invoke-direct {v7, v1, v0}, LDataModel_yluye;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v1, LEffectDef_uz;->QVd7WzeM:LUXKMcjV;

    new-instance v8, LDataModel_yluye;

    invoke-direct {v8, v1, v0}, LDataModel_yluye;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v1, LEffectDef_uz;->ETXmI:LUXKMcjV;

    new-instance v9, LDataModel_yluye;

    invoke-direct {v9, v1, v0}, LDataModel_yluye;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v0, LEffectDef_uz;->ADIKda:LUXKMcjV;

    const v1, 0x3dcccccd    # 0.1f

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    new-instance v10, LDataModel_yluye;

    invoke-direct {v10, v0, v1}, LDataModel_yluye;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v0, LEffectDef_uz;->AAWjF6fH:LUXKMcjV;

    new-instance v11, LDataModel_yluye;

    invoke-direct {v11, v0, v1}, LDataModel_yluye;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array/range {v3 .. v11}, [LDataModel_yluye;

    move-result-object v0

    invoke-static {v0}, LP70L5;->VIhQS3([LDataModel_yluye;)Ljava/util/Map;

    move-result-object v0

    sput-object v0, Lhao1Yv;->f6rOkeW:Ljava/util/Map;

    return-void
.end method
