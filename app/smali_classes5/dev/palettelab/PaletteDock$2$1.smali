.class Ldev/palettelab/PaletteDock$2$1;
.super Ljava/lang/Object;
.source "PaletteDock.java"

# interfaces
.implements Ldev/palettelab/PaletteDock$Result;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ldev/palettelab/PaletteDock$2;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Ldev/palettelab/PaletteDock$2;


# direct methods
.method constructor <init>(Ldev/palettelab/PaletteDock$2;)V
    .registers 2

    .prologue
    .line 100
    iput-object p1, p0, Ldev/palettelab/PaletteDock$2$1;->this$0:Ldev/palettelab/PaletteDock$2;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public done(Landroid/graphics/Bitmap;Ljava/lang/String;Z)V
    .registers 5

    .prologue
    .line 102
    if-eqz p3, :cond_a

    iget-object v0, p0, Ldev/palettelab/PaletteDock$2$1;->this$0:Ldev/palettelab/PaletteDock$2;

    iget-object v0, v0, Ldev/palettelab/PaletteDock$2;->val$panel:Ldev/palettelab/PaletteLabPanel;

    invoke-virtual {v0, p1}, Ldev/palettelab/PaletteLabPanel;->useFullFrame(Landroid/graphics/Bitmap;)V

    .line 103
    :goto_9
    return-void

    .line 102
    :cond_a
    iget-object v0, p0, Ldev/palettelab/PaletteDock$2$1;->this$0:Ldev/palettelab/PaletteDock$2;

    iget-object v0, v0, Ldev/palettelab/PaletteDock$2;->val$panel:Ldev/palettelab/PaletteLabPanel;

    invoke-virtual {v0, p1, p2}, Ldev/palettelab/PaletteLabPanel;->useScan(Landroid/graphics/Bitmap;Ljava/lang/String;)V

    goto :goto_9
.end method
