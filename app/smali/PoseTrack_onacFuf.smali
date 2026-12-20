.class public final synthetic LPoseTrack_onacFuf;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LHZG6iE9;


# instance fields
.field public final synthetic AAWjF6fH:Z

.field public final synthetic ADIKda:I

.field public final synthetic ETXmI:Ljava/lang/String;

.field public final synthetic QVd7WzeM:J

.field public final synthetic yzolvGg:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;ZJLdLG4I;I)V
    .locals 0

    const/4 p6, 0x0

    iput p6, p0, LPoseTrack_onacFuf;->ADIKda:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LPoseTrack_onacFuf;->ETXmI:Ljava/lang/String;

    iput-boolean p2, p0, LPoseTrack_onacFuf;->AAWjF6fH:Z

    iput-wide p3, p0, LPoseTrack_onacFuf;->QVd7WzeM:J

    iput-object p5, p0, LPoseTrack_onacFuf;->yzolvGg:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(ZJLPKZt48;Ljava/lang/String;)V
    .locals 1

    .line 15
    const/4 v0, 0x1

    iput v0, p0, LPoseTrack_onacFuf;->ADIKda:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, LPoseTrack_onacFuf;->AAWjF6fH:Z

    iput-wide p2, p0, LPoseTrack_onacFuf;->QVd7WzeM:J

    iput-object p4, p0, LPoseTrack_onacFuf;->yzolvGg:Ljava/lang/Object;

    iput-object p5, p0, LPoseTrack_onacFuf;->ETXmI:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    iget v0, p0, LPoseTrack_onacFuf;->ADIKda:I

    sget-object v1, LRHta768t;->f6rOkeW:LRHta768t;

    const/4 v2, 0x1

    iget-object v3, p0, LPoseTrack_onacFuf;->yzolvGg:Ljava/lang/Object;

    packed-switch v0, :pswitch_data_0

    move-object v4, v3

    check-cast v4, LPKZt48;

    move-object v9, p1

    check-cast v9, LPoseTrack_A9wpCYS;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p1

    and-int/lit8 p2, p1, 0x3

    const/4 v0, 0x2

    if-eq p2, v0, :cond_0

    move p2, v2

    goto :goto_0

    :cond_0
    const/4 p2, 0x0

    :goto_0
    and-int/2addr p1, v2

    invoke-virtual {v9, p1, p2}, LPoseTrack_A9wpCYS;->EdgpIq(IZ)Z

    move-result p1

    if-eqz p1, :cond_2

    iget-boolean p1, p0, LPoseTrack_onacFuf;->AAWjF6fH:Z

    if-eqz p1, :cond_1

    iget-wide p1, p0, LPoseTrack_onacFuf;->QVd7WzeM:J

    :goto_1
    move-wide v7, p1

    goto :goto_2

    :cond_1
    sget-wide p1, LXcKdE5p6S;->NypfFTf:J

    goto :goto_1

    :goto_2
    sget-object p1, LAg92vGOx1;->f6rOkeW:LAg92vGOx1;

    sget p2, LXcKdE5p6S;->pCMOplmOO:F

    invoke-static {p1, p2}, Landroidx/compose/foundation/layout/K1RHrz;->wZgCypW(LxxxBs8;F)LxxxBs8;

    move-result-object v6

    const/16 v10, 0x180

    const/4 v11, 0x0

    iget-object v5, p0, LPoseTrack_onacFuf;->ETXmI:Ljava/lang/String;

    invoke-static/range {v4 .. v11}, LPoseTrack_kDhNd;->f6rOkeW(LPKZt48;Ljava/lang/String;LxxxBs8;JLPoseTrack_A9wpCYS;II)V

    goto :goto_3

    :cond_2
    invoke-virtual {v9}, LPoseTrack_A9wpCYS;->VIhQS3()V

    :goto_3
    return-object v1

    :pswitch_0
    move-object v6, v3

    check-cast v6, LdLG4I;

    move-object v7, p1

    check-cast v7, LPoseTrack_A9wpCYS;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v2}, LPoseTrack_m6rBuRHqC;->YjE2wtb2(I)I

    move-result v8

    iget-object v2, p0, LPoseTrack_onacFuf;->ETXmI:Ljava/lang/String;

    iget-boolean v3, p0, LPoseTrack_onacFuf;->AAWjF6fH:Z

    iget-wide v4, p0, LPoseTrack_onacFuf;->QVd7WzeM:J

    invoke-static/range {v2 .. v8}, LTimeline_vOY1MgJ;->ul9uLJUM(Ljava/lang/String;ZJLdLG4I;LPoseTrack_A9wpCYS;I)V

    return-object v1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
