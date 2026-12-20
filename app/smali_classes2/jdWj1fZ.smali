.class public abstract LjdWj1fZ;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final f6rOkeW:Ljava/util/Map;


# direct methods
.method static constructor <clinit>()V
    .locals 22

    new-instance v1, LDataModel_yluye;

    const-string v0, "dark"

    const-string v2, "Gelapkan"

    invoke-direct {v1, v0, v2}, LDataModel_yluye;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v2, LDataModel_yluye;

    const-string v0, "mul "

    const-string v3, "Multiply"

    invoke-direct {v2, v0, v3}, LDataModel_yluye;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v3, LDataModel_yluye;

    const-string v0, "idiv"

    const-string v4, "Color Burn"

    invoke-direct {v3, v0, v4}, LDataModel_yluye;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v4, LDataModel_yluye;

    const-string v0, "lbrn"

    const-string v5, "Linear Burn"

    invoke-direct {v4, v0, v5}, LDataModel_yluye;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v5, LDataModel_yluye;

    const-string v0, "lite"

    const-string v6, "Terangkan"

    invoke-direct {v5, v0, v6}, LDataModel_yluye;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v6, LDataModel_yluye;

    const-string v0, "scrn"

    const-string v7, "Screen"

    invoke-direct {v6, v0, v7}, LDataModel_yluye;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v7, LDataModel_yluye;

    const-string v0, "div "

    const-string v8, "Color Dodge"

    invoke-direct {v7, v0, v8}, LDataModel_yluye;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v8, LDataModel_yluye;

    const-string v0, "lddg"

    const-string v9, "Linear Dodge"

    invoke-direct {v8, v0, v9}, LDataModel_yluye;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v9, LDataModel_yluye;

    const-string v0, "over"

    const-string v10, "Overlay"

    invoke-direct {v9, v0, v10}, LDataModel_yluye;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v10, LDataModel_yluye;

    const-string v0, "sLit"

    const-string v11, "Soft Light"

    invoke-direct {v10, v0, v11}, LDataModel_yluye;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v11, LDataModel_yluye;

    const-string v0, "hLit"

    const-string v12, "Hard Light"

    invoke-direct {v11, v0, v12}, LDataModel_yluye;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v12, LDataModel_yluye;

    const-string v0, "vLit"

    const-string v13, "Vivid Light"

    invoke-direct {v12, v0, v13}, LDataModel_yluye;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v13, LDataModel_yluye;

    const-string v0, "diff"

    const-string v14, "Difference"

    invoke-direct {v13, v0, v14}, LDataModel_yluye;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v14, LDataModel_yluye;

    const-string v0, "smud"

    const-string v15, "Exclusion"

    invoke-direct {v14, v0, v15}, LDataModel_yluye;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v15, LDataModel_yluye;

    const-string v0, "fsub"

    move-object/from16 v16, v1

    const-string v1, "Subtract"

    invoke-direct {v15, v0, v1}, LDataModel_yluye;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v0, LDataModel_yluye;

    const-string v1, "fdiv"

    move-object/from16 v17, v2

    const-string v2, "Divide"

    invoke-direct {v0, v1, v2}, LDataModel_yluye;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v1, LDataModel_yluye;

    const-string v2, "hue "

    move-object/from16 v18, v0

    const-string v0, "Hue"

    invoke-direct {v1, v2, v0}, LDataModel_yluye;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v0, LDataModel_yluye;

    const-string v2, "sat "

    move-object/from16 v19, v1

    const-string v1, "Saturation"

    invoke-direct {v0, v2, v1}, LDataModel_yluye;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v1, LDataModel_yluye;

    const-string v2, "colr"

    move-object/from16 v20, v0

    const-string v0, "Color"

    invoke-direct {v1, v2, v0}, LDataModel_yluye;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v0, LDataModel_yluye;

    const-string v2, "lum "

    move-object/from16 v21, v1

    const-string v1, "Luminosity"

    invoke-direct {v0, v2, v1}, LDataModel_yluye;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    move-object/from16 v1, v16

    move-object/from16 v2, v17

    move-object/from16 v16, v18

    move-object/from16 v17, v19

    move-object/from16 v18, v20

    move-object/from16 v19, v21

    move-object/from16 v20, v0

    filled-new-array/range {v1 .. v20}, [LDataModel_yluye;

    move-result-object v0

    invoke-static {v0}, LP70L5;->VIhQS3([LDataModel_yluye;)Ljava/util/Map;

    move-result-object v0

    sput-object v0, LjdWj1fZ;->f6rOkeW:Ljava/util/Map;

    return-void
.end method
