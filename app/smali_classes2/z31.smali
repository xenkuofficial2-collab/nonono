.class public final Lz31;
.super LDataModel_p41;
.source "SourceFile"


# static fields
.field public static final wZgCypW:Lz31;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lz31;

    sget-object v1, Lr51;->ETXmI:Lr51;

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LDataModel_p41;-><init>(Lr51;I)V

    sput-object v0, Lz31;->wZgCypW:Lz31;

    return-void
.end method


# virtual methods
.method public final synthetic ul9uLJUM()Ljava/util/Map;
    .locals 0

    iget-object p0, p0, LDataModel_p41;->ETXmI:Lr51;

    return-object p0
.end method
