.class public final synthetic LPoseTrack_amMAnk;
.super LigZqu;
.source "SourceFile"

# interfaces
.implements LdLG4I;


# instance fields
.field public final synthetic O6GpiiET:LbcOBOeMNL;

.field public final synthetic VqSO4Lt:LbcOBOeMNL;

.field public final synthetic qLct9R1Ik:LbcOBOeMNL;

.field public final synthetic rGxYDgGQl:LbcOBOeMNL;

.field public final synthetic rj2oTU:LbcOBOeMNL;


# direct methods
.method public constructor <init>(LbcOBOeMNL;LbcOBOeMNL;LbcOBOeMNL;LbcOBOeMNL;LbcOBOeMNL;)V
    .locals 0

    iput-object p1, p0, LPoseTrack_amMAnk;->VqSO4Lt:LbcOBOeMNL;

    iput-object p2, p0, LPoseTrack_amMAnk;->qLct9R1Ik:LbcOBOeMNL;

    iput-object p3, p0, LPoseTrack_amMAnk;->rj2oTU:LbcOBOeMNL;

    iput-object p4, p0, LPoseTrack_amMAnk;->rGxYDgGQl:LbcOBOeMNL;

    iput-object p5, p0, LPoseTrack_amMAnk;->O6GpiiET:LbcOBOeMNL;

    const-string p4, "TransformOverlay_P0hEKwE$screenPoints(Landroidx/compose/runtime/State;Landroidx/compose/runtime/State;Landroidx/compose/runtime/State;Landroidx/compose/runtime/State;Landroidx/compose/runtime/State;J)Ljava/util/Map;"

    const/4 p5, 0x0

    const/4 p1, 0x1

    const-class p2, LEffectDef_VVuLd;

    const-string p3, "screenPoints"

    invoke-direct/range {p0 .. p5}, LigZqu;-><init>(ILjava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    check-cast p1, LgGXc3OEx;

    iget-wide v5, p1, LgGXc3OEx;->f6rOkeW:J

    iget-object v3, p0, LPoseTrack_amMAnk;->rGxYDgGQl:LbcOBOeMNL;

    iget-object v4, p0, LPoseTrack_amMAnk;->O6GpiiET:LbcOBOeMNL;

    iget-object v0, p0, LPoseTrack_amMAnk;->VqSO4Lt:LbcOBOeMNL;

    iget-object v1, p0, LPoseTrack_amMAnk;->qLct9R1Ik:LbcOBOeMNL;

    iget-object v2, p0, LPoseTrack_amMAnk;->rj2oTU:LbcOBOeMNL;

    invoke-static/range {v0 .. v6}, LPoseTrack_RG1xsfDXV;->HFMOOd6dn(LbcOBOeMNL;LbcOBOeMNL;LbcOBOeMNL;LbcOBOeMNL;LbcOBOeMNL;J)Ljava/util/LinkedHashMap;

    move-result-object p0

    return-object p0
.end method
