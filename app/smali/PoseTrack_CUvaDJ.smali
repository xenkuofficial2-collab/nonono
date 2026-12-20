.class public final LPoseTrack_CUvaDJ;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/compose/ui/input/pointer/PointerInputEventHandler;


# instance fields
.field public final synthetic UgSSdblux:LDataModel_j7erPF;

.field public final synthetic ezDzCv6:LDataModel_j7erPF;

.field public final synthetic f6rOkeW:I

.field public final synthetic l844Z:LHZG6iE9;

.field public final synthetic ul9uLJUM:Ljava/util/List;

.field public final synthetic whjgU:LDataModel_rDGEZzxE;


# direct methods
.method public constructor <init>(ILDataModel_rDGEZzxE;LDataModel_j7erPF;Ljava/util/List;LHZG6iE9;LDataModel_j7erPF;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LPoseTrack_CUvaDJ;->f6rOkeW:I

    iput-object p2, p0, LPoseTrack_CUvaDJ;->whjgU:LDataModel_rDGEZzxE;

    iput-object p3, p0, LPoseTrack_CUvaDJ;->ezDzCv6:LDataModel_j7erPF;

    iput-object p4, p0, LPoseTrack_CUvaDJ;->ul9uLJUM:Ljava/util/List;

    iput-object p5, p0, LPoseTrack_CUvaDJ;->l844Z:LHZG6iE9;

    iput-object p6, p0, LPoseTrack_CUvaDJ;->UgSSdblux:LDataModel_j7erPF;

    return-void
.end method


# virtual methods
.method public final invoke(LXNqlM46;LSkjdi;)Ljava/lang/Object;
    .locals 10

    new-instance v1, LwN5Uvs;

    const/4 v0, 0x2

    iget v2, p0, LPoseTrack_CUvaDJ;->f6rOkeW:I

    iget-object v8, p0, LPoseTrack_CUvaDJ;->whjgU:LDataModel_rDGEZzxE;

    iget-object v6, p0, LPoseTrack_CUvaDJ;->ezDzCv6:LDataModel_j7erPF;

    invoke-direct {v1, v2, v8, v6, v0}, LwN5Uvs;-><init>(ILjava/lang/Object;LbcOBOeMNL;I)V

    new-instance v2, LEabKttjW;

    const/4 v0, 0x0

    invoke-direct {v2, v8, v6, v0}, LEabKttjW;-><init>(LDataModel_rDGEZzxE;LDataModel_j7erPF;I)V

    new-instance v0, LEabKttjW;

    const/4 v3, 0x1

    invoke-direct {v0, v8, v6, v3}, LEabKttjW;-><init>(LDataModel_rDGEZzxE;LDataModel_j7erPF;I)V

    new-instance v3, LPoseTrack_o4Evb;

    const/16 v9, 0xd

    iget-object v4, p0, LPoseTrack_CUvaDJ;->ul9uLJUM:Ljava/util/List;

    iget-object v5, p0, LPoseTrack_CUvaDJ;->l844Z:LHZG6iE9;

    iget-object v7, p0, LPoseTrack_CUvaDJ;->UgSSdblux:LDataModel_j7erPF;

    invoke-direct/range {v3 .. v9}, LPoseTrack_o4Evb;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    move-object v5, p2

    move-object v4, v3

    move-object v3, v0

    move-object v0, p1

    invoke-static/range {v0 .. v5}, LStY3WZPBH;->ADIKda(LXNqlM46;LdLG4I;LOeH2scV0n;LOeH2scV0n;LHZG6iE9;LSkjdi;)Ljava/lang/Object;

    move-result-object p0

    sget-object p1, LcHVQD;->ADIKda:LcHVQD;

    if-ne p0, p1, :cond_0

    return-object p0

    :cond_0
    sget-object p0, LRHta768t;->f6rOkeW:LRHta768t;

    return-object p0
.end method
